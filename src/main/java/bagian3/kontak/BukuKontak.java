package bagian3.kontak;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;

public class BukuKontak {
    // ArrayList yang menampung objek bertipe Kontak
    private ArrayList<Kontak> daftar = new ArrayList<>();
    private String namaBerkas;

    public BukuKontak(String namaBerkas) {
        this.namaBerkas = namaBerkas;
    }

    // Menambah satu kontak ke koleksi
    public void tambahKontak(Kontak kontak) {
        daftar.add(kontak);
    }

    // Menampilkan seluruh kontak
    public void tampilkanSemua() {
        System.out.println("== Daftar Kontak ==");

        if (daftar.isEmpty()) {
            System.out.println("Belum ada kontak.");
        } else {
            for (int i = 0; i < daftar.size(); i++) {
                Kontak k = daftar.get(i);
                System.out.println((i + 1) + ". " + k.info());
            }
        }
    }

    // Menyimpan seluruh kontak ke berkas
    public void simpanKeBerkas() {
        try (PrintWriter penulis = new PrintWriter(new FileWriter(namaBerkas))) {
            for (Kontak k : daftar) {
                penulis.println(k.keBaris());
            }

            System.out.println("Kontak disimpan ke " + namaBerkas);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan: " + e.getMessage());
        }
    }

    // Membaca kembali kontak dari berkas ke ArrayList
    public void muatDariBerkas() {
        daftar.clear();

        try (BufferedReader pembaca = new BufferedReader(new FileReader(namaBerkas))) {
            String baris;

            while ((baris = pembaca.readLine()) != null) {
                String[] bagian = baris.split(";");

                if (bagian.length == 3) {
                    daftar.add(new Kontak(bagian[0], bagian[1], bagian[2]));
                }
            }

            System.out.println("Kontak dimuat dari " + namaBerkas);
        } catch (IOException e) {
            System.out.println("Gagal memuat: " + e.getMessage());
        }
    }

    // Mencari kontak berdasarkan nama
    public void cariKontak(String nama) {
        boolean ditemukan = false;

        for (Kontak k : daftar) {
            if (k.getNama().equalsIgnoreCase(nama)) {
                System.out.println("Kontak ditemukan: " + k.info());
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Kontak dengan nama " + nama + " tidak ditemukan.");
        }
    }

    // Menghapus kontak berdasarkan nama
    public void hapusKontak(String nama) {
        boolean ditemukan = false;

        for (int i = 0; i < daftar.size(); i++) {
            Kontak k = daftar.get(i);

            if (k.getNama().equalsIgnoreCase(nama)) {
                daftar.remove(i);
                ditemukan = true;
                System.out.println("Kontak " + nama + " berhasil dihapus.");
                break;
            }
        }

        if (ditemukan) {
            simpanKeBerkas();
        } else {
            System.out.println("Kontak dengan nama " + nama + " tidak ditemukan.");
        }
    }

    public int jumlahKontak() {
        return daftar.size();
    }
}