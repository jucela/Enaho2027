package gob.inei.enaho.fragment.supervisor.dialog;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.support.v4.app.FragmentManager;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponent;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.GridFormComponent.Valor;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.GridFormComponentRestriccion;
import gob.inei.dnce.listeners.OnGuardarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.listeners.Restriccion;
import gob.inei.dnce.util.RespuestaRadioGroup;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.CancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.supervisor.Hogar0bFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.DiccionarioItem;
import gob.inei.enaho.model.entity.DiccionarioSeccion;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.SupervisionCap200;
import gob.inei.enaho.model.entity.SupervisionItemHogar;
import gob.inei.enaho.model.entity.SupervisionItemPersona;
import gob.inei.enaho.model.entity.VisitaSupervisorEntity;
import gob.inei.enaho.service.DiccionarioService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.SupervisionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import rmdl.util.base.matematicas.e_fundamentos.logica.clasica.orden1.Predicado1;
import rmdl.util.funcion.string.FuncionParseada;
import rmdl.util.funcion.string.StringParseableDecorator;
import rmdl.util.tipodato.estructurado.coleccion.ColeccionDecorator;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorObject;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;

public class ObservacionEntrevistasDialog1
extends DialogFragmentComponentItem
implements ObservacionEntrevistasPadre,PadreDeDialogoEditarPersonas
{
	
	private Hogar hogar;
	VisitaSupervisorEntity ultimaVisita;
	
	private final SupervisionService supervisionService = AppContext.getServices().getSupervisionService();
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private DiccionarioService diccionarioService = AppContext.getServices().getDiccionarioService();
	private HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	public ButtonComponent btnNuevaPersona;
	public ButtonComponent btnEditarPersona;
	public SpinnerField spnPersonas;
	public SpinnerFieldInput inPersonas;
	public GridFormComponent gridPreguntas;
	
	private Hogar0bFragment hogar0bFragment;
		
	public RadioGroupOtherField rg110d1;
	Input1 in110d1;
	
	public RadioGroupOtherField rg110t1;
	Input1 in110t1;
	
	public RadioGroupOtherField rg110t2;
	Input1 in110t2;
	
	public RadioGroupOtherField rg110t3;
	Input1 in110t3;
	
	public RadioGroupOtherField rg110t4;
	Input1 in110t4;
	
	public TextAreaField txtObs;
	public Input1 inObs;
	
	Formulario fAgua;
	
	@SuppressLint("UseSparseArrays")
	@Override
	protected void buildFields(final String codigo) throws Exception {
		final CuestionarioContext cc = (CuestionarioContext) getActivity();
				
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		Conglomerado c = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo());
		HogarEntity he = hogarService.findHogarEntityByHogar(hogar);		
		
		fAgua = new Formulario(((CuestionarioFragmentActivity)this.getActivity()));
		fAgua.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				if(getTipoItem()==TipoItem.CAP_AGUA) {
					reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
					reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
					reg.agregar("HOGAR", hogar.getCodigoString());
					
					reg.iterar(new Command1<ValorObject>() {
						@Override
						public void execute(ValorObject obj) throws Exception {
							if(obj.getColumna()!="CONGLOME" && obj.getColumna()!="VIVIENDA" && obj.getColumna()!="HOGAR"){
								enaho01Service.guardarOtrosHogar(hogar, obj.getColumna(), "0", obj.toString());
								//SE PUSO RESTRICCION YA QUE SE GUARDA DATOS DE CONGLOMERADO,VIVIENDA Y HOGAR
							}
						}
					});
				}
			}
		});
		
		rg110d1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in110d1 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg110d1)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				//boolean r = "1".equals(valor);
			}
		})
		;
		
		rg110t1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in110t1 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg110t1)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				//boolean r = "1".equals(valor);
			}
		})
		;
		
		rg110t2 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in110t2 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg110t2)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				//boolean r = "1".equals(valor);
			}
		})
		;
		
		rg110t2 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in110t2 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg110t2)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				//boolean r = "1".equals(valor);
			}
		})
		;
		
		rg110t3 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in110t3 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg110t3)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				//boolean r = "1".equals(valor);
			}
		})
		;
		
		rg110t4 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in110t4 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg110t4)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				//boolean r = "1".equals(valor);
			}
		})
		;
		
		txtObs = new TextAreaField(getActivity()).size(altoComponente*3, 400).maxLength(250).soloTextoNumero();
		inObs = new TextAreaFieldInput(txtObs);		
			
		
		//fAgua.agregar("P110D1_O", in110d1);
		fAgua.agregar("P110T1_O", in110t1);
		fAgua.agregar("P110T2_O", in110t2);
		fAgua.agregar("P110T3_O", in110t3);
		fAgua.agregar("P110T4_O", in110t4);
		fAgua.agregar("OBS_EVAL_CLORO",inObs);
		////////////////////////////////////////////////////////////////////////////////////
		
		int cod = StringUtil.StringtoInt(codigo);//CODIGO=SECCION
		//BUTTON NUEVA PERSONA
		if("9".equals(codigo) || "29".equals(codigo) || "30".equals(codigo) 
				|| (cod>=51 && cod<=99) || cod==127 || cod==128 
				|| (cod>=114 && cod<=126)) {
			btnNuevaPersona = new ButtonComponent(getActivity());
			btnNuevaPersona.setSize(200, altoComponente);
			btnNuevaPersona.setText("Nueva Persona");
			btnNuevaPersona.setOnClickListener(new View.OnClickListener() {			
				@Override
				public void onClick(View v) {	
					try {
						inPersonas.setValor("");
					} catch (Exception e) {
						cc.manejarExcepcion(e);
					}
					ObservacionPersonasDialog dialogo = new ObservacionPersonasDialog();					
					dialogo.setParent(ObservacionEntrevistasDialog1.this);
					dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
					FragmentManager fm =  getFragmentManager();
					dialogo.show(fm, "dialogTag");
				}
			});
			//BUTTON EDITAR PERSONA
			btnEditarPersona = new ButtonComponent(getActivity());
			btnEditarPersona.setSize(200, altoComponente);
			btnEditarPersona.setText("Editar Persona");
			btnEditarPersona.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {	
					try {
						if(inPersonas.isVacio()) {
							cc.mostrarMensaje("Debe seleccionar una persona");
						}
						else {
							ObservacionPersonasDialog dialogo = new ObservacionPersonasDialog();					
							dialogo.setParent(ObservacionEntrevistasDialog1.this);
							dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
							FragmentManager fm =  getFragmentManager();
							dialogo.show(fm, "dialogTag");
						}
					} catch (Exception e) {
						cc.manejarExcepcion(e);
					}
				}
			});
			//SPINNER PERSONA
			spnPersonas = EnahoUtil.getSpinnerField(getActivity(), altoComponente,500);
			inPersonas = new SpinnerFieldInput(spnPersonas);
			inPersonas.setOnCambioValorListener(new OnCambioValor1Listener() {
				
				@Override
				public void onCambioValor(String valor) throws Exception {
					gridPreguntas.setValue(new OnSetValue() {			
						@Override
						public String getValue(Pregunta it) throws Exception {
							DiccionarioItem di = diccionarioService.findDiccionarioItemById(it.getCodigo());
							if(di.tieneRegla("H")) {
								SupervisionItemHogar s = supervisionService.findItemHogarByID(hogar, it.getCodigo());
								return s!=null && s.tiene_error!=null ? s.tiene_error+"" : null;
							}
							else {
								if(inPersonas.isVacio()) {
									return null;
								}
								else {
									SupervisionItemPersona s = supervisionService.findItemPersonaByID(hogar,inPersonas.getValor(), it.getCodigo());
									return s!=null && s.tiene_error!=null ? s.tiene_error+"" : null;
								}
							}
						}

						@Override
						public String getEspecifique(Pregunta p) {
							return null;
						}
					});
					
					actualizarGridPreguntas();					
				}
			});
		}
						
		final List<DiccionarioItem> items = diccionarioService.findItemsParaObservacionEntrevistas(StringUtil.StringtoInteger(codigo));
		final Map<Integer,DiccionarioItem> mapItems = new HashMap<Integer, DiccionarioItem>();
		for(DiccionarioItem di:items) {
			mapItems.put(di.id, di);
		}
		
		Class<? extends DialogFragmentComponentItem> claseDialogo;
		if(getTipoItem()==TipoItem.PRODUCTO) {
			claseDialogo = ObservacionEntrevistasProductosDialog1.class;// OTROS
			//claseDialogo = ObservacionEntrevistasDialog2.class;//TEMPORAL
		}
		else {
			claseDialogo = ObservacionEntrevistasDialog2.class;// AGUA
		}
		//MAIN()
		
		gridPreguntas = new GridFormComponent(this, altoComponente+30, 850, claseDialogo);
		gridPreguntas.setMostrarSoloEtiqueta();		
//		if(getTipoItem()!=TipoItem.PRODUCTO)
		gridPreguntas.setActivarNoCorresponde(true);
		
		LabelComponent lbl_1 = new LabelComponent(this.getActivity())
		.size(altoComponente, LinearLayout.LayoutParams.MATCH_PARENT)
		.textSize(20).colorTexto(R.color.azul_hog)
		.centrar().negrita().colorFondo(R.color.blanco)
		//.text(" Hay errores?")
		.text("ERRORES ENCONTRADOS EN OBSERVACIÓN DE ENTREVISTA.")
		;		
		gridPreguntas.addComponent(lbl_1, 2);
			
		Map<Integer,DiccionarioItem> mapPadres = new HashMap<Integer, DiccionarioItem>(); 
		Map<Integer,DiccionarioItem> mapItemsConO_SH_DESC = new HashMap<Integer, DiccionarioItem>();
		for(DiccionarioItem it : items) {
			List<FuncionParseada> listReglas = it.getListaReglas();
			boolean continuar = true;
			
			String o_desc = "";
			boolean o_sh = false;
			for(FuncionParseada fg : listReglas) {
				if(fg.getNombre().equals("PO"))
					continuar = false;
				if(fg.getNombre().equals("O"))
					continuar = false;
				if(fg.getNombre().equals("O_SH")) {
					if(!mapPadres.containsKey(it.id))
						mapPadres.put(it.id, it);
					continuar = false;
					o_sh = true;
				}
				if(continuar && fg.getNombre().equals("P")) {
					continuar = c.isPanel();
				}
				if(continuar && fg.getNombre().equals("H1")) {
					continuar = (StringUtil.StringtoInt(he.hogar_orden)==1);
				}
				
				if(fg.getNombre().equals("O_DESC")) {
					o_desc += "\n("+fg.getArgumentos().get(0)+")";
				}
				if(fg.getNombre().equals("O_SH_DESC")) {					
					if(!mapItemsConO_SH_DESC.containsKey(it.id)) {
						mapItemsConO_SH_DESC.put(it.id, it);
						List<DiccionarioItem> hijos = diccionarioService.findDiccionarioItemsByIdItemPadre(it.id);
						StringBuilder sb = new StringBuilder(); 
						for(DiccionarioItem h : hijos) {
							sb.append("\n"+h.getNombreEtiqueta());
						}
						o_desc += sb.toString();
					}
				}
			}
				
			if(continuar) {
				agregar(it,mapPadres,o_desc);
			}
			
			if(o_sh) {
				List<DiccionarioItem> hijos = diccionarioService.findDiccionarioItemsByIdItemPadre(it.id);	
				for(DiccionarioItem h : hijos) {
					agregar(h,mapPadres,o_desc);
				}
			}
			
		}
		gridPreguntas.setRestriccionInmediata(new GridFormComponentRestriccion() {			
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				int i = StringUtil.StringtoInt(codigo);
				DiccionarioItem it = mapItems.get(i);
//				if(Valor.NO_CORRESPONDE==valor) {					
//					List<FuncionParseada> listReglas = it.getListaReglas();
//					boolean b = new ColeccionDecorator<FuncionParseada>(listReglas).alguno(new Predicado1<FuncionParseada>() {						
//						@Override
//						public boolean valorVerdad(FuncionParseada obj) {							
//							return "NA".equals(obj.getNombre());
//						}
//					}); 
//					if(!b) {
//						return it.nombre+": Esta pregunta si corresponde";
//					}
//				}
//				else 
				if(Valor.SI==valor) {
					if(btnNuevaPersona!=null && inPersonas.isVacio())
						return it.nombre+": Debe elegir un miembro del hogar.";
				}
				return null;
			}
		});
		
		gridPreguntas.setRestriccion(new Restriccion() {			
			@Override
			public String validar() throws Exception {
				if(ultimaVisita.isCerrada())
					return "Debe abrir una visita para poder grabar.";
				if(btnNuevaPersona!=null && inPersonas.isVacio())
					return "Debe seleccionar un miembro del hogar.";
				return null;
			}
		});
		
		gridPreguntas.setOnGuardar(new OnGuardarPregunta() {			
			@Override
			public void onGuardar(Pregunta item, boolean limpiar) throws Exception {
				String tiene_error = item.getRespuesta().getValor();
				if("2".equals(tiene_error) || "3".equals(tiene_error)) {
					RegistroImpl reg = new RegistroImpl();
					reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
					reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
					reg.agregar("HOGAR", hogar.getCodigoString());
					reg.agregar("ITEM", item.getCodigo());
					reg.agregar("VISITA", ultimaVisita.visita+"");
					reg.agregar("TIENE_ERROR", tiene_error);
					reg.agregar("TIPO_ERROR1", null);
					reg.agregar("TIPO_ERROR2", null);
					reg.agregar("TIPO_ERROR3", null);
					reg.agregar("TIPO_ERROR4", null);
//					reg.agregar("PE1", null);
//					reg.agregar("PE2", null);
//					reg.agregar("PE3", null);
//					reg.agregar("PE4", null);
					DiccionarioItem di = diccionarioService.findDiccionarioItemById(item.getCodigo());
					DiccionarioSeccion ds = diccionarioService.findDiccionarioSeccionById(di.seccion+"");
					if(di.tieneRegla("TI5") || (ds!=null && ds.tieneRegla("TI5"))) {
						reg.agregar("TIPO_ERROR5", null);
//						reg.agregar("PE5", null);
					}
					
					if(di.tieneRegla("H") || getTipoItem()!=TipoItem.PERSONA) {
						supervisionService.guardarItemHogar(reg);
					}
					else {
						reg.agregar("P201", inPersonas.getValor());
						supervisionService.guardarItemPersona(reg);						
					}
				}
			}
			
			@Override
			public void onEliminarOtroDinamico(Pregunta pregunta) throws Exception {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				// TODO Auto-generated method stub
				return null;
			}
		});				
		
		gridPreguntas.component();
						

	}
	
	private void agregar(DiccionarioItem it, Map<Integer,DiccionarioItem> mapPadres, String o_desc) throws Exception {
		StringBuilder sb = new StringBuilder();
		if(it.padre!=null) {
			DiccionarioItem padre = mapPadres.get(it.padre);
			if(padre!=null)  {
				sb.append(padre.getNombreEtiqueta()+"\n");
			}
		}
		sb.append(it.getNombreEtiqueta());
		if(!o_desc.isEmpty()) {
			sb.append(o_desc);
		}
		
		RadioGroupOtherField rg = gridPreguntas.agregar(it.id+"","1", sb.toString());
		if(getTipoItem()==TipoItem.PRODUCTO) {
			rg.getRadioButton(0).setText("1. Observar");
			rg.getRadioButton(1).setVisibility(View.GONE);
			rg.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
			//rg.size(rg.getHeight(), 250);
		}
		else {
			rg.getRadioButton(0).setText("1. Con error");
			rg.getRadioButton(1).setText("2. Sin error");
			rg.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);			
		}
		
		if(gridPreguntas.isActivarNoCorresponde()) {
			rg.getRadioButton(2).setText("3. No se aplicó");
			
			List<FuncionParseada> listReglas = it.getListaReglas();
			boolean b = new ColeccionDecorator<FuncionParseada>(listReglas).alguno(new Predicado1<FuncionParseada>() {						
				@Override
				public boolean valorVerdad(FuncionParseada obj) {							
					return "NA".equals(obj.getNombre());
				}
			});
			if(!b) {
				DiccionarioItem itPadre = diccionarioService.findDiccionarioItemById(it.padre+"");
				if(itPadre!=null) {
					listReglas = itPadre.getListaReglas();
					b = new ColeccionDecorator<FuncionParseada>(listReglas).alguno(new Predicado1<FuncionParseada>() {						
						@Override
						public boolean valorVerdad(FuncionParseada obj) {							
							return "NA".equals(obj.getNombre());
						}
					});
				}
			}
			
			if(!b) {
				DiccionarioSeccion itSeccion = diccionarioService.findDiccionarioSeccionById(it.seccion+"");
				if(itSeccion!=null) {
					listReglas = itSeccion.getListaReglas();
					b = new ColeccionDecorator<FuncionParseada>(listReglas).alguno(new Predicado1<FuncionParseada>() {						
						@Override
						public boolean valorVerdad(FuncionParseada obj) {							
							return "NA".equals(obj.getNombre());
						}
					});
				}
			}
			
			if(!b) {
				rg.getRadioButton(2).setVisibility(View.GONE);
			}
			else {
				rg.size(rg.getHeight()+120, 200);
			}
		}		
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		LinearLayout ly;
		LinearLayout ly1;
		LinearLayout ly2;
		LinearLayout ly3;
		LinearLayout ly4;
		LinearLayout ly5;

//		contenedor.addView(ly=createQuestionSection(R.string.P_sup_110d1_obs,rg110d1));
//		in110d1.setContenedor(new ContenedorGoneView(ly));
		
		if(codigo.equals("8")){
			//contenedor.addView(ly=createQuestionSection(R.string.P_sup_110d1_obs,rg110d1));
			//in110d1.setContenedor(new ContenedorGoneView(ly));
			contenedor.addView(ly1=createQuestionSection(R.string.P_sup_110t1,rg110t1));
			in110t1.setContenedor(new ContenedorGoneView(ly1));
			contenedor.addView(ly2=createQuestionSection(R.string.P_sup_110t2,rg110t2));
			in110t2.setContenedor(new ContenedorGoneView(ly2));
			contenedor.addView(ly3=createQuestionSection(R.string.P_sup_110t3,rg110t3));
			in110t3.setContenedor(new ContenedorGoneView(ly3));
			contenedor.addView(ly4=createQuestionSection(R.string.P_sup_110t4,rg110t4));
			in110t4.setContenedor(new ContenedorGoneView(ly4));
			contenedor.addView(ly5=createQuestionSection(R.string.P_sup_obs_tipo_error,txtObs));
			inObs.setContenedor(new ContenedorGoneView(ly5));
			
		}else {
			if(getTipoItem()==TipoItem.PERSONA) {//28
				ly = createQuestionSection(0,Gravity.CENTER,LinearLayout.HORIZONTAL,btnNuevaPersona,btnEditarPersona,spnPersonas);
				contenedor.addView(createQuestionSection(R.string.P_sup_preguntas,ly,gridPreguntas));
			}
			else {
				contenedor.addView(createQuestionSection(R.string.P_sup_preguntas,gridPreguntas));
			}		
			
		}
		


	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		
		hogar0bFragment = (Hogar0bFragment)getParent();
		
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		ultimaVisita = hogarService.findUltimaSupervisionByHogar(hogar);			
				
		switch(getTipoItem()) {
			case HOGAR:
				gridPreguntas.setValue(new OnSetValue() {		
					@Override
					public String getValue(Pregunta it) throws Exception {
						SupervisionItemHogar s = supervisionService.findItemHogarByID(hogar, it.getCodigo());
						return s!=null && s.tiene_error!=null ? s.tiene_error+"" : null;
					}
	
					@Override
					public String getEspecifique(Pregunta p) {
						return null;
					}
				});
				actualizarGridPreguntas();
				break;
			case PERSONA:
				ObservacionPersonasDialog.actualizarComboPersonas(hogar, null, inPersonas);
				actualizarGridPreguntas();
				break;
			case PRODUCTO:
				actualizarValoresProducto(null);
				gridPreguntas.iterarItemsRadioGroup(new GridFormComponent.OnIterarItemRadioGroup() {					
					@Override
					public void iterar(RespuestaRadioGroup rl) throws Exception {
						rl.getRadioByValor(2).setEnabled(false);
					}
				});
				//actualizarGridPreguntas();
				break;
			default:
				break;		
		}
		
		in110d1.setRelevancia(false);
		if(getTipoItem()==TipoItem.CAP_AGUA) {
			in110d1.setRelevancia(true);
		}
		
		//String val = enaho01Service.findDescripcionOtrosHogarById(hogar, in110d1.getPregunta().getNombre(), "0");
		//in110d1.setValor(val);
		
		String val1 = enaho01Service.findDescripcionOtrosHogarById(hogar, in110t1.getPregunta().getNombre(), "0");
		in110t1.setValor(val1);
		
		String val2 = enaho01Service.findDescripcionOtrosHogarById(hogar, in110t2.getPregunta().getNombre(), "0");
		in110t2.setValor(val2);
		
		String val3 = enaho01Service.findDescripcionOtrosHogarById(hogar, in110t3.getPregunta().getNombre(), "0");
		in110t3.setValor(val3);
		
		String val4 = enaho01Service.findDescripcionOtrosHogarById(hogar, in110t4.getPregunta().getNombre(), "0");
		in110t4.setValor(val4);
		
		String val5 = enaho01Service.findDescripcionOtrosHogarById(hogar, inObs.getPregunta().getNombre(), "0");
		inObs.setValor(val5);
		
//		DiccionarioSeccion s = diccionarioService.findDiccionarioSeccionById(codigo);
//		if(s.seccion_padre!=null) {
//			s = diccionarioService.findDiccionarioSeccionById(s.seccion_padre+"");
//			if(s!=null) {
//				if(s.id==2) {
//					String p201 = hogar0bFragment.inPersonas.getValor();
//					inPersonas.setValor(p201);
//				}
//			}
//		}
		
	}
	
	private void actualizarValoresProducto(String codigo) throws Exception {
		gridPreguntas.setValueUnoOTodos(codigo,"1",new OnSetValue() {		
			@Override
			public String getValue(Pregunta it) throws Exception {
				Integer tiene = supervisionService.tienenItemsConErrorByProductoOAnexo601HogarCategoria(hogar, it.getCodigo());						
				//return tiene!=null ? tiene+"" : null;
				if(tiene!=null && tiene!=null) {
					return tiene==1 || tiene==2 ? "1" : tiene+""; 
				}
				return null;
			}

			@Override
			public String getEspecifique(Pregunta p) {
				return null;
			}
		});
	}
	
	@Override
	public TipoItem getTipoItem() {
		if("32".equals(getCodigo()))
			return TipoItem.PRODUCTO;//DIALOGO:1.OBSERVAR
		if("8".equals(getCodigo()))
			return TipoItem.CAP_AGUA;//DIALOGO DE EVALUACION DE AGUA		
//		DiccionarioItem di = diccionarioService.findDiccionarioItemById(getCodigo());
//		try {
//			if(di.tieneRegla("H")) {
//				return TipoItem.HOGAR;
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
		return btnNuevaPersona!=null ? TipoItem.PERSONA : TipoItem.HOGAR;//DIALOGO:1.CON ERROR,2.SIN ERROR,3.NO SE APLICO
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		boolean b = gridPreguntas.guardar() && fAgua.guardar();
		System.out.println("JUCEX1: "+getTipoItem());
		System.out.println("JUCEX2: "+getCodigo());
		if(getTipoItem()==TipoItem.PERSONA) {
			if("9".equals(getCodigo())) {
				if(b) {
					CuestionarioContext cc = (CuestionarioContext)this.getActivity();
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), cc);
					d.setMensaje("Desea continuar con otra persona?");
					d.setBotonesSiNo();
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {				
						@Override
						public void onCerrar() throws Exception {
							// TODO Auto-generated method stub
							
						}
						
						@Override
						public void onCancelar() throws Exception {
							ObservacionEntrevistasDialog1.this.dismiss();
						}
						
						@Override
						public boolean onAceptar() throws Exception {						
							btnNuevaPersona.requestFocus();
							return true;
						}
					});
					d.show();
				}
				return false;
			}
			else {
				return b;
			}
		}else if(getTipoItem()==TipoItem.CAP_AGUA && inObs.getValor().equals("") && (in110t1.getValor().equals("2") || in110t2.getValor().equals("2") || in110t3.getValor().equals("2") || in110t4.getValor().equals("2"))) {
			if(b) {
				CuestionarioContext cc = (CuestionarioContext)this.getActivity();
				CancelarDialogEnaho d = new CancelarDialogEnaho(getActivity(), cc);
				d.setMensaje("Si marco una opcion NO,"
						+ " debe ingresar OBSERVACIONES");
				//d.setBotonesSiNo();
				d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {				
					@Override
					public void onCerrar() throws Exception {
						// TODO Auto-generated method stub
						
					}
					
					@Override
					public void onCancelar() throws Exception {
						ObservacionEntrevistasDialog1.this.dismiss();
					}
					
					@Override
					public boolean onAceptar() throws Exception {						
						//btnNuevaPersona.requestFocus();
						return true;
					}
				});
				d.show();
			}
			return false;
		}
		else {
			return b;
		}
	}
	
	@Override
	public void onDismiss(DialogInterface dialog) {
		super.onDismiss(dialog);
		try {
			hogar0bFragment.actualizarGridObservacionesPorCambioDeItems(getCodigo());
		} catch (Exception e) {
			manejarExcepcion(e);
		}
	}
	
	public void actualizarGridPreguntas() throws Exception {
		
		gridPreguntas.iterarItemsRadioGroup(new GridFormComponent.OnIterarItemRadioGroup() {			
			@Override
			public void iterar(RespuestaRadioGroup rl) throws Exception {				
				DiccionarioItem di = diccionarioService.findDiccionarioItemById(rl.getPregunta().getCodigo());
				if(di.reglas_seccion!=null) {
					Boolean corresponde = true;
					List<FuncionParseada> funciones = new StringParseableDecorator(di.reglas_seccion).parsearFunciones();
					for(FuncionParseada f : funciones) {
						if("EDAD".equalsIgnoreCase(f.getNombre())) {
							SupervisionCap200 c = null;
							if(inPersonas.getValor()!=null) {
								c = supervisionService.findCap200ByID(hogar, inPersonas.getValor());
							}
							if(c!=null) {
								int edad = StringUtil.StringtoInt(c.p208a);
								int a = StringUtil.StringtoInt(f.getArgumentos().get(0));
								if(f.getArgumentos().size()>1) {
									int b = StringUtil.StringtoInt(f.getArgumentos().get(1));
									corresponde = (edad>=a && edad<=b);
								} else {
									corresponde = edad>=a;
								}								
							}
							else {
								corresponde = false;
							}
							RadioGroup rg = (RadioGroup) rl.getView();
							if(corresponde) {					
								rg.setEnabled(true);
								if("3".equals(rl.getValor())) {
									rl.setValor((Integer)null);
								}
							}
							else {
								rl.setValor("3");
								rg.setEnabled(false);					
							}
							
							break;
						}
					}
				}
				
				
			}
		});
		
	}

	@Override
	public String getP201Seleccionado() throws Exception {
		return inPersonas.getValor();
	}

	@Override
	public void onDespuesGuardarSubdialogoItems(String codigo) throws Exception {
		if(getTipoItem()==TipoItem.PRODUCTO)
			actualizarValoresProducto(codigo);
	}

	@Override
	public SpinnerFieldInput getInputPersonas() {
		return inPersonas;
	}

	@Override
	public void onDespuesActualizarComboPersonas(String p201) throws Exception {
		actualizarGridPreguntas();
	}
	
}