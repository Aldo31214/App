/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.memento;

/**
 *
 * @author jcs
 */
public class Editor {
    private String text;
    
    public Memento guardar(){
        return new Memento(text);
    }
    
    public void restaurar(Memento memento){
        this.text = memento.getTexto();
    }
    
    public void escribir(String texto){
        this.text = texto;
    }
    
    public String getTexto(){
        return this.text;
    }
}
