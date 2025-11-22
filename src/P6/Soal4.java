
package P6;
import java.util.Scanner;

public class Soal4 {
    public static void run() {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int n = input.nextInt();
        input.nextLine();

        String[][] data = new String[n][4];

        for(int i = 0; i < n; i++){
            System.out.print("Nama: ");
            String nama = input.nextLine();

            System.out.print("Nilai: ");
            int nilai = input.nextInt();
            input.nextLine();

            String status = nilai > 50 ? "Lulus" : "Tidak Lulus";

            data[i][0] = String.valueOf(i + 1);
            data[i][1] = nama;
            data[i][2] = String.valueOf(nilai);
            data[i][3] = status;
        }

        System.out.println("\nNo\tNama\tNilai\tStatus");
        for(String[] row : data){
            System.out.println(row[0] + "\t" + row[1] + "\t" + row[2] + "\t" + row[3]);
        }
    }
}
