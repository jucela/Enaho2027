package rmdl.util.tipodato.estructurado.iterable;

public interface FuncionReduccion<E> {

	E evaluar(E acumulador, E elemento);

}
