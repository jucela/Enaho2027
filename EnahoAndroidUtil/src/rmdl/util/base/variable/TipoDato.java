package rmdl.util.base.variable;

public enum TipoDato {
	NUMERICO("N","NUMERICO","NUMERO"),
	TEXTO("T","TEXTO","A","ALFANUMERICO"),	
	BOOLEANO("B","BOOLEAN","BOOLEANO"),
	FECHA_HORA("FH"),
	FECHA("F"),
	HORA("H"),
	;
	
	private final String[] simbolos;
	
	private TipoDato(String ... simbolos) {
		this.simbolos = simbolos;
	}
	
	public String getSimbolo() {
		return simbolos[0];
	}

	public static TipoDato get(String simbolo)  {
		if(simbolo!=null) {
			simbolo = simbolo.toUpperCase();
			for(TipoDato t : TipoDato.values()) {
				for(String s : t.simbolos) {
					if(s.equals(simbolo))
						return t;
				}
			}
		}
		return null;
	}
}
