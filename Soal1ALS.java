// Kelas Scanner diimpor agar program dapat menerima input jumlah pesanan dari pengguna lewat terminal
import java.util.Scanner;

// Kelas Soal1ALS menjadi wadah program utama sesuai nama file dan ketentuan soal
public class Soal1ALS {

    // Method main menjadi titik masuk eksekusi program saat dijalankan oleh JVM
    public static void main(String[] args) {
        // Objek Scanner dibuat agar program bisa membaca angka yang diketik pembeli di keyboard
        Scanner input = new Scanner(System.in);
        // Harga kopi disimpan dalam variabel agar tarif satuan mudah dibaca dan diubah jika sewaktu-waktu naik
        int hargaKopi = 5000;
        // Harga teh disimpan dalam variabel agar tarif satuan mudah dibaca dan dikelola secara konsisten
        int hargaTeh = 3000;
        // Label ditampilkan lebih dulu agar pengguna tahu angka pertama yang diminta adalah jumlah kopi
        System.out.print("Jumlah kopi : ");
        // Input pengguna dibaca dan disimpan agar jumlah gelas kopi bisa dipakai dalam perhitungan harga
        int jumlahKopi = input.nextInt();
        // Label ditampilkan agar pengguna tahu angka berikutnya yang perlu dimasukkan adalah jumlah teh
        System.out.print("Jumlah teh  : ");
        // Input pengguna dibaca dan disimpan agar jumlah gelas teh bisa dihitung bersama pesanan kopi
        int jumlahTeh = input.nextInt();
        // Total harga dihitung sebelum diskon agar syarat minimal belanja Rp50.000 dapat diperiksa dengan tepat
        int totalHarga = (hargaKopi * jumlahKopi) + (hargaTeh * jumlahTeh);
        // Nilai awal diskon diset 0 agar pembeli tetap mendapat nilai diskon nol jika belum memenuhi syarat
        int diskon = 0;

        // Syarat minimal Rp50.000 dicek untuk menentukan apakah transaksi berhak memperoleh potongan harga
        if (totalHarga >= 50000) {
            // Diskon 10% dihitung dari total harga sebagai potongan bagi pembelian minimal Rp50.000
            diskon = totalHarga * 10 / 100;
        }

        // Total bayar dihitung dengan mengurangi total harga dengan diskon agar tagihan akhir sesuai potongan
        int totalBayar = totalHarga - diskon;
        // Total harga dicetak agar pembeli melihat rincian biaya awal sebelum potongan diskon
        System.out.println("Total harga : Rp" + totalHarga);
        // Nominal diskon dicetak agar potongan yang diperoleh pembeli terlihat jelas pada struk
        System.out.println("Diskon      : Rp" + diskon);
        // Total bayar dicetak di akhir agar jumlah uang yang harus dibayarkan pembeli jelas diketahui
        System.out.println("Total bayar : Rp" + totalBayar);
        // Scanner ditutup setelah selesai dipakai agar sumber daya input aliran sistem dilepaskan
        input.close();
    }
}