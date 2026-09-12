/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.strategy;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        // definir criterios de seleccion
        IMetodoPago pagoTarj = new PagoTarjeta();
        IMetodoPago paypal = new PagoPayPal();
        
        Pedido pedido = new Pedido(paypal);
        pedido.pagar(2000);
    }
}
