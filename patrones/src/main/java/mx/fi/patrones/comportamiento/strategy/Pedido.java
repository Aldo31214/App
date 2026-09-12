/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.strategy;

/**
 *
 * @author jcs
 */
public class Pedido {
    private IMetodoPago metodoPago;

    public Pedido(IMetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }
    
    public void pagar(double cantidad){
        metodoPago.pagar(cantidad);
    }
}
