package util.form;

public interface Seccion<C extends Enum<C>> {
	Cuestionario<C> getCuestionario();
	String getCodigoNombre();
	String getCodigo();
	String getNombre();
	String getEnumName();
}
