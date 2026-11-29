package modulo6_2_actividad12;

import java.util.Scanner;

public class Actividad12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int intentos = 0;
        int claveCorrecta = 1234;
        int clave = 0;

        while (intentos < 3 && clave != claveCorrecta) {
            clave = input.nextInt();
            intentos++;

            if (clave == claveCorrecta) {
                System.out.println("Acceso concedido");
            } else {
                System.out.println("Contraseña incorrecta");
            }
        }

        if (clave != claveCorrecta) {
            System.out.println("Acceso bloqueado");
        }

        input.close();
    }
}
