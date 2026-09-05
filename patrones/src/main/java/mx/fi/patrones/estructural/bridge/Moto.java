/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.bridge;

/**
 *
 * @author jcs
 */
public class Moto extends Vehiculo {

    public Moto(IMotor motor) {
        super(motor);
    }

    @Override
    public void encender() {
        System.out.println("Encediendo moto..");
        motor.arrancar();
    }
    
}
