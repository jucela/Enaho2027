package gob.inei.enaho.model.domain.ubicacion;


/**
 *
 * @author Rdelacruz
 */
public class ViviendaMarco 
extends AbstractVivienda
{   
    private Vivienda viviendaCampo;
    private Boolean activo;
    
    public Vivienda getViviendaCampo() {
        return viviendaCampo;
    }

    public void setViviendaCampo(Vivienda viviendaCampo) {
        this.viviendaCampo = viviendaCampo;
    }

	public Boolean getActivo() {
		return activo;
	}

	public void setActivo(Boolean activo) {
		this.activo = activo;
	}    
}
