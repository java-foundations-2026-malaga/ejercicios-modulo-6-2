package modulo6_2_actividad09;

import java.util.Scanner;

public class Actividad09 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double numero = input.nextDouble();

        while (numero < 0) {
            System.out.println("Número no válido");
            numero = input.nextDouble();
        }

        System.out.println("Raíz: " + Math.sqrt(numero));

        input.close();
    }
}
