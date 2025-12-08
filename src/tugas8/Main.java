package tugas8;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\n=== MENU TUGAS 8 ===");
            System.out.println("1. Faktorial");
            System.out.println("2. Pangkat");
            System.out.println("3. Konversi Biner");
            System.out.println("4. Kasir");
            System.out.println("5. Luas Persegi Hitam");
            System.out.println("6. Rata-rata Nilai");
            System.out.println("7. Deret");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            pilih = input.nextInt();

            switch (pilih) {
                case 1:
                    new No1().hitungFaktorial();
                    break;
                case 2:
                    new No2().hitungPangkat();
                    break;
                case 3:
                    new No3().konversiBiner();
                    break;
                case 4:
                    new No4().jalankan();
                case 5:
                    new No5().jalankan();
                    break;
                case 6:
                    new No6().jalankan();
                    break;
                case 7:
                    new No7().jalankan();
                    break;
                case 0:
                    System.out.println("Keluar...");
                    break;
                default:
                    System.out.println("Menu tidak tersedia!");
            }

        } while (pilih != 0);
    }
}
