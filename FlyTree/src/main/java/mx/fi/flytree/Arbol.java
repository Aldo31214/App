/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.flytree;

/**
 *
 * @author jcs
 */
import javafx.scene.canvas.GraphicsContext;

public class Arbol {

    private final double x;
    private final double y;

    // Objeto Flyweight compartido
    private final TipoArbol tipo;

    public Arbol(
            double x,
            double y,
            TipoArbol tipo) {

        this.x = x;
        this.y = y;
        this.tipo = tipo;
    }

    public void dibujar(GraphicsContext gc) {

        tipo.dibujar(gc, x, y);
    }
}

