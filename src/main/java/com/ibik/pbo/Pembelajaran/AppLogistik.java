package com.ibik.pbo.Pembelajaran;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AppLogistik {

    static final int HARGA_PER_100GR = 5000;
    static final int HARGA_PER_10KM = 8000;

    public static void main(String[] args) {
        // Setiap elemen = 1 pengiriman: [resi, nama, berat, jarak, biaya berat, biaya jarak, total]
        ArrayList<ArrayList<String>> dataKirim = new ArrayList<>();
        int nomorUrut = 1;
        int lagi;

        do {
            String nama = JOptionPane.showInputDialog("Nama Pengirim:");
            if (nama == null) break;

            int berat = Integer.parseInt(
                JOptionPane.showInputDialog("Berat barang (gram):"));
            int jarak = Integer.parseInt(
                JOptionPane.showInputDialog("Jarak tujuan (km):"));

            // Pembulatan ke atas kelipatan 100 gr (minimum 100 gr) dan 10 km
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

            lagi = JOptionPane.showConfirmDialog(null,
                "Tambah pengiriman lagi?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        } while (lagi == JOptionPane.YES_OPTION);

        // Pelacakan berdasarkan nomor resi
        if (!dataKirim.isEmpty()) {
            int cari = JOptionPane.showConfirmDialog(null,
                "Ingin melacak pesanan berdasarkan nomor resi?",
                "Pelacakan", JOptionPane.YES_NO_OPTION);

            while (cari == JOptionPane.YES_OPTION) {
                String inputResi = JOptionPane.showInputDialog("Masukkan nomor resi:");
                if (inputResi == null) break;

                String hasil = "Nomor resi tidak ditemukan.";
                for (ArrayList<String> k : dataKirim) {
                    if (k.get(0).equalsIgnoreCase(inputResi.trim())) {
                        hasil = "Nomor Resi   : " + k.get(0) + "\n"
                              + "Pengirim     : " + k.get(1) + "\n"
                              + "Berat        : " + k.get(2) + "\n"
                              + "Jarak        : " + k.get(3) + "\n"
                              + "Biaya Berat  : " + k.get(4) + "\n"
                              + "Biaya Jarak  : " + k.get(5) + "\n"
                              + "Total Biaya  : " + k.get(6) + "\n"
                              + "Status       : Dalam pengiriman";
                        break;
                    }
                }
                JOptionPane.showMessageDialog(null, hasil, "Hasil Pelacakan",
                    JOptionPane.INFORMATION_MESSAGE);

                cari = JOptionPane.showConfirmDialog(null,
                    "Lacak resi lain?", "Pelacakan", JOptionPane.YES_NO_OPTION);
            }
        }
    }
}