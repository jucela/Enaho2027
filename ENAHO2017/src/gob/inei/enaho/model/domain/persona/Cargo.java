/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package gob.inei.enaho.model.domain.persona;

/**
 *
 * @author Rdelacruz
 */
public class Cargo {
    private String codigo;
    private String nombre;
    private String abreviatura;
    
    
    public boolean isEncuestador() {
        return codigo!=null && codigo.equals("04");
    }
    
    
    public boolean isSupervisorLocal() {
        return codigo!=null && codigo.equals("03");
    }

    public boolean isCoordinador() {
        return codigo!=null && codigo.equals("02");
    }

    public boolean isSupervisorNacional() {
        return codigo!=null && codigo.equals("01");
    }
    
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

   

    
    
    
}
