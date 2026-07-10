package bank_sampah;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    private JButton btnExport;
    private JButton btnLogout;
    private JProgressBar progressBar;

    public DashboardPanel(User user) {

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(34, 139, 34));
        header.setPreferredSize(new Dimension(800, 55));

        JLabel lblTitle = new JLabel("BANK SAMPAH", SwingConstants.CENTER);

        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));

        lblTitle.setForeground(Color.WHITE);

        header.add(lblTitle, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setBackground(Color.WHITE);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        center.add(Box.createVerticalGlue());

        JLabel lblWelcome = new JLabel("Selamat Datang, " + user.getUsername());

        lblWelcome.setFont(new Font("Arial", Font.BOLD, 24));

        lblWelcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(lblWelcome);

        center.add(Box.createVerticalStrut(15));

        JPanel garis = new JPanel();

        garis.setBackground(new Color(34, 139, 34));

        garis.setMaximumSize(new Dimension(180, 3));

        garis.setPreferredSize(new Dimension(180, 3));

        garis.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(garis);

        center.add(Box.createVerticalStrut(15));

        JLabel lblStatus = new JLabel("Status : Login Berhasil");

        lblStatus.setFont(new Font("Arial", Font.PLAIN, 16));

        lblStatus.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(lblStatus);

        center.add(Box.createVerticalGlue());

        add(center, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());

        footer.setBorder(
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        );


        JPanel tombol = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        btnExport = new JButton("Export CSV");

        btnLogout = new JButton("Logout");

        tombol.add(btnExport);
        tombol.add(btnLogout);

        footer.add(tombol, BorderLayout.WEST);



        progressBar = new JProgressBar(0, 100);

        progressBar.setStringPainted(true);
        progressBar.setVisible(false);

        footer.add(progressBar, BorderLayout.CENTER);



        add(footer, BorderLayout.SOUTH);

        btnExport.addActionListener(e -> {

            progressBar.setValue(0);
            progressBar.setVisible(true);


            JFrame frame = (JFrame)
                    SwingUtilities.getWindowAncestor(this);


            ExportCSVWorker worker = new ExportCSVWorker(progressBar, frame);


            worker.addPropertyChangeListener(evt -> {

                if ("progress".equals(
                        evt.getPropertyName()
                )) {

                    progressBar.setValue(
                            (Integer)
                                    evt.getNewValue()
                    );

                }

            });


            worker.execute();

        });

        btnLogout.addActionListener(e -> {

            int pilih =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Yakin ingin logout?",
                            "Logout",
                            JOptionPane.YES_NO_OPTION
                    );


            if (pilih == JOptionPane.YES_OPTION) {

                MainFrame.showLogin();

            }

        });

    }

}