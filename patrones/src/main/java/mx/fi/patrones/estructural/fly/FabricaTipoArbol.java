/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.fi.patrones.estructural.fly;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author jcs
 */
public class FabricaTipoArbol {
    private static Map<String, TipoArbol> tipos = new HashMap<>();
    
    public static TipoArbol getTipoArbolInstance(String tipo){
        if(!tipos.containsKey(tipo)){
            System.out.println("@@@ creando arbol tipo: " + tipo);
            
            switch(tipo){
                case "Pino": tipos.put(tipo, new TipoArbol(tipo, "verde", "lisa"));
                        break;
                case "Roble": tipos.put(tipo, new TipoArbol(tipo, "cafe", "rugosa"));
                        break;
                default:
                    throw new IllegalArgumentException("Tipo de arbol desconocido: " + tipo);
            }
        }
        
        return tipos.get(tipo);
    }
    
    public static int getTiposSize(){
        return tipos.size();
    }
}
