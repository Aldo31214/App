/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mx.fi.patrones.comportamiento.mediador;

/**
 *
 * @author jcs
 */
public interface IMediadorChat {
    void enviaMensaje(String mensaje, Usuario usuario);
    void registrarUsuario(Usuario usuario);
}
