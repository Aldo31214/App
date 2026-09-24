/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mx.fi.patrones.comportamiento.visitor;

/**
 *
 * @author jcs
 */
public interface Visitor {
    void visitar(Libro libro);
    void visitar(Computadora compu);
}
