/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.state;

/**
 *
 * @author jcs
 */
public class Reproductor {
    private IEstadoResproductor estado;
    
    public Reproductor(){
        estado = new EstadoStop();
    }
    
    public void play(){
        estado.play(this);
    }
    
    public void stop(){
        estado.stop(this);
    }
    
    public void pause(){
        estado.pause(this);
    }
    
    public void cambiarEstado(IEstadoResproductor estado){
        this.estado = estado;
    }
    
}
