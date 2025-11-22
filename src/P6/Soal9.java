
package P6;

public class Soal9 {
    public static void run() {

        int[] age = {12, 4, 5, 2, 6};

        System.out.println("For Loop:");
        for(int i = 0; i < age.length; i++){
            System.out.print(age[i] + " ");
        }

        System.out.println("\nForeach:");
        for(int x : age){
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
