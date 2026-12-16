package rmdl.util.funcion.string;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import rmdl.util.base.matematicas.i_analisis.funciones.FuncionException;
import rmdl.util.base.patron.creacional.factory.subclases.StringFactory;
import rmdl.util.base.variable.Valor;
import rmdl.util.base.variable.impl.ValorImpl1;
import rmdl.util.tipodato.estructurado.strings.StringsDecorator;

public class ExpresionConVariablesParseada {
	private final String expresion;	
	private final List<String> variables;
	
	public ExpresionConVariablesParseada(String expresion) {
		this.expresion = expresion;
		this.variables = new ArrayList<String>();
	}

	public List<String> getVariables() {
		return variables;
	}

	public String evaluar(Map<String, String> valores) throws FuncionException {
		List<Valor<String>> lista = new ArrayList<Valor<String>>();
		for(String var : getVariables()) {
			if(!valores.containsKey(var))
				throw new FuncionException("Valor no encontrado para variable "+var+" en \n"+expresion);
			ValorImpl1<String> v = new ValorImpl1<String>(var,valores.get(var));
			lista.add(v);
		}
		return evaluarPrivado(lista);
	}
	
	public String evaluar(Iterable<String> valores) throws FuncionException {		
		List<Valor<String>> lista = new ArrayList<Valor<String>>();
		Iterator<String> itValores = valores.iterator();
		for(String var : getVariables()) {
			if(!itValores.hasNext())
				throw new FuncionException("Valor no encontrado para variable "+var+" en \n"+expresion);
			ValorImpl1<String> v = new ValorImpl1<String>(var,itValores.next());
			lista.add(v);
		}
		return evaluarPrivado(lista);
	}
	
	public final String evaluar(String ... valores) throws FuncionException {		
		return evaluar(Arrays.asList(valores));
	}
	
	protected String variableToString(String variable) {
		return "${"+variable+"}";
	}
	
	private final String evaluarPrivado(Iterable<Valor<String>> valores) throws FuncionException {
		String s = expresion;
		for(Valor<String> v : valores) {
			String variable = variableToString(v.getVariable().getNombre());
			String valor = v.getDato();
			if(valor==null)
				throw new FuncionException("Valor de "+variable+" es nulo");
			//reemplaza todos los valores
			s = s.replace(variable,valor);
		}
		return s;
	}
	
	@Override
	public String toString() {		
		String vars = null;
		try {
			vars = new StringsDecorator(getVariables()).unir(",", new StringFactory<String>() {
				@Override
				public String crearProducto(String obj) {
					return obj;
				}
			});
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "("+vars+")="+expresion;
		//return nombre+"("+vars+")="+expresion;
	}
}
