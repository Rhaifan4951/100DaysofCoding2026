import java.util.Scanner;

public class latihan3 {
    public static int penjumlahan(int angka) {
        if (angka == 1 || angka == 0) {
            return 0;
        }

        return angka + penjumlahan(angka - 1);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan angka : ");
        int angka = in.nextInt();

        int hasil = penjumlahan(angka);

        System.out.println("Hasil penjumlahan = " + hasil);
      
  }
}
