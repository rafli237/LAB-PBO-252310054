package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class TicTacToe extends JFrame implements MouseListener {

    private static final long serialVersionUID = 1L;

    private JButton[] kotak = new JButton[9];
    private JLabel lblSkor;
    private boolean giliranX = true;
    private int skorX = 0;
    private int skorO = 0;

    public TicTacToe() {
        setTitle("Tic Tac Toe");
        setSize(360, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Label skor di atas
        lblSkor = new JLabel("Score X:0 O:0", JLabel.CENTER);
        add(lblSkor, BorderLayout.NORTH);

        // Papan 3x3
        JPanel papan = new JPanel(new GridLayout(3, 3, 5, 5));
        for (int i = 0; i < 9; i++) {
            kotak[i] = new JButton("");
            kotak[i].setFont(new Font("SansSerif", Font.BOLD, 40));
            kotak[i].setBackground(Color.WHITE);
            kotak[i].setFocusPainted(false);
            kotak[i].addMouseListener(this);
            papan.add(kotak[i]);
        }
        add(papan, BorderLayout.CENTER);
    }

    // Dipanggil saat kotak diklik mouse
    @Override
    public void mouseClicked(MouseEvent e) {
        JButton dipilih = (JButton) e.getSource();

        // Kotak yang sudah terisi tidak bisa diklik lagi
        if (!dipilih.getText().isEmpty()) {
            return;
        }

        String pemain = giliranX ? "X" : "O";
        dipilih.setText(pemain);

        if (adaPemenang(pemain)) {
            int poin;
            if (giliranX) {
                skorX++;
                poin = skorX;
            } else {
                skorO++;
                poin = skorO;
            }
            lblSkor.setText("Score X:" + skorX + " O:" + skorO);
            JOptionPane.showMessageDialog(this, pemain + " got point " + poin,
                    "Message", JOptionPane.INFORMATION_MESSAGE);
            resetPapan();
        } else if (papanPenuh()) {
            JOptionPane.showMessageDialog(this, "Draw, tidak ada pemenang",
                    "Message", JOptionPane.INFORMATION_MESSAGE);
            resetPapan();
        } else {
            giliranX = !giliranX;
        }
    }

    @Override
    public void mousePressed(MouseEvent e) { }

    @Override
    public void mouseReleased(MouseEvent e) { }

    @Override
    public void mouseEntered(MouseEvent e) { }

    @Override
    public void mouseExited(MouseEvent e) { }

    // Cek 8 kemungkinan garis kemenangan
    private boolean adaPemenang(String p) {
        int[][] garis = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},   // baris
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},   // kolom
            {0, 4, 8}, {2, 4, 6}               // diagonal
        };
        for (int[] g : garis) {
            if (kotak[g[0]].getText().equals(p)
                    && kotak[g[1]].getText().equals(p)
                    && kotak[g[2]].getText().equals(p)) {
                return true;
            }
        }
        return false;
    }

    private boolean papanPenuh() {
        for (JButton b : kotak) {
            if (b.getText().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private void resetPapan() {
        for (JButton b : kotak) {
            b.setText("");
        }
        giliranX = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToe().setVisible(true));
    }
}