/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.memento;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        Editor editor = new Editor();
        Historial historial = new Historial();
        
        editor.escribir("Hola mundo");
        historial.guardar(editor.guardar());
        
        editor.escribir("Hola clase IS-II");
        historial.guardar(editor.guardar());
        
        editor.escribir("Hola FI");
        
        System.out.println("texto: " + editor.getTexto());
        
        
        //Restaurar: ctrl+z
        Memento menento = historial.deshacer();
        editor.restaurar(menento);
        
        System.out.println("texto: " + editor.getTexto());
        
        menento = historial.deshacer();
        editor.restaurar(menento);
        
        System.out.println("texto: " + editor.getTexto());
        
    }
}
