
package P6;
import java.util.Scanner;

public class Soal5 {
    public static void run() {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan baris: ");
        int r = input.nextInt();

        System.out.print("Masukkan kolom: ");
        int k = input.nextInt();

        int[][] a = new int[r][k];
        int[][] b = new int[r][k];
        int[][] hasil = new int[r][k];

        System.out.println("Input matriks A:");
        for(int i=0;i<r;i++)
            for(int j=0;j<k;j++)
                a[i][j] = input.nextInt();

        System.out.println("Input matriks B:");
        for(int i=0;i<r;i++)
            for(int j=0;j<k;j++){
                b[i][j] = input.nextInt();
                hasil[i][j] = a[i][j] + b[i][j];
            }

        System.out.println("Hasil:");
        for(int i=0;i<r;i++){
            for(int j=0;j<k;j++)
                System.out.print(hasil[i][j] + " ");
            System.out.println();
        }
    }
}

