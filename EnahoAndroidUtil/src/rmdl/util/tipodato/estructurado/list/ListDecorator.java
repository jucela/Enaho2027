package rmdl.util.tipodato.estructurado.list;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

import rmdl.util.base.patron.estructural.decorator.DecoratorObjectBase;
import rmdl.util.base.tipodato.estructurado.iterable.Coleccion;

public class ListDecorator<E>
extends DecoratorObjectBase<List<E>>
implements Coleccion<E>
{
	public ListDecorator(List<E> componente) {
		super(componente);
	}
	
	public ListDecorator(Iterable<Map<String,E>> mapas, String key, OnIterarMapasListener<E> listener) {
		super(new ArrayList<E>());
		int i=0;
		for(Map<String,E> map : mapas) {
			E val = listener.getElemento(i++,map.get(key));
			if(val!=null)
				componente.add(val);
		}	
	}
	
	public boolean isVacio() {
		return componente.isEmpty();
	}
	
	//https://stackoverflow.com/questions/2102499/iterating-through-a-list-in-reverse-order-in-java
	public Iterable<E> getIterableInverso() {
		return new Iterable<E>() {			
			@Override
			public Iterator<E> iterator() {				
				return new Iterator<E>() {
					ListIterator<E> it = componente.listIterator(componente.size());
					@Override
					public boolean hasNext() {
						return it.hasPrevious();
					}

					@Override
					public E next() {
						return it.previous();
					}

					@Override
					public void remove() {
						// TODO Auto-generated method stub
						
					}
				};
			}
		};
	}
	
	//https://stackoverflow.com/questions/529085/how-to-create-a-generic-array-in-java
	//https://stackoverflow.com/questions/17967340/convert-iterable-to-array
	public E[] toArray(Class<E> clase) {
		//C[] a = new C[lista.size()];
		@SuppressWarnings("unchecked")
		E[] a = (E[]) Array.newInstance(clase, componente.size());
		componente.toArray(a);
		return a;
	}

	@Override
	public Iterator<E> iterator() {
		return componente.iterator();
	}

	@Override
	public List<E> toList() {
		return componente;
	}
	
	public Iterable<E> subIterable(int iDesde, int iHasta) {
		return componente.subList(iDesde, iHasta<=componente.size() ? iHasta : componente.size());
	}

	/*
	public List<E> getListOrdenada(Comparator<E> comp) {
		List<E> lista = new ArrayList<E>(componente);
		lista.sort(comp);
		return lista;
	}
	*/
}
