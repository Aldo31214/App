/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.mediador;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jcs
 */
public class Chat implements IMediadorChat {
    private List<Usuario> usuarios = new ArrayList<>();

    @Override
    public void enviaMensaje(String mensaje, Usuario remitente) {
        usuarios
                .stream()
                .filter(u -> !u.getNombre().equals(remitente.getNombre()))
                .forEach(u -> u.recibir(mensaje));
    }

    @Override
    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        usuario.setMediadorChat(this);
    }
    
    
}
