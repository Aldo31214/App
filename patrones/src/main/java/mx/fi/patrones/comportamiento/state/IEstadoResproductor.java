/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mx.fi.patrones.comportamiento.state;

/**
 *
 * @author jcs
 */
public interface IEstadoResproductor {
    void play(Reproductor reproductor);
    void pause(Reproductor reproductor);
    void stop(Reproductor reproductor);
    
}
