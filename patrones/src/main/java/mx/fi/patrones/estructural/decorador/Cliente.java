/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.decorador;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        ICafe cafe = new CafeSimple();
        System.out.println(cafe.preparar());
        
        cafe = new AzucarDecorador(cafe);
        System.out.println(cafe.preparar());
        
        cafe = new LecheDecorador(cafe);
        System.out.println(cafe.preparar());
        
        
        System.out.println("Mi cafe: " + (new AzucarDecorador(new CafeSimple())).preparar());
    }
}
