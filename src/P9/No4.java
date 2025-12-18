/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package P9;

public class No4 {

    static class Hewan {
        protected String nama;

        public Hewan(String nama){
            this.nama = nama;
        }

        public void displayNama(){
            System.out.println("Nama hewan: "+nama);
        }
    }

    static class Kucing extends Hewan {
        public Kucing(String nama){
            super(nama);
        }

        public void makan(){
            System.out.println("Kucing sedang makan...");
        }
    }
}
