package P13;

import java.util.Scanner;

public class BioskopWithScanner05 {
    public static void main(String[] args) {
        Scanner ael = new Scanner(System.in);
        int baris, kolom;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.print("Masukkan nama: ");
            nama = ael.nextLine();
            System.out.print("Masukkan baris: ");
            baris = ael.nextInt();
            System.out.print("Masukkan kolom: ");
            kolom = ael.nextInt();
            ael.nextLine();

            penonton [baris-1][kolom -1]= nama;

            System.out.print("Input penonton lainnya? (y/n)");
            pilihan = ael.nextLine();

            if (pilihan.equalsIgnoreCase("n")) {
                break;
            }
        }
    }
}
