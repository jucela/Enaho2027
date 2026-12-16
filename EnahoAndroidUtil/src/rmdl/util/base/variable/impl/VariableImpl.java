package rmdl.util.base.variable.impl;

import rmdl.util.base.variable.TipoDato;
import rmdl.util.base.variable.Variable;

public class VariableImpl 
implements Variable
{
	private final String nombre;
	private TipoDato tipoDato;
	
	public VariableImpl(String nombre) {
		this.nombre = nombre;
	}
	
	public String getNombre() {
		return nombre;
	}
	public TipoDato getTipoDato() {
		return tipoDato;
	}
	public VariableImpl setTipoDato(TipoDato tipoDato) {
		this.tipoDato = tipoDato;
		return this;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(nombre);
		if(tipoDato!=null) {
			sb.append(" ").append(tipoDato);
		}
		return sb.toString();
	}

}
