package P9;

public class No1 {

    static class Hewan {
        protected int kaki;

        public Hewan(int kaki) {
            this.kaki = kaki;
        }

        public void display(){
            System.out.println("Hewan berkaki " + kaki);
        }
    }

    static class BerkakiDua extends Hewan {
        public BerkakiDua(){
            super(2);
        }
    }

    static class BerkakiEmpat extends Hewan {
        public BerkakiEmpat(){
            super(4);
        }
    }
}
