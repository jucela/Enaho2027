package rmdl.util.base.variable.impl;

import rmdl.util.base.variable.Variable;

public class ValorImpl1<D>
extends ValorImpl2<Variable,D>
{
	
	public ValorImpl1(Variable variable,D dato) {
		super(variable,dato);
	}
	
	public ValorImpl1(String nombreVariable,D dato) {
		super(new VariableImpl(nombreVariable),dato);
	}
			
}
