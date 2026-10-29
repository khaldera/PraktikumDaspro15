//Kode D
import java.util.Scanner;

public class Soal215 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            String namaPengirim, alamatLengkap;
            int beratLayanan;
            double biayaAwal = 12000, persentasePotongan = 0, nilaiPotongan = 0, totalBiaya = 0;

            System.out.print("Masukkan nama pengirim: ");
            namaPengirim = sc.nextLine();

            System.out.print("Masukkan berat layanan: ");
            beratLayanan = sc.nextInt();

            if (beratLayanan <= 1) {
                System.out.println("Pengiriman gagal: berat paket tidak valid.");
                return;
            } else if (beratLayanan <= 2) {
                persentasePotongan = 0;
            } else if (beratLayanan <= 5) {
                persentasePotongan = 0.10;
            } else {
                persentasePotongan = 0.15;
            }

            System.out.print("Apakah alamat lengkap tersedia? (true/false): ");
            boolean alamatTersedia = sc.nextBoolean();
            if (!alamatTersedia) {
                System.out.println("Pengiriman gagal: alamat tujuan tidak lengkap.");
                return;
            }

            System.out.print("Masukkan alamat lengkap: ");
            sc.nextLine();
            alamatLengkap = sc.nextLine();

            System.out.print("Apakah paket sudah dikemas sesuai ketentuan? (true/false): ");
            boolean paketDikemas = sc.nextBoolean();
            if (!paketDikemas) {
                System.out.println("Pengiriman gagal: kemasan belum sesuai ketentuan.");
                return;
            }

            if (alamatTersedia && paketDikemas) {
                System.out.println("Pengiriman berhasil diproses.");
            }

            nilaiPotongan = biayaAwal * persentasePotongan;
            totalBiaya = biayaAwal - nilaiPotongan;

            System.out.println("\n=== RINCIAN BIAYA PENGIRIMAN PAKET ===");
            System.out.println("Nama Pengirim: " + namaPengirim);
            System.out.println("Biaya Awal: Rp " + biayaAwal);
            System.out.println("Persentase Potongan: " + persentasePotongan);
            System.out.println("Nilai Potongan: " + nilaiPotongan);
            System.out.println("Total Biaya Akhir Anda: Rp" + totalBiaya);
            System.out.println("Alamat Lengkap: " + alamatLengkap);
        } finally {
            sc.close();
        }
    }
}