package rmdl.util.tipodato.estructurado.iterable;

import java.util.Iterator;

import rmdl.util.patron.estructural.adapter.ObjectAdapter;

public abstract class IterableAToBAdapter<A,B> 
extends ObjectAdapter<Iterable<A>,Iterable<B>>
implements Iterable<B>
{		
	public IterableAToBAdapter(Iterable<A> iterable) {
		super(iterable);
	}

	@Override
	public Iterator<B> iterator() {	 
		return new Iterator<B>() {
			Iterator<A> it = adaptable.iterator();
			
			@Override
			public boolean hasNext() {
				return it.hasNext();
			}

			@Override
			public B next() {
				return toB(it.next());
			}

			@Override
			public void remove() {
				// TODO Auto-generated method stub
				
			}
		};
	}
	
	protected abstract B toB(A a);
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("[");
		for(B b : this) {
			sb.append(b).append(", ");
		}
		if(sb.length()>1) {
			sb.delete(sb.length()-2, sb.length());
		}
		sb.append("]");
		return sb.toString();
	}

}
