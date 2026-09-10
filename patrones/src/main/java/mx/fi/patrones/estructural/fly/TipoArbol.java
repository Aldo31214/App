/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.fly;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 *
 * @author jcs
 */
@AllArgsConstructor
@Setter
@Getter
@ToString
public class TipoArbol {
    private String tipo;
    private String color;
    private String textura;
    
    public void dibujar(int x, int y){
        System.out.println("@@@ Dibujar arbol (x:y)= " + x + ":" + y + " @@ " + this.toString());
    }
}
