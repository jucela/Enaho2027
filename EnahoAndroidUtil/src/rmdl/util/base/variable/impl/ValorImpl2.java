package rmdl.util.base.variable.impl;

import rmdl.util.base.variable.Valor;
import rmdl.util.base.variable.Variable;

public class ValorImpl2<V extends Variable,D> 
implements Valor<D>
{
	private final V variable;
	private final D dato;
	
	public ValorImpl2(V variable,D dato) {
		this.variable = variable;
		this.dato = dato;
	}
			
	public final V getVariable() {
		return variable;
	}

	public final D getDato() {
		return dato;
	}

//	public final boolean isTipoTexto() {
//		return variable!=null && variable.getTipoDato()==TipoDato.TEXTO;
//	}
}
