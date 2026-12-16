package util.form.respuesta;

import java.util.List;

import util.form.Contenedor;


public interface GrupoInput {
	
	boolean isRelevante();//relevant
	GrupoInput setRelevancia(boolean relevancia);
	GrupoInput setRelevanciaFija(Boolean relevancia);
	
	GrupoInput setRequeridoInicial(boolean requerido);
	
	GrupoInput limpiar() throws Exception;
	
	boolean contieneValor(String valor) throws Exception;
	
	void onPreValidar() throws Exception;
	boolean onPostGuardar() throws Exception;
	
	void registrarValor(RegistroImpl registro, boolean incluirSubinputs) throws Exception;
	
	void onPadreCambioValor() throws Exception;
	
	GrupoInput agregar(GrupoInput grupo);
	GrupoInput agregar(Input input);
	GrupoInput agregar(String nombreInput, Input1 input) throws Exception;
	
	//Agrega elementos Input a la lista
	void getInputs(List<Input> lista, boolean incluirSubinputs);
	
	//Agrega elementos Input1 a la lista
	void getInputs1(List<Input1> lista, boolean incluirSubinputs);
	
	GrupoInput setContenedor(Contenedor contenedor);
//	void eliminarInput(String nombre);
}
