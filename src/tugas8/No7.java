package tugas8;

class Deret {
    void tampilkan(int[] data) {
        for (int x : data) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}

public class No7 {

    public void jalankan() {
        int[] deret = {6, 12, 24, 48, 96};
        Deret d = new Deret();
        d.tampilkan(deret);
    }
}
