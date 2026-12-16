package rmdl.util.tipodato.estructurado.strings;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import rmdl.util.tipodato.estructurado.array.object.ArregloDecorator;
import rmdl.util.tipodato.estructurado.iterable.IterableDecorator;
import rmdl.util.tipodato.estructurado.string.decorator.general.StringContador;
import rmdl.util.tipodato.estructurado.string.decorator.general.StringDecorator;

public class StringsDecorator
extends IterableDecorator<String>
{
	public StringsDecorator(String ... valores) {
		super(new ArregloDecorator<String>(valores));
	}

	public StringsDecorator(Iterable<String> componente) {
		super(componente);
	}

	public final Map<String,Integer> contarOcurrencias() {
		StringContador c = new StringContador();
		c.contar(componente);		
		return c.getFrecuencias();
	}
	
    public String[] filtrarNoVaciosYNoNulos() throws Exception {
//    	if(getComponente().isVacio())
//    		return null;
  		final List<String> valoresFiltrados = new ArrayList<String>();
  		for(String v : getComponente()) {
  			if(!new StringDecorator(v).esVacioONulo() )
      			valoresFiltrados.add(v);
  		}
      	if(valoresFiltrados.isEmpty())
      		return null;
      	else {
      		String [] a = new String[valoresFiltrados.size()];
      		return valoresFiltrados.toArray(a);
      	}
  	}
    
    /*
    @Deprecated //usar StringDecorator
    public boolean contieneOR(String ... valoresOR) {    
    	if(!getComponente().isVacio()) {
	    	List<String> listaCadenas = getComponente().getLista();	    	
	    	for (int i = 0; i < valoresOR.length; i++) {
				if(listaCadenas.contains(valoresOR[i]))
					return true;
			}
    	}    	
    	return false;
    }
    
    @Deprecated //usar StringDecorator
    public boolean contieneSoloOR(String ... valoresOR) {
    	if(!getComponente().isVacio()) {
	    	return contieneSoloOR(getComponente().getLista(),valoresOR);
    	}    	
    	return true;
    }
    
    private static boolean contieneSoloOR(List<String> listaCadenas, String ... valoresOR) {
    	if(listaCadenas!=null) {
    		for (int i = 0; i < valoresOR.length; i++) {
    			if(!listaCadenas.contains(valoresOR[i]))
    				return false;
    		}
    	}    	
    	return true;
    }
    */
    
    /**
     * 
     * @param cadenas 
     * @param valorAND Valor que siempre debe estar (valor obligatorio)
     * @param valoresOR Por lo menos uno de estos valores debe estar (valores opcionales)
     * @return retorna si "cadenas" tiene solo valores: valorObligatorio y valoresOpcionales. Si tuviera otro valor, entonces retorna falso.
     */
    /*
    @Deprecated //usar StringDecorator
    public boolean contieneSoloAND_OR(String valorAND, String ... valoresOR ) {
    	List<String> lista = getListaRemovible();  	
    	
    	if(lista.contains(valorAND)) {
    		lista.remove(valorAND);//para considerar solo los otros valores diferentes a valorAND para el OR
    		
    		if(valoresOR.length>0) {
    			for (int i = 0; i < valoresOR.length; i++) {
    				String v = valoresOR[i];
					if(lista.contains(v))
						lista.remove(v);
				}
    		}    		
    		return lista.isEmpty();
    	}
    	return false;
    }
    */
    
//    public List<String> toListaEnMayusculas() {
//	    List<String> lista = null;    	
//	    String[] arreglo = getObjeto();
//		if(arreglo!=null) {
//			lista = new ArrayList<String>();
//			for(String s : arreglo) {
//				lista.add(s.toUpperCase());
//			}
//		}
//		return lista;
//	}
    
    
  //http://stackoverflow.com/questions/17279519/removing-items-from-list-in-java
  	public boolean contieneYRemover(String valor) {
  	  	//for (Iterator<String> it = getComponente().getLista().listIterator(); it.hasNext(); ) {
  		for (Iterator<String> it = componente.iterator(); it.hasNext(); ) {
  	  	    String v = it.next();
  	  	    if (valor.equals(v)) {    	    	
  	  	        it.remove();
  	  	        return true;
  	  	    }
  	  	}
  	  	return false;
  	}
  	
  	
//	public String[] toArreglo() {
//		List<String> lista = getObjeto();
//		String[] array = new String[lista.size()];
//		lista.toArray(array);
//		return array;
//	}
    
}
