package rmdl.util.patron.estructural.adapter;

//Nota 1: Adapta a la clase A y todas sus subclases
//Nota 2: Cliente llama a interface T
public class ObjectAdapter<A, T>
implements Adapter<A, T>
//implements T  //agregar en la subclase
{

	protected final A adaptable;
	
	public ObjectAdapter(A adaptable) {
		this.adaptable = adaptable;
	}
	
	@Override
	public String toString() {
		return adaptable!= null? adaptable.toString() : null;
	}

}
