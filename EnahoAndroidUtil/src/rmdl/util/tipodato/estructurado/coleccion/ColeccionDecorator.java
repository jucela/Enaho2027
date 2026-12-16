package rmdl.util.tipodato.estructurado.coleccion;

import java.util.List;

import rmdl.util.base.tipodato.estructurado.iterable.Coleccion;
import rmdl.util.tipodato.estructurado.array.object.ArregloDecorator;
import rmdl.util.tipodato.estructurado.iterable.IterableDecorator;
import rmdl.util.tipodato.estructurado.list.ListDecorator;

public class ColeccionDecorator<E> 
extends IterableDecorator<E>
{

	public ColeccionDecorator(final Iterable<E> iterable) {
		super(new IterableDecorator<E>(iterable));
	}
	
	public ColeccionDecorator(List<E> lista) {
		super(new ListDecorator<E>(lista));
	}

	public ColeccionDecorator(E ... objetos) {
		super(new ArregloDecorator<E>(objetos));
	}
	
	public final List<E> getDiferencia(E ... elementos) {
		return getDiferencia(new ArregloDecorator<E>(elementos).toList());
	}
	
	@Override
	public List<E> toList() {
		return ((Coleccion<E>)componente).toList();
	}
}
