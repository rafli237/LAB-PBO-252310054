package com.ibik.pbo.Pembelajaran;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Arrays;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Login extends JFrame {

    private static final long serialVersionUID = 1L;

    // Akun yang dianggap terdaftar
    private static final String EMAIL_BENAR = "asdos.pbo@ibik.ac.id";
    private static final char[] PASSWORD_BENAR = "123456".toCharArray();

    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JCheckBox chkRemember;
    private JButton btnRegister;
    private JButton btnLogin;

    public Login() {
        setTitle("Login");
        setSize(420, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 8, 5, 8);
        c.anchor = GridBagConstraints.WEST;

        txtEmail = new JTextField(20);
        txtPassword = new JPasswordField(20);
        chkRemember = new JCheckBox("Remember password ?");
        btnRegister = new JButton("Register");
        btnLogin = new JButton("Login");

        c.gridx = 0; c.gridy = 0;
        panel.add(new JLabel("Email"), c);
        c.gridx = 1; c.gridwidth = 2;
        panel.add(txtEmail, c);

        c.gridx = 0; c.gridy = 1; c.gridwidth = 1;
        panel.add(new JLabel("Password"), c);
        c.gridx = 1; c.gridwidth = 2;
        panel.add(txtPassword, c);

        c.gridx = 1; c.gridy = 2; c.gridwidth = 2;
        panel.add(chkRemember, c);

        c.gridx = 1; c.gridy = 3; c.gridwidth = 1;
        panel.add(btnRegister, c);
        c.gridx = 2;
        panel.add(btnLogin, c);

        c.gridx = 0; c.gridy = 4; c.gridwidth = 3;
        c.anchor = GridBagConstraints.CENTER;
        panel.add(new JLabel("copyright IBIK @ 2022"), c);

        add(panel);

        // Tombol Register -> buka window Register
        btnRegister.addActionListener(e -> new Register().setVisible(true));

        // Tombol Login -> cek data, lalu buka Form Penilaian
        btnLogin.addActionListener(e -> prosesLogin());
    }

    private void prosesLogin() {
        String email = txtEmail.getText().trim();
        char[] password = txtPassword.getPassword();

        if (email.equals(EMAIL_BENAR) && Arrays.equals(password, PASSWORD_BENAR)) {
            JOptionPane.showMessageDialog(this,
                    "Selamat datang Asisten Dosen PBO",
                    "Data ditemukan",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new FormPenilaian().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Email atau password salah",
                    "Data tidak ditemukan",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}