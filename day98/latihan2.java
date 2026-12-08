import java.util.Scanner;

public class latihan2 {
    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan jumlah deret : ");
        int jumlah = in.nextInt();

        for (int i = 0; i < jumlah; i++) {
            System.out.print(fibonacci(i) + " ");
        }

  }
}
