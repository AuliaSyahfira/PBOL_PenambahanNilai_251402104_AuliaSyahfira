// Kelas Soal3 menjadi wadah program utama agar sesuai dengan nama file dan ketentuan soal
public class Soal3 {

    // Method hitungBiaya dibuat terpisah agar aturan tarif parkir dapat dipakai ulang tanpa menyalin kode
    public static int hitungBiaya(int jam) {
        // Biaya awal diset ke tarif jam pertama karena setiap kendaraan yang parkir minimal dikenakan tarif awal ini
        int biaya = 3000;

        // Percabangan diperlukan karena jam kedua dan seterusnya memiliki tarif berbeda dari jam pertama
        if (jam > 1) {
            // Sisa jam dikalikan 2000 lalu ditambahkan agar kelebihan jam di luar jam pertama terhitung biayanya
            biaya += (jam - 1) * 2000;
        // Menutup blok percabangan agar perhitungan tambahan hanya berlaku untuk parkir lebih dari 1 jam
        }
        // Pengecekan batas atas diperlukan agar biaya parkir harian tidak melebihi ketentuan maksimal Rp15.000
        if (biaya > 15000) {
            // Nilai biaya dipatok ke 15000 agar pelanggan tidak ditagih lebih dari batas tarif harian
            biaya = 15000;
        // Menutup blok batas maksimal agar biaya normal di bawah batas tetap dipertahankan
        }
        
        // Mengembalikan hasil perhitungan ke pemanggil agar nilai biaya bisa diproses atau dicetak di main
        return biaya;
    // Menutup method hitungBiaya setelah seluruh aturan tarif selesai dievaluasi
    }

    // Method main menjadi titik masuk eksekusi program saat dijalankan oleh JVM
    public static void main(String[] args) {
        // Durasi parkir tiga motor disimpan dalam array agar method bisa dipanggil berulang lewat perulangan
        int[] daftarJam = {1, 4, 10};
        // Variabel totalPendapatan disiapkan untuk mengakumulasi biaya seluruh motor selama proses perulangan
        int totalPendapatan = 0;

        // Perulangan dipakai agar method hitungBiaya dipanggil berulang untuk tiap durasi tanpa menyalin kode
        for (int i = 0; i < daftarJam.length; i++) {
            // Memanggil hitungBiaya untuk durasi motor ke-i agar biaya parkir motor tersebut diperoleh
            int biayaMotor = hitungBiaya(daftarJam[i]);
            // Biaya motor ditambahkan ke total pendapatan agar akumulasi pemasukan parkir terus terbarui
            totalPendapatan += biayaMotor;
            // Mencetak rincian per motor menggunakan (i + 1) agar nomor urut motor dimulai dari 1 bukan 0
            System.out.println("Motor " + (i + 1) + " (" + daftarJam[i] + " jam) : Rp" + biayaMotor);
        // Menutup perulangan setelah seluruh motor dalam daftar selesai diproses
        }

        // Mencetak total pendapatan di akhir agar ringkasan pemasukan dari ketiga motor terlihat jelas
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
    // Menutup method main setelah seluruh output ditampilkan
    }
// Menutup kelas Soal3
}