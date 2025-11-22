
package P7;

import java.util.Scanner;


public class Soal7 {
     String nama, npm, kelas;
    public Soal7() {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama  : ");
        this.nama = input.nextLine();

        System.out.print("Masukkan NPM   : ");
        this.npm = input.nextLine();

        System.out.print("Masukkan Kelas : ");
        this.kelas = input.nextLine();
    }

    public void tampil() {
        System.out.println("\nData Mahasiswa");
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}
