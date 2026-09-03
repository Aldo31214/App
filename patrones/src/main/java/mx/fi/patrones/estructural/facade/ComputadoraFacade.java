/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.facade;

/**
 *
 * @author jcs
 */

public class ComputadoraFacade {
    private CPU cpu;
    private Memoria memoria;
    private Disco disco;
    
    public ComputadoraFacade(){
        this.cpu = new CPU();
        this.memoria = new Memoria();
        this.disco = new Disco();
    }
    
    
    public void encender(){
        cpu.inicir();
        memoria.cargar();
        disco.iniciar();
    }
}
