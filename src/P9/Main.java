
package P9;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== NO 1 ===");
        No1.BerkakiDua dua = new No1.BerkakiDua();
        dua.display();

        No1.BerkakiEmpat empat = new No1.BerkakiEmpat();
        empat.display();

        System.out.println("=== NO 2 ===");
        No2 segi = new No2(10,8);
        System.out.println("Luas segitiga: " + segi.getLuas());

        System.out.println("=== NO 3 ===");
        No3 kubus = new No3(5);
        System.out.println("Volume kubus: " + kubus.getVolume());

        System.out.println("=== NO 4 ===");
        No4.Kucing kc = new No4.Kucing("Milo");
        kc.displayNama();
        kc.makan();

        System.out.println("=== NO 5 ===");
        No5.Komik komik = new No5.Komik("Naruto","Kishimoto");
        System.out.println(komik.getInfo());

        System.out.println("=== NO 6 ===");
        No6.Komik komik2 = new No6.Komik("OP","Oda",250);
        System.out.println(komik2.getInfo());
    }
}
