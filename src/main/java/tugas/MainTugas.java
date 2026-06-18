// Nama : Muhammad Satrio Habibi
// NPM  : 2410010534

package tugas;

public class MainTugas {
    public static void main(String[] args) {
        // Array String ukuran tetap untuk kategori barang
        String[] kategori = {"Makanan", "Minuman", "Alat Tulis"};

        System.out.println("== Kategori Barang ==");
        for (int i = 0; i < kategori.length; i++) {
            System.out.println((i + 1) + ". " + kategori[i]);
        }

        System.out.println();

        // Membuat objek Gudang
        Gudang gudang = new Gudang("barang.txt");

        // Menambah minimal 5 objek Barang
        gudang.tambahBarang(new Barang("Buku Tulis", 5000, 20));
        gudang.tambahBarang(new Barang("Pulpen", 3000, 30));
        gudang.tambahBarang(new Barang("Air Mineral", 4000, 25));
        gudang.tambahBarang(new Barang("Roti", 7000, 15));
        gudang.tambahBarang(new Barang("Kopi Sachet", 2500, 40));

        System.out.println("== Data Barang Sebelum Disimpan ==");
        gudang.tampilkanSemua();

        System.out.println();

        // Menyimpan data ke berkas barang.txt
        gudang.simpanKeBerkas();

        System.out.println();

        // Membuat objek Gudang baru untuk membuktikan data bisa dimuat ulang
        Gudang gudangBaru = new Gudang("barang.txt");

        gudangBaru.muatDariBerkas();

        System.out.println();

        System.out.println("== Data Barang Setelah Dimuat dari Berkas ==");
        gudangBaru.tampilkanSemua();

        System.out.println();

        // Menampilkan total nilai persediaan
        System.out.println("Total nilai persediaan: Rp" + gudangBaru.totalNilai());
    }
}