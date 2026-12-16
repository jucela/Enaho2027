package rmdl.util.base.tipodato.estructurado.iterable;

public interface IterarListener<C> {
	ResultadoIteracion onIterar(C obj) throws Exception;
}
