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
public enum TallaRopa {
    XS,
    S,
    M,
    L,
    XL,
    XXL,
    XXXL;
    
    /*
    public static TallaRopa[] getValoresComunes() {
        return new TallaRopa[]{S,M,L,XL};
    }*/

    /*
    public static TallaRopa get(String literal) {
        if(!StringUtil.esVacioONulo(literal))
            return TallaRopa.valueOf(literal);
        return null;
    }
    */
}
