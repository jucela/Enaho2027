package rmdl.util.funcion.string;

import java.util.List;

public class FuncionParseada {
	private String nombre;
	private List<String> argumentos;
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public List<String> getArgumentos() {
		return argumentos;
	}
	public void setArgumentos(List<String> argumentos) {
		this.argumentos = argumentos;
	}
	@Override
	public String toString() {
		return "FuncionParseada [nombre=" + nombre + ", argumentos=" + argumentos + "]";
	}	
}
