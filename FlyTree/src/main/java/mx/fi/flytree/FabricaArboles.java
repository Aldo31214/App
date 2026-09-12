/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.flytree;

/**
 *
 * @author jcs
 */
import javafx.scene.paint.Color;
import java.util.HashMap;
import java.util.Map;

public class FabricaArboles {

    private static final Map<String, TipoArbol> tipos =
            new HashMap<>();

    public static TipoArbol obtenerTipoArbol(String nombre) {

        if (!tipos.containsKey(nombre)) {

            switch (nombre) {

                case "Pino":

                    tipos.put(
                            "Pino",
                            new TipoArbol(
                                    "Pino",
                                    Color.SADDLEBROWN,
                                    Color.DARKGREEN,
                                    45,
                                    80
                            )
                    );

                    break;

                case "Roble":

                    tipos.put(
                            "Roble",
                            new TipoArbol(
                                    "Roble",
                                    Color.SADDLEBROWN,
                                    Color.FORESTGREEN,
                                    65,
                                    70
                            )
                    );

                    break;

                case "Sauce":

                    tipos.put(
                            "Sauce",
                            new TipoArbol(
                                    "Sauce",
                                    Color.SADDLEBROWN,
                                    Color.OLIVE,
                                    55,
                                    85
                            )
                    );

                    break;

                default:

                    throw new IllegalArgumentException(
                            "Tipo de árbol desconocido: "
                                    + nombre
                    );
            }
        }

        return tipos.get(nombre);
    }

    public static int cantidadTipos() {
        return tipos.size();
    }
}

