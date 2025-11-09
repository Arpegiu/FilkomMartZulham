package FilkomMart5A;

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FilkomMart {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter tanggalFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
        DateTimeFormatter jamFormatter = DateTimeFormatter.ofPattern("HH:mm");

        String tanggal = now.format(tanggalFormatter);
        String jam = now.format(jamFormatter);

        System.out.printf("%-25s : ", "Masukkan Jumlah Barang Yang Dibeli");
        int jumlahBarang = input.nextInt();
        input.nextLine();

        Barang[] daftarBarang = new Barang[jumlahBarang];

        for (int i = 0; i < jumlahBarang; i++) {
            System.out.printf("Masukkan Nama Barang %d : ", i + 1);
            String nama = input.nextLine();

            System.out.printf("Masukkan Jumlah Barang %d : ", i + 1);
            int jumlah = input.nextInt();
            input.nextLine();

            daftarBarang[i] = new Barang(nama, jumlah);
        }

        int subtotal = 0;
        for (Barang b : daftarBarang) {
            subtotal += b.getTotalHarga();
        }

        double diskonPersen = 0;
        if (subtotal > 500000) diskonPersen = 0.2;
        else if (subtotal > 100000) diskonPersen = 0.1;
        else if (subtotal > 50000) diskonPersen = 0.05;

        int potongan = (int)(subtotal * diskonPersen);
        int total = subtotal - potongan;

        System.out.println("Total Belanjaan Sebelum Diskon Adalah : " + subtotal);
        System.out.println("Total Belanjaan Setelah Diskon Adalah : " + total);
        System.out.printf("%-25s : ", "Masukkan Uang Yang Dibayar");
        int bayar = input.nextInt();
        int kembali = bayar - total;

        System.out.printf("%22s\n", "FILKOM-MART");
        System.out.printf("%25s\n", "JL VETERAN MALANG");
        System.out.printf("%25s\n", "TELP. 0341-577911");

        System.out.println("=================================");
        System.out.printf("%-27s %s\n", tanggal, jam);
        System.out.printf("%-18s: %13s\n", "Receipt Number", "150901");
        System.out.printf("%-18s: %13s\n", "Order ID", "FM001");
        System.out.printf("%-18s: %13s\n", "Collected by", "Staff Name");
        System.out.println("=================================");

        for (Barang b : daftarBarang) {
            System.out.println(b.getNama());
            System.out.printf("%1d%1s %6s%-1d%12s %,5d\n", b.getJumlah(), "x", "@", b.getHarga(), "", b.getTotalHarga());
        }

        System.out.println("=================================");
        System.out.printf("%-17s %7s%,8d\n", "Subtotal", "Rp.", subtotal);
        System.out.printf("%s\n", "DISKON");
        System.out.printf("%-17s %7s%,8d\n", (int)(diskonPersen * 100) + "%", "-Rp.", potongan);
        System.out.println("=================================");
        System.out.printf("%-17s %7s%,8d\n", "Total", "Rp ", total);
        System.out.printf("%-17s %7s%,8d\n", "Bayar", "Rp ", bayar);
        System.out.println("=================================");
        System.out.printf("%-17s %7s%,8d\n", "Kembali", "-Rp ", kembali);
        System.out.println("=================================");
        System.out.println("Terima Kasih Telah Berbelanja di");
        System.out.printf("%22s\n", "FILKOM-MART");
    }
}