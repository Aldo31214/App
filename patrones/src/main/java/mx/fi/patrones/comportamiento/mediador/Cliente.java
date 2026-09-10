/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.mediador;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        Chat chat = new Chat();
        
        Usuario maria = new Usuario("Maria");
        Usuario juan = new Usuario("Juan");
        Usuario pedro = new Usuario("Pedro");
        
        chat.registrarUsuario(maria);
        chat.registrarUsuario(juan);
        chat.registrarUsuario(pedro);
        
        maria.enviar("Hola a todos...");
        
    }
}
