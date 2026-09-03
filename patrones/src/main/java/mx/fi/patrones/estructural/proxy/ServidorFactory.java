/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.proxy;

/**
 *
 * @author jcs
 */
public class ServidorFactory {
    public static IServidor getServidorWebInstabce(){
        return new ProxyWeb(new SrvidorWeb());
    }
}
