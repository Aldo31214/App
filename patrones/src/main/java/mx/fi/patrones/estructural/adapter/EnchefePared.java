/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.adapter;

/**
 *
 * @author jcs
 */
public class EnchefePared implements IConectorCorriente {

    @Override
    public int conectar120V() {
        System.out.println("Geneando corriente a 120V");
        //TODO: logica de gen de voltaje
        return 120;
    }
    
}
