package com.ibik.pbo.Pembelajaran;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class ContohKeyListener extends JFrame implements KeyListener {

    private static final long serialVersionUID = 1L;

    private static final int LEBAR_OBJEK = 90;
    private static final int TINGGI_OBJEK = 50;
    private static final int LANGKAH = 10;

    private int posX;
    private int posY;
    // true = objek 1 (menghadap kanan), false = objek 2 (menghadap kiri)
    private boolean objekMenghadapKanan = true;

    private PanelGambar panel;

    public ContohKeyListener() {
        setTitle("Contoh Key Listener");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new PanelGambar();
        panel.setPreferredSize(new Dimension(600, 400));
        panel.setBackground(Color.BLUE);
        panel.setFocusable(true);
        panel.addKeyListener(this);
        add(panel);

        pack();
        setLocationRelativeTo(null);

        // Posisi awal di tengah
        posX = (panel.getPreferredSize().width - LEBAR_OBJEK) / 2;
        posY = (panel.getPreferredSize().height - TINGGI_OBJEK) / 2;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int dx = 0;
        int dy = 0;

        switch (e.getKeyCode()) {
        case KeyEvent.VK_A:
        case KeyEvent.VK_LEFT:
            dx = -LANGKAH;
            break;
        case KeyEvent.VK_D:
        case KeyEvent.VK_RIGHT:
            dx = LANGKAH;
            break;
        case KeyEvent.VK_W:
        case KeyEvent.VK_UP:
            dy = -LANGKAH;
            break;
        case KeyEvent.VK_S:
        case KeyEvent.VK_DOWN:
            dy = LANGKAH;
            break;
        default:
            return;
        }

        int maxX = panel.getWidth() - LEBAR_OBJEK;
        int maxY = panel.getHeight() - TINGGI_OBJEK;

        int xBaru = posX + dx;
        int yBaru = posY + dy;

        // Jika sampai di ujung layar, tahan di tepi lalu ganti objek gambar
        boolean diUjung = false;
        if (xBaru < 0) {
            xBaru = 0;
            diUjung = true;
        } else if (xBaru > maxX) {
            xBaru = maxX;
            diUjung = true;
        }
        if (yBaru < 0) {
            yBaru = 0;
            diUjung = true;
        } else if (yBaru > maxY) {
            yBaru = maxY;
            diUjung = true;
        }

        posX = xBaru;
        posY = yBaru;

        if (diUjung) {
            objekMenghadapKanan = !objekMenghadapKanan;
        }

        panel.repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) { }

    @Override
    public void keyTyped(KeyEvent e) { }

    // Panel tempat objek digambar
    private class PanelGambar extends JPanel {

        private static final long serialVersionUID = 1L;

        // Mengubah koordinat lokal (0..90) sesuai arah hadap objek
        private int mx(int dx) {
            return objekMenghadapKanan ? posX + dx : posX + LEBAR_OBJEK - dx;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // Sirip belakang (merah)
            g2.setColor(Color.RED);
            g2.fillPolygon(new Polygon(
                    new int[] { mx(22), mx(0), mx(0) },
                    new int[] { posY + 25, posY + 5, posY + 45 }, 3));

            // Sirip depan (merah)
            g2.fillPolygon(new Polygon(
                    new int[] { mx(68), mx(90), mx(90) },
                    new int[] { posY + 25, posY + 10, posY + 40 }, 3));

            // Badan (putih)
            g2.setColor(Color.WHITE);
            int xBadan = Math.min(mx(18), mx(72));
            g2.fillOval(xBadan, posY + 10, 54, 30);

            // Mata (hitam)
            g2.setColor(Color.BLACK);
            g2.fillOval(mx(52) - 7, posY + 18, 14, 14);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ContohKeyListener frame = new ContohKeyListener();
            frame.setVisible(true);
            frame.panel.requestFocusInWindow();
        });
    }
}