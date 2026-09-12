/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.memento;

import java.util.Stack;

/**
 *
 * @author jcs
 */
public class Historial {
    private final Stack<Memento> mementos = new Stack<>();
    
    public void guardar(Memento mento){
        mementos.push(mento);
    }
    
    public Memento deshacer(){
        if(mementos.isEmpty()){
            return null;
        }
        
        return mementos.pop();
    }
}
