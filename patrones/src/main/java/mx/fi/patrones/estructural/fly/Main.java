/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.fly;

/**
 *
 * @author jcs
 */
public class Main {
    public static void main(String[] args) {
        
        //TipoArbol tipo = FabricaTipoArbol.getTipoArbolInstance("Pino");
        
        Arbol arbol1 = new Arbol(FabricaTipoArbol.getTipoArbolInstance("Pino"), 10, 20);
        Arbol arbol2 = new Arbol(FabricaTipoArbol.getTipoArbolInstance("Pino"), 20, 50);
        Arbol arbol3 = new Arbol(FabricaTipoArbol.getTipoArbolInstance("Roble"), 50, 70);
        Arbol arbol4 = new Arbol(FabricaTipoArbol.getTipoArbolInstance("Roble"), 35, 80);
        
        arbol1.pintar();
        arbol2.pintar();
        arbol3.pintar();
        arbol4.pintar();
        
        System.out.println("?? arboles cache: " + FabricaTipoArbol.getTiposSize());
        
    }
}
