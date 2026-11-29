package modulo6_2_actividad14;

import java.util.Scanner;

public class Actividad14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Primera validación: while
        int numero = input.nextInt();

        while (numero < 0) {
            numero = input.nextInt();
        }

        System.out.println("While válido: " + numero);

        // Segunda validación: do-while
        int numero2;

        do {
            numero2 = input.nextInt();
        } while (numero2 < 0);

        System.out.println("Do-while válido: " + numero2);

        input.close();
    }
}
