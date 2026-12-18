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
        System.out.println("2. Modo 2 jugadores (al mejor de 5)");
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
        int puntosJ1 = 0;
        int puntosJ2 = 0;
        int partida = 1;
        final int VICTORIAS_OBJETIVO = 3; // Al mejor de 5

        while (puntosJ1 < VICTORIAS_OBJETIVO && puntosJ2 < VICTORIAS_OBJETIVO && partida <= 5) {
            int propone = (partida % 2 != 0) ? 1 : 2;
            int adivina = (propone == 1) ? 2 : 1;

            System.out.println("\n--- PARTIDA " + partida + " | Marcador: J1 (" + puntosJ1 + ") - J2 (" + puntosJ2 + ") ---");
            System.out.println("Jugador " + propone + ", introduce la palabra secreta (sin que mire el Jugador " + adivina + "): ");
            String palabra = leerPalabraValida(scanner);
            limpiarPantalla();

            System.out.println("Turno del Jugador " + adivina + " para adivinar.");
            boolean adivino = jugarPartida(scanner, new V1Juego(palabra));

            if (adivino) {
                System.out.println("Punto para el Jugador " + adivina + ".");
                if (adivina == 1) puntosJ1++; else puntosJ2++;
            } else {
                System.out.println("Punto para el Jugador " + propone + ".");
                if (propone == 1) puntosJ1++; else puntosJ2++;
            }
            partida++;
        }

        System.out.println("\n=========================================");
        System.out.println("MARCADOR FINAL: Jugador 1 (" + puntosJ1 + ") - Jugador 2 (" + puntosJ2 + ")");
        if (puntosJ1 > puntosJ2) {
            System.out.println("¡GANADOR DEL TORNEO: JUGADOR 1!");
        } else {
            System.out.println("¡GANADOR DEL TORNEO: JUGADOR 2!");
        }
        System.out.println("=========================================");
    }

    private static String leerPalabraValida(Scanner scanner) {
        while (true) {
            String entrada = scanner.nextLine().trim();
            if (!entrada.isEmpty() && entrada.chars().allMatch(Character::isLetter)) {
                return entrada;
            }
            System.out.print("Palabra no valida (solo letras). Intentalo de nuevo: ");
        }
    }

    private static void limpiarPantalla() {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }

    private static boolean jugarPartida(Scanner scanner, V1Juego juego) {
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
            if (juego.yaIntentada(letra)) {
                System.out.println("Ya has introducido la letra '" + Character.toUpperCase(letra) + "'. No consume intento.");
                continue;
            }

            if (juego.intentarLetra(letra)) {
                System.out.println("¡Acierto! La letra '" + Character.toUpperCase(letra) + "' esta en la palabra.");
            } else {
                System.out.println("Fallo. La letra '" + Character.toUpperCase(letra) + "' no esta en la palabra.");
            }
        }

        System.out.println("\n" + DIBUJOS_AHORCADO[juego.getFallos()]);
        if (juego.haGanado()) {
            System.out.println("¡VICTORIA! Has adivinado la palabra: " + juego.getPalabraSecreta());
            return true;
        } else {
            System.out.println("DERROTA. Has agotado los " + V1Juego.MAX_FALLOS + " intentos. La palabra era: " + juego.getPalabraSecreta());
            return false;
        }
    }
}