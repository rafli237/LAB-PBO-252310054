package com.ibik.pbo.Pembelajaran;

import java.awt.Font;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Latihan01 extends JFrame {

    private static final long serialVersionUID = 1L;

    // Teks ditulis dengan kode unicode supaya tidak rusak karena encoding file
    private static final String TEKS_HELLO = "\u30CF\u30ED\u30FC";                 // ハロー
    private static final String TEKS_EVERYONE = "\u0E17\u0E38\u0E01\u0E04\u0E19";  // ทุกคน
    private static final String TEKS_IBIK = "IBIK";

    // Font yang mendukung huruf Thai (ada di Windows)
    private static final Font FONT_THAI = new Font("Leelawadee UI", Font.PLAIN, 14);

    private JButton btnHello;
    private JButton btnEveryone;
    private JButton btnIbik;

    public Latihan01() {
        // Pengaturan Frame
        setTitle("Latihan 01");
        setSize(400, 120);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 3 buah Button
        btnHello = new JButton(TEKS_HELLO);
        btnEveryone = new JButton(TEKS_EVERYONE);
        btnEveryone.setFont(FONT_THAI);
        btnIbik = new JButton(TEKS_IBIK);

        // Event tombol Hello
        btnHello.addActionListener(e -> tampilkanDialog(
                "You just click " + TEKS_HELLO,
                TEKS_HELLO + " is a word for 'Hello'",
                false));

        // Event tombol Everyone
        btnEveryone.addActionListener(e -> tampilkanDialog(
                "You just click " + TEKS_EVERYONE,
                TEKS_EVERYONE + " is a word for 'Everyone'",
                true));

        // Event tombol IBIK
        btnIbik.addActionListener(e -> tampilkanDialog(
                "You just click " + TEKS_IBIK,
                "IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'",
                false));

        // Tambahkan ke frame
        add(btnHello);
        add(btnEveryone);
        add(btnIbik);
    }

    private void tampilkanDialog(String judul, String pesan, boolean pakaiFontThai) {
        JLabel label = new JLabel(pesan);
        if (pakaiFontThai) {
            label.setFont(FONT_THAI);
        }
        JOptionPane.showMessageDialog(this, label, judul, JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Latihan01().setVisible(true));
    }
}