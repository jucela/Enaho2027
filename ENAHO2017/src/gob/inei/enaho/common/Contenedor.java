package gob.inei.enaho.common;

public class Contenedor<C> {
	
	public C objeto;
	
	public Contenedor() {
		this(null);
	}
	
	public Contenedor(C objeto) {
		this.objeto = objeto;
	}

//Para poder usar operador ++ y -- no se usa getters y setters
//	public C getObjeto() {
//		return objeto;
//	}
//
//	public void setObjeto(C objeto) {
//		this.objeto = objeto;
//	}
	
}
