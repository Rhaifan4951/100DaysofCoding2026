import java.util.Scanner;

public class latihan2 {
    public static void dataBarang(String barang, int jumlah, int harga) {
     	System.out.println("\n===== DATA BARANG =====\n");
        System.out.println("Nama Barang\t: " + barang); 
        System.out.println("Jumlah\t\t: " + jumlah);
        System.out.println("Harga\t\t: Rp" + harga);
        
    }
    
    public static void main(String[] args) {
     	Scanner in = new Scanner(System.in);
        
        System.out.print("Masukkan nama barang\t: ");
        String barang = in.nextLine();
        
        System.out.print("Masukkan jumlah\t\t: ");
        int jumlah = in.nextInt();
     	
        System.out.print("Masukkan harga satuan\t: ");
        int harga = in.nextInt();
        
        dataBarang(barang, jumlah, harga);
  }
}
