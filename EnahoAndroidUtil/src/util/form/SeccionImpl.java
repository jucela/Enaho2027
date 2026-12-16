package util.form;

public class SeccionImpl<S extends Enum<S>, C extends Enum<C>> 
extends AbstractSeccion<S> 
implements Seccion<C>
{
	private CuestionarioImpl<C> cuestionario;	

	public CuestionarioImpl<C> getCuestionario() {
		return cuestionario;
	}

	public void setCuestionario(CuestionarioImpl<C> cuestionario) {
		this.cuestionario = cuestionario;
	}

	@Override
	public String getEnumName() {
		return getEnum().name();
	}

	@Override
	public String getCodigoNombre() {
		return getCodigo()+". "+getNombre();
	}
		
	
}
