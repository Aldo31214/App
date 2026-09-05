/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.bridge;

/**
 *
 * @author jcs
 */

public abstract class Vehiculo {
    protected IMotor motor;

    public Vehiculo(IMotor motor) {
        this.motor = motor;
    }
    
    
    
    public abstract void encender();
}
