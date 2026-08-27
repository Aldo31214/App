/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.creacional.builder.moderno;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

/**
 *
 * @author jcs
 */
@Builder
@Getter
@ToString
public class Edificio {
    private String paredes;
    private int pisos;
    private String color;
}
