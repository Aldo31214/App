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
import javafx.scene.paint.Color;

public class TipoArbol {

    private final String nombre;
    private final Color colorTronco;
    private final Color colorCopa;
    private final double ancho;
    private final double alto;

    public TipoArbol(
            String nombre,
            Color colorTronco,
            Color colorCopa,
            double ancho,
            double alto) {

        this.nombre = nombre;
        this.colorTronco = colorTronco;
        this.colorCopa = colorCopa;
        this.ancho = ancho;
        this.alto = alto;
    }

    public void dibujar(
            GraphicsContext gc,
            double x,
            double y) {

        // Tronco
        gc.setFill(colorTronco);

        gc.fillRect(
                x - ancho * 0.10,
                y,
                ancho * 0.20,
                alto * 0.50
        );

        // Copa
        gc.setFill(colorCopa);

        gc.fillOval(
                x - ancho / 2,
                y - alto * 0.50,
                ancho,
                alto * 0.70
        );
    }

    public String getNombre() {
        return nombre;
    }
}
