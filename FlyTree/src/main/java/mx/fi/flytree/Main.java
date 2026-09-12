/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.flytree;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class Main extends Application {

    private static final double ANCHO = 900;
    private static final double ALTO = 550;

    private final Bosque bosque =
            new Bosque();

    private BosqueCanvas canvas;

    private Label informacion;

    @Override
    public void start(Stage stage) {

        // =====================================================
        // CANVAS
        // =====================================================

        canvas = new BosqueCanvas(
                ANCHO,
                ALTO,
                bosque
        );

        // =====================================================
        // CONTROLES
        // =====================================================

        Label labelCantidad =
                new Label("Cantidad:");

        Spinner<Integer> spinner =
                new Spinner<>();

        spinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1,
                        5000,
                        100
                )
        );spinner.setEditable(true);
        

        Button generar =
                new Button("Generar bosque");

        Button limpiar =
                new Button("Limpiar");

        informacion =
                new Label();

        actualizarInformacion();

        // =====================================================
        // EVENTO GENERAR
        // =====================================================

        generar.setOnAction(event -> {

            int cantidad =
                    spinner.getValue();

            bosque.generarBosque(
                    cantidad,
                    ANCHO,
                    ALTO
            );

            canvas.dibujar();

            actualizarInformacion();
        });

        // =====================================================
        // EVENTO LIMPIAR
        // =====================================================

        limpiar.setOnAction(event -> {

            bosque.limpiar();

            canvas.dibujar();

            actualizarInformacion();
        });

        // =====================================================
        // PANEL SUPERIOR
        // =====================================================

        HBox controles =
                new HBox(
                        10,
                        labelCantidad,
                        spinner,
                        generar,
                        limpiar
                );

        controles.setAlignment(
                Pos.CENTER
        );

        controles.setPadding(
                new Insets(10)
        );

        // =====================================================
        // PANEL INFERIOR
        // =====================================================

        HBox estado =
                new HBox(
                        informacion
                );

        estado.setAlignment(
                Pos.CENTER
        );

        estado.setPadding(
                new Insets(10)
        );

        // =====================================================
        // LAYOUT PRINCIPAL
        // =====================================================

        BorderPane root =
                new BorderPane();

        root.setTop(controles);
        root.setCenter(canvas);
        root.setBottom(estado);

        // =====================================================
        // ESCENA
        // =====================================================

        Scene scene =
                new Scene(root);

        stage.setTitle(
                "Patrón Flyweight - Bosque"
        );

        stage.setScene(scene);

        stage.setResizable(false);

        stage.show();
    }

    private void actualizarInformacion() {

        informacion.setText(
                "Árboles: "
                        + bosque.cantidadArboles()
                        + "     |     "
                        + "Flyweights creados: "
                        + FabricaArboles.cantidadTipos()
                        + "     |     "
                        + "Tipos: Pino, Roble, Sauce"
        );
    }

    public static void main(String[] args) {

        launch(args);
    }
}

