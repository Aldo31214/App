/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.creacional.builder.moderno;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 *
 * @author jcs
 */
@Setter
@Getter
@ToString
public class Casa {
    private String paredes;
    private String techo;
    private String puertas;
    
    private Casa(Builder builder){
        this.paredes = builder.paredes;
        this.techo = builder.techo;
        this.puertas = builder.puertas;
    }
    
    public static class Builder {
        private String paredes;
        private String techo;
        private String puertas; 
        
        public Builder paredes(String paredes){
            this.paredes = paredes;
            return this;
        }
        
        public Builder techo(String techo){
            this.techo = techo;
            return this;
        }
        
        public Builder puertas(String puertas){
            this.puertas = puertas;
            return this;
        }
        
        public Casa build(){
            if(paredes == null){
                throw  new IllegalStateException("No es posible crear casa sin paredes");
            }
            
            return new Casa(this);
        }
        
    }
}
