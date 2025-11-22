package P6;

import java.util.Arrays;

public class Soal2 {
    public static void run() {

        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                mobil[i] = "TOYOTA";
                System.out.println("Index yang diubah: " + i);
            }
        }

        System.out.println(Arrays.toString(mobil));
    }
}

