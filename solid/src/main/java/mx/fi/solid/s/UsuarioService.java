/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.solid.s;

import mx.fi.solid.oc.IRepore;

/**
 *
 * @author jcs
 */
public class UsuarioService {
    private IRepore reporteService;

    public UsuarioService(IRepore reporteService) {
        this.reporteService = reporteService;
    }
    
    public void registrarUsuario(String nombre, String mail){
        UsuarioRepository.guardarBd();
        EmailService.notificarEmail();
        
        reporteService.genereReporte();
    }
    
}
