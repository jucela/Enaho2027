package rmdl.util.base.patron.estructural.decorator;

//-El Componente es Object, por lo tanto DecoratorObject y C extienden de Object
//-Tienen en comun toString()
public abstract class DecoratorObjectBase<C>
implements DecoratorObject<C>
{	
	protected final C componente;
	
	public DecoratorObjectBase(C componente) {
		this.componente = componente;
	}

	@Override
	public final C getComponente() {
		return componente;
	}

	@Override
	public String toString() {
		return componente!= null? componente.toString() : null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public boolean equals(Object obj) {
		DecoratorObject<C> obj1 = (DecoratorObject<C>) obj;
		return componente.equals(obj1.getComponente());
	}
	
}
