/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.creacional.abstracfactory;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        //Win
        pintarGUI(new WinFactory());
        
        //Mac
        pintarGUI(new MacFactory());
        
        //Lnx
        pintarGUI(new LnxFactory());
        
    }
    
    
    public static void pintarGUI(GUIFactory factory ){
        IBoton boton = factory.crearBoton();
        IVentana ventana = factory.crearVentana();
        
        boton.pintar();
        ventana.pintar();
    }
}
