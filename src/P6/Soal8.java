
package P6;

public class Soal8 extends Thread {

    private String name;

    Soal8(String name){
        this.name = name;
    }

    public void run(){
        for(int i = 1; i <= 3; i++){
            System.out.println(name + " ke-" + i);
        }
    }

    public static void jalankan(){
        for(int i = 1; i <= 3; i++){
            new Soal8("Thread-" + i).start();
        }
    }
}

