import java.awt.Font;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class gunting_batu_kertas extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final String[] PILIHAN = { "BATU", "GUNTING", "KERTAS" };

    private int skorPlayer = 0;
    private int skorComputer = 0;

    private final JLabel lblSkorPlayer = new JLabel("0", SwingConstants.CENTER);
    private final JLabel lblSkorComputer = new JLabel("0", SwingConstants.CENTER);
    private final JLabel lblPilihanComputer = new JLabel("", SwingConstants.CENTER);
    private final JLabel lblHasil = new JLabel("Pilih salah satu!", SwingConstants.CENTER);

    private final Random random = new Random();

    public gunting_batu_kertas() {
        setTitle("Batu Gunting Kertas");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(520, 380);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null); // layout absolute

        Font bold = new Font("Tahoma", Font.BOLD, 12);

        // ===== SKOR =====
        JLabel lblSkor = new JLabel("SKOR", SwingConstants.CENTER);
        lblSkor.setFont(bold);
        lblSkor.setBounds(210, 20, 100, 20);
        add(lblSkor);

        lblSkorPlayer.setFont(bold);
        lblSkorPlayer.setBounds(185, 45, 40, 20);
        add(lblSkorPlayer);

        JLabel lblStrip = new JLabel("-", SwingConstants.CENTER);
        lblStrip.setFont(bold);
        lblStrip.setBounds(240, 45, 40, 20);
        add(lblStrip);

        lblSkorComputer.setFont(bold);
        lblSkorComputer.setBounds(295, 45, 40, 20);
        add(lblSkorComputer);

        // ===== PLAYER & COMPUTER =====
        JLabel lblPlayer = new JLabel("PLAYER");
        lblPlayer.setFont(bold);
        lblPlayer.setBounds(40, 80, 100, 20);
        add(lblPlayer);

        JLabel lblComputer = new JLabel("COMPUTER", SwingConstants.RIGHT);
        lblComputer.setFont(bold);
        lblComputer.setBounds(380, 80, 100, 20);
        add(lblComputer);

        // ===== TOMBOL PLAYER =====
        for (int i = 0; i < PILIHAN.length; i++) {
            final String pilihan = PILIHAN[i];
            JButton btn = new JButton(pilihan);
            btn.setBounds(40, 115 + (i * 70), 110, 28);
            btn.addActionListener(e -> main(pilihan));
            add(btn);
        }

        // ===== PILIHAN COMPUTER & HASIL =====
        lblPilihanComputer.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblPilihanComputer.setBounds(340, 150, 140, 30);
        add(lblPilihanComputer);

        lblHasil.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblHasil.setBounds(160, 240, 200, 30);
        add(lblHasil);

        // ===== TOMBOL RESET =====
        JButton btnReset = new JButton("RESET");
        btnReset.setBounds(205, 300, 110, 28);
        btnReset.addActionListener(e -> reset());
        add(btnReset);
    }

    private void main(String pilihanPlayer) {
        String pilihanComputer = PILIHAN[random.nextInt(PILIHAN.length)];
        lblPilihanComputer.setText(pilihanComputer);

        if (pilihanPlayer.equals(pilihanComputer)) {
            lblHasil.setText("SERI!");
        } else if ((pilihanPlayer.equals("BATU") && pilihanComputer.equals("GUNTING"))
                || (pilihanPlayer.equals("GUNTING") && pilihanComputer.equals("KERTAS"))
                || (pilihanPlayer.equals("KERTAS") && pilihanComputer.equals("BATU"))) {
            skorPlayer++;
            lblHasil.setText("KAMU MENANG!");
        } else {
            skorComputer++;
            lblHasil.setText("KAMU KALAH!");
        }

        lblSkorPlayer.setText(String.valueOf(skorPlayer));
        lblSkorComputer.setText(String.valueOf(skorComputer));
    }

    private void reset() {
        skorPlayer = 0;
        skorComputer = 0;
        lblSkorPlayer.setText("0");
        lblSkorComputer.setText("0");
        lblPilihanComputer.setText("");
        lblHasil.setText("Pilih salah satu!");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new gunting_batu_kertas().setVisible(true));
    }
}