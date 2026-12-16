package gob.inei.enaho.model.domain.ubicacion;

import gob.inei.enaho.model.domain.comun.Categoria;

/**
 *
 * @author Rdelacruz
 */
public class Provincia 
extends Categoria
{
    private Departamento departamento;   

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }
    
}
