
package P7;

public class Main {
    public static void main(String[] args) {
        System.out.println("======== Soal 1 ========");
       Soal1 S1 = new Soal1();
       S1.merk = "BMW";
       S1.tahun = 1970;
       S1.view();
       
       System.out.println("======== Soal 2 ========");
       Soal2 S2 = new Soal2();
       S2.p = 10;
       S2.l = 5;
       S2.view();
       
       System.out.println("======== Soal 3 ========");
       Soal3 s = new Soal3();

       int hasil = s.tebakTanggal(1, 14); 
       System.out.println("Hasil akhir: " + hasil);
       
       System.out.println("======== Soal 4 ========");
       Soal4 sp = new Soal4();
       sp.sumpahLanjutan();
        
       System.out.println("======== Soal 5 ========");
       Soal5 s5 = new Soal5();
       s5.hitung(5);
       
       System.out.println("======== Soal 6 ========");
       System.out.println("CIVITAS AKADEMIKA FAKULTAS TEKNIK");
        System.out.println("----------------------");

        Soal6.Dosen d = new Soal6.Dosen("Pak Lalan");
        Soal6.Mahasiswa m = new Soal6.Mahasiswa("Faza");
        Soal6.Staff st = new Soal6.Staff("Bu Rukmini");

        d.info();
        m.info();
        st.info();
        
        System.out.println("======== Soal 7 ========");
         Soal7 data = new Soal7(); 
        data.tampil();            
        
    }
    
}
