/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.command;

/**
 *
 * @author jcs
 */
public class EncenderTvComando implements IComando {
    private TV tv;

    public EncenderTvComando(TV tv) {
        this.tv = tv;
    }

    @Override
    public void ejecutar() {
        //Logica compleja...
        tv.encender();
    }
    
}
