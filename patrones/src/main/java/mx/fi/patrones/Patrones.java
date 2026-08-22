/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.fi.patrones;

import mx.fi.patrones.creacional.singleton.Configuracion;

/**
 *
 * @author jcs
 */
public class Patrones {

    public static void main(String[] args) {
        Configuracion cfg = Configuracion.getIntancia();
        Configuracion cfg2 = Configuracion.getIntancia();
        
        System.out.println("idioma: " + cfg.getIdioma());
        
        cfg2.setIdioma("en");
        
        
        System.out.println("idioma: " + cfg.getIdioma());
    }
}
