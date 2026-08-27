/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.creacional.fm;

import mx.fi.patrones.creacional.builder.CasaContemporaneaBuilder;
import mx.fi.patrones.creacional.builder.CasaModernaBuilder;
import mx.fi.patrones.creacional.builder.ICasaBuilder;

/**
 *
 * @author jcs
 */
public class FactoryCasaBuilder {
    private FactoryCasaBuilder(){}
    
    public static ICasaBuilder getCasaBuilderInstace(TipoBuilder tipoBuilder){
        if(TipoBuilder.CONTEMPORANEO.equals(tipoBuilder)){
            return new CasaContemporaneaBuilder();
        }
        
        if(TipoBuilder.MODERNO.equals(tipoBuilder)){
            return new CasaModernaBuilder();
        }
        
        throw new IllegalArgumentException("Tipo d eBuilder desconocido....");
    }
}
