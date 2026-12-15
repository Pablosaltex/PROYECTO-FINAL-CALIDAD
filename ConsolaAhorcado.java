package lle;

import java.util.Scanner;

public class ConsolaAhorcado {
    private static final String[] DIBUJOS_AHORCADO = {
        "  +---+\n  |   |\n      |\n      |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n========="
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        V1Juego juego = new V1Juego();

        System.out.println("=== JUEGO AHORCADO (v1.0) ===");

        while (!juego.estaTerminado()) {
            System.out.println("\n" + DIBUJOS_AHORCADO[juego.getFallos()]);
            System.out.println("Palabra: " + juego.getProgresoFormateado());
            System.out.println("Fallos: " + juego.getFallos() + "/" + V1Juego.MAX_FALLOS);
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
                System.out.println("Fallo. La letra '" + Character.toUpperCase(letra) + "' no esta en la palabra.");
            }
        }

        System.out.println("\n" + DIBUJOS_AHORCADO[juego.getFallos()]);
        if (juego.haGanado()) {
            System.out.println("¡VICTORIA! Has adivinado la palabra: " + juego.getPalabraSecreta());
        } else {
            System.out.println("DERROTA. Has agotado los " + V1Juego.MAX_FALLOS + " intentos. La palabra era: " + juego.getPalabraSecreta());
        }

        scanner.close();
    }
}