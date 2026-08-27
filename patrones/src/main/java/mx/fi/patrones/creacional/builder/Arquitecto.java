/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.creacional.builder;

/**
 *
 * @author jcs
 */
public class Arquitecto {
    public Casa construirCasa(ICasaBuilder builder){
        builder.construirParedes();
        builder.construirTecho();
        builder.contruirPuertas();
        
        return builder.getCasa();
    }
}
