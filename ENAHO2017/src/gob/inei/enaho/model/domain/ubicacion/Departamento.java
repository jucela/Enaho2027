package gob.inei.enaho.model.domain.ubicacion;

import gob.inei.enaho.model.domain.comun.Categoria;

/**
 *
 * @author Rdelacruz
 */
public class Departamento 
extends Categoria
{

    public boolean isLima() {
        return this.getCodigo()!=null && this.getCodigo().equals("15");
    }
    
}
