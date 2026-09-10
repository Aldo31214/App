/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.iterador;

/**
 *
 * @author jcs
 */
public interface Iterador<T> {
    boolean hasNext();
    T next();
}
