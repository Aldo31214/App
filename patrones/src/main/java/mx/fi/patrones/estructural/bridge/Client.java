/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.bridge;

/**
 *
 * @author jcs
 */
public class Client {
    public static void main(String[] args) {
        IMotor motorGas = new MotorGasolina();
        IMotor motorEle = new MotorElectrico();
        
        
        Automovil auto = new Automovil(motorEle);
        auto.encender();
        
        
        Moto moto= new Moto(motorGas);
        moto.encender();
    }
}
