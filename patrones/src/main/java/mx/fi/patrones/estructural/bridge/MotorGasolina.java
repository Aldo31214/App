/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.bridge;

/**
 *
 * @author jcs
 */
public class MotorGasolina implements IMotor {

    @Override
    public void arrancar() {
        System.out.println("Motor a gasolina iniciado..");
    }

    @Override
    public void detener() {
        System.out.println("Motor a gasolina apagado..");
    }
    
}
