/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package gob.inei.enaho.model.domain.ubicacion;


/**
1 – Ciudad
2 – Resto Urbano
3 – Rural
 */
public enum AreaGeografica {
    URBANO("1","URBANO"),//Ciudad
    RESTO_URBANO("2","RESTO URBANO"),
    RURAL("3","RURAL");
    
    private final String codigo;
    private final String nombre;
    
    private AreaGeografica(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }
    
    public static AreaGeografica findByCodigo(String codigo) {
        for(AreaGeografica e : values()) {
            if(e.codigo.equals(codigo))
                return e;
        }
        return null;
    }

    public String getNombre() {
        return nombre;
    }

	
    
}
