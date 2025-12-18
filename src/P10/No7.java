
package P10;

public class No7 {

    static class Kendaraan {
        public void gerak(){
            System.out.println("Kendaraan bergerak");
        }
    }

    static class Mobil extends Kendaraan {

        public void gerak(){
            System.out.println("Mobil bergerak di jalan");
        }
    }

    static class Pesawat extends Kendaraan {

        public void gerak(){
            System.out.println("Pesawat bergerak di udara");
        }
    }

    static class Kapal extends Kendaraan {

        public void gerak(){
            System.out.println("Kapal bergerak di laut");
        }
    }
}
