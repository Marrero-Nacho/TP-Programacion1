package juego;

import java.awt.Color;
import java.awt.Image;
import entorno.Entorno;

public class Piso extends Rectangulo {  // hereda de Rectangulo, no de Personaje

    
    private boolean tienePrecipicio;

    // constructor
    public Piso(int ancho, int alto, int x, int y, int velocidad, Image imagen) {
        super(ancho, alto, x, y, velocidad, imagen); // primera línea del constructor
        this.tienePrecipicio = false; // valor por defecto
    }

    // metodos
    public boolean isTienePrecipicio() {
        return tienePrecipicio;
    }

    public void setTienePrecipicio(boolean tienePrecipicio) {
        this.tienePrecipicio = tienePrecipicio;
    }

    @Override
    public void dibujar(Entorno entorno) {
        //System.out.println("x:" + getX() + " y:" + getY() + " ancho:" + getAncho() + " alto:" + getAlto());
        entorno.dibujarRectangulo(getX(), getY(), getAncho(), getAlto(), 0, Color.GREEN);
    }

    
}