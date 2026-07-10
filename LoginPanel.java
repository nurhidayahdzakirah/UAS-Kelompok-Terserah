package bank_sampah;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginPanel extends JPanel {

    private JTextField txtUser;
    private JPasswordField txtPass;

    public LoginPanel() {

        setLayout(new GridBagLayout());

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("LOGIN BANK SAMPAH");
        title.setFont(new Font("Arial", Font.BOLD, 18));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        formPanel.add(title, gbc);

        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Username"), gbc);

        gbc.gridx = 1;
        txtUser = new JTextField(15);
        formPanel.add(txtUser, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Password"), gbc);

        gbc.gridx = 1;
        txtPass = new JPasswordField(15);
        formPanel.add(txtPass, gbc);

        JButton btnLogin = new JButton("Login");
        JButton btnRegister = new JButton("Register");

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(btnLogin, gbc);

        gbc.gridx = 1;
        formPanel.add(btnRegister, gbc);

        add(formPanel);

        btnLogin.addActionListener(e -> {

            String username = txtUser.getText().trim();
            String password = new String(txtPass.getPassword());

            if (username.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Username dan Password wajib diisi!",
                        "Validasi",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            try {

                User loginUser = AuthService.login(
                        username,
                        password
                );

                SessionManager.startSession();

                JOptionPane.showMessageDialog(
                        this,
                        "Login Berhasil\nRole : " + loginUser.getRole()
                );

                MainFrame.showDashboard(loginUser);

            } catch (InvalidLoginException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Login Gagal",
                        JOptionPane.ERROR_MESSAGE
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Terjadi kesalahan sistem!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                ex.printStackTrace();
            }

        });

        btnRegister.addActionListener(e -> {

            MainFrame.showRegister();

        });

    }

}