/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.chain;

/**
 *
 * @author jcs
 */
public abstract class Soporte {
    protected Soporte sucesor;
    
    public void establecerSuicesor(Soporte sucesor){
        this.sucesor = sucesor;
    }
    
    public abstract void atenderPeticion(String problema);
}
