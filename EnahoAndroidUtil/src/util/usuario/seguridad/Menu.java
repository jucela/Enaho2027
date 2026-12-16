/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package util.usuario.seguridad;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author Rdelacruz
 * @param <OP>
 */
public class Menu<OP extends Opcion> {
        
    private final List<OP> opciones = new ArrayList<OP>();
    
    public void agregar(OP valor) {
        if(valor!=null)
            opciones.add(valor);
    }
    
    public void agregar(OP[] values) {
        if(values!=null) {            
            //opciones = Arrays.asList(values);
            opciones.addAll(Arrays.asList(values));
        }
    }
        
    public void agregarExcepto(OP[] values, OP opcion) {
        if(values!=null) {
            for(OP op: values) {
                if(op!=opcion) {
                    opciones.add(op);
                }
            }
        }       
    }
    
    public boolean contiene(OP opcion) {        
        return opciones!=null && opciones.contains(opcion);
    }

}
