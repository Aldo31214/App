/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.tm;

/**
 *
 * @author jcs
 */
public abstract class Bebida {
    
    public final void preparar(){
        hervirAgua();
        preprarBebida();
        servir();
        agregarExtras();
    }
    
    private void hervirAgua(){
        System.out.println("Hirviendo Agua");
    }
    
    protected abstract void preprarBebida();
    
    private void servir(){
        System.out.println("Servir bebida");
    }
    
    protected abstract void  agregarExtras();
    
}
