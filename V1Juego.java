package lle;


import java.util.Arrays;
import java.util.Random;

public class V1Juego {
    private static final String[] PALABRAS = {
         "JUEVES", "BALON", "SILLA", "MESA", "FRESA", "SANDIA", "DESIERTO", "PERRO", "GATO"
    };
    public static final int MAX_FALLOS = 6;

    private final String palabraSecreta;
    private final char[] progreso;

    public V1Juego() {
        Random random = new Random();
        this.palabraSecreta = PALABRAS[random.nextInt(PALABRAS.length)];
        this.progreso = new char[this.palabraSecreta.length()];
        Arrays.fill(this.progreso, '_');
    }

    public boolean intentarLetra(char letra) {
        char letraMayuscula = Character.toUpperCase(letra);
        boolean acierto = false;

        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letraMayuscula) {
                progreso[i] = letraMayuscula;
                acierto = true;
            }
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

    public String getPalabraSecreta() {
        return palabraSecreta;
    }
}