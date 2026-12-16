package util.form.respuesta;

/**
 * @author Ramon De La Cruz
 */
public class Valor<C> {
	private String columna;
    private C objeto;
    
    @Override
   	public String toString() {
   		return objeto!=null ? objeto.toString() : null;
   	}
    
    public String getColumna() {
        return columna;
    }

    public void setColumna(String columna) {
        this.columna = columna;
    }

    public C getObjeto() {
        return objeto;
    }

    public void setObjeto(C objeto) {
        this.objeto = objeto;
    }

}
