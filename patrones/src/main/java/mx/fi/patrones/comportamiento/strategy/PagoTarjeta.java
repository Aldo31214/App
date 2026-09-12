/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.strategy;

/**
 *
 * @author jcs
 */
public class PagoTarjeta implements IMetodoPago {

    @Override
    public void pagar(double cantidad) {
        System.out.println("@@@ Pagando $" +  cantidad + " con tarjeta...");
    }
    
}
