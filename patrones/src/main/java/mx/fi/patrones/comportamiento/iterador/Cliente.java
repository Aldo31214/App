/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.iterador;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        String[] nombres = {"Juan", "Maria", "Pedro", "Rosa","Luis"};
        
        ColeccionNombres coleccion = new ColeccionNombres(nombres);
        
       
        String[] frutas = {"maleon", "manzana", "pera"};
        ColeccionNombres frutasColleccion = new ColeccionNombres(frutas);
        
        listarelementos(coleccion);
        listarelementos(frutasColleccion);
        
        
        Juguetero juguetero = new Juguetero();
        juguetero.addJuguete("Muñeco a");
        
    }
    
    
    public static void listarelementos(ColeccionNombres coleccion){
         Iterador<String> iterador = coleccion.getIterador();
        while(iterador.hasNext()){
            String elemento = iterador.next();
            
            System.out.println("@@@ elemento: " + elemento);
        }
    }
}
