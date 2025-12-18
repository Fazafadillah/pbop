
package P10;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== NO 1 ===");
        No1.Bangun b1 = new No1.Persegi();
        b1.bentuk();

        No1.Bangun b2 = new No1.Lingkaran();
        b2.bentuk();

        System.out.println("=== NO 2 ===");
        No2.DataUniversitas du = new No2.DataUniversitas();
        du.tampilData();

        System.out.println("=== NO 3 ===");
        No3.SubClass sc = new No3.SubClass();
        sc.tampil();

        System.out.println("=== NO 4 ===");
        No4.Hewan h = new No4.Hewan();
        h.setNama("Kucing Persia");
        System.out.println("Nama Hewan = "+h.getNama());

        System.out.println("=== NO 5 ===");
        No5.Produk p = new No5.Komik("Naruto");
        p.display();

        System.out.println("=== NO 6 ===");
        No6.Game g = new No6.Game("PUBG");
        g.tampil();

        System.out.println("=== NO 7 ===");
        No7.Kendaraan m = new No7.Mobil();
        m.gerak();
        No7.Kendaraan p2 = new No7.Pesawat();
        p2.gerak();
    }
}
