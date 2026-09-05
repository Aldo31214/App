/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.adapter;

/**
 *
 * @author jcs
 */
public class ConectorUsbC implements IConectorUSB {

    @Override
    public int conectar12V() {
        System.out.println("conector usb Generendo 12V");
        return 12;
    }
    
}
