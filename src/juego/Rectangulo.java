package juego;

import java.awt.Image;

import entorno.Entorno;

public class Rectangulo {
    private int ancho;
    private int alto;
    private int x;
    private int y;
    private int velocidad;
    private Image imagen;

    public Rectangulo(int ancho, int alto, int x, int y, int velocidad, Image imagen) {
        this.ancho = ancho;
        this.alto = alto;
        this.x = x;
        this.y = y;
        this.velocidad = velocidad;
        this.imagen = imagen;
    }

    public int getAncho() {
        return ancho;
    }

    public void setAncho(int ancho) {
        this.ancho = ancho;
    }

    public int getAlto() {
        return alto;
    }

    public void setAlto(int alto) {
        this.alto = alto;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public Image getImagen() {
        return imagen;
    }

    public void setImagen(Image imagen) {
        this.imagen = imagen;
    }

    // METODOS
    public void dibujar(Entorno entorno) {
        // vacío o con un color por defecto
    }

    public void mover() {
        this.x -= velocidad;
    }

}
