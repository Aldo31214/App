/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.proxy;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        IServidor sWeb = ServidorFactory.getServidorWebInstabce();
        
        sWeb.despachar("google.com");
        
        sWeb.despachar("maven.com/lombok");
    }
}
