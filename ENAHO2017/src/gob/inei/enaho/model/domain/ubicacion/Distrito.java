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
public class Distrito 
extends Categoria
{
    private Provincia provincia;
   
    private String nombreCapitalDelDistrito;//BD: NombreCA

    public Provincia getProvincia() {
        return provincia;
    }

    public void setProvincia(Provincia provincia) {
        this.provincia = provincia;
    }

    public String getNombreCapitalDelDistrito() {
        return nombreCapitalDelDistrito;
    }

    public void setNombreCapitalDelDistrito(String nombreCapitalDelDistrito) {
        this.nombreCapitalDelDistrito = nombreCapitalDelDistrito;
    }
}
