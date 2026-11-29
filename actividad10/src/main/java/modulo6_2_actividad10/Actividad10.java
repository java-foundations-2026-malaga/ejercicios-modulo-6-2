package modulo6_2_actividad10;

import java.util.Scanner;

public class Actividad10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("1. Saludar");
            System.out.println("2. Despedir");
            System.out.println("0. Salir");

            opcion = input.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Hola");
                    break;
                case 2:
                    System.out.println("Adiós");
                    break;
            }

        } while (opcion != 0);

        System.out.println("Programa terminado");

        input.close();
    }
}
