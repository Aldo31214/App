/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.state;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        Reproductor reproductor = new Reproductor();
        
        reproductor.play();
        reproductor.pause();
        
        reproductor.pause();
        
        reproductor.play();
        reproductor.stop();
    }
}
