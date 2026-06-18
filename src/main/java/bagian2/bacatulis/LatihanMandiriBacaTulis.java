package bagian2.bacatulis;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class LatihanMandiriBacaTulis {
    public static void main(String[] args) {
        // No. 1: Tulis 5 nama hari ke hari.txt
        String[] hariAwal = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat"};

        try (PrintWriter penulis = new PrintWriter(new FileWriter("hari.txt"))) {
            for (String hari : hariAwal) {
                penulis.println(hari);
            }

            System.out.println("5 nama hari berhasil ditulis ke hari.txt");
        } catch (IOException e) {
            System.out.println("Gagal menulis: " + e.getMessage());
        }

        System.out.println();

        // Baca kembali isi hari.txt
        System.out.println("Isi hari.txt setelah ditulis:");
        bacaDanTampilkan();

        System.out.println();

        // No. 2: Append 2 nama hari lagi
        try (PrintWriter penulis = new PrintWriter(new FileWriter("hari.txt", true))) {
            penulis.println("Sabtu");
            penulis.println("Minggu");

            System.out.println("2 nama hari berhasil ditambahkan.");
        } catch (IOException e) {
            System.out.println("Gagal menambah data: " + e.getMessage());
        }

        System.out.println();

        // Tampilkan seluruh isi
        System.out.println("Isi hari.txt setelah append:");
        bacaDanTampilkan();

        System.out.println();

        // No. 3: Hitung jumlah baris
        int jumlahBaris = hitungBaris();
        System.out.println("Jumlah baris di hari.txt: " + jumlahBaris);
    }

    public static void bacaDanTampilkan() {
        try (BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"))) {
            String baris;
            int nomor = 1;

            while ((baris = pembaca.readLine()) != null) {
                System.out.println(nomor + ". " + baris);
                nomor++;
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca: " + e.getMessage());
        }
    }

    public static int hitungBaris() {
        int jumlah = 0;

        try (BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"))) {
            while (pembaca.readLine() != null) {
                jumlah++;
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca: " + e.getMessage());
        }

        return jumlah;
    }
}   