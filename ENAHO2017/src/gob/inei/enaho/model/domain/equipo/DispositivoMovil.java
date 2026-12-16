/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package gob.inei.enaho.model.domain.equipo;

/**
 *
 * @author Rdelacruz
 */
public class DispositivoMovil {
    private ModeloDispositivoMovil modelo;
    private String codigoPatrimonial;

    public ModeloDispositivoMovil getModelo() {
        return modelo;
    }

    public void setModelo(ModeloDispositivoMovil modelo) {
        this.modelo = modelo;
    }

    public String getCodigoPatrimonial() {
        return codigoPatrimonial;
    }

    public void setCodigoPatrimonial(String codigoPatrimonial) {
        this.codigoPatrimonial = codigoPatrimonial;
    }
    
    
}
