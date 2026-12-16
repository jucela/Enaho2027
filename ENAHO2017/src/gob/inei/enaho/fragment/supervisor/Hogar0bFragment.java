package gob.inei.enaho.fragment.supervisor;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONException;

import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.util.RespuestaRadioGroup;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.input.FechaCapituloInput;
import gob.inei.enaho.dnce.components.input.FechaReferenciaListener;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.supervisor.dialog.ObservacionEntrevistasDialog1;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.entity.Cap600Entity;
import gob.inei.enaho.model.entity.DiccionarioSeccion;
import gob.inei.enaho.model.entity.SupervisionCap200;
import gob.inei.enaho.model.entity.VisitaSupervisorEntity;
import gob.inei.enaho.service.DiccionarioService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SupervisionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.StringUtil;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.respuesta.RegistroImpl;

public abstract class Hogar0bFragment 
extends Enaho01Fragment {
	
//	@FieldAnnotation(orderIndex=4) 
//	public SpinnerField spnVisitaObservacion;
//	public SpinnerFieldInput inVisitaObservacion; 
	
	public GridFormComponent gridCapitulos;
	public Hogar hogar;
	
	protected final DiccionarioService diccionarioService = AppContext.getServices().getDiccionarioService();
	protected final SupervisionService supervisionService = AppContext.getServices().getSupervisionService();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	protected final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	FechaCapituloInput inFechaCap;
	ButtonComponent btnFecha600;
	
	VisitaSupervisorEntity algunaVisitaParaObservacion;
	
	protected ButtonComponent btnNuevaPersona;
	protected ButtonComponent btnEditarPersona;	
	public SpinnerField spnPersonas;
	public SpinnerFieldInput inPersonas;
	
	public SpinnerField spnPersonas01B1;
	public SpinnerFieldInput inPersonas01B1;
	
	public SpinnerField spnPersonas01B2;
	public SpinnerFieldInput inPersonas01B2;
	
	public SpinnerField spnPersonas02;
	public SpinnerFieldInput inPersonas02;
	
	public SpinnerField spnPersonas04;
	public SpinnerFieldInput inPersonas04;
	
	Map<String,LabelComponent> mapLayoutEtiquetas;
	
	protected abstract List<DiccionarioSeccion> findSeccionesParaObservacionEntrevistasNivel1();
	
	public Hogar0bFragment() {
		this.mapLayoutEtiquetas = new HashMap<String, LabelComponent>();
	}
	
	private boolean debeMostrarse() {
		return Preferencias.getSubsistema(getActivity())==SubsistemaSistemaEntrevistas.SUPERVISION && algunaVisitaParaObservacion!=null;
	}
	
	protected void inicializarSiDebeMostrarse() {
		
	}
	
	@Override
	protected void buildFields() throws Exception {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());		
		this.hogar = a.getHogar();
		algunaVisitaParaObservacion = hogarService.findAlgunaVisitasSupervisorParaObservacion(hogar);
				
		if(debeMostrarse()) {
	//		spnVisitaObservacion=EnahoUtil.getSpinnerField(getActivity(), altoComponente,300);
	//		inVisitaObservacion = new SpinnerFieldInput(spnVisitaObservacion);
				
			gridCapitulos = new GridFormComponent(this, WRAP_CONTENT, 950, ObservacionEntrevistasDialog1.class);
			gridCapitulos.setMostrarSoloEtiqueta();
//			gridCapitulos.setActivarNoCorresponde(true);
						
			
			inicializarSiDebeMostrarse();
						
			//List<DiccionarioSeccion> secciones = diccionarioService.findSeccionesParaObservacionEntrevistasNivel1();
			List<DiccionarioSeccion> secciones = findSeccionesParaObservacionEntrevistasNivel1();
			
			for(DiccionarioSeccion s : secciones) {
				gridCapitulos.agregarTitulo(s.getNombreEtiqueta());
				if(s.id==2 || s.id==4) {
//					LinearLayout ly = new LinearLayout(getActivity());
//					LabelComponent lbl = new LabelComponent(this.getActivity())
//					.size(altoComponente, LinearLayout.LayoutParams.MATCH_PARENT)
//					.textSize(18)//.colorTexto(R.color.azul_hog)
//					.centrar().negrita().colorFondo(R.color.blanco)
//					.text("Persona")
//					;
//					ly.addView(lbl);
//					ly.addView(spnPersonas01A);
//					ly.setOrientation(LinearLayout.HORIZONTAL);
//					ly.setLayoutParams(new LayoutParams(500, 200));
//					gridCapitulos.addComponent(ly, 2);
					gridCapitulos.addComponent(btnNuevaPersona);
					gridCapitulos.addComponent(btnEditarPersona);
					gridCapitulos.addComponent(spnPersonas,2);
				}
				
				LabelComponent lbl_1 = new LabelComponent(this.getActivity())
				.size(altoComponente, LinearLayout.LayoutParams.MATCH_PARENT)
				.textSize(20).colorTexto(R.color.azul_hog)
				.centrar().negrita().colorFondo(R.color.blanco)
				.text("¿Desea ingresar a observaciones?")
				;
				gridCapitulos.addComponent(lbl_1, 2);
												
				List<DiccionarioSeccion> capitulos = diccionarioService.findSeccionesParaObservacionEntrevistasNivel2(s.id);
				for(DiccionarioSeccion c : capitulos) {
					switch(c.id) {
						case 32:
							inFechaCap = new FechaCapituloInput(getActivity(),altoComponente);
							btnFecha600 = new ButtonComponent(getActivity())
							.size(200, altoComponente)
							;
							btnFecha600.setText("Fijar Fecha");
							btnFecha600.setOnClickListener(new View.OnClickListener() {		
								@Override
								public void onClick(View v) {
									try {
										calcularFechaCap600();
									} catch (Exception e) {
										getCuestionarioContext().manejarExcepcion(e);
									}
								}
								
								private void calcularFechaCap600() throws Exception {
									inFechaCap.actualizarValor(new FechaReferenciaListener() {				
										@Override
										public Date getFechaReferencia() throws Exception {					
											return hogarService.getFechaReferenciaParaRecuperaciones(getActivity(),hogar);
										}
									});
									
									RegistroImpl reg = new RegistroImpl();
									reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
									reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
									reg.agregar("HOGAR", hogar.getCodigoString());
									//reg.agregar("COMPLETO", "1");
									Date temp = (Date) inFechaCap.getDtFecha().getValue();
									reg.agregar("FECHA600", DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
									enaho01Service.guardarCap600(reg);
									
									actualizarReferencia600();
								}
							});
							gridCapitulos.addComponent(createQuestionSection(R.string.p600_fecha, inFechaCap.getDtFecha(), btnFecha600),2);
							
							Cap600Entity e = enaho01Service.findCap600Entity(hogar);
							//entityToFormulario(e, f);
							if(e!=null)
								inFechaCap.setValor(e.fecha600);
							break;
						case 100:
							gridCapitulos.addComponent(spnPersonas01B1,2);
							break;
						case 106:
							gridCapitulos.addComponent(spnPersonas01B2,2);
							break;
						case 114:
							gridCapitulos.addComponent(spnPersonas02,2);
							break;
						case 122:
							gridCapitulos.addComponent(spnPersonas04,2);
							break;
					}
					
					String etiqueta;
					if(StringUtil.esVacioONulo(c.nombre)) {
						etiqueta = 	c.getNombreEtiqueta(diccionarioService.getNombreNoNullEnPadreBySeccionId(c.id));							
					}
					else {
						etiqueta = c.getNombreEtiqueta();
					}
					
					if(c.isTieneItemsParaObservaciones()) {
						RadioGroupOtherField rg = gridCapitulos.agregar(c.id+"","0", etiqueta);
						if(c.nombre!=null) {
							mapLayoutEtiquetas.put(c.nombre, gridCapitulos.getEtiqueta(c.id+"0"));
						}
						
						if(gridCapitulos.isActivarNoCorresponde()) {
							rg.getRadioButton(2).setText("3. No se aplicó");
							if(!c.tieneRegla("NA")) {							
								rg.getRadioButton(2).setVisibility(View.GONE);
							}
						}
					}
					else if(c.tieneRegla("NA")) {
						LabelComponent lbl = new LabelComponent(this.getActivity())
						.size(altoComponente, LinearLayout.LayoutParams.MATCH_PARENT)
						.textSize(15).colorTexto(R.color.azul_hog)
						.centrar().negrita().colorFondo(R.color.blanco)
						.text(etiqueta)
						;
						gridCapitulos.addComponent(lbl,2);
						
						//gridCapitulos.addComponent(lbl);						
						/*
						CheckBoxField cb = new CheckBoxField(getActivity());
						cb.size(altoComponente, WRAP_CONTENT);
						cb.setText("3. No se aplicó");
	//						CheckGroupOtherField cg = new CheckGroupOtherField(getActivity(),"0",altoComponente,WRAP_CONTENT);		
	//						cg.agregar("3", "No corresponde");
						gridCapitulos.addComponent(cb);
						*/
					}
					else if(c.getNivel()==1) {
						LabelComponent lbl = new LabelComponent(this.getActivity())
						.size(altoComponente, LinearLayout.LayoutParams.MATCH_PARENT)
						.textSize(15).colorTexto(R.color.azul_hog)
						.centrar().negrita().colorFondo(R.color.blanco)
						.text(etiqueta)
						;
						gridCapitulos.addComponent(lbl,2);
					}
				}
			}
					
	//		gridCapitulos.setRestriccionInmediata(new GridFormComponentRestriccion() {			
	//			@Override
	//			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
	//				if(inVisitaObservacion.isVacio())
	//					return "Por favor seleccione una visita de supervisión";
	//				return null;
	//			}
	//		});
			
			gridCapitulos.iterarItemsRadioGroup(new GridFormComponent.OnIterarItemRadioGroup() {			
				@Override
				public void iterar(RespuestaRadioGroup rl) throws Exception {
					rl.getRadioByValor(1).setText("Observar");
					rl.getRadioByValor(2).setVisibility(View.GONE);		
				}
			});
		}
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		if(debeMostrarse()) {
			LinearLayout ly;
			//LinearLayout ly1;
			//ly1 = createQuestionSection(R.string.P_sup_visita,spnVisitaObservacion);
			//contenedor.addView(ly=createQuestionSection(R.string.P_sup_observaciones,Gravity.CENTER,ly1,gridCapitulos.component()));
			contenedor.addView(ly=createQuestionSection(R.string.P_sup_observaciones,Gravity.CENTER,gridCapitulos.component()));
			gridCapitulos.setContenedor(ly);
		}
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());		
		this.hogar = a.getHogar();		
		
		if(debeMostrarse()) {
			actualizarGridObservacionesPorCambioDeVisitas();
			
			if(gridCapitulos.isRelevante())
				return true;
			else {
				if(adelantar)
					getActivityParent().avanzar();
				else
					getActivityParent().retroceder();
				return false;
			}
		} else {	
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
	}
	
	private void actualizarReferencia600() throws ParseException, SQLException, JSONException {
		Date fecha = enaho01Service.findFecha601(getActivity(),hogar);
		if(fecha!=null) {
			//MES DE REFERENCIA: EN LOS ULTIMOS 15 DIAS, DESDE… HASTA….		
			Periodo ult15 = DateUtil.getUltimosDias(15,fecha);
			replaceText(mapLayoutEtiquetas.get("P601"), Util.getListHashMap("del … al …", "del "+ult15.getInicioFinString()));
			replaceText(mapLayoutEtiquetas.get("P602"), Util.getListHashMap("del … al …", "del "+ult15.getInicioFinString()));
			replaceText(mapLayoutEtiquetas.get("P602A1"), Util.getListHashMap("del … al …", "del "+ult15.getInicioFinString()));
		}
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {			
		actualizarGridObservacionesPorCambioDeItems(null);
		actualizarReferencia600();		
		
		String valor;		
		List<SupervisionCap200> items = supervisionService.findItemPersonasByHogar(hogar);
		
		if(inPersonas01B1!=null) {
			inPersonas01B1.limpiarItems();
			inPersonas01B1.agregar("","--Elegir un informante de gobernabilidad--");
			for(SupervisionCap200 s : items) {
				inPersonas01B1.agregar(s.p201, s.getNombresApellidosEdad());	
			}
			valor = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS_I1B1", "0");
			inPersonas01B1.setValor(valor);
		}
		
		if(inPersonas01B2!=null) {
			inPersonas01B2.limpiarItems();
			inPersonas01B2.agregar("","--Elegir un informante de corrupción--");
			for(SupervisionCap200 s : items) {
				inPersonas01B2.agregar(s.p201, s.getNombresApellidosEdad());	
			}
			valor = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS_I1B2", "0");
			inPersonas01B2.setValor(valor);
		}
		
		if(inPersonas02!=null) {
			inPersonas02.limpiarItems();
			inPersonas02.agregar("","--Elegir un informante de 02--");
			for(SupervisionCap200 s : items) {
				inPersonas02.agregar(s.p201, s.getNombresApellidosEdad());	
			}
			valor = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS_I02", "0");
			inPersonas02.setValor(valor);
		}
		
		if(inPersonas04!=null) {
			inPersonas04.limpiarItems();
			inPersonas04.agregar("","--Elegir un informante de 04--");
			for(SupervisionCap200 s : items) {
				inPersonas04.agregar(s.p201, s.getNombresApellidosEdad());	
			}
			valor = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS_I04", "0");
			inPersonas04.setValor(valor);
		}
		
	}
	
	@Override
	protected void onFinalizarCargaInicial() {
//		f.setGuardarOnCambioValor(true);
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return true;
	}

	@Override
	public String getTitulo() {
		return super.getTitulo()+" - OBSERVACIÓN DE LA ENTREVISTA";
	}

	@Override
	public boolean grabarSinValidar() {
		return true;
	}

	public void actualizarGridObservacionesPorCambioDeVisitas() throws SQLException {		
		List<VisitaSupervisorEntity> visitasObservacion = hogarService.findVisitasSupervisorOrdenAscendienteByTarea(hogar,1);
		
//		inVisitaObservacion.setMostrarSoloEtiqueta();
//		inVisitaObservacion.limpiarItems();
//		inVisitaObservacion.setMostrarSoloEtiqueta();
//		for(VisitaSupervisorEntity v : visitasObservacion) {
//			inVisitaObservacion.agregar(v.visita+"", v.visita_orden+"");
//		}
		
		if(Configuracion.FUNCIONALIDAD_SUPERVISION_OBSERVACIONES) {
			gridCapitulos.setRelevancia(!visitasObservacion.isEmpty());
		}
		else {
			gridCapitulos.setRelevancia(false);
		}
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(getActivityParent().getHogar(), "000", "0b", this);
	}
	
	public void actualizarGridObservacionesPorCambioDeItems(String codigo) throws Exception {
		if(inPersonas!=null) {
			List<SupervisionCap200> items = supervisionService.findItemPersonasByHogar(hogar);
			inPersonas.limpiarItems();
			inPersonas.agregar("","--Elegir una persona--");
			for(SupervisionCap200 s : items) {
				inPersonas.agregar(s.p201, s.getNombresApellidosEdad());	
			}
			
			
			String c = hogar.getVivienda().getConglomerado().getCodigo();
			String v = hogar.getVivienda().getCodigo();
			String h = hogar.getCodigoString();
			String p201 = Preferencias.getSupervisionPersonaElegida(getActivity(), c, v, h);
			if(p201!=null) {
				inPersonas.setValor(p201);
			}
		}
		else {		
			gridCapitulos.setValueUnoOTodos(codigo, "0", new OnSetValue() {			
				@Override
				public String getValue(Pregunta it) throws Exception {
					if("32".equals(it.getCodigo())) {
						if(supervisionService.tienenItemsHogarProductoByHogar(hogar)) {
							return "1";
						}
					}
					else {
						boolean tieneItems = supervisionService.tienenItemsByHogarYSeccionSuperior(hogar, it.getCodigo());
						if(tieneItems) {
	//						boolean tieneError = supervisionService.tienenItemsConErrorByHogarYSeccionSuperior(hogar, it.getCodigo());
	//						//return tieneError ? "1" : "2";
	//						return tieneError ? "1" : "1";
							return "1";
						}
					}
					return null;
				}
	
				@Override
				public String getEspecifique(Pregunta p) {
					return null;
				}
			});
		}
		
	}
		
	
}
