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
import gob.inei.enaho.model.entity.SupervisionCap200;
import util.StringUtil;
import util.form.respuesta.listener.OnCambioValor1Listener;

public class Hogar0bFragment2_enaho01a 
extends Hogar0bFragment 
implements PadreDeDialogoEditarPersonas
{

	@Override
	protected List<DiccionarioSeccion> findSeccionesParaObservacionEntrevistasNivel1() {
		List<DiccionarioSeccion> lista = new ArrayList<DiccionarioSeccion>();
		lista.add(diccionarioService.findDiccionarioSeccionById("2"));
		return lista;
	}
	
	protected void inicializarSiDebeMostrarse() {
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
				dialogo.setParent(Hogar0bFragment2_enaho01a.this);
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
						dialogo.setParent(Hogar0bFragment2_enaho01a.this);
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
				System.out.println("LINEA 1:|"+valor+"|");
				List<DiccionarioSeccion> capitulos = diccionarioService.findSeccionesParaObservacionEntrevistasNivel2(2);
				System.out.println("LINEA 2");
				if(StringUtil.esVacioONulo(valor)) {
					for(DiccionarioSeccion c : capitulos) {
						if(c.isTieneItemsParaObservaciones()) {
							if(c.seccion_padre!=58)
								gridCapitulos.setVisibilidadFila(c.id+"","0",false);
						}
					}
				}
				else {//HAY VALOR
					SupervisionCap200 c200 = supervisionService.findCap200ByID(hogar, valor);
					System.out.println("LINEA 2.1");
					if(c200 == null) {return;}
					int anhos = StringUtil.StringtoInt(c200.p208a);
					for(DiccionarioSeccion c : capitulos) {
						if(c.isTieneItemsParaObservaciones()) {	
							System.out.println("LINEA 2.1:Años->"+anhos);
							System.out.println("LINEA 2.1:padre1->"+c.seccionPadreNivel2);
							System.out.println("LINEA 2.1:padre2->"+c.seccionPadreNivel2.id);
							if(anhos>=3 && c.seccionPadreNivel2!=null && c.seccionPadreNivel2.id==51)
								gridCapitulos.setVisibilidadFila(c.id+"","0",true);
							if(anhos>=14 && c.seccionPadreNivel2!=null && c.seccionPadreNivel2.id==67)
								gridCapitulos.setVisibilidadFila(c.id+"","0",true);
							System.out.println("LINEA 2.2");
						}
					}
				}
				System.out.println("LINEA 3");
				
				final String p201 = valor;
				
				gridCapitulos.setValueUnoOTodos(null, "0", new OnSetValue() {			
					@Override
					public String getValue(Pregunta it) throws Exception {		
						System.out.println("LINEA 4");
						boolean tieneItems = supervisionService.tienenItemsByPersonaYSeccionSuperior(hogar, p201, it.getCodigo());
						if(tieneItems) {
							System.out.println("LINEA 5");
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
	
//	@Override
//	public void actualizarGridObservacionesPorCambioDeItems(String codigo) throws Exception {
//			
//	}
	
}
