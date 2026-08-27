/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.creacional.builder;

import mx.fi.patrones.creacional.fm.FactoryCasaBuilder;
import mx.fi.patrones.creacional.fm.TipoBuilder;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        
        ICasaBuilder builder = FactoryCasaBuilder.getCasaBuilderInstace(TipoBuilder.MODERNO);
        
        Arquitecto arq = new Arquitecto();
        Casa casa = arq.construirCasa(builder);
        
        System.out.println("casa: " + casa);
    }
}
