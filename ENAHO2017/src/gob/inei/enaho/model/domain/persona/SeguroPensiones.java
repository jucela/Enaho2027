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
public enum SeguroPensiones 
implements CodigoString
{
    AFP("1"),
    ONP("2"),
    NINGUNO("3");    
    
    private final String cod;
            
    private SeguroPensiones(String cod) {
        this.cod = cod;
    }

    @Override
    public String getCodigo() {
        return cod;
    }
    
    
}
