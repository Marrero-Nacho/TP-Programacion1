package juego;


import java.util.ArrayList;

import entorno.Entorno;
import entorno.InterfaceJuego;

public class Juego extends InterfaceJuego {
	// Variables y métodos propios de cada grupo

	private static final int anchoVentana = 640;
	private static final int altoVentana = 460;
	private static final int altoPiso = 30;
	private static final int velocidadPiso = 2;
	private static final int pisoCorto = 150;
	private static final int pisoMedio = 300;
	private static final int pisoLargo = 450;
	private static final int pisoFinal = 640;
	private static final int largoNivel = 3200;
	private int distanciaRecorrida = 0;
	private boolean nivelTerminado = false;
	ArrayList<Piso> pisos = new ArrayList<>();

	// El objeto Entorno que controla el tiempo y otros
	private Entorno entorno;

	Piso piso;

	Juego() {
		// Inicializa el objeto entorno
		this.entorno = new Entorno(this, "Super Elizabeth Sis", anchoVentana, altoVentana);

		// Inicializar lo que haga falta para el juego
		// ...
		int y = altoVentana - altoPiso / 2;
		int x = anchoVentana / 2;
		pisos.add(new Piso(pisoLargo, altoPiso, x, y, velocidadPiso, null));
		pisos.add(new Piso(pisoCorto, altoPiso, x + 600, y, velocidadPiso, null));
		pisos.add(new Piso(pisoMedio, altoPiso, x + 900, y, velocidadPiso, null));
		pisos.add(new Piso(pisoCorto, altoPiso, x + 1400, y, velocidadPiso, null));
		pisos.add(new Piso(pisoLargo, altoPiso, x + 1800, y, velocidadPiso, null));
		pisos.add(new Piso(pisoCorto, altoPiso, x + 2400, y, velocidadPiso, null));
		pisos.add(new Piso(pisoMedio, altoPiso, x + 2800, y, velocidadPiso, null));
		pisos.add(new Piso(pisoFinal, altoPiso, x + 3200, y, velocidadPiso, null));

		// Inicia el juego!
		this.entorno.iniciar();
	}

	/**
	 * Durante el juego, el método tick() será ejecutado en cada instante y
	 * por lo tanto es el método más importante de esta clase. Aquí se debe
	 * actualizar el estado interno del juego para simular el paso del tiempo
	 * (ver el enunciado del TP para mayor detalle).
	 */
	public void tick() {

		// Procesamiento de un instante de tiempo
		// ...

		if (nivelTerminado) {
			for (Piso p : pisos) {
				p.dibujar(entorno);
			}
			return;
		}

		distanciaRecorrida += velocidadPiso;

		if (distanciaRecorrida >= largoNivel) {
			nivelTerminado = true;
		}

		for (Piso p : pisos) {
			p.mover();
			p.dibujar(entorno);
		}

		if (!pisos.isEmpty() && pisos.get(0).getX() < -pisos.get(0).getAncho() / 2) {
			pisos.remove(0);
		}


	}

	@SuppressWarnings("unused")
	public static void main(String[] args) {
		Juego juego = new Juego();
	}
}
