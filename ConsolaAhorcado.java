package lle;

import java.util.Scanner;

public class ConsolaAhorcado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        V1Juego juego = new V1Juego();

        System.out.println("=== JUEGO AHORCADO (v1.0) ===");

        while (true) {
            System.out.println("\nPalabra: " + juego.getProgresoFormateado());
            System.out.print("Introduce una letra: ");

            String entrada = scanner.nextLine().trim();
            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Entrada no valida. Introduce una sola letra.");
                continue;
            }

            char letra = entrada.charAt(0);
            if (juego.intentarLetra(letra)) {
                System.out.println("¡Acierto! La letra '" + Character.toUpperCase(letra) + "' esta en la palabra.");
            } else {
                System.out.println("La letra '" + Character.toUpperCase(letra) + "' no esta en la palabra.");
            }
        }
    }
}