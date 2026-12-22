// Kelas Soal2ALS menjadi wadah program utama sesuai nama file dan ketentuan soal
public class Soal2ALS {
    
    // Method main menjadi titik masuk eksekusi program saat dijalankan oleh JVM
    public static void main(String[] args) {
        // Nilai kuis disimpan dalam array agar kelima nilai dapat diproses secara terstruktur dan berulang
        int[] nilai = {70, 85, 90, 60, 75};
        // Variabel total disiapkan untuk mengakumulasi seluruh nilai kuis selama perulangan berlangsung
        int total = 0;
        // Elemen pertama dipakai sebagai acuan awal agar ada pembanding valid saat mencari nilai terbesar
        int tertinggi = nilai[0];
        // Elemen pertama dipakai sebagai acuan awal agar ada pembanding valid saat mencari nilai terkecil
        int terendah = nilai[0];

        // Perulangan dipakai untuk memeriksa dan menjumlahkan seluruh nilai kuis satu per satu
        for (int i = 0; i < nilai.length; i++) {
            // Nilai saat ini ditambahkan ke total agar jumlah keseluruhan nilai terus terakumulasi
            total += nilai[i];
            // Pengecekan diperlukan untuk mengetahui apakah nilai saat ini melampaui rekor tertinggi sebelumnya
            if (nilai[i] > tertinggi) {
                // Nilai tertinggi diperbarui agar selalu menyimpan skor terbesar yang ditemukan sejauh ini
                tertinggi = nilai[i];
            }
            // Pengecekan diperlukan untuk mengetahui apakah nilai saat ini lebih kecil dari rekor terendah sebelumnya
            if (nilai[i] < terendah) {
                // Nilai terendah diperbarui agar selalu menyimpan skor terkecil yang ditemukan sejauh ini
                terendah = nilai[i];
            }
        }

        // Casting ke double diperlukan agar pembagian tidak terpotong menjadi bilangan bulat dan menghasilkan desimal
        double rataRata = (double) total / nilai.length;
        // Variabel status dideklarasikan sebelum percabangan agar nilainya dapat ditetapkan dan dipakai setelah blok if-else
        String status;
        // Pengecekan ambang batas kelulusan dilakukan untuk menentukan apakah rata-rata memenuhi syarat minimal 70
        if (rataRata >= 70) {
            // Status Lulus diberikan karena rata-rata nilai sudah mencapai atau melebihi batas kelulusan
            status = "Lulus";
        // Blok alternatif dijalankan ketika rata-rata berada di bawah batas kelulusan 70
        } else {
            // Status Remedial diberikan agar Andi mengetahui bahwa rata-rata nilainya belum mencukupi
            status = "Remedial";
        }

        // Mencetak rata-rata agar hasil perhitungan keseluruhan nilai kuis terlihat jelas oleh pengguna
        System.out.println("Rata-rata      : " + rataRata);
        // Mencetak nilai tertinggi agar performa terbaik Andi pada kuis dapat diketahui
        System.out.println("Nilai tertinggi: " + tertinggi);
        // Mencetak nilai terendah agar bagian nilai yang paling perlu diperhatikan dapat diketahui
        System.out.println("Nilai terendah : " + terendah);
        // Mencetak status kelulusan di bagian akhir sebagai kesimpulan hasil kuis Andi
        System.out.println("Status         : " + status);
    }
}