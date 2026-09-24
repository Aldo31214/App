/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.interprete;

/**
 *
 * @author jcs
 */
public class Resta implements IExpresion {
    private IExpresion izq;
    private IExpresion der;

    public Resta(IExpresion izq, IExpresion der) {
        this.izq = izq;
        this.der = der;
    }

    @Override
    public int interpretar() {
        return izq.interpretar() - der.interpretar();
    }
    
}
