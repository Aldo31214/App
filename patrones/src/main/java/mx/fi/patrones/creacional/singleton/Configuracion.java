/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.creacional.singleton;

/**
 *
 * @author jcs
 */
public class Configuracion {
    private static Configuracion instancia;// = new Configuracion();
    
    private String idioma = "es";
    
    private Configuracion(){
        
    }
    
    public static Configuracion getIntancia(){
        if(instancia == null){
            instancia = new Configuracion();
        }
        
        return instancia;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }
    
    
    
    
}
