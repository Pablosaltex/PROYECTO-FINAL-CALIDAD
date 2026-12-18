package lle;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class V1Juego {
    private static final String[] PALABRAS = {
         "JUEVES", "BALON", "SILLA", "MESA", "FRESA", "SANDIA", "DESIERTO", "PERRO", "GATO"
    };
    public static final int MAX_FALLOS = 6;

    private final String palabraSecreta;
    private final char[] progreso;
    private final Set<Character> letrasUsadas;
    private int fallos;

    // Modo 1 jugador (v1.0)
    public V1Juego() {
        Random random = new Random();
        this.palabraSecreta = PALABRAS[random.nextInt(PALABRAS.length)];
        this.progreso = new char[this.palabraSecreta.length()];
        Arrays.fill(this.progreso, '_');
        this.letrasUsadas = new HashSet<>();
        this.fallos = 0;
    }

    // Modo 2 jugadores (v1.1): palabra propuesta por el otro jugador
    public V1Juego(String palabraManual) {
        this.palabraSecreta = palabraManual.trim().toUpperCase();
        this.progreso = new char[this.palabraSecreta.length()];
        Arrays.fill(this.progreso, '_');
        this.letrasUsadas = new HashSet<>();
        this.fallos = 0;
    }

    public boolean yaIntentada(char letra) {
        return letrasUsadas.contains(Character.toUpperCase(letra));
    }

    public boolean intentarLetra(char letra) {
        char letraMayuscula = Character.toUpperCase(letra);
        if (letrasUsadas.contains(letraMayuscula)) {
            return false;
        }
        letrasUsadas.add(letraMayuscula);

        boolean acierto = false;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letraMayuscula) {
                progreso[i] = letraMayuscula;
                acierto = true;
            }
        }

        if (!acierto) {
            fallos++;
        }
        return acierto;
    }

    public String getProgresoFormateado() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < progreso.length; i++) {
            sb.append(progreso[i]);
            if (i < progreso.length - 1) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public boolean haGanado() {
        for (char c : progreso) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    public boolean haPerdido() {
        return fallos >= MAX_FALLOS;
    }

    public boolean estaTerminado() {
        return haGanado() || haPerdido();
    }

    public int getFallos() {
        return fallos;
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }
}