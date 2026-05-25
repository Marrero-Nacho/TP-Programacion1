package juego;

import entorno.Entorno;

import java.awt.*;

public class Personaje {
    private int ancho;
    private int alto;
    private int x;
    private int y;

    public Personaje(int x, int y) {
        this.x = x;
        this.y = y;
        this.ancho = 50;
        this.alto = 100;
    }

    public void dibujar(Entorno entorno) {
        entorno.dibujarRectangulo(x, y, ancho, alto, 0, Color.CYAN);
    }
}
