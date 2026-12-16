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
public enum NivelEducativo 
implements CodigoString
{
    UNIVERSITARIO("1"),
    NO_UNIVERSITARIO("2");
    
    private final String cod;
    private NivelEducativo(String cod) {
        this.cod = cod;
    }

    @Override
    public String getCodigo() {
        return cod;
    }   
    
    
}
