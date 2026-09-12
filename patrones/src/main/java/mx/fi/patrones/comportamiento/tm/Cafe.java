/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.tm;

/**
 *
 * @author jcs
 */
public class Cafe extends Bebida{

    @Override
    protected void preprarBebida() {
        System.out.println("Preparando Cafe-...");
    }

    @Override
    protected void agregarExtras() {
        System.out.println("Azucar + leche");
    }
    
}
