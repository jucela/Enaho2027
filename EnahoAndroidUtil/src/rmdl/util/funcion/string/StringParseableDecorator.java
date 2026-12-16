package rmdl.util.funcion.string;

import java.util.List;

import rmdl.util.base.matematicas.e_fundamentos.logica.clasica.orden1.Predicado1;
import rmdl.util.base.matematicas.i_analisis.funciones.Funcion;
import rmdl.util.base.patron.estructural.decorator.DecoratorObjectBase;
import rmdl.util.tipodato.estructurado.coleccion.ColeccionDecorator;
import rmdl.util.tipodato.estructurado.string.decorator.general.StringDecorator;

public class StringParseableDecorator
extends DecoratorObjectBase<String>
{
	
	private static final String INICIO_VARIABLE = "${";
	private static final String FIN_VARIABLE = "}";
	
	public StringParseableDecorator(String componente) {
		super(componente);
	}
	
	public ExpresionConVariablesParseada parsearExpresionConVariables() {
		ExpresionConVariablesParseada e = new ExpresionConVariablesParseada(componente);
		List<String> lista = e.getVariables();		
		int t=0;
		while(t<componente.length()) {
			int i = componente.indexOf(INICIO_VARIABLE,t);
			if(i<0)
				break;
			
			int j = componente.indexOf(FIN_VARIABLE,i);			
			//String variable = new String();
			String variable = componente.substring(i+INICIO_VARIABLE.length(),j);
			t = j+1;
			
			if(!lista.contains(variable))
				lista.add(variable);			
		}
		return e;
	}
	
	public ExpresionConVariablesParseada parsearExpresionConLetras() {
		ExpresionConVariablesParseada e = new ExpresionConLetrasParseada(componente);
		List<String> lista = e.getVariables();		
		int t=0;
		while(t<componente.length()) {
			char c = componente.charAt(t++);
			if(Character.isLetter(c)) {
				String s = c+"";
				if(!lista.contains(s))
					lista.add(s);		
			}
		}
		return e;
	}
	
	public FuncionParseada parsearFuncion() {
		int i1 = componente.indexOf("(");
		FuncionParseada f = new FuncionParseada();
		if(i1<0) {
			f.setNombre(componente);
		}
		else {
			int i2 = componente.indexOf(")");		
			f.setNombre(componente.substring(0,i1));
			String argumentos = componente.substring(i1+1,i2);
			f.setArgumentos( new ColeccionDecorator<String>(argumentos.split(","))
					.mapear(new Funcion<String, String>() {
						@Override
						public String evaluar(String obj) throws Exception {
							if((obj.startsWith("\"") && obj.endsWith("\"")) || (obj.startsWith("'") && obj.endsWith("'"))) {
								return obj.substring(1,obj.length()-1);
							}
							else {
								return obj;
							}
						}
					})
					.toList() );
		}
		return f;
	}

	public List<FuncionParseada> parsearFunciones() {		
		String separador;
		if(componente.contains(";"))
			separador = ";";
		else {			
			separador = ",";
		}
		
		String s[] = new StringDecorator(componente).separarExcluyendoSeparadoresEntreParentesis(separador);
		return new ColeccionDecorator<String>(s)
		.mapear(new Funcion<String,FuncionParseada>() {
			@Override
			public FuncionParseada evaluar(String obj) throws Exception {				
				return new StringParseableDecorator(obj).parsearFuncion();
			}
		})
		.filtrar(new Predicado1<FuncionParseada>() {			
			@Override
			public boolean valorVerdad(FuncionParseada obj) {				
				return obj!=null;
			}
		})
		.toList();
	}



}
