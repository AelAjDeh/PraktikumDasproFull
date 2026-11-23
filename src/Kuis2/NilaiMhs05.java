package Kuis2;

import java.util.Scanner;

public class NilaiMhs05 {
    public static void main(String[] args) {
        Scanner ael = new Scanner(System.in);

        int nilaiKusi, uts, uas, nilaiTugas1, nilaiTugas2, mahasiswa=0, kumpulTugas;
        String nama, pilih;
        double rataTugas=0, nilaiAkhir=0;

        System.out.print("Masukkan nilai UTS: ");
        uts = ael.nextInt();
        System.out.print("Masukkan nilai UAS: ");
        uas = ael.nextInt();

        do {
            System.out.print("Ingin mengisi Nilai Mahasiswa");
            pilih = ael.nextLine();
            if (pilih.equalsIgnoreCase("t")) {
                break;
            }
            mahasiswa++;
            System.out.print("Masukkan Nama Mahasiswa: ");
            nama = ael.nextLine();


        } while (true){
             System.out.print("Masukkan nlai kuis: ");
            nilaiKusi = ael.nextInt();
            nilaiAkhir+=nilaiKusi*0.35;
            System.out.println("Masukkan Nilai UAS: ");
            uts = ael.nextInt();
            nilaiAkhir+=uts*0.15;
            System.out.print("Masukkan nilai UAS: ");
            uas = ael.nextInt();
            nilaiAkhir+=uas*0.3;

            do{
                System.out.println("Masukkan nilai tugas 1: ");
                nilaiTugas1 = ael.nextInt();
                if (nilaiTugas1<0 || nilaiTugas1>100) {
                    System.out.print("Nilai tidak valid, ulangi");
                }
                kumpulTugas+=nilaiTugas1;
            }
        }
           
    }
}
