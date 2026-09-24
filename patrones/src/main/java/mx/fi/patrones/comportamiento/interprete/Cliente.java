/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.comportamiento.interprete;

/**
 *
 * @author jcs
 */
public class Cliente {
    public static void main(String[] args) {
        //5+20
        // (50+3) + (60-4)
        
        IExpresion suma = new Suma(new Numero(5), new Numero(20));
        
        IExpresion suma2 = new Suma(
                new Suma(new Numero(30), new Numero(80))
                , new Numero(20));
        
        IExpresion ope3 = new Suma(
                new Suma(new Numero(30), new Numero(80))
                , new Resta(new Numero(30), new Numero(10)));
        
       int resultado = suma.interpretar();
        
        System.out.println("resultad: " + resultado);
        
        System.out.println("resultad2: " + suma2.interpretar());
        
        System.out.println("ope3: " + ope3.interpretar());
    }
}
    