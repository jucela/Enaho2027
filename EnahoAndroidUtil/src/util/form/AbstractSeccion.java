package util.form;

public abstract class AbstractSeccion<S extends Enum<S>> {
	
	private String codigo;
	private String nombre;
	private S mEnum;
	
	public S getEnum() {
		return mEnum;
	}

	public void setEnum(S mEnum) {
		this.mEnum = mEnum;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
}
