/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jcs
 */
public class Directorio implements IElemento {
    private String nombre;
    private List<IElemento> children = new ArrayList<>();

    public Directorio(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void mostrar() {
        System.out.println("Directorio: " + nombre);
        
        children.forEach(e -> e.mostrar());
    }
    
    
    public void agregar(IElemento elemento){
        children.add(elemento);
    }
}
