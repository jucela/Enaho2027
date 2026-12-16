/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package gob.inei.enaho.model.domain.ubicacion;

/**
 *
 * @author Rdelacruz
 */
public class CoordenadaGeografica {
    String latitud;
    String longitud;
    
    public String getLatitudDecimalString() {
        return latitud != null ? latitud.replace('S', '-').replace('N', '+') : "";
    }
    
    public String getLongitudDecimalString() {
        return longitud!=null ? longitud.replace('W', '-').replace('O', '+') : "";
    }    

    public String getLatitud() {
        return latitud;
    }

    public void setLatitud(String latitud) {
        this.latitud = latitud;
    }

    public String getLongitud() {
        return longitud;
    }

    public void setLongitud(String longitud) {
        this.longitud = longitud;
    }    

}
