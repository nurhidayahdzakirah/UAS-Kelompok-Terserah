package bank_sampah;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RegisterPanel extends JPanel {

    JTextField txtNama;
    JTextField txtUser;
    JPasswordField txtPass;
    JComboBox<String> cbRole;

    public RegisterPanel() {

        setLayout(new GridBagLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new EmptyBorder(20,20,20,20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("REGISTRASI");
        title.setFont(new Font("Arial", Font.BOLD, 18));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(title, gbc);

        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Nama Lengkap"), gbc);

        gbc.gridx = 1;
        txtNama = new JTextField(15);
        formPanel.add(txtNama, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Username"), gbc);

        gbc.gridx = 1;
        txtUser = new JTextField(15);
        formPanel.add(txtUser, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Password"), gbc);

        gbc.gridx = 1;
        txtPass = new JPasswordField(15);
        formPanel.add(txtPass, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Role"), gbc);

        gbc.gridx = 1;
        cbRole = new JComboBox<>();

        cbRole.addItem("Admin");
        cbRole.addItem("Teller");
        cbRole.addItem("Nasabah");
        cbRole.addItem("Pengepul");

        formPanel.add(cbRole, gbc);

        JButton btnDaftar = new JButton("Daftar");
        JButton btnKembali = new JButton("Kembali");

        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(btnDaftar, gbc);

        gbc.gridx = 1;
        formPanel.add(btnKembali, gbc);

        add(formPanel);

        btnDaftar.addActionListener(e -> {

            String nama = txtNama.getText().trim();
            String user = txtUser.getText().trim();
            String pass = new String(txtPass.getPassword());

            if (nama.isEmpty() || user.isEmpty() || pass.isEmpty()) {

                JOptionPane.showMessageDialog(this, "Semua data wajib diisi!");

                return;
            }

            int roleId = cbRole.getSelectedIndex() + 1;

            boolean sukses = AuthService.register(user, pass, nama, roleId);

            if (sukses) {

                JOptionPane.showMessageDialog(this, "Registrasi Berhasil");

                txtNama.setText("");
                txtUser.setText("");
                txtPass.setText("");

                MainFrame.showLogin();

            } else {
                JOptionPane.showMessageDialog(this, "Registrasi Gagal");

            }

        });

        btnKembali.addActionListener(e -> MainFrame.showLogin());

    }
}