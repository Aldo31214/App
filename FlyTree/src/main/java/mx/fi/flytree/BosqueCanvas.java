/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.flytree;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class BosqueCanvas extends Canvas {

    private final Bosque bosque;

    public BosqueCanvas(
            double ancho,
            double alto,
            Bosque bosque) {

        super(ancho, alto);

        this.bosque = bosque;

        dibujar();
    }

    public void dibujar() {

        GraphicsContext gc =
                getGraphicsContext2D();

        // Cielo
        gc.setFill(Color.LIGHTBLUE);

        gc.fillRect(
                0,
                0,
                getWidth(),
                getHeight()
        );

        // Suelo
        gc.setFill(
                Color.rgb(100, 180, 80)
        );

        gc.fillRect(
                0,
                getHeight() - 100,
                getWidth(),
                100
        );

        // Bosque
        bosque.dibujar(gc);
    }
}


