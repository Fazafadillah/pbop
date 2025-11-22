
package P6;

import java.util.Arrays;
import java.util.Scanner;

public class Soal3 {
    public static void run() {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            System.out.print("Masukkan nilai ke-" + i + ": ");
            arr[i] = input.nextInt();
        }

        int max = arr[0], min = arr[0], idxMax = 0, idxMin = 0, sum = 0;

        for(int i = 0; i < n; i++){
            sum += arr[i];

            if(arr[i] > max){
                max = arr[i];
                idxMax = i;
            }

            if(arr[i] < min){
                min = arr[i];
                idxMin = i;
            }
        }

        double rata = (double) sum / n;

        int sumGanjil = 0, sumGenap = 0;
        for(int i = 0; i < n; i++){
            if(i % 2 == 0)
                sumGenap += arr[i];
            else
                sumGanjil += arr[i];
        }

        Arrays.sort(arr);

        System.out.println("\nNilai terbesar: " + max + " (index " + idxMax + ")");
        System.out.println("Nilai terkecil: " + min + " (index " + idxMin + ")");
        System.out.println("Jumlah: " + sum);
        System.out.println("Rata-rata: " + rata);
        System.out.println("Jumlah index ganjil: " + sumGanjil);
        System.out.println("Jumlah index genap: " + sumGenap);
        System.out.println("Hasil ganjil " + (sumGanjil % 2 == 0 ? "GENAP" : "GANJIL"));
        System.out.println("Array terurut: " + Arrays.toString(arr));
    }
}

