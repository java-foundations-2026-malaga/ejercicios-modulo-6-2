package modulo6_2_actividad11;

import java.util.Scanner;

public class Actividad11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int contador = 1;
        int suma = 0;

        do {
            int numero = input.nextInt();
            suma += numero;
            contador++;
        } while (contador <= 10);

        System.out.println("Suma: " + suma);

        input.close();
    }
}
