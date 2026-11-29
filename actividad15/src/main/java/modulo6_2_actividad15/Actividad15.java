package modulo6_2_actividad15;

import java.util.Scanner;

public class Actividad15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Bucle for
        System.out.print("For: ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 2. Bucle while
        int numero = 0;
        int suma = 0;

        while (numero != -1) {
            numero = input.nextInt();

            if (numero != -1) {
                suma += numero;
            }
        }

        System.out.println("Suma while: " + suma);

        // 3. Bucle do-while
        int opcion;

        do {
            System.out.println("Menú mostrado");
            opcion = input.nextInt();
        } while (opcion != 0);

        input.close();
    }
}
