import java.util.Scanner;

public class latihan3 {
    public static void nilaiMahasiswa(String nama, int tugas, int uts, int uas) {
      	System.out.println("\n===== NILAI MAHASISWA =====\n");
        System.out.println("Nama\t\t: " + nama); 
        System.out.println("Nilai Tugas\t: " + tugas);
        System.out.println("Nilai UTS\t: " + uts);
     	  System.out.println("Nilai UAS\t: " + uas);
        
    }
    
    public static void main(String[] args) {
     	Scanner in = new Scanner(System.in);
        
        System.out.print("Masukkan nama mahasiswa\t: ");
        String nama = in.nextLine();
        
        System.out.print("Masukkan nilai tugas\t: ");
        int tugas = in.nextInt();
     	
        System.out.print("Masukkan nilai uts\t: ");
        int uts = in.nextInt();
     	
      	System.out.print("Masukkan nilai uas\t: ");
        int uas = in.nextInt();
     	
        nilaiMahasiswa(nama, tugas, uts, uas);
  }
}
