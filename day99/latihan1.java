public class latihan1 {
    public static void main(String[] args) {
        for (int angka = 1; angka <= 10; angka++) {
            boolean prima = true;

            if (angka <= 1) {
                prima = false;
            }

            for (int i = 2; i < angka; i++) {
                if (angka % i == 0) {
                    prima = false;
                    break;
                }
            }

            if (prima) {
                System.out.print(angka + " ");
            }
        }
      
  }
}
