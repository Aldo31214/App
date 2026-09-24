/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.visitor;

/**
 *
 * @author jcs
 */
public class ExportarCsv implements Visitor {

    @Override
    public void visitar(Libro libro) {
        System.out.println(libro.toString());
    }

    @Override
    public void visitar(Computadora compu) {
        System.out.println(compu.toString());
    }
    
}
