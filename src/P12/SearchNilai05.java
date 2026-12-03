package P12;

import java.util.Arrays;
import java.util.Scanner;

public class SearchNilai05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan banyaknya nilai yang akan diinput: ");
        int jumlahElemen = input.nextInt();

        int[] nilai = new int[jumlahElemen];

        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilai[i] = input.nextInt();
        }

        System.out.print("Masukkan nilai yang ingin dicari: ");
        int key = input.nextInt();

        boolean ditemukan = false;
        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == key) {
                System.out.println("\nNilai " + key + " ketemu, merupakan nilai mahasiswa ke-" + (i + 1) + " (indeks ke-" + i + ")");
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("\nNilai " + key + " tidak ditemukan.");
        }
    }
}
