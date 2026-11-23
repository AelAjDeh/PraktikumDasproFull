package P10;

import java.util.Scanner;

public class tes {
    public static void main(String[] args) {
        Scanner ael = new Scanner(System.in);

        for (int i = 0; i < 10; i++) {
            for (int j = 10; j > i; j--) {
                System.out.print(' ');
            }
            for (int j2 = 0; j2 <= i; j2++) {
                    System.out.print('*');
            }
            System.out.println();
        }
    }
}
