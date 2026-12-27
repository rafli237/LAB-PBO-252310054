package com.ibik.pbo.Pembelajaran;

import java.awt.*;
import java.sql.*;
import java.util.Collections;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentScoreForm extends JFrame {
    private final JTextField txtNpm = new JTextField(18);
    private final JTextField txtNama = new JTextField(18);
    private final ButtonGroup grupNilai = new ButtonGroup();
    private final JPanel panelNilai = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
    private final DefaultTableModel model = new DefaultTableModel(new String[] {"NPM", "Nama", "Nilai"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(model);

    public StudentScoreForm() {
        super("Latihan 05");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        buatMenu();

        JLabel judul = new JLabel("FORM PENILAIAN MATAKULIAH PBO", SwingConstants.CENTER);
        judul.setFont(judul.getFont().deriveFont(Font.BOLD, 18f));
        add(judul, BorderLayout.NORTH);

        for (String huruf : new String[] {"A", "B", "C", "D", "E", "F"}) {
            JRadioButton rb = new JRadioButton(huruf);
            rb.setActionCommand(huruf);
            grupNilai.add(rb);
            panelNilai.add(rb);
        }

        JButton btnSave = new JButton("Save");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");
        JPanel tombol = new JPanel();
        tombol.add(btnSave);
        tombol.add(btnDelete);
        tombol.add(btnClear);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(4, 8, 4, 8);
        Component[] isi = {new JLabel("NPM"), txtNpm, new JLabel("Nama"), txtNama,
                new JLabel("Nilai"), panelNilai, tombol};
        for (Component komponen : isi) {
            form.add(komponen, c);
        }
        add(form, BorderLayout.WEST);
        add(new JScrollPane(table), BorderLayout.CENTER);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> isiForm());
        btnSave.addActionListener(e -> simpan());
        btnDelete.addActionListener(e -> hapus());
        btnClear.addActionListener(e -> bersihkan());

        setSize(720, 380);
        setLocationRelativeTo(null);
        tampilData();
    }

    private void buatMenu() {
        JMenuItem open = new JMenuItem("Open Student Data");
        open.addActionListener(e -> tampilData());
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(e -> System.exit(0));
        JMenuItem clear = new JMenuItem("Clear Form");
        clear.addActionListener(e -> bersihkan());
        JMenuItem about = new JMenuItem("About");
        about.addActionListener(e -> JOptionPane.showMessageDialog(this, "Form Penilaian Matakuliah PBO"));

        JMenu file = new JMenu("File");
        file.add(open);
        file.add(exit);
        JMenu edit = new JMenu("Edit");
        edit.add(clear);
        JMenu help = new JMenu("Help");
        help.add(about);

        JMenuBar bar = new JMenuBar();
        bar.add(file);
        bar.add(edit);
        bar.add(help);
        setJMenuBar(bar);
    }

    // RETRIEVE
    private void tampilData() {
        bersihkan();
        model.setRowCount(0);
        String sql = "SELECT npm, nama, nilai FROM student_score ORDER BY npm";
        try (Connection con = Koneksi.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[] {rs.getString("npm"), rs.getString("nama"), rs.getString("nilai")});
            }
        } catch (SQLException ex) {
            pesanError(ex);
        }
    }

    private void isiForm() {
        int baris = table.getSelectedRow();
        if (baris < 0) {
            return;
        }
        txtNpm.setText(model.getValueAt(baris, 0).toString());
        txtNama.setText(model.getValueAt(baris, 1).toString());
        String nilai = model.getValueAt(baris, 2).toString();
        for (AbstractButton rb : Collections.list(grupNilai.getElements())) {
            rb.setSelected(rb.getActionCommand().equals(nilai));
        }
    }

    // CREATE dan UPDATE
    private void simpan() {
        String npm = txtNpm.getText().trim();
        String nama = txtNama.getText().trim();
        if (npm.isEmpty() || nama.isEmpty() || grupNilai.getSelection() == null) {
            JOptionPane.showMessageDialog(this, "NPM, Nama, dan Nilai wajib diisi");
            return;
        }
        if (!npm.matches("\\d{1,20}") || nama.length() > 100) {
            JOptionPane.showMessageDialog(this, "NPM harus angka (maks. 20), Nama maks. 100 karakter");
            return;
        }
        String nilai = grupNilai.getSelection().getActionCommand();
        int baris = table.getSelectedRow();
        boolean update = baris >= 0;
        String sql = update
                ? "UPDATE student_score SET npm = ?, nama = ?, nilai = ? WHERE npm = ?"
                : "INSERT INTO student_score (npm, nama, nilai) VALUES (?, ?, ?)";

        try (Connection con = Koneksi.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, nilai);
            if (update) {
                ps.setString(4, model.getValueAt(baris, 0).toString());
            }
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, update ? "Data berhasil diubah" : "Data berhasil disimpan");
            tampilData();
        } catch (SQLException ex) {
            if ("23505".equals(ex.getSQLState())) {
                JOptionPane.showMessageDialog(this, "NPM sudah terdaftar");
            } else {
                pesanError(ex);
            }
        }
    }

    // DELETE
    private void hapus() {
        int baris = table.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Silakan pilih data terlebih dahulu",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String npm = model.getValueAt(baris, 0).toString();
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus data NPM " + npm + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        try (Connection con = Koneksi.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM student_score WHERE npm = ?")) {
            ps.setString(1, npm);
            ps.executeUpdate();
            tampilData();
        } catch (SQLException ex) {
            pesanError(ex);
        }
    }

    private void bersihkan() {
        table.clearSelection();
        txtNpm.setText("");
        txtNama.setText("");
        grupNilai.clearSelection();
    }

    private void pesanError(SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error database: " + ex.getMessage());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentScoreForm().setVisible(true));
    }
}