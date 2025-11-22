
package P6;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal6 {
    public static void run() {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan jumlah data: ");
            int n = input.nextInt();

            int[] arr = new int[n];
            int total = 0;

            for(int i = 0; i < n; i++){
                System.out.print("Masukkan angka: ");
                arr[i] = input.nextInt();
                total += arr[i];
            }

            System.out.println("Rata-rata: " + (double) total / n);

        } catch (InputMismatchException e) {
            System.out.println("ERROR: Input harus angka!");
        }
    }
}
