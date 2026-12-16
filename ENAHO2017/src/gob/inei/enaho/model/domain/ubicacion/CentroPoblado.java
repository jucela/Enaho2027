/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package gob.inei.enaho.model.domain.ubicacion;

import gob.inei.enaho.model.domain.comun.Categoria;

/**
 *
 * @author Rdelacruz
 */
public class CentroPoblado 
extends Categoria
{
    private Integer nViviendasSeleccionadas;

    public Integer getnViviendasSeleccionadas() {
        return nViviendasSeleccionadas;
    }

    public void setnViviendasSeleccionadas(Integer nViviendasSeleccionadas) {
        this.nViviendasSeleccionadas = nViviendasSeleccionadas;
    }
    
    
}
