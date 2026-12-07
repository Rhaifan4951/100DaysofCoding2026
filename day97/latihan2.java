import java.util.Scanner;

public class latihan2 {
    public static int faktorial(int angka) {
        if (angka == 1 || angka == 0) {
            return 1;
        }

        return angka * faktorial(angka - 1);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan angka : ");
        int angka = in.nextInt();

        int hasil = faktorial(angka);

        System.out.println("Hasil faktorial = " + hasil);
                      
  }
}
