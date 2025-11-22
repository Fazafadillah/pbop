
package P7;

public class Soal5 {
     void hitung(int n) {
        if (n == 0) {
            System.out.println("Selesai");
        } else {
            System.out.println("Angka: " + n);
            hitung(n - 1); // rekursif
        }
    }
    
}
