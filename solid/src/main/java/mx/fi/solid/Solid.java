/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.fi.solid;

import mx.fi.solid.oc.IRepore;
import mx.fi.solid.oc.ReporteExcelService;
import mx.fi.solid.oc.ReportePdfService;
import mx.fi.solid.s.UsuarioService;

/**
 *
 * @author jcs
 */
public class Solid {

    public static void main(String[] args) {
        //IRepore reporservice = new ReporteExcelService();
        IRepore reporservice = new ReportePdfService();
        
        UsuarioService usuService = new UsuarioService(reporservice);
        usuService.registrarUsuario("ddd", "erfv");
    }
}
