/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.creacional.builder;

/**
 *
 * @author jcs
 */
public class CasaContemporaneaBuilder implements ICasaBuilder {
    private Casa casa = new Casa();
    @Override
    public void construirParedes() {
        casa.setParedes("Cantera");
    }

    @Override
    public void construirTecho() {
        casa.setTecho("Teja");
    }

    @Override
    public void contruirPuertas() {
        casa.setPuertas("Madera");
    }

    @Override
    public Casa getCasa() {
        return casa;
    }
    
}
