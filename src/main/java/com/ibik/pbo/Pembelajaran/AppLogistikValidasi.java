package com.ibik.pbo.Pembelajaran;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AppLogistikValidasi {

    static final int HARGA_PER_100GR = 5000;
    static final int HARGA_PER_10KM = 8000;
    static ArrayList<ArrayList<String>> dataKirim = new ArrayList<>();
    static int nomorUrut = 1;

    // Poin b: konfirmasi keluar. YA = program selesai, NO = lanjut
    static void konfirmasiKeluar() {
        int pilih = JOptionPane.showConfirmDialog(null,
            "Apakah anda ingin keluar ?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (pilih == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    // Input teks. Mengembalikan null jika CANCEL lalu memilih NO
    static String inputText(String pesan, String judul) {
        String s = JOptionPane.showInputDialog(null, pesan, judul,
            JOptionPane.QUESTION_MESSAGE);
        if (s == null) {
            konfirmasiKeluar();
        }
        return s;
    }

    // Poin a: input harus angka, kalau bukan tampil Error Info "Masukan angka"
    static Integer inputAngka(String pesan, String judul) {
        while (true) {
            String s = inputText(pesan, judul);
            if (s == null) return null;
            try {
                int n = Integer.parseInt(s.trim());
                if (n <= 0) throw new NumberFormatException();
                return n;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Masukan angka",
                    "Error Info", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    static void inputPesanan() {
        String nama = inputText("Nama Pengirim:", "Input Pesanan");
        if (nama == null) return;

        Integer berat = inputAngka("Berat barang (gram):", "Input Pesanan");
        if (berat == null) return;

        Integer jarak = inputAngka("Jarak tujuan (km):", "Input Pesanan");
        if (jarak == null) return;

        int unitBerat = Math.max(1, (int) Math.ceil(berat / 100.0));
        int unitJarak = Math.max(1, (int) Math.ceil(jarak / 10.0));
        int biayaBerat = unitBerat * HARGA_PER_100GR;
        int biayaJarak = unitJarak * HARGA_PER_10KM;
        int total = biayaBerat + biayaJarak;

        String resi = String.format("XYZ%05d", nomorUrut++);

        ArrayList<String> kirim = new ArrayList<>();
        kirim.add(resi);
        kirim.add(nama);
        kirim.add(berat + " gr");
        kirim.add(jarak + " km");
        kirim.add("Rp " + biayaBerat);
        kirim.add("Rp " + biayaJarak);
        kirim.add("Rp " + total);
        dataKirim.add(kirim);

        JOptionPane.showMessageDialog(null,
            "Pengiriman berhasil dicatat!\n"
            + "Nomor Resi : " + resi + "\n"
            + "Total Biaya: Rp " + total,
            "Status Pengiriman", JOptionPane.INFORMATION_MESSAGE);
    }

    static void tracking() {
        // Poin c: belum input pesanan, tracking tidak bisa diakses
        if (dataKirim.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                "Belum ada pesanan. Silakan Input Pesanan terlebih dahulu.",
                "Error Info", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String inputResi = inputText("Masukkan nomor resi:", "Tracking Pesanan");
        if (inputResi == null) return;

        for (ArrayList<String> k : dataKirim) {
            if (k.get(0).equalsIgnoreCase(inputResi.trim())) {
                JOptionPane.showMessageDialog(null,
                    "Nomor Resi   : " + k.get(0) + "\n"
                    + "Pengirim     : " + k.get(1) + "\n"
                    + "Berat        : " + k.get(2) + "\n"
                    + "Jarak        : " + k.get(3) + "\n"
                    + "Biaya Berat  : " + k.get(4) + "\n"
                    + "Biaya Jarak  : " + k.get(5) + "\n"
                    + "Total Biaya  : " + k.get(6) + "\n"
                    + "Status       : Dalam pengiriman",
                    "Hasil Pelacakan", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
        }
        // Poin d: resi tidak ditemukan
        JOptionPane.showMessageDialog(null, "Data tidak ditemukan",
            "Error Info", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        while (true) {
            String pilih = inputText(
                "=== PT. XYZ Logistik ===\n"
                + "1. Input Pesanan\n"
                + "2. Tracking Pesanan\n"
                + "3. Keluar\n\n"
                + "Pilih menu (angka):", "Menu Utama");

            if (pilih == null) continue; // CANCEL lalu NO: kembali ke menu utama

            int menu;
            try {
                menu = Integer.parseInt(pilih.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Masukan angka",
                    "Error Info", JOptionPane.ERROR_MESSAGE);
                continue;
            }

            switch (menu) {
                case 1: inputPesanan(); break;
                case 2: tracking(); break;
                case 3: konfirmasiKeluar(); break;
                default:
                    JOptionPane.showMessageDialog(null, "Menu tidak tersedia",
                        "Error Info", JOptionPane.ERROR_MESSAGE);
            }       // menutup switch
        }           // menutup while (true)
    }               // menutup method main
}                   // menutup class AppLogistikValidasi