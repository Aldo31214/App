/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.adapter;

/**
 *
 * @author jcs
 */
public class Celular {
    private IConectorUSB conector;

    public Celular(IConectorUSB conector) {
        this.conector = conector;
    }
    
    public void conectar(){
        int v = conector.conectar12V();
        
        System.out.println("Celular conectado a " + v + "V");
    }
    
}
