/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package P9;

public class No5 {

    static class Produk {
        protected String judul, penulis;

        public Produk(String judul, String penulis){
            this.judul = judul;
            this.penulis = penulis;
        }

        public String getInfo(){
            return judul+" - "+penulis;
        }
    }

    static class Komik extends Produk {
        public Komik(String judul, String penulis){
            super(judul,penulis);
        }
    }

    static class Games extends Produk {
        public Games(String judul, String penulis){
            super(judul,penulis);
        }
    }
}
