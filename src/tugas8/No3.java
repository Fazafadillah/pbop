package tugas8;

import java.util.Scanner;

public class No3 {

    public void konversiBiner() {
        Scanner input = new Scanner(System.in);
        int x;
        
        System.out.println("## Menentukan Nilai Biner ##");
        System.out.print("Masukan Angka : ");
        x = input.nextInt();

        int temp = x;  
        String total = "";

        while (temp > 0) {
            total = (temp % 2) + total;
            temp /= 2;
        }

        System.out.println("Biner dari " + x + " = " + total);
    }
}
