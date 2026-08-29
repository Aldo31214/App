/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.creacional.abstracfactory;

/**
 *
 * @author jcs
 */
public class MacFactory implements GUIFactory {

    @Override
    public IBoton crearBoton() {
        return new BotonMac();
    }

    @Override
    public IVentana crearVentana() {
        return new VentanaMac();
    }
    
}
