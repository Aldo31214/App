/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.bridge;

/**
 *
 * @author jcs
 */

public class Automovil extends Vehiculo {
    
    public Automovil(IMotor motor){
        super(motor);
    }
   
    @Override
    public void encender() {
        System.out.println("Encendiendo auto...");
        motor.arrancar();
        
        //TODO...
    }
    
}
