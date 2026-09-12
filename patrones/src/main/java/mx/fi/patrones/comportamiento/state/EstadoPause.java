/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.state;

/**
 *
 * @author jcs
 */
public class EstadoPause implements IEstadoResproductor {

    @Override
    public void play(Reproductor reproductor) {
        System.out.println("Countinua reproduccion");
        reproductor.cambiarEstado(new EstadoPlay());
    }

    @Override
    public void pause(Reproductor reproductor) {
        System.out.println("ya esta en apusa");
    }

    @Override
    public void stop(Reproductor reproductor) {
        System.out.println("Detindo");
        reproductor.cambiarEstado(new EstadoStop());
    }
    
}
