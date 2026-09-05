/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.decorador;

/**
 *
 * @author jcs
 */
public abstract class CafeDecorador implements ICafe{
    protected ICafe cafe;
    
    public CafeDecorador(ICafe cafe){
        this.cafe = cafe;
    }
}
