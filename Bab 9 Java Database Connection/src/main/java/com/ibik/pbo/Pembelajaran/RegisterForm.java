package com.ibik.pbo.Pembelajaran;

import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class RegisterForm extends JFrame {
    private final JTextField txtNpm = new JTextField(18);
    private final JTextField txtFullname = new JTextField(18);
    private final JTextField txtEmail = new JTextField(18);
    private final JTextField txtPhone = new JTextField(18);
    private final JRadioButton rbFemale = new JRadioButton("Female");
    private final JRadioButton rbMale = new JRadioButton("Male");
    private final ButtonGroup grupGender = new ButtonGroup();
    private final JComboBox<String> cbCitizenship =
            new JComboBox<>(new String[] {"Indonesia", "Malaysia", "Singapore", "Lainnya"});
    private int baris = 0;

    public RegisterForm() {
        super("Register");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        grupGender.add(rbFemale);
        grupGender.add(rbMale);
        JPanel gender = new JPanel();
        gender.add(rbFemale);
        gender.add(rbMale);

        tambah("NPM", txtNpm);
        tambah("Fullname", txtFullname);
        tambah("Email", txtEmail);
        tambah("Phone", txtPhone);
        tambah("Gender", gender);
        tambah("Citizenship", cbCitizenship);

        JButton btnSubmit = new JButton("Submit");
        btnSubmit.addActionListener(e -> simpan());
        tambah("", btnSubmit);
        tambah("", new JLabel("copyright IBIK @ 2022"));

        pack();
        setLocationRelativeTo(null);
    }

    private void tambah(String label, JComponent komponen) {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 10, 6, 10);
        c.anchor = GridBagConstraints.WEST;
        c.gridy = baris++;
        c.gridx = 0; add(new JLabel(label), c);
        c.gridx = 1; add(komponen, c);
    }

    private void simpan() {
        String npm = txtNpm.getText().trim();
        String nama = txtFullname.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String gender = rbFemale.isSelected() ? "Female" : rbMale.isSelected() ? "Male" : "";
        String negara = (String) cbCitizenship.getSelectedItem();

        if (npm.isEmpty() || nama.isEmpty() || email.isEmpty() || phone.isEmpty() || gender.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua data wajib diisi");
            return;
        }

        String sql = "INSERT INTO students (npm, fullname, email, phone, gender, citizenship) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = Koneksi.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, gender);
            ps.setString(6, negara);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data anda adalah:\nFullname: " + nama
                    + "\nEmail: " + email + "\nPhone: " + phone + "\nGender: " + gender
                    + "\nCitizenship: " + negara, "Berhasil ditambahkan", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (SQLException ex) {
            // 23505 = data unik sudah ada
            String pesan = "23505".equals(ex.getSQLState())
                    ? "Email sudah terdaftar" : "Error database: " + ex.getMessage();
            JOptionPane.showMessageDialog(this, pesan);
        }
    }
}