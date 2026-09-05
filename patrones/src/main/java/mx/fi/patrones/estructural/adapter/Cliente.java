/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.adapter;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        IConectorCorriente enchefe = new EnchefePared();
        
        TV tv = new TV(enchefe);
        tv.conectar();
        
        //IConectorUSB usbc = new ConectorUsbC();
        IConectorUSB adaptaUsb = new AdaptadorCorriente(enchefe);
        
        Celular cel = new Celular(adaptaUsb);
        
        cel.conectar();
        
        
    }
}
