package rmdl.util.base.patron.creacional.factory;

import rmdl.util.base.patron.PatronMetodo;
import rmdl.util.base.patron.PM;

/**
* En Spring es FactoryBean
* P: Producto creado
* E: Argumento de entrada del método de fabricación
* @author Ramón De la Cruz Lázaro
*/

//Se puede usar para crear convertidores segun:
//https://stackoverflow.com/questions/12584702/what-design-pattern-is-separating-transform-converters
public interface FactoryMethod1<E,P> {

	@PatronMetodo(PM.FACTORY_METHOD)
    public P crearProducto(E entrada) throws Exception;
    
}