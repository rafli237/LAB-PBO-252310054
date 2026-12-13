package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class FormPenilaian extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final String[] NILAI = { "A", "B", "C", "D", "E", "F" };

    private JTextField txtNpm;
    private JTextField txtNama;
    private JRadioButton[] rbNilai = new JRadioButton[NILAI.length];
    private ButtonGroup groupNilai = new ButtonGroup();
    private JTable tabel;
    private DefaultTableModel model;

    public FormPenilaian() {
        setTitle("Latihan 05");
        setSize(780, 460);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        buatMenu();

        // Judul
        JLabel judul = new JLabel("FORM PENILAIAN MATAKULIAH PBO", JLabel.CENTER);
        judul.setFont(new Font("SansSerif", Font.PLAIN, 22));
        add(judul, BorderLayout.NORTH);

        // Panel form (kiri)
        JPanel form = new JPanel(new GridLayout(0, 1, 5, 5));
        form.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        txtNpm = new JTextField(15);
        txtNama = new JTextField(15);

        JPanel panelNilai = new JPanel();
        for (int i = 0; i < NILAI.length; i++) {
            rbNilai[i] = new JRadioButton(NILAI[i]);
            groupNilai.add(rbNilai[i]);
            panelNilai.add(rbNilai[i]);
        }

        JButton btnSave = new JButton("Save");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");
        JPanel panelTombol = new JPanel();
        panelTombol.add(btnSave);
        panelTombol.add(btnDelete);
        panelTombol.add(btnClear);

        form.add(new JLabel("Form Input Nilai Mahasiswa"));
        form.add(new JLabel("NPM"));
        form.add(txtNpm);
        form.add(new JLabel("Nama"));
        form.add(txtNama);
        form.add(new JLabel("Nilai"));
        form.add(panelNilai);
        form.add(panelTombol);
        add(form, BorderLayout.WEST);

        // Tabel (tengah)
        model = new DefaultTableModel(new String[] { "NPM", "Nama", "Nilai" }, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        model.addRow(new Object[] { "212310018", "FATHURAHMAN AL FARIDZI", "B" });
        model.addRow(new Object[] { "212310019", "MUHAMMAD RAFI ZUHAIR ARTA", "C" });
        model.addRow(new Object[] { "212310020", "MUHAMMAD SUBHAN RIZKI AFIA", "A" });

        tabel = new JTable(model);
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        // Klik baris tabel -> isi form
        tabel.getSelectionModel().addListSelectionListener(e -> {
            int baris = tabel.getSelectedRow();
            if (!e.getValueIsAdjusting() && baris >= 0) {
                txtNpm.setText(model.getValueAt(baris, 0).toString());
                txtNama.setText(model.getValueAt(baris, 1).toString());
                pilihNilai(model.getValueAt(baris, 2).toString());
            }
        });

        // Aksi tombol
        btnSave.addActionListener(e -> simpan());
        btnDelete.addActionListener(e -> hapus());
        btnClear.addActionListener(e -> bersihkan());
    }

    private void buatMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuFile = new JMenu("File");
        JMenuItem miNew = new JMenuItem("New");
        JMenuItem miSave = new JMenuItem("Save");
        JMenuItem miExit = new JMenuItem("Exit");
        menuFile.add(miNew);
        menuFile.add(miSave);
        menuFile.add(miExit);

        JMenu menuEdit = new JMenu("Edit");
        JMenuItem miClear = new JMenuItem("Clear");
        JMenuItem miDelete = new JMenuItem("Delete");
        menuEdit.add(miClear);
        menuEdit.add(miDelete);

        JMenu menuHelp = new JMenu("Help");
        JMenuItem miAbout = new JMenuItem("About");
        menuHelp.add(miAbout);

        menuBar.add(menuFile);
        menuBar.add(menuEdit);
        menuBar.add(menuHelp);
        setJMenuBar(menuBar);

        miNew.addActionListener(e -> bersihkan());
        miSave.addActionListener(e -> simpan());
        miExit.addActionListener(e -> System.exit(0));
        miClear.addActionListener(e -> bersihkan());
        miDelete.addActionListener(e -> hapus());
        miAbout.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Form Penilaian Matakuliah PBO\ncopyright IBIK @ 2022",
                "About", JOptionPane.INFORMATION_MESSAGE));
    }

    private String nilaiTerpilih() {
        for (JRadioButton rb : rbNilai) {
            if (rb.isSelected()) {
                return rb.getText();
            }
        }
        return null;
    }

    private void pilihNilai(String nilai) {
        for (JRadioButton rb : rbNilai) {
            if (rb.getText().equals(nilai)) {
                rb.setSelected(true);
            }
        }
    }

    private void simpan() {
        String npm = txtNpm.getText().trim();
        String nama = txtNama.getText().trim();
        String nilai = nilaiTerpilih();

        if (npm.isEmpty() || nama.isEmpty() || nilai == null) {
            JOptionPane.showMessageDialog(this, "NPM, Nama, dan Nilai harus diisi",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Kalau NPM sudah ada, data diperbarui
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 0).toString().equals(npm)) {
                model.setValueAt(nama, i, 1);
                model.setValueAt(nilai, i, 2);
                bersihkan();
                return;
            }
        }

        model.addRow(new Object[] { npm, nama, nilai });
        bersihkan();
    }

    private void hapus() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel dulu",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        model.removeRow(baris);
        bersihkan();
    }

    private void bersihkan() {
        txtNpm.setText("");
        txtNama.setText("");
        groupNilai.clearSelection();
        tabel.clearSelection();
    }
}