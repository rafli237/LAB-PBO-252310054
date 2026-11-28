package com.ibik.pbo.Pembelajaran;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AppBukuTelp {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> bukuTelp = new ArrayList<>();

        int jumlah = Integer.parseInt(
            JOptionPane.showInputDialog("Berapa data yang akan diinput?"));

        for (int i = 0; i < jumlah; i++) {
            ArrayList<String> kontak = new ArrayList<>();
            kontak.add(JOptionPane.showInputDialog("Nama Lengkap:"));
            kontak.add(JOptionPane.showInputDialog("Alamat:"));
            kontak.add(JOptionPane.showInputDialog("No Telp:"));
            bukuTelp.add(kontak);
        }

        StringBuilder hasil = new StringBuilder();
        for (ArrayList<String> k : bukuTelp) {
            hasil.append("Nama   : ").append(k.get(0)).append("\n")
                 .append("Alamat : ").append(k.get(1)).append("\n")
                 .append("No Telp: ").append(k.get(2)).append("\n\n");
        }
        JOptionPane.showMessageDialog(null, hasil.toString(), "Buku Telepon", JOptionPane.INFORMATION_MESSAGE);
    }
}