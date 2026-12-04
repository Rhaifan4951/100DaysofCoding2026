import java.util.Scanner;

public class latihan1 {
   public static void tampilHasil(String nama, int nilai) {
        System.out.println("\n===== HASIL UJIAN =====\n");
        System.out.println("Nama   : " + nama);
        System.out.println("Nilai  : " + nilai);

        if (nilai >= 75) {
            System.out.println("Status : Lulus");
          
        } else {
            System.out.println("Status : Tidak Lulus");
          
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa : ");
        String nama = in.nextLine();

        System.out.print("Masukkan nilai ujian : ");
        int nilai = in.nextInt();

        tampilHasil(nama, nilai);
  }
}
