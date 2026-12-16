package rmdl.util.tipodato.estructurado.array.object;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import rmdl.util.base.patron.estructural.decorator.DecoratorObjectBase;
import rmdl.util.base.tipodato.estructurado.iterable.Coleccion;

public class ArregloDecorator<E> 
extends DecoratorObjectBase<E[]>
implements Iterable<E>, Coleccion<E>
{

	public ArregloDecorator(E ... componente) {
		super(componente);
	}
	
	//https://www.techiedelight.com/creating-generic-array-java/
	@SuppressWarnings("unchecked")
	public ArregloDecorator(Class<E> clase, int n) {
		super( (E[]) Array.newInstance(clase, n) );
	}
	
	public boolean isVacio() {
		return componente==null || componente.length==0;
	}
	
	public E[] clonarArreglo(Class<E> clase) {
		@SuppressWarnings("unchecked")
		E[] a = (E[]) Array.newInstance(clase, componente.length);
		for(int i=0;i<componente.length;i++)
			a[i] = componente[i];
		return a;
	}
	
	public final List<E> toList() {
		//Arrays.asList() da una lista invariable. Es decir no acepta add() y addAll()
		return Arrays.asList(componente);
	}
	
	//Nota: Listas creadas con Arrays.asList() no soportan remove()
	//http://stackoverflow.com/questions/2965747/why-i-get-unsupportedoperationexception-when-trying-to-remove-from-the-list
	public final List<E> toListRemovible() {
		return new LinkedList<E>(Arrays.asList(componente));
	}
	
//	public final boolean iterar(IterarListener<E> listener) throws Exception {	
//		for(E obj : componente) {
//			if(listener.onIterar(obj)==ResultadoIteracion.BREAK)
//				return false;
//		}
//		return true;
//	}
	
	public int longitud() {
		return componente.length;
	}
//
//	public E get(int indice) {
//		return componente[indice];
//	}
	
	@Override
	public String toString() {
		return Arrays.toString(componente);
	}
	
	public Iterable<E> getIterableInverso() {
		return new Iterable<E>() {
			@Override
			public Iterator<E> iterator() {				
				return new Iterator<E>() {
					int i=componente.length-1;
					@Override
					public boolean hasNext() {
						return i>=0;
					}

					@Override
					public E next() {
						return componente[i--];
					}
					
					@Override
					public void remove() {
										
					}
				};
			}
		};
	}

	@Override
	public final Iterator<E> iterator() {
		return new Iterator<E>() {
			int i=0;
			int n=componente.length;
			@Override
			public boolean hasNext() {
				return i<n;
			}

			@Override
			public E next() {
				return componente[i++];
			}

			@Override
			public void remove() {
								
			}
		};
	}

}
