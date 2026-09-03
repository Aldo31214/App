/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.proxy;

/**
 *
 * @author jcs
 */
public class SrvidorWeb implements IServidor{

    @Override
    public void despachar(String pagina) {
        System.out.println("@@@ depachando pagina web..." + pagina);
    }
    
}
