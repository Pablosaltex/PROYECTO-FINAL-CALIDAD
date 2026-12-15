package V1;

import java.util.Arrays;
import java.util.Random;

public class V1Juego {

	 private static final String[] PALABRAS = {
		        "JUEVES", "BALON", "SILLA", "MESA", "FRESA", "SANDIA", "DESIERTO", "PERRO", "GATO"
		    };
	
	 private final String palabraSecreta;
	    private final char[] progreso;
	   // private int fallos;

	    public V1Juego() {
	        Random random = new Random();
	        this.palabraSecreta = PALABRAS[random.nextInt(PALABRAS.length)];
	        this.progreso = new char[this.palabraSecreta.length()];
	        Arrays.fill(this.progreso, '_');
	       // this.fallos = 0;
	    }

	    public String getPalabraSecreta() {
	        return palabraSecreta;
	    }
	    public boolean estaTerminado() {
	        return  false;//haGanado() || haPerdido();
	    }

		
}
