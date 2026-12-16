package rmdl.util.tipodato.estructurado.iterable;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

import rmdl.util.base.matematicas.e_fundamentos.logica.clasica.orden1.Predicado1;
import rmdl.util.base.matematicas.e_fundamentos.logica.clasica.orden1.Predicado2;
import rmdl.util.base.matematicas.i_analisis.funciones.Funcion;
import rmdl.util.base.matematicas.i_analisis.funciones.FuncionInt;
import rmdl.util.base.matematicas.i_analisis.funciones.Procedimiento;
import rmdl.util.base.patron.creacional.factory.subclases.StringFactory;
import rmdl.util.base.patron.estructural.decorator.DecoratorObjectBase;
import rmdl.util.base.tipodato.estructurado.iterable.Coleccion;
import rmdl.util.base.tipodato.estructurado.iterable.IterarListener;
import rmdl.util.base.tipodato.estructurado.iterable.ResultadoIteracion;

public class IterableDecorator<E> 
extends DecoratorObjectBase<Iterable<E>>
implements Iterable<E>, Coleccion<E>
{

	public IterableDecorator(Iterable<E> objeto) {
		super(objeto);
	}
	
	//////////////////////////////////////////////////////////
	/////PROGRAMACION FUNCIONAL: filter, map y reduce
	//////////////////////////////////////////////////////
		
	/*	  
	 * python: filter() 
	 * js: find()
	 */
	public final IterableDecorator<E> filtrar(final Predicado1<E> predicado) {
		return new IterableDecorator<E>(new Iterable<E>() {
 			@Override
 			public Iterator<E> iterator() {
 				return new Iterator<E>() {
 					
 					E ultimoNext = null;
 					E next = null;
 					
 					Iterator<E> iterator = getComponente().iterator();
 					
 					@Override
 					public final boolean hasNext() {								
 						calcularNext();
 						return next!=null;
 					}

 					@Override
 					public final E next() {
 						calcularNext();
 						ultimoNext = next;
 						next = null;
 						return ultimoNext;
 					}
 					
 					private void calcularNext() {
 						if(next==null) {				
 							while(iterator.hasNext()) {
 								E e = iterator.next();
 								if(predicado==null || predicado.valorVerdad(e)) {
 									next = e;
 									break;
 								}
 							}
 						}
 					}

					@Override
					public void remove() {
						// TODO Auto-generated method stub
						
					}
 				};
 			}
 		});
	}
		
	/*
	 * mapear
	 * Python y js: map()
	 * Java 8: apply()
	 */
	public final <B> IterableDecorator<B> mapear(final Funcion<E,B> funcion) {
		return new IterableDecorator<B>(new IterableAToBAdapter<E,B>(getComponente()) {

			@Override
			protected B toB(E a) {
				try {
					return funcion.evaluar(a);
				} catch (Exception e) {
					
				}
				return null;
			}
		});
	}
	
	public final Iterable<String> mapearString(Funcion<E,String> funcion) {
		return mapear(funcion);
	}
	
	/*
	 * Python: reduce()
	 */
	public final E reducir(FuncionReduccion<E> funcion) {
		E acumulador = null;
		Iterator<E> it = componente.iterator();
		if(it.hasNext())
			acumulador = it.next();
		if(it.hasNext()) {
			while(it.hasNext()) {
				acumulador = funcion.evaluar(acumulador,it.next());
			}
		}
		else {
			acumulador = funcion.evaluar(acumulador,null);
		}
		return acumulador;
	}
	
	/////////////////////////////////////////////////
	//https://nvie.com/posts/why-every-on-an-empty-list-is-true/
	//https://www.geeksforgeeks.org/what-is-the-difference-between-every-and-some-methods-in-javascript/
	//https://stackoverflow.com/questions/25488148/what-is-the-python-equivalent-of-javascripts-array-prototype-some-every
	
	//python: 	any()
	//js: 		some()	
	public boolean alguno(Predicado1<E> predicado) throws Exception {
		for(E e : componente)
			if(predicado.valorVerdad(e))
				return true;
		return false;
	}
	
	//python: 	all()
	//js: 		every()
	public boolean todos(Predicado1<E> predicado) throws Exception {
		for(E e : componente)
			if(!predicado.valorVerdad(e))
				return false;
		return true;
	}
	/////////////////////////////////////////
	
	//python; 	for .. in 
	//js: 		forEach
	public final void paraCada(Procedimiento<E> procedimiento) throws Exception {
		for(E e : componente)
			procedimiento.ejecutar(e);
	}
	
//	@Override
	public boolean iterar(IterarListener<E> listener) throws Exception {	
		for(E obj : getComponente()) {
			if(listener.onIterar(obj)==ResultadoIteracion.BREAK)
				return false;
		}
		return true;
	}
		
		
	
	//http://stackoverflow.com/questions/205555/the-most-sophisticated-way-for-creating-comma-separated-strings-from-a-collectio
    //http://stackoverflow.com/questions/6622974/convert-string-to-comma-separated-string-in-java
	public final String unir(String separador, StringFactory<E> factory) throws Exception {
//    	Iterable<C> objetos = getIterable();
//    	if(objetos==null)
//    		return null;
        StringBuilder sb = new StringBuilder();
        if(factory==null) {
        	for(E obj : componente) {
	            sb.append(obj.toString());
	            sb.append(separador);
	        }
        }
        else {
        	for(E obj : componente) {
	            sb.append(factory.crearProducto(obj));
	            sb.append(separador);
	        }
        }
        //return sb.length() > 0 ? sb.substring(0, sb.length() - 1): "";//para el caso de una coma
        return sb.length() > 0 ? sb.substring(0, sb.length() - separador.length()): "";
    }
	
	//python: 	String.join()
	//java: 	String.join() es para List<String>
    public final String unir(String separador) throws Exception {
        return unir(separador,null);
    }
	
	public boolean existeInterseccion(List<E> lista) {
		for(E e: this) {
			if(lista.contains(e))
				return true;//existe por lo menos un elemento en común 	
		}
		return false;
	}
	
	public boolean existeElementosRepetidos() {
		List<E> lista = new ArrayList<E>();
		for(E e : componente) {
			if(lista.contains(e)) {
				return true;
			}	
			lista.add(e);
		}
		return false;
	}
	
	public boolean igual(String texto, boolean todosDebenSerIguales, boolean ignorarMayusculasMinusculas, StringFactory<E> factory) throws Exception {
		
		if(todosDebenSerIguales) {
			for(E e : componente) {
				String objetivo = factory!=null ? factory.crearProducto(e) : e.toString();
				if(objetivo==null || !(ignorarMayusculasMinusculas?objetivo.equalsIgnoreCase(texto):objetivo.equals(texto)) )
					return false;
			}
			return true;
		}
		else {
			for(E e : componente) {
				String objetivo = factory!=null ? factory.crearProducto(e) : e.toString();
				if(objetivo==null || (ignorarMayusculasMinusculas?objetivo.equalsIgnoreCase(texto):objetivo.equals(texto)) )
					return true;
			}
			return false;
		}
	}
	
	public boolean contiene(String texto, boolean todosDebenContener, boolean ignorarMayusculasMinusculas, StringFactory<E> factory) throws Exception {
		if(ignorarMayusculasMinusculas)
			texto = texto.toUpperCase();
		if(todosDebenContener) {
			for(E e : componente) {
				String objetivo = factory!=null ? factory.crearProducto(e) : e.toString();
				if(objetivo==null || !(ignorarMayusculasMinusculas?objetivo.toUpperCase():objetivo).contains(texto) )
					return false;
			}
			return true;
		}
		else {
			for(E e : componente) {
				String objetivo = factory!=null ? factory.crearProducto(e) : e.toString();
				if(objetivo!=null && (ignorarMayusculasMinusculas?objetivo.toUpperCase():objetivo).contains(texto) )
					return true;
			}
			return false;
		}		
	}
	
	public boolean contiene(E objeto, Predicado2<E,E> coincidencia) throws Exception {
		return contiene(objeto,false,coincidencia);
	}
	
	public boolean contiene(E objeto, boolean todosDebenContener, Predicado2<E,E> coincidencia) throws Exception {
		if(todosDebenContener) {			
			if(coincidencia==null) {
				for(E e : componente) {
					if(!e.equals(objeto))
						return false;
				}
			}
			else {
				for(E e : componente) {
					if(!coincidencia.valorVerdad(e,objeto))
						return false;
				}
			}			
			return true;
		}
		else {
			if(coincidencia==null) {
				for(E e : componente) {
					if(e.equals(objeto))
						return true;
				}
			}
			else {
				for(E e : componente) {
					if(coincidencia.valorVerdad(e,objeto))
						return true;
				}
			}
			return false;
		}
	}
	
	public final List<E> getDiferencia(List<E> elementos) {
		List<E> lista = new ArrayList<E>();
		List<E> listaExcepto = elementos;
		for(E e : getComponente()) {
			if(!listaExcepto.contains(e)) {
				lista.add(e);
			}
		}
		return lista;
	}	
        
	public List<E> getListaElementosSinRepetir() {
		List<E> elementosSinRepetir = new ArrayList<E>();
		for(E e : componente) {
			if(!elementosSinRepetir.contains(e)) {
				elementosSinRepetir.add(e);
			}			
		}
		return elementosSinRepetir;
	}
			
	public E[] toArray(Class<E> clase) {
		List<E> lista = toList();
		@SuppressWarnings("unchecked")
		E[] a = (E[]) Array.newInstance(clase, lista.size());
		lista.toArray(a);
		return a;
	}

	@Override
	public List<E> toList() {
		List<E> lista = new ArrayList<E>();
		for(E it : componente) {
			lista.add(it);
		}
		return lista;
	}
	
	public boolean isVacio() {
		return !componente.iterator().hasNext();
	}
	
	@Override
	public Iterator<E> iterator() {
		return getComponente().iterator();
	}
	    
	public Iterable<E> getIterableInverso() {
		return new Iterable<E>() {
			@Override
			public Iterator<E> iterator() {
				final Stack<E> pila = new Stack<E>();
				for(E nodo : getComponente()) {
					pila.add(nodo);
				}
				return new Iterator<E>() {
					@Override
					public boolean hasNext() {
						return !pila.isEmpty();
					}

					@Override
					public E next() {
						return pila.pop();
					}

					@Override
					public void remove() {
						// TODO Auto-generated method stub
						
					}
				};
			}
		};
	} 

	public int longitud() {
		int n=0;
		Iterator<E> it = getComponente().iterator();
		while(it.hasNext()) {
			it.next();
			n++;
		}
		return n;
	}

	public List<E> toListPrimerElemento() {
		List<E> lista = new ArrayList<E>(); 
		for(E e : componente) {
			lista.add(e);
			break;
		}
		return lista;
	}

	/*
	public boolean iterarOrdenadoPor(IterarYComparar<E> comp) throws Exception {
		List<E> lista = toList();
		lista.sort(comp);
		return iterar(comp);
	}
	*/

	public int reducirMaxInt(FuncionInt<E> funcion) throws Exception {
		int max = Integer.MIN_VALUE;
		for(E e :componente) {
			int x = funcion.aplicar(e);
			if(max<x)
				max = x;
		}
		return max;
	}
	
	public int reducirMinInt(FuncionInt<E> funcion) throws Exception {
		int max = Integer.MAX_VALUE;
		for(E e :componente) {
			int x = funcion.aplicar(e);
			if(max>x)
				max = x;
		}
		return max;
	}
    
//    public <B> Iterable<B> getIterableAdaptado(final ObjectAdapter<E,B> adaptador) {    	
//    	return new IterableAToBAdapter<E,B>(getObjeto()) {
//			@Override
//			protected B toB(E a) {
//				return adaptador.getObjetivo(a);
//			}
//		};
//    }
        
//    public final Iterable<ElementoDecorator<E>> getIterableElementoDecorator() {
//    	List<ElementoDecorator<E>> lista = new ArrayList<ElementoDecorator<E>>();
//    	int i = 0;
//    	for(E e : getObjeto()) {
//    		lista.add(new ElementoDecorator<E>(e, i++));
//    	}
//    	return lista;
//    }
	
	
    
}
