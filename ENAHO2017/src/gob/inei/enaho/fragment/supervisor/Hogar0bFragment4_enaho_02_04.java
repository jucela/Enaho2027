package gob.inei.enaho.fragment.supervisor;

import java.util.ArrayList;
import java.util.List;

import android.support.v4.app.FragmentManager;
import android.view.View;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponent;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.fragment.supervisor.dialog.ObservacionPersonasDialog;
import gob.inei.enaho.fragment.supervisor.dialog.PadreDeDialogoEditarPersonas;
import gob.inei.enaho.model.entity.DiccionarioSeccion;
import util.form.respuesta.listener.OnCambioValor1Listener;

public class Hogar0bFragment4_enaho_02_04 
extends Hogar0bFragment 
implements PadreDeDialogoEditarPersonas
{

	@Override
	protected List<DiccionarioSeccion> findSeccionesParaObservacionEntrevistasNivel1() {
		List<DiccionarioSeccion> lista = new ArrayList<DiccionarioSeccion>();
		lista.add(diccionarioService.findDiccionarioSeccionById("4"));
		lista.add(diccionarioService.findDiccionarioSeccionById("5"));
		return lista;
	}
	
	protected void inicializarSiDebeMostrarse() {				
		spnPersonas02 = EnahoUtil.getSpinnerField(getActivity(), altoComponente,500);
		inPersonas02 = new SpinnerFieldInput(spnPersonas02);
		inPersonas02.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "OBS_I02", "0", valor);
			}
		});
		
		spnPersonas04 = EnahoUtil.getSpinnerField(getActivity(), altoComponente,500);
		inPersonas04 = new SpinnerFieldInput(spnPersonas04);
		inPersonas04.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "OBS_I04", "0", valor);
			}
		});
		
		
		btnNuevaPersona = new ButtonComponent(getActivity());
		btnNuevaPersona.setSize(200, altoComponente);
		btnNuevaPersona.setText("Nueva Persona");
		btnNuevaPersona.setOnClickListener(new View.OnClickListener() {		
			@Override
			public void onClick(View v) {	
				try {
					getInputPersonas().setValor("");
				} catch (Exception e) {
					manejarExcepcion(e);
				}
				ObservacionPersonasDialog dialogo = new ObservacionPersonasDialog();					
				dialogo.setParent(Hogar0bFragment4_enaho_02_04.this);
				dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
				FragmentManager fm =  getFragmentManager();
				dialogo.show(fm, "dialogTag");
			}
		});
		btnEditarPersona = new ButtonComponent(getActivity());
		btnEditarPersona.setSize(200, altoComponente);
		btnEditarPersona.setText("Editar Persona");
		btnEditarPersona.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {	
				try {
					if(getInputPersonas().isVacio()) {
						getCuestionarioContext().mostrarMensaje("Debe seleccionar una persona");
					}
					else {
						ObservacionPersonasDialog dialogo = new ObservacionPersonasDialog();					
						dialogo.setParent(Hogar0bFragment4_enaho_02_04.this);
						dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
						FragmentManager fm =  getFragmentManager();
						dialogo.show(fm, "dialogTag");
					}
				} catch (Exception e) {
					manejarExcepcion(e);
				}
			}
		});
		
		spnPersonas = EnahoUtil.getSpinnerField(getActivity(), altoComponente,500);
		inPersonas = new SpinnerFieldInput(spnPersonas);
		inPersonas.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {				
				final String p201 = valor;				
				gridCapitulos.setValueUnoOTodos(null, "0", new OnSetValue() {			
					@Override
					public String getValue(Pregunta it) throws Exception {						
						boolean tieneItems = supervisionService.tienenItemsByPersonaYSeccionSuperior(hogar, p201, it.getCodigo());
						if(tieneItems) {
							return "1";
						}						
						return null;
					}

					@Override
					public String getEspecifique(Pregunta p) {
						return null;
					}
				});				
				String c = hogar.getVivienda().getConglomerado().getCodigo();
				String v = hogar.getVivienda().getCodigo();
				String h = hogar.getCodigoString();
				Preferencias.setSupervisionPersonaElegida(getActivity(), c, v, h, p201);
			}
		});
	}

	@Override
	public SpinnerFieldInput getInputPersonas() {
		return inPersonas;
	}

	@Override
	public void onDespuesActualizarComboPersonas(String p201) throws Exception {
		
	}
	
}
