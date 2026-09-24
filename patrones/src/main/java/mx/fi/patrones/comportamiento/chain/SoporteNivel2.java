/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.chain;

/**
 *
 * @author jcs
 */
public class SoporteNivel2 extends Soporte {

    @Override
    public void atenderPeticion(String problema) {
        if("hardware".equals(problema)){
            System.out.println("Atenfdio en Nivel2");
        }else{
            sucesor.atenderPeticion(problema);
        }
    }
    
}
