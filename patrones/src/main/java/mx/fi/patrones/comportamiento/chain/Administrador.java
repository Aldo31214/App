/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.chain;

/**
 *
 * @author jcs
 */
public class Administrador extends Soporte {

    @Override
    public void atenderPeticion(String problema) {
        System.out.println("Administradoir resolcio problems: " + problema);
    }
    
}
