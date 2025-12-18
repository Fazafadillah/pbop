/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package P9;

public class No6 {

    static class Produk {
        protected String judul, penulis;
        protected int halaman;

        public Produk(String judul,String penulis,int halaman){
            this.judul = judul;
            this.penulis = penulis;
            this.halaman = halaman;
        }

        public String getInfo(){
            return judul+" - "+penulis+" ("+halaman+" halaman)";
        }
    }

    static class Komik extends Produk {
        public Komik(String judul,String penulis,int halaman){
            super(judul,penulis,halaman);
        }
    }

    static class Games extends Produk {
        public Games(String judul,String penulis,int halaman){
            super(judul,penulis,halaman);
        }
    }
}

