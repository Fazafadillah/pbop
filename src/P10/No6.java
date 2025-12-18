
package P10;

public class No6 {

    static abstract class Produk {
        private String nama;

        public Produk(String nama){
            this.nama = nama;
        }

        public String getNama(){
            return nama;
        }

        public void setNama(String nama){
            this.nama = nama;
        }

        public abstract void tampil();
    }

    static class Game extends Produk {
        public Game(String nama){
            super(nama);
        }

        public void tampil(){
            System.out.println("Game: "+ getNama());
        }
    }
}
