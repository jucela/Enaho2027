package rmdl.util.base.tipodato.estructurado.iterable;

import java.util.List;

public interface Coleccion<E> 
extends Iterable<E>
{
	List<E> toList();
}
