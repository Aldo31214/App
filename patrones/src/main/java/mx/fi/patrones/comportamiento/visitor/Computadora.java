/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.visitor;

/**
 *
 * @author jcs
 */
public class Computadora implements Producto {
    private String marca;
    private String arq;

    public Computadora(String marca, String arq) {
        this.marca = marca;
        this.arq = arq;
    }
    
    

    @Override
    public void aceptar(Visitor visitor) {
        visitor.visitar(this);
    }

    @Override
    public String toString() {
        return "Computadora{" + "marca=" + marca + ", arq=" + arq + '}';
    }
    
    
    
}
