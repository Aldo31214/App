/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mx.fi.patrones.creacional.builder;

/**
 *
 * @author jcs
 */
public interface ICasaBuilder {
    void construirParedes();
    void construirTecho();
    void contruirPuertas();
    
    Casa getCasa();
}
