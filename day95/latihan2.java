import java.util.Scanner;

public class latihan2 {
    public static int hitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama barang : ");
        String barang = in.nextLine();

        System.out.print("Masukkan harga satuan : ");
        int harga = in.nextInt();

        System.out.print("Masukkan jumlah barang : ");
        int jumlah = in.nextInt();

        int total = hitungTotal(harga, jumlah);

        System.out.println();
        System.out.println("===== TOTAL BELANJA =====\n");
        System.out.println("Nama Barang   : " + barang);
        System.out.println("Harga Satuan  : Rp" + harga);
        System.out.println("Jumlah        : " + jumlah);
        System.out.println("Total Belanja : Rp" + total);
                                                  
    }
}
