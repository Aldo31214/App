/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.creacional.builder;

/**
 *
 * @author jcs
 */
public class CasaModernaBuilder implements ICasaBuilder {
    private Casa casa = new Casa();

    @Override
    public void construirParedes() {
        casa.setParedes("Block");
    }

    @Override
    public void construirTecho() {
        casa.setTecho("Teacho concreto");
    }

    @Override
    public void contruirPuertas() {
        casa.setPuertas("Puertas de herreria");
    }

    @Override
    public Casa getCasa() {
        return casa;
    }
    
}
