/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.iterador;

/**
 *
 * @author jcs
 */
public class ColeccionNombres {
    private String[] nombres;

    public ColeccionNombres(String[] nombres) {
        this.nombres = nombres;
    }
    
    public Iterador<String> getIterador(){
        return new IteradorNombres(nombres);
    }
    
}
