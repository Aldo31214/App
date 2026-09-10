/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.fly;

import lombok.AllArgsConstructor;

/**
 *
 * @author jcs
 */
@AllArgsConstructor
public class Arbol {
    private TipoArbol tipoArbol;
    private int x;
    private int y;
    
    public void pintar(){
        tipoArbol.dibujar(x, y);
    }
}
