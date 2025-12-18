
package P10;

public class No1 {

    static class Bangun {
        public void bentuk(){
            System.out.println("Ini bangun datar");
        }
    }

    static class Persegi extends Bangun {
        public void bentuk(){
            System.out.println("Ini Bujur Sangkar");
        }
    }

    static class Balok extends Bangun {
        public void bentuk(){
            System.out.println("Ini Bangun Balok");
        }
    }

    static class Segitiga extends Bangun {
        public void bentuk(){
            System.out.println("Ini Bangun Segitiga");
        }
    }

    static class Lingkaran extends Bangun {
        public void bentuk(){
            System.out.println("Ini Bangun Lingkaran");
        }
    }
}
