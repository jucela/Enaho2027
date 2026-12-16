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
public enum ProblemaSalud {

    A("Gastrointestinal"),
    B("Respiratorio"),
    C("Circulatorio"),
    D("Hormonal o Metabólico"),
    E("Neurológico"),
    F("Genitourinario"),
    G("Intervención quirúrgica"),
    H("Alergias"),
    Z("Otro");

    private final String nombre;
    
    private ProblemaSalud(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

}
