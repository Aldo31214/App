/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.iterador;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jcs
 */
public class Juguetero {
    private List<String> juguetes = new ArrayList<>();
    
    public void addJuguete(String juguete){
        juguetes.add(juguete);
    }
    
}
