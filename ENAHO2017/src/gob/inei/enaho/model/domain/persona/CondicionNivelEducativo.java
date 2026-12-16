/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package gob.inei.enaho.model.domain.persona;

import util.enums.CodigoString;

/**
 *
 * @author rdelacruz
 */
public enum CondicionNivelEducativo
implements CodigoString
{
    EGRESADO("1"),
    BACHILLER("2"),
    TITULADO("3"),
    INCOMPLETO("4");
    
    private final String cod;
    private CondicionNivelEducativo(String cod) {
        this.cod = cod;
    }

    @Override
    public String getCodigo() {
        return cod;
    }
    
    
    
}
