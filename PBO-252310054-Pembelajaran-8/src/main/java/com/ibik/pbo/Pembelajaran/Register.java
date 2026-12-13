package com.ibik.pbo.Pembelajaran;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class Register extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtFullname;
    private JTextField txtEmail;
    private JTextField txtPhone;
    private JRadioButton rbFemale;
    private JRadioButton rbMale;
    private JComboBox<String> cbCitizenship;
    private JButton btnSubmit;

    public Register() {
        setTitle("Register");
        setSize(420, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 8, 5, 8);
        c.anchor = GridBagConstraints.WEST;

        txtFullname = new JTextField(20);
        txtEmail = new JTextField(20);
        txtPhone = new JTextField(20);
        rbFemale = new JRadioButton("Female");
        rbMale = new JRadioButton("Male", true);
        ButtonGroup group = new ButtonGroup();
        group.add(rbFemale);
        group.add(rbMale);
        cbCitizenship = new JComboBox<String>(
                new String[] { "Indonesia", "Malaysia", "Singapore", "Thailand", "Japan" });
        btnSubmit = new JButton("Submit");

        c.gridx = 0; c.gridy = 0;
        panel.add(new JLabel("Fullname"), c);
        c.gridx = 1; c.gridwidth = 2;
        panel.add(txtFullname, c);

        c.gridx = 0; c.gridy = 1; c.gridwidth = 1;
        panel.add(new JLabel("Email"), c);
        c.gridx = 1; c.gridwidth = 2;
        panel.add(txtEmail, c);

        c.gridx = 0; c.gridy = 2; c.gridwidth = 1;
        panel.add(new JLabel("Phone"), c);
        c.gridx = 1; c.gridwidth = 2;
        panel.add(txtPhone, c);

        c.gridx = 0; c.gridy = 3; c.gridwidth = 1;
        panel.add(new JLabel("Gender"), c);
        c.gridx = 1;
        panel.add(rbFemale, c);
        c.gridx = 2;
        panel.add(rbMale, c);

        c.gridx = 0; c.gridy = 4; c.gridwidth = 1;
        panel.add(new JLabel("Citizenship"), c);
        c.gridx = 1; c.gridwidth = 2;
        panel.add(cbCitizenship, c);

        c.gridx = 2; c.gridy = 5; c.gridwidth = 1;
        c.anchor = GridBagConstraints.EAST;
        panel.add(btnSubmit, c);

        add(panel);

        btnSubmit.addActionListener(e -> submit());
    }

    private void submit() {
        String fullname = txtFullname.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();

        if (fullname.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua data harus diisi",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String gender = rbFemale.isSelected() ? "Female" : "Male";
        String citizenship = (String) cbCitizenship.getSelectedItem();

        String pesan = "Data anda adalah:\n"
                + "Fullname: " + fullname + "\n"
                + "Email: " + email + "\n"
                + "Phone: " + phone + "\n"
                + "Gender: " + gender + "\n"
                + "Citizenship: " + citizenship;

        JOptionPane.showMessageDialog(this, pesan,
                "Berhasil ditambahkan", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }
}