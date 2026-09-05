/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.adapter;

/**
 *
 * @author jcs
 */
public class AdaptadorCorriente implements IConectorUSB {
    private IConectorCorriente conector;

    public AdaptadorCorriente(IConectorCorriente conector) {
        this.conector = conector;
    }

    @Override
    public int conectar12V() {
        int v120 = conector.conectar120V();
        
        //transformacion o adaptacion
        return (v120/10);
    }
    
}
