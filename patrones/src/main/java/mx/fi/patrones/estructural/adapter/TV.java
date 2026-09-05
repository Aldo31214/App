/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.adapter;

/**
 *
 * @author jcs
 */
public class TV {
    private IConectorCorriente conector;

    public TV(IConectorCorriente conector) {
        this.conector = conector;
    }
    
    public void conectar(){
        int v = conector.conectar120V();
        
        System.err.println("TV coneada a " + v + "V");
    }
    
}
