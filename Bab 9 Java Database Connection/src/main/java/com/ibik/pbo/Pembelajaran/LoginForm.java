package com.ibik.pbo.Pembelajaran;

import java.awt.*;
import java.sql.*;
import java.util.prefs.Preferences;
import javax.swing.*;

public class LoginForm extends JFrame {
    private final JTextField txtEmail = new JTextField(20);
    private final JPasswordField txtPassword = new JPasswordField(20);
    private final JCheckBox chkRemember = new JCheckBox("Remember password ?");
    private final Preferences prefs = Preferences.userNodeForPackage(LoginForm.class);

    public LoginForm() {
        super("Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 10, 6, 10);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0; c.gridy = 0; add(new JLabel("Email"), c);
        c.gridx = 1; add(txtEmail, c);
        c.gridx = 0; c.gridy = 1; add(new JLabel("Password"), c);
        c.gridx = 1; add(txtPassword, c);
        c.gridy = 2; add(chkRemember, c);

        JButton btnRegister = new JButton("Register");
        JButton btnLogin = new JButton("Login");
        JPanel tombol = new JPanel();
        tombol.add(btnRegister);
        tombol.add(btnLogin);
        c.gridy = 3; add(tombol, c);
        c.gridx = 0; c.gridy = 4; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        add(new JLabel("copyright IBIK @ 2022"), c);

        btnLogin.addActionListener(e -> login());
        btnRegister.addActionListener(e -> new RegisterForm().setVisible(true));

        txtEmail.setText(prefs.get("email", ""));
        txtPassword.setText(prefs.get("password", ""));
        chkRemember.setSelected(!txtEmail.getText().isEmpty());

        pack();
        setLocationRelativeTo(null);
    }

    private void login() {
        String email = txtEmail.getText().trim();
        String npm = new String(txtPassword.getPassword());
        if (email.isEmpty() || npm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Email dan password wajib diisi");
            return;
        }

        String sql = "SELECT fullname FROM students WHERE email = ? AND npm = ?";
        try (Connection con = Koneksi.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, npm);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    if (chkRemember.isSelected()) {
                        prefs.put("email", email);
                        prefs.put("password", npm);
                    } else {
                        prefs.remove("email");
                        prefs.remove("password");
                    }
                    JOptionPane.showMessageDialog(this, "Selamat datang " + rs.getString("fullname"),
                            "Data ditemukan", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Email atau password salah",
                            "Data tidak ditemukan", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error database: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginForm().setVisible(true));
    }
}