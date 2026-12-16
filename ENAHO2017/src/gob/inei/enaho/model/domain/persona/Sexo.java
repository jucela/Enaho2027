/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package gob.inei.enaho.model.domain.persona;

import util.enums.CodigoString;

/**
 * 
 * @author Rdelacruz
 */
public enum Sexo 
implements CodigoString
{
    //La codificacion es segun el capitulo 200 del cuestionario Enaho01
    HOMBRE("1","Hombre"), 
    MUJER("2","Mujer");
    
    private final String codigo;
    private final String nombre;
    
    private Sexo(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }
    
    /*
    public static Sexo get(String codigo) {
        for(Sexo s : Sexo.values()) {
            if(s.getCodigo()==codigo)
                return s;
        }
        return null;
    }*/

    @Override
    public String getCodigo() {
        return codigo;
    }    

    public String getNombre() {
        return nombre;
    }
    
    
}
