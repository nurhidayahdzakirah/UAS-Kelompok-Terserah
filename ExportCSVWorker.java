package bank_sampah;

import javax.swing.*;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ExportCSVWorker extends SwingWorker<Void, Void> {

    private JProgressBar progressBar;
    private JFrame parent;

    public ExportCSVWorker(JProgressBar progressBar, JFrame parent) {
        this.progressBar = progressBar;
        this.parent = parent;
    }

    @Override
    protected Void doInBackground() throws Exception {

        Connection conn = DBConnection.connect();

        PreparedStatement countStmt = conn.prepareStatement("SELECT COUNT(*) AS total FROM tb_users");

        ResultSet rsCount = countStmt.executeQuery();

        int total = 0;

        if (rsCount.next()) {
            total = rsCount.getInt("total");
        }

        PreparedStatement ps =
                conn.prepareStatement(
                        "SELECT * FROM tb_users"
                );

        ResultSet rs = ps.executeQuery();

        FileWriter writer = new FileWriter("export_users.csv");

        writer.write("ID,Username,Nama,Status\n");

        int current = 0;

        while (rs.next()) {

            writer.write(
                    rs.getInt("id_user") + ","
                            + rs.getString("username") + ","
                            + rs.getString("nama_lengkap") + ","
                            + rs.getString("status") + "\n"
            );

            current++;

            int progress = (current * 100) / total;

            setProgress(progress);

            Thread.sleep(30);
        }

        writer.flush();
        writer.close();

        rs.close();
        ps.close();
        conn.close();

        return null;
    }

    @Override
    protected void done() {

        progressBar.setVisible(false);

        try {
            get();

            JOptionPane.showMessageDialog(parent, "Export CSV berhasil!\nFile: export_users.csv");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(parent, "Export gagal: " + e.getMessage());
        }
    }
}