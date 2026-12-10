import java.util.Scanner;

public class latihan2 {
    int hitungLuas(int panjang, int lebar) {
        return panjang * lebar;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan panjang : ");
        int panjang = in.nextInt();

        System.out.print("Masukkan lebar : ");
        int lebar = in.nextInt();

        latihan2 objek = new latihan2();

        int luas = objek.hitungLuas(panjang, lebar);

        System.out.println("Luas persegi panjang = " + luas);

  }
}
