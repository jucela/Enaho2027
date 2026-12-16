package gob.inei.enaho.fragment.supervisor;

import java.util.ArrayList;
import java.util.List;

import gob.inei.enaho.model.entity.DiccionarioSeccion;

public class Hogar0bFragment1_enaho01 
extends Hogar0bFragment {

	@Override
	protected List<DiccionarioSeccion> findSeccionesParaObservacionEntrevistasNivel1() {
		List<DiccionarioSeccion> lista = new ArrayList<DiccionarioSeccion>();
		lista.add(diccionarioService.findDiccionarioSeccionById("1"));
		return lista;
	}
	
}
