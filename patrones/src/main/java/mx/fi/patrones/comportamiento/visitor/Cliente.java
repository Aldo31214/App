/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.visitor;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        Producto libro = new Libro("PAtrones de dis", "GoF");
        Computadora compu =new Computadora("Mac", "ARM");
        
        Visitor calImp = new CalcularImpuesto();
        Visitor exp = new ExportarCsv();
        
        libro.aceptar(calImp);
        compu.aceptar(calImp);
        
        libro.aceptar(exp);
        compu.aceptar(exp);
    }
}
