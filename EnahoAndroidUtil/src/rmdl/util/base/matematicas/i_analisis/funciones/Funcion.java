package rmdl.util.base.matematicas.i_analisis.funciones;

/**
 * 
 * @author Rdelacruz
 *
 * @param <E> Entrada
 * @param <S> Salida
 */
public interface Funcion<E,S> {
	
	//aplicar o evaluar (evaluar me parece más usado)
	S evaluar(E obj) throws Exception;
}
