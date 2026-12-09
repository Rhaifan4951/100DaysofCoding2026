import java.util.Scanner;

public class latihan2 {
    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);

        System.out.print("Masukkan batas angka : ");
        int batas = in.nextInt();

        for (int angka = 1; angka <= batas; angka++) {

            boolean prima = true;

            if (angka < 2) {
                prima = false;
            }

            for (int i = 2; i < angka; i++) {
                if (angka % i == 0) {
                    prima = false;
                    break;
                }
            }

            if (prima) {
                System.out.print(angka + " ");
            }
        }

  }
}
