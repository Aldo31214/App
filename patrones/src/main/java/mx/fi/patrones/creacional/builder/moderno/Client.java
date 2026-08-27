/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.creacional.builder.moderno;

/**
 *
 * @author jcs
 */
public class Client {
    public static void main(String[] args) {
        Casa casa = new Casa.Builder()
                .techo("madera")
                .paredes("piedra")
                
                .puertas("aliminio")
                .build();
        
        System.out.println("casa: " + casa);
        
        
        Edificio edif = Edificio.builder()
                .color("Rojo")
                .pisos(20)
                .paredes("cristal")
                .build();
        System.out.println("edificio: " + edif);
    }
}
