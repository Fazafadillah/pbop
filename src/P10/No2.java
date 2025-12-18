
package P10;

public class No2 {

    interface Universitas {
        void tampilData();
    }

    static class DataUniversitas implements Universitas{

        public void tampilData(){
            System.out.println("Nama Universitas : Universitas Suryakancana");
            System.out.println("Alamat           : Pasir Gede");
            System.out.println("Telepon          : 08123-3210-3123");
            System.out.println("Provinsi         : Jawa Barat");
            System.out.println("Negara           : Indonesia");
        }
    }
}
