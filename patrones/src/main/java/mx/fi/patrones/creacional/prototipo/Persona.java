/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.creacional.prototipo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 *
 * @author jcs
 */
@Setter
@Getter
@AllArgsConstructor
@ToString
public class Persona implements Cloneable{
    private String nombre;
    private int edad;
    private Direccion direccion;
    
    
    // clonacion superficial
    /*@Override
    public Persona clone(){
        try {
            return (Persona) super.clone();
        } catch (CloneNotSupportedException ex) {
            throw new RuntimeException();
        }
    }*/
    
    // clonacion profunda
    @Override
    public Persona clone(){
        try {
            Persona clon = (Persona) super.clone();
            clon.direccion = this.direccion.clone();
            
            return clon;
        } catch (CloneNotSupportedException ex) {
            throw new RuntimeException();
        }
    }
}
