/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.iterador;

/**
 *
 * @author jcs
 */
public class IteradorNombres implements Iterador {
    private String[] nombres;
    private int idx = 0;

    public IteradorNombres(String[] nombres) {
        this.nombres = nombres;
    }
    
    

    @Override
    public boolean hasNext() {
        return idx < nombres.length;
    }

    @Override
    public String next() {
           return nombres[idx++]; 
    }
    
}
