/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.mediador;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author jcs
 */
@Setter
@Getter
//@AllArgsConstructor
public class Usuario {
    private String nombre;
    private IMediadorChat mediadorChat;
    
    public Usuario(String nombre){
        this.nombre = nombre;
    }
    
    public void enviar(String mensaje){
        mediadorChat.enviaMensaje(mensaje, this);
    }
    
    public void recibir(String mensaje){
        System.out.println("@@ " + nombre + " recicbio: " + mensaje);
    }
    
    
}
