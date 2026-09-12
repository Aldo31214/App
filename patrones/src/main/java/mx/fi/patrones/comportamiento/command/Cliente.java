/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.command;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        TV tv = new TV();
        
        IComando encenderCmd = new EncenderTvComando(tv);
        IComando apagarCmd = new ApagarTvComando(tv);
        
        ControlRemoto control = new ControlRemoto();
        
        control.presionarBoton(encenderCmd);
        control.presionarBoton(apagarCmd);
    }
}
