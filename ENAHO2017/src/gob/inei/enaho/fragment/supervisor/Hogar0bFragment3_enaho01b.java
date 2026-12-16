package gob.inei.enaho.fragment.supervisor;

import java.util.ArrayList;
import java.util.List;

import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.model.entity.DiccionarioSeccion;
import util.form.respuesta.listener.OnCambioValor1Listener;

public class Hogar0bFragment3_enaho01b 
extends Hogar0bFragment {

	@Override
	protected List<DiccionarioSeccion> findSeccionesParaObservacionEntrevistasNivel1() {
		List<DiccionarioSeccion> lista = new ArrayList<DiccionarioSeccion>();
		lista.add(diccionarioService.findDiccionarioSeccionById("3"));
		return lista;
	}
	
	protected void inicializarSiDebeMostrarse() {		
		spnPersonas01B1 = EnahoUtil.getSpinnerField(getActivity(), altoComponente,500);
		inPersonas01B1 = new SpinnerFieldInput(spnPersonas01B1);
		inPersonas01B1.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "OBS_I1B1", "0", valor);
			}
		});
		
		spnPersonas01B2 = EnahoUtil.getSpinnerField(getActivity(), altoComponente,500);
		inPersonas01B2 = new SpinnerFieldInput(spnPersonas01B2);
		inPersonas01B2.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "OBS_I1B2", "0", valor);
			}
		});		
	}
	
}
