/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.composite;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        
        Directorio root = new Directorio("c:/");
        
        Directorio docs = new Directorio("Mis Docs");
        Directorio down = new Directorio("Descarags");
        
        Archivo temp = new Archivo("temp.txt");
        Archivo tareas = new Archivo("tareas.doc");
        
        Directorio series = new Directorio("series");
        Archivo video = new Archivo("pelicula.mp4");
        
        
        root.agregar(temp);
        root.agregar(docs);
        root.agregar(down);

        docs.agregar(tareas);
        down.agregar(video);
        down.agregar(series);
        
        
        //root.mostrar();
        
        down.mostrar();
        
    }
}
