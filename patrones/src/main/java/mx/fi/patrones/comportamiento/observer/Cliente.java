/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.observer;

/**
 *
 * @author jcs
 */
public class Cliente {
   
   
    public static void main(String[] args) {
         Canal canal = new Canal();
    
        Usuario juan = new Usuario("Juan");
        Usuario maria = new Usuario("Maria");


       canal.suscribir(juan);
       canal.suscribir(maria);

       canal.publicar("Nuevo video disponible...!!");
    }
   
    
}
