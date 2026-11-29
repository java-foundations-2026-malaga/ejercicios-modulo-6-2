package modulo6_2_actividad13;

import java.util.Scanner;

public class Actividad13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int suma = 0;
        int cantidad = 0;
        int nota = 0;

        while (nota != -1) {
            nota = input.nextInt();

            if (nota != -1) {
                suma += nota;
                cantidad++;
            }
        }

        double promedio = (double) suma / cantidad;

        System.out.println("Cantidad: " + cantidad);
        System.out.println("Promedio: " + promedio);

        input.close();
    }
}
