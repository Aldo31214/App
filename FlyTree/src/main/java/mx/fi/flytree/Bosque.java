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

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Bosque {

    private final List<Arbol> arboles =
            new ArrayList<>();

    private final Random random =
            new Random();

    private final String[] tipos = {
            "Pino",
            "Roble",
            "Sauce"
    };

    public void plantarArbol(
            double x,
            double y,
            String tipo) {

        // Obtener el Flyweight
        TipoArbol tipoArbol =
                FabricaArboles.obtenerTipoArbol(tipo);

        // Crear árbol concreto
        Arbol arbol =
                new Arbol(x, y, tipoArbol);

        arboles.add(arbol);
    }

    public void generarBosque(
            int cantidad,
            double ancho,
            double alto) {

        for (int i = 0; i < cantidad; i++) {

            double x =
                    30 + random.nextDouble()
                            * (ancho - 60);

            double y =
                    alto - 50
                            - random.nextDouble() * 180;

            String tipo =
                    tipos[random.nextInt(tipos.length)];

            plantarArbol(x, y, tipo);
        }
    }

    public void dibujar(GraphicsContext gc) {

        for (Arbol arbol : arboles) {
            arbol.dibujar(gc);
        }
    }

    public int cantidadArboles() {
        return arboles.size();
    }

    public void limpiar() {
        arboles.clear();
    }
}

