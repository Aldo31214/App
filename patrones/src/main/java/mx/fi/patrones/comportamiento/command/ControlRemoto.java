/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.command;

/**
 *
 * @author jcs
 */
public class ControlRemoto {
    public void presionarBoton(IComando comando){
        comando.ejecutar();
    }
}
