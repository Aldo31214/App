/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.state;

/**
 *
 * @author jcs
 */
public class EstadoPlay implements IEstadoResproductor {

    @Override
    public void play(Reproductor reproductor) {
        System.out.println("Ya esta reproducioen...");
    }

    @Override
    public void pause(Reproductor reproductor) {
        System.out.println("Pausando..");
        reproductor.cambiarEstado(new EstadoPause());
    }

    @Override
    public void stop(Reproductor reproductor) {
        System.out.println("Deteniendo reproduccion");
        reproductor.cambiarEstado(new EstadoStop());
    }
    
}
