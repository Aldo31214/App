/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.chain;

/**
 *
 * @author jcs
 */
public class SoporteNivel1 extends Soporte {

    @Override
    public void atenderPeticion(String problema) {
        if(problema.equals("contraseña")){
            System.out.println("Problema de contrasela atendido pr Nivel1");
        }else{
            sucesor.atenderPeticion(problema);
        }
    }
    
}
