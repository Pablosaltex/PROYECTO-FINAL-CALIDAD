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

        System.out.println("=== JUEGO AHORCADO (v1.1) ===");
        System.out.println("1. Modo 1 jugador (contra el sistema)");
        System.out.println("2. Modo 2 jugadores (alternando roles)");
        System.out.print("Elige un modo (1 o 2): ");
        String opcion = scanner.nextLine().trim();

        if (opcion.equals("2")) {
            jugarDosJugadores(scanner);
        } else {
            jugarPartida(scanner, new V1Juego());
        }

        scanner.close();
    }

    private static void jugarDosJugadores(Scanner scanner) {
        int partida = 1;
        while (partida <= 5) {
            int propone = (partida % 2 != 0) ? 1 : 2;
            int adivina = (propone == 1) ? 2 : 1;

            System.out.println("\n    PARTIDA " + partida + " ---");
            System.out.println("Jugador " + propone + ", introduce una palabra " + adivina);
            String palabra = leerPalabraValida(scanner);
            limpiarPantalla();

            System.out.println("Turno del Jugador " + adivina + " para adivinar.");
            jugarPartida(scanner, new V1Juego(palabra));
            partida++;
        }
    }

    private static String leerPalabraValida(Scanner scanner) {
        while (true) {
            String entrada = scanner.nextLine().trim();
            if (!entrada.isEmpty() && entrada.chars().allMatch(Character::isLetter)) {
                return entrada;
            }
            System.out.print("solo letras . Intentalo de nuevo: ");
        }
    }

    private static void limpiarPantalla() {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }

    private static void jugarPartida(Scanner scanner, V1Juego juego) {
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
                System.out.println("¡Acierto! " + Character.toUpperCase(letra) + " esta en la palabra.");
            } else {
                System.out.println("Fallo " + Character.toUpperCase(letra) + "' no esta en la palabra.");
            }
        }

        System.out.println("\n" + DIBUJOS_AHORCADO[juego.getFallos()]);
        if (juego.haGanado()) {
            System.out.println("¡VICTORIA! " + juego.getPalabraSecreta());
        } else {
            System.out.println("DERROTA. Has agotado los " + V1Juego.MAX_FALLOS + " intentos. La palabra era: " + juego.getPalabraSecreta());
        }
    }
}