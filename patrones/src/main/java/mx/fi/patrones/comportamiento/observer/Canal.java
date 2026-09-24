/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.observer;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jcs
 */

public class Canal {
    private List<ISuscriptor> suscriptores = new ArrayList<>();
    
    public Canal(){}
    
    public void suscribir(ISuscriptor suscriptor){
        suscriptores.add(suscriptor);
    }
    
    public void desuscribir(ISuscriptor suscriptor){
        suscriptores.remove(suscriptor);
    }
    
    public void publicar(String mensaje){
        suscriptores.forEach(s -> s.actualizar(mensaje));
    }
}
