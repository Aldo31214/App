/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.state;

/**
 *
 * @author jcs
 */
public class EstadoStop implements IEstadoResproductor {

    @Override
    public void play(Reproductor reproductor) {
        System.out.println("Comenzando la reproduccion...");
        reproductor.cambiarEstado(new EstadoPlay());
    }

    @Override
    public void pause(Reproductor reproductor) {
        System.out.println("Reproduccion detenida..");
    }

    @Override
    public void stop(Reproductor reproductor) {
        System.out.println("Detenido");
        
    }
    
}
