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
public class Encuestador 
extends Personal
{        
    private EstadisticasEncuestador estadisticasAnhoPasado;

    public EstadisticasEncuestador getEstadisticasAnhoPasado() {
        return estadisticasAnhoPasado;
    }

    public void setEstadisticasAnhoPasado(EstadisticasEncuestador estadisticasAnhoPasado) {
        this.estadisticasAnhoPasado = estadisticasAnhoPasado;
    }
  
    @Override
    public String getDni() {
        return super.getDni();
    }
    
    @Override
    public String getNombresYApellidos() {
        return super.getNombresYApellidos();
    }
    
    @Override
    public String getNombreCargo() {
        return super.getNombreCargo();
    }
    
    public String getAbreviaturaCargo() {
        return getCargo().getAbreviatura();
    }
  
}
