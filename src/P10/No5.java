
package P10;

public class No5 {

    static abstract class Produk {
        protected String nama;

        public Produk(String nama){
            this.nama = nama;
        }

        public abstract void display();
    }

    static class Komik extends Produk {
        public Komik(String nama){
            super(nama);
        }

        public void display(){
            System.out.println("Komik: "+nama);
        }
    }
}

