package gob.inei.dnce.dao.xml;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * 
 * @author Rdelacruz
 *
 */
public abstract class FiltroXML {

	private List<String> propiedades;
	
	public FiltroXML(String[] propiedades) {//En mayusculas Ejem: new String[]{"CONGLOME"} 	
		this.propiedades = new ArrayList<String>(Arrays.asList(propiedades));
	}
	
	//Propiedad --> Valor
	public abstract boolean filtrar(Map<String,String> valores);

	public List<String> getPropiedades() {
		return propiedades;
	}
}
