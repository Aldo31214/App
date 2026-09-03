/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.proxy;

/**
 *
 * @author jcs
 */

public class ProxyWeb implements IServidor {
    private IServidor sWeb;
    
    private String blackList = "maven.com";
    
    public ProxyWeb(IServidor sWeb){
        this.sWeb = sWeb;
    }

    @Override
    public void despachar(String req) {
        if(req.contains(blackList)){
            System.out.println("@@@ Solicitud rechazada. dominio no permitido: " + req);
            return;
        }
        
        sWeb.despachar(req);
    }
    
}
