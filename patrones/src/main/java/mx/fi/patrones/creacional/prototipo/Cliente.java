/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.creacional.prototipo;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        Direccion direccion = Direccion.builder()
                .calle("Morelos")
                .numero(200).build();
        
        Persona juan = new Persona("Juan Lopez", 20, direccion);
        
        System.out.println("Datos Juan: " + juan);
        
        Persona maria = juan.clone();
        System.out.println("Datos maria clone: " + maria);
        
        maria.setNombre("Maria Perez");
        maria.setEdad(19);
        
        System.out.println("Datos maria: " + maria);
        System.out.println("Datos Juan: " + juan);
        
        maria.getDireccion().setCalle("M. Hidalgo");
        
        System.out.println("Datos maria: " + maria);
        System.out.println("Datos Juan: " + juan);
        
    }
}
