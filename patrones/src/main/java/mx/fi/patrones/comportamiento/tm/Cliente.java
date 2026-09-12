/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.tm;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        Bebida cafe = new Cafe();
        cafe.preparar();
        
        System.out.println("---------");
        Bebida te = new Te();
        te.preparar();
    }
}
