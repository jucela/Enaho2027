package gob.inei.enaho.dnce.components;

@Deprecated
public class TransicionFragmento {
	private int fragmentoOrigen;
	private int fragmentoDestino;
	private boolean bidireccional = false;
	
	public TransicionFragmento(Enum<?> fragmentoOrigen, Enum<?> fragmentoDestino) {
		this.fragmentoOrigen = fragmentoOrigen.ordinal();
		this.fragmentoDestino = fragmentoDestino.ordinal();
		this.bidireccional = false;
	}
	
	public TransicionFragmento setBidireccional() {
		bidireccional = true;
		return this;
	}

	public int getFragmentoOrigen() {
		return fragmentoOrigen;
	}

	public int getFragmentoDestino() {
		return fragmentoDestino;
	}

	public boolean isBidireccional() {
		return bidireccional;
	}	
	
	
}
