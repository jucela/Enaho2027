package util;

public class Booleano

{

	private String mensaje;
	private boolean valor;
	private BooleanoListener listener;
	
	public Booleano() {
		this(false);
	}
	
	public Booleano(boolean valor) {
		this.valor = valor;
	}

	public boolean getValor() {
		return valor;
	}

	public void setValor(boolean valor) {
		this.valor = valor;
		if(listener!=null)
			this.listener.onCambioValor(valor);
	}

	public BooleanoListener getListener() {
		return listener;
	}

	public void setListener(BooleanoListener listener) {
		this.listener = listener;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}
	

}
