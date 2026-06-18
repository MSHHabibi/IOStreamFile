package bagian1.berkas;

import java.io.File;
import java.io.IOException;

public class LatihanMandiriStreamFile {
    public static void main(String[] args) {
        // No. 1: Cek laporan.txt
        File laporan = new File("laporan.txt");

        if (laporan.exists()) {
            System.out.println("Berkas laporan.txt ada.");
            System.out.println("Ukuran: " + laporan.length() + " byte");
        } else {
            System.out.println("Berkas laporan.txt tidak ditemukan.");
        }

        System.out.println();

        // No. 2: Buat folder arsip
        File folder = new File("arsip");

        if (folder.mkdir()) {
            System.out.println("Folder arsip berhasil dibuat.");
        } else {
            System.out.println("Folder arsip gagal dibuat atau sudah ada.");
        }

        System.out.println();

        // No. 3: Buat sementara.txt lalu hapus
        File sementara = new File("sementara.txt");

        try {
            sementara.createNewFile();

            System.out.println("Sebelum dihapus, ada? " + sementara.exists());

            if (sementara.delete()) {
                System.out.println("Berkas sementara.txt berhasil dihapus.");
            } else {
                System.out.println("Berkas sementara.txt gagal dihapus.");
            }

            System.out.println("Sesudah dihapus, ada? " + sementara.exists());
        } catch (IOException e) {
            System.out.println("Kesalahan: " + e.getMessage());
        }
    }
}