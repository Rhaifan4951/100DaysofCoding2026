import java.util.Scanner;

public class latihan3 {
    public static void tampilPembelian(String barang, int jumlah, int harga) {
        int total = jumlah * harga;

        System.out.println("\n===== INFORMASI PEMBELIAN =====\n");
        System.out.println("Nama Barang  : " + barang);
        System.out.println("Jumlah       : " + jumlah);
        System.out.println("Harga Satuan : Rp" + harga);
        System.out.println("Total Harga  : Rp" + total);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama barang : ");
        String barang = in.nextLine();

        System.out.print("Masukkan jumlah pembelian : ");
        int jumlah = in.nextInt();

        System.out.print("Masukkan harga satuan : ");
        int harga = in.nextInt();

        tampilPembelian(barang, jumlah, harga);
  }
}
