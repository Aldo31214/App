/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.chain;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        Soporte nivel1 = new SoporteNivel1();
        Soporte nivel2 = new SoporteNivel2();
        Soporte admin = new Administrador();
        
        nivel1.establecerSuicesor(nivel2);
        nivel2.establecerSuicesor(admin);
        
        
        nivel1.atenderPeticion("contraseña");
        nivel1.atenderPeticion("hardware");
        nivel1.atenderPeticion("instalar programa");
        
    }
}
