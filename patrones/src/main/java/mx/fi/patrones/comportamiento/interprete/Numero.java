/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.interprete;

/**
 *
 * @author jcs
 */
public class Numero implements IExpresion {
    private int valor;

    public Numero(int valor) {
        this.valor = valor;
    }
    
    

    @Override
    public int interpretar() {
        return valor;
    }
    
}
