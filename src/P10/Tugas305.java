package P10;

import java.util.Scanner;

public class Tugas305 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah toko: ");
        int jumlahToko = sc.nextInt();

        if (jumlahToko < 1) {
            System.out.println("Jumlah toko minimal 1.");
        } else {
            int totalBarangSeluruhToko = 0;
            int barangTerbanyak = -1;
            int tokoTerbanyak = 0;
            String ringkasan = "";

            for (int i = 1; i <= jumlahToko; i++) {
                System.out.println("\n--- Toko " + i + " ---");
                
                int jumlahPelanggan;
                do {
                    System.out.print("Masukkan jumlah pelanggan: ");
                    jumlahPelanggan = sc.nextInt();
                    if (jumlahPelanggan < 0) {
                        System.out.println("Jumlah pelanggan tidak boleh negatif!");
                    }
                } while (jumlahPelanggan < 0);

                int totalBarangToko = 0;
                for (int j = 1; j <= jumlahPelanggan; j++) {
                    int jumlahBarang;
                    do {
                        System.out.print("  Jumlah barang pelanggan ke-" + j + ": ");
                        jumlahBarang = sc.nextInt();
                        if (jumlahBarang < 0) {
                            System.out.println("  Jumlah barang tidak boleh negatif!");
                        }
                    } while (jumlahBarang < 0);
                    totalBarangToko += jumlahBarang;
                }

                totalBarangSeluruhToko += totalBarangToko;

                if (totalBarangToko > barangTerbanyak) {
                    barangTerbanyak = totalBarangToko;
                    tokoTerbanyak = i;
                }

                ringkasan += "Toko " + i + " pelanggan: " + jumlahPelanggan + ", total barang: " + totalBarangToko + "\n";
            }

            System.out.println("\n=== Ringkasan Penjualan ===");
            System.out.print(ringkasan);
            System.out.println("Total barang seluruh toko: " + totalBarangSeluruhToko);
            System.out.println("Toko dengan barang terbanyak: " + tokoTerbanyak);
        }
    }
}
