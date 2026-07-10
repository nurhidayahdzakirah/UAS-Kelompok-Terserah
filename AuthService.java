package bank_sampah;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AuthService {

    public static User login(String username, String password) {

        try {

            Connection conn = DBConnection.connect();

            String sql =
                    "SELECT u.*, r.nama_role " +
                            "FROM tb_users u " +
                            "JOIN tb_roles r " +
                            "ON u.role_id = r.id_role " +
                            "WHERE u.username = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                logLogin(username, "GAGAL");
                throw new InvalidLoginException("Username tidak ditemukan");
            }

            if (rs.getInt("blocked") == 1) {
                throw new InvalidLoginException("Akun telah diblokir. Hubungi Admin.");
            }

            String dbPassword = rs.getString("password");

            String inputPassword = PasswordUtil.hash(password);

            if (!dbPassword.equals(inputPassword)) {

                int failedLogin = rs.getInt("failed_login") + 1;

                PreparedStatement update = conn.prepareStatement("UPDATE tb_users " +
                                        "SET failed_login=?, blocked=? " +
                                        "WHERE username=?");

                update.setInt(1, failedLogin);
                update.setInt(2, failedLogin >= 3 ? 1 : 0);
                update.setString(3, username);

                update.executeUpdate();

                logLogin(username, "GAGAL");

                if (failedLogin >= 3) {
                    throw new InvalidLoginException("Akun diblokir karena 3 kali gagal login.");
                }

                throw new InvalidLoginException("Password salah. Percobaan ke-" + failedLogin + " dari 3.");
            }

            PreparedStatement reset =
                    conn.prepareStatement(
                            "UPDATE tb_users " +
                                    "SET failed_login=0 " +
                                    "WHERE username=?"
                    );

            reset.setString(1, username);
            reset.executeUpdate();

            logLogin(username, "BERHASIL");

            String role = rs.getString("nama_role");

            switch (role.toLowerCase()) {

                case "admin":
                    return new Admin(username);

                case "teller":
                    return new Teller(username);

                case "nasabah":
                    return new Nasabah(username);

                case "pengepul":
                    return new Pengepul(username);

                default:
                    throw new InvalidLoginException("Role tidak dikenali");
            }

        } catch (InvalidLoginException e) {

            throw e;

        } catch (Exception e) {

            e.printStackTrace();

            throw new InvalidLoginException("Terjadi kesalahan sistem.");
        }
    }

    public static boolean register(String username, String password, String nama, int roleId
    ) {

        try {

            Connection conn = DBConnection.connect();

            String cekUser =
                    "SELECT username " +
                            "FROM tb_users " +
                            "WHERE username=?";

            PreparedStatement psCek = conn.prepareStatement(cekUser);
            psCek.setString(1, username);

            ResultSet rs = psCek.executeQuery();

            if (rs.next()) {
                throw new Exception("Username sudah digunakan");
            }

            String sql =
                    "INSERT INTO tb_users " +
                            "(username,password,nama_lengkap," +
                            "role_id,status,failed_login,blocked) " +
                            "VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);

            ps.setString(2, PasswordUtil.hash(password));

            ps.setString(3, nama);

            ps.setInt(4, roleId);

            ps.setString(5, "aktif");

            ps.setInt(6, 0);

            ps.setInt(7, 0);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    private static void logLogin(String username, String status) {

        try {

            Connection conn = DBConnection.connect();

            String sql =
                    "INSERT INTO tb_login_logs " +
                            "(username,status_login) " +
                            "VALUES(?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);

            ps.setString(2, status);

            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}