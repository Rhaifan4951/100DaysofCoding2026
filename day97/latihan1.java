import java.util.Scanner;

public class latihan1 {
    public static void hitungMundur(int angka) {
        if (angka == 0) {
            return;
        }

        System.out.println(angka + *\n");
        hitungMundur(angka - 1);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan angka : ");
        int angka = in.nextInt();

        hitungMundur(angka);
      
  }
}
