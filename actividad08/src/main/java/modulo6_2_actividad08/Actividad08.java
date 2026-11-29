package modulo6_2_actividad08;

import java.util.Scanner;

public class Actividad08 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int total = 0;
        int value = 0;

        while (value != -1) {
            value = input.nextInt();

            if (value != -1) {
                total += value;
            }
        }

        System.out.println("Suma: " + total);
        input.close();
    }
}
