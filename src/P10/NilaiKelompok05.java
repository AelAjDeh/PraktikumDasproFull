package P10;

import java.util.Scanner;

public class NilaiKelompok05 {
    public static void main(String[] args) {
        Scanner ael = new Scanner(System.in);

        System.out.print("Masukkan jumlah kelompok: ");
        int jumlahKelompok = ael.nextInt();
        System.out.print("Masukkan jumlah penilai: ");
        int jumlahPenilai = ael.nextInt();

        if (jumlahKelompok <= 0 || jumlahPenilai <= 0) {
            System.out.print("Jumlah kelompok dan Penilai harus > 0");
        } else {
            int nomerKelompok = 1;
            double rataTertinggi = -1;
            int kelompokTerbaik = 0;

            while (nomerKelompok <= jumlahKelompok) {
                System.out.println("Kelompok " + nomerKelompok);
                double totalNilai = 0;

                for (int j = 1; j <= jumlahPenilai; j++) {
                    int nilai;
                    do {
                        System.out.print("Nilai dari penilai " + j + " ");
                        nilai = ael.nextInt();

                        if (nilai < 0 || nilai > 100) {
                            System.out.println("Nilai harus diantara 1-100, Ulangi input!");
                        }

                    } while (nilai < 0 || nilai > 100);
                    totalNilai += nilai;
                }

                double rataNilai = totalNilai / jumlahPenilai;
                System.out.println("Kelompok " + nomerKelompok + ": Nilai rata rata = " + rataNilai);

                if (rataNilai > rataTertinggi) {
                    rataTertinggi = rataNilai;
                    kelompokTerbaik = nomerKelompok;
                }
                nomerKelompok++;
            }
            System.out.println("=======================");
            System.out.println("Kelompok terbaik: " + kelompokTerbaik);
            System.out.println("Rata-rata Tertinggi: " + rataTertinggi);
        }
    }
}
