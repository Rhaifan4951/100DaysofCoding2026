import java.util.Scanner;

public class latihan1 {
    public static void biodata(String nama, int umur, String alamat) {
     	System.out.println("\n===== BIODATA =====\n");
        System.out.println("Nama\t: " + nama); 
        System.out.println("Umur\t: " + umur + " tahun");
        System.out.println("Alamat\t: " + alamat);
        
    }
    
    public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
        
        System.out.print("Masukkan nama   : ");
        String nama = in.nextLine();
        
        System.out.print("Masukkan umur   : ");
        int umur = in.nextInt();
        
        in.nextLine();
        System.out.print("Masukkan alamat : ");
        String alamat = in.nextLine();
        
        biodata(nama, umur, alamat);
  }
}
