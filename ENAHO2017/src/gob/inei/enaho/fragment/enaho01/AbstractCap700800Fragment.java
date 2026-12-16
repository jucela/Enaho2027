package gob.inei.enaho.fragment.enaho01;

import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.Entity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;

import util.NumberUtil;
import util.android.form.respuesta.CheckBoxInput;
import util.android.window.OnAceptarCancelarListener;
import util.form.pregunta.Restriccion0;
import util.form.respuesta.Formulario;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.patron.command.Command1;
import android.annotation.SuppressLint;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;

public abstract class AbstractCap700800Fragment<T extends Cap700_800> 
extends Enaho01Fragment {

	public SpinnerField spnInformante;	
	SpinnerFieldInput inInformante;
	
	CheckGroupOtherField cgGrupo;
	CheckGroupOtherFieldInput inCgGrupo;
	
	public SpinnerField spnPersona;
	SpinnerFieldInput inPersona;
	
	public SpinnerField spnGrupo;
	SpinnerFieldInput inSpnGrupo;
	
	public TableComponentEnaho1 tabla;
	
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	
	Formulario f;
	
	@SuppressLint("ClickableViewAccessibility") @Override
	protected void buildFields() throws Exception {
		f = new Formulario(getCuestionarioContext());
		
		f.addRestriccion(new Restriccion0() {			
			@Override
			public String validar() throws Exception {
				List<T> lista = findCapPersonaEntity(hogar);
				
				List<String> keys = cgGrupo.getKeysSeleccionados();
				String keyNoRecibio = inCgGrupo.getUltimoCheckBoxInput().getValorTag();
				for(String k : keys) {
					if(!k.equals(keyNoRecibio)) {										
						String cGrupo = NumberUtil.intStringToString(k, 2);
						boolean valido = false;
						for(T c : lista) {
							if(cGrupo.equals(c.getCodigoGrupo())) {
								valido = true;
								break;
							}
						}
						
						if(!valido && inPersona.isRelevante()) {
							return "Esta pendiente ingreso de ["+k+"]";
						}					
					}
				}
				
				
				for(T c : lista) {
					int n = Integer.parseInt(c.getCodigoGrupo());
					if(!cgGrupo.isChecked(n+""))
						return getMensajeGrupoNoSeleccionado(c.getCodigo());
						
				}
				return null;
			}
		});
		
		spnInformante = EnahoUtil.getSpinnerField(getActivity(), altoComponente);
		spnInformante.size(altoComponente + 50, 600);
		inInformante = new SpinnerFieldInput(spnInformante);
		inInformante.setEtiquetaCorta("Informante");
		inInformante.setMostrarSoloEtiqueta();
		
		cgGrupo = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, MATCH_PARENT);
		inCgGrupo = new CheckGroupOtherFieldInput(cgGrupo);
		inCgGrupo.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				onCambioCgGrupo(valor);
			}			
		});
		
		OnCambioValor1Listener listener = new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				String cPersona = inPersona.getValor();
				String cGrupo = inSpnGrupo.getValor();
				
				if(!inPersona.isVacio() && !inSpnGrupo.isVacio()) {
					Entity e = findCapPersonaEntity(hogar, cPersona, cGrupo);
					if(e==null) {		
						String cRenglon = findSiguienteNumeroPersonaCap(hogar);
						abrirDialog(cRenglon,cPersona,cGrupo);
					}
					else {
						//PREGUNTA: P703 ¿DE QUÉ PROGRAMAS SOCIALES RECIBIÓ AYUDA ALIMENTARIA O NUTRICIONAL ?
						getCuestionarioContext().mostrarMensaje("A la persona seleccionada ya se le asignó una alternativa. Seleccione otra persona o alternativa");
					}
				}
			}
		};
		
		
		spnPersona = EnahoUtil.getSpinnerField(getActivity(), altoComponente);//.callback("onchange702");
		spnPersona.size(altoComponente + 50, 600);
		inPersona = (SpinnerFieldInput) new SpinnerFieldInput(spnPersona).setOnCambioValorListener(listener);		
		inPersona.setMostrarSoloEtiqueta();
		
		spnGrupo = EnahoUtil.getSpinnerField(getActivity(), altoComponente);
		spnGrupo.size(altoComponente + 50, 600);
		spnGrupo.setOnTouchListener(new View.OnTouchListener() {			
			@Override
			public boolean onTouch(View v, MotionEvent event) {
				try {
					actualizarSpnGrupo();
				} catch (Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
				return false;
			}
		});
		inSpnGrupo = (SpinnerFieldInput) new SpinnerFieldInput(spnGrupo).setOnCambioValorListener(listener);
			
						
		tabla = new TableComponentEnaho1(getActivity(), this, false)		
		.addHeaderProperty(R.string.NRO, 1, "getCodigo")
		.addHeaderProperty(R.string.NOMBRE, 4, "getNombresApellidos")
		.addHeaderProperty(getStringIdGrupo(), 4, "getGrupo")
		;
		tabla.size(400, 850);
		
//		f.setRequeridoInicial(true);		
	}
	
	protected void onCambioCgGrupo(String valor) throws Exception {
		actualizarSpnGrupo();
		
		if(!isCargaInicial())
			f.guardarSinValidar();
	}
	
	
	private void actualizarSpnGrupo() throws Exception {
		inSpnGrupo.limpiarItems();
		final String ultimoValor = inCgGrupo.getUltimoCheckBoxInput().getValorTag();
		
		inCgGrupo.iterarButtons(new Command1<CheckBoxInput>() {					
			@Override
			public void execute(CheckBoxInput obj) throws Exception {
				if(obj.isChecked()) {
					String v = obj.getValorTag();
					v = NumberUtil.intStringToString(v, 2);
					if(!v.equals(NumberUtil.intStringToString(ultimoValor, 2))) {						
						inSpnGrupo.agregar(v, obj.getSoloEtiqueta());
					}
				}
			}
		});
	}
	
	protected abstract String getMensajeGrupoNoSeleccionado(String cRenglon);
	
	protected abstract int getStringIdGrupo();
	
	protected abstract Entity findCapPersonaEntity(Hogar hogar,	String cPersona, String cGrupo);
	protected abstract String findSiguienteNumeroPersonaCap(Hogar hogar) throws SQLException;

	
	protected void abrirDialog(String codigo, String cPersona, String cGrupo) {		
		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDialog(codigo,cPersona,cGrupo);
		dialogo.setParent(AbstractCap700800Fragment.this);
		
		dialogo.setTitulo(findGrupoByCodigo(cGrupo));
		
		dialogo.show(fm, "dialogTag");
	}
	
	protected final String findGrupoByCodigo(String cGrupo) {
		int c = Integer.parseInt(cGrupo);
		return cgGrupo.getCheckBoxField(c+"").getText().toString();
		//return cgGrupo.getCheckBoxField(cGrupo).getText().toString();
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		
		hogar = this.getActivityParent().getHogar();

		inInformante.limpiarItems();
		//PREGUNTA: INFORMANTE Nº (P700I )
		List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaCap700ByHogar(hogar);	
		
		inInformante.agregar("00", "Omisión de datos");
		
		//inInformante.agregar("","");
		inInformante.setMostrarSoloEtiqueta();
		for(Cap200Entity c : lista) {
			inInformante.agregar(c.p201,c.getOrdenNombresApellidosYMas());
		}
		
		inPersona.limpiarItems();
		//in702.agregar("", "");
		lista = enaho01Service.findCap200EntitySoloMiembrosHogar(hogar);		
		inPersona.setMostrarSoloEtiqueta();
		for(Cap200Entity c : lista) {
			inPersona.agregar(c.p201, c.getOrdenNombresApellidosYMas());
		}
		
		/////////////////////////////////
		
		EntityWithoutID e = findCapEntity(hogar);
		entityToFormulario(e, f);
		
		cargarTabla();
		
		registerForContextMenu(tabla.getListView());	
	
	}
	
	enum PersonComparator implements Comparator<Cap700_800> {
	    ID_SORT {
	        public int compare(Cap700_800 o1, Cap700_800 o2) {
	            return o1.getCodigoPersona().compareTo(o2.getCodigoPersona());
	        }},
	    NAME_SORT {
	        public int compare(Cap700_800 o1, Cap700_800 o2) {
	            return o1.getCodigoGrupo().compareTo(o2.getCodigoGrupo());
	        }};

	    public static Comparator<Cap700_800> decending(final Comparator<Cap700_800> other) {
	        return new Comparator<Cap700_800>() {
	            public int compare(Cap700_800 o1, Cap700_800 o2) {
	                return -1 * other.compare(o1, o2);
	            }
	        };
	    }

	    public static Comparator<Cap700_800> getComparator(final PersonComparator... multipleOptions) {
	        return new Comparator<Cap700_800>() {
	            public int compare(Cap700_800 o1, Cap700_800 o2) {
	                for (PersonComparator option : multipleOptions) {
	                    int result = option.compare(o1, o2);
	                    if (result != 0) {
	                        return result;
	                    }
	                }
	                return 0;
	            }
	        };
	    }
	}


	public final void cargarTabla() throws SQLException {
		List<T> personas = findCapPersonaEntity(hogar);
		for(Cap700_800 e : personas) {
			e.setGrupo(findGrupoByCodigo(e.getCodigoGrupo()));
		}
		
		//Collections.sort(personas, decending(getComparator(NAME_SORT, ID_SORT)));		
		tabla.setData(personas);
	}
	
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		
		try {
			//AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
			
			if (view.equals(tabla.getListView())) {
				//Cap700BEntity e = (Cap700BEntity) info.targetView.getTag();				
				menu.add(0, 1, 1, "Modificar");
				menu.add(0, 2, 2, "Eliminar");
			}
		} catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
	}
	
	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;
				
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
			
			if (item.getGroupId() == 0) {
											
				final Cap700_800 e = (Cap700_800) info.targetView.getTag();
				
				switch (item.getItemId()) {
				case 1:					
					abrirDialog(e.getCodigo(), e.getCodigoPersona(), e.getCodigoGrupo());
					break;	
				case 2:	
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Desea eliminar el renglón Nº"+e.getCodigo());
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						
						@Override
						public void onCerrar() throws Exception {
							cargarTabla();
						}
						
						@Override
						public void onCancelar() throws Exception {
							// TODO Auto-generated method stub
							
						}
						
						@Override
						public boolean onAceptar() throws Exception {
							eliminarCapPersona(hogar,e.getCodigoPersona(),  e.getCodigo(), e.getCodigoGrupo());
							return true;
						}

						
					});
					d.show();
					break;	
				}
			}			
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
	
	//@Override
	//public Integer getPaginaAnterior() {
	//	return FragmentoEnaho.CAP200.ordinal();
	//}
	
	public final void limpiarGrupoProgramas() throws Exception {
		this.inSpnGrupo.setValor("");		
	}
	
	
	protected abstract EntityWithoutID findCapEntity(Hogar hogar) throws SQLException;
	protected abstract List<T> findCapPersonaEntity(Hogar hogar) throws SQLException;
	protected abstract DialogFragmentComponentWithoutXML crearDialog(String codigoRenglon, String cPersona, String cGrupo);
	protected abstract void eliminarCapPersona(Hogar hogar, String codigoPersona, String codigo, String grupo)  throws Exception;
}
