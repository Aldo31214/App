/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.decorador;

/**
 *
 * @author jcs
 */
public class LecheDecorador extends CafeDecorador {

    public LecheDecorador(ICafe cafe) {
        super(cafe);
    }

    @Override
    public String preparar() {
        return cafe.preparar() + " + leche";
    }
    
}
