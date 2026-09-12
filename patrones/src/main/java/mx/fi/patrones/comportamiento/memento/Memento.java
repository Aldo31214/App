/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.memento;

import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author jcs
 */
@Setter
@Getter
public class Memento {
    private String texto;

    public Memento(String texto) {
        this.texto = texto;
    }
    
    
}
