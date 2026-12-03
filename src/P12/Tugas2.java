package P12;

import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] menu = {
                "Nasi Goreng", "Mie Goreng", "Roti Bakar",
                "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"
        };
        int[] harga = { 15000, 13000, 10000, 12000, 8000, 18000, 20000 };

        System.out.println("Daftar Menu Kampus");
        for (int i = 0; i < menu.length; i++) {
            System.out.printf("[%d] %-18s : Rp %,d\n", i, menu[i], harga[i]);
        }

        System.out.print("\nMasukkan jumlah item yang ingin dipesan: ");
        int jumlahItem = sc.nextInt();
        sc.nextLine();

        String[] daftarPesanan = new String[jumlahItem];
        int[] hargaPesanan = new int[jumlahItem];
        int totalBiaya = 0;

        for (int i = 0; i < jumlahItem; i++) {
            boolean ditemukan = false;

            while (!ditemukan) {
                System.out.print("Masukkan nama menu pesanan ke-" + (i + 1) + ": ");
                String cariMenu = sc.nextLine();

                int indeksMenu = -1;
                for (int j = 0; j < menu.length; j++) {
                    if (menu[j].equalsIgnoreCase(cariMenu)) {
                        indeksMenu = j;
                        break;
                    }
                }

                if (indeksMenu != -1) {
                    daftarPesanan[i] = menu[indeksMenu];
                    hargaPesanan[i] = harga[indeksMenu];
                    totalBiaya += harga[indeksMenu];
                    System.out.printf("-> Menu ditemukan! Harga: Rp %,d\n\n", harga[indeksMenu]);
                    ditemukan = true;
                } else {
                    System.out.println("-> Maaf, menu '" + cariMenu + "' tidak tersedia. Silakan pilih menu lain!\n");
                }
            }
        }
        for (int i = 0; i < daftarPesanan.length; i++) {
            System.out.printf("%d. %-20s Rp %,d\n", (i + 1), daftarPesanan[i], hargaPesanan[i]);
        }
        System.out.printf("Total Biaya  Rp %,d\n", totalBiaya);
    }
}