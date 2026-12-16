package gob.inei.enaho.fragment.supervisor.dialog;

import java.util.List;

import android.util.Log;
import android.view.Gravity;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.AnexoEntity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.DiccionarioItem;
import gob.inei.enaho.model.entity.DiccionarioSeccion;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.model.entity.SupervisionHogarAnexo601;
import gob.inei.enaho.model.entity.SupervisionHogarProducto;
import gob.inei.enaho.model.entity.SupervisionItemHogar;
import gob.inei.enaho.model.entity.SupervisionItemPersona;
import gob.inei.enaho.model.entity.SupervisionParametrosEvaluacionEntity;
import gob.inei.enaho.model.entity.VisitaSupervisorEntity;
import gob.inei.enaho.service.DiccionarioService;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SupervisionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion0;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class ObservacionEntrevistasDialog2
extends DialogFragmentComponentItem
{
	Formulario f;
	private Hogar hogar;
	private Cap200Entity miembro;
	private VisitaSupervisorEntity ultimaVisita;
	private final SupervisionService supervisionService = AppContext.getServices().getSupervisionService();
	private final DiccionarioService diccionarioService = AppContext.getServices().getDiccionarioService();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private ObservacionEntrevistasPadre parent;	
	
	@FieldAnnotation(orderIndex = 1)
	public CheckGroupOtherField cgTipoErrores;
	public CheckGroupOtherFieldInput inTipoErrores;
	
	public RadioGroupOtherField rgParametros[] = new RadioGroupOtherField[5];
	public RadioGroupOtherFieldInput inParametros[] = new RadioGroupOtherFieldInput[5];
	
//	@FieldAnnotation(orderIndex=2)
//	public SpinnerField spnUbicacionError;
//	public SpinnerFieldInput inUbicacionError;
	public CheckGroupOtherField cgUbicacionError;
	public CheckGroupOtherFieldInput inUbicacionError;
	
//	@FieldAnnotation(orderIndex=3)
	public TextAreaField txtObs;
	public Input1 inObs;
	
//	private SupervisionItemHogar cap;
	public TextField txtCodigoENAPROM;
	private Input1 inCodigoENAPROM;
	private boolean precodificado = true;
	
	private String title1="Omisión";
	private String title2="Sondeo";
	private String title3="Concepto";
	private String title4="Forma de realizar la pregunta";
	
	private TipoItem getTipoItem() throws Exception {
		DiccionarioItem di = diccionarioService.findDiccionarioItemById(getCodigo());
		System.out.println("JUCE: CODE"+getCodigo());
		
//		if(getCodigo().equals("1310") || getCodigo().equals("1311") || getCodigo().equals("1312") || getCodigo().equals("1313") || 
//		   getCodigo().equals("1314") || getCodigo().equals("1315") || getCodigo().equals("1316") || getCodigo().equals("1317")) {
//			title1="SI";
//			title2="NO";
//			title3="NO SABE";
//			title4="NO RESPONDE";
//		}
		if(di!=null && di.tieneRegla("H")) {
			return TipoItem.HOGAR;
		}
		else {
			return parent.getTipoItem();
		}
	}
	
	@Override
	protected void buildFields(final String codigo) throws Exception {
				
		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		parent = (ObservacionEntrevistasPadre)getParent();
		f = new Formulario(cc);
				
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		if(getTipoItem()==TipoItem.PERSONA) {
			miembro = new Cap200Entity();
			miembro.conglome = hogar.getVivienda().getConglomerado().getCodigo();
			miembro.vivienda = hogar.getVivienda().getCodigo();
			miembro.hogar = hogar.getCodigoString();
			miembro.p201 = parent.getP201Seleccionado();
		}
//		Integer mes = Integer.valueOf(conglome.getMes().getCodigo());
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());				
				reg.agregar("VISITA", ultimaVisita.visita+"");
				reg.agregar("TIENE_ERROR", "1");
				
				if(StringUtil.esVacioONulo(reg.getValorString("OBSERVACIONES"))) {
					reg.eliminar("OBSERVACIONES");
				}
				
				switch(getTipoItem()) {
					case HOGAR:
						reg.agregar("ITEM", codigo);
						supervisionService.guardarItemHogar(reg);
						break;
					case PERSONA:
						reg.agregar("ITEM", codigo);
						String p201 = parent.getP201Seleccionado();
						reg.agregar("P201", p201);
						supervisionService.guardarItemPersona(reg);
						break;
					case PRODUCTO:
						reg.agregar("CATEGORIA", codigo.substring(0,2));
						reg.agregar("CODIGO", codigo.substring(2,4));						
						if(precodificado) {
							reg.eliminar("PRODUC61");
							supervisionService.guardarHogarProducto(reg);
						}
						else {
							reg.agregar("NOMBRE", getNombreItem());
							supervisionService.guardarHogarAnexo601(reg);
						}						
						break;
					default:
						break;	
				}
			}
		});
			
		if(Configuracion.FUNCIONALIDAD_SUPERVISION_OBSERVACION_PARAMETROSEVALUACION)
			procesarInputParametrosHogar(codigo);
		

				
		cgTipoErrores = new CheckGroupOtherField(this.getActivity(),"0",altoComponente,WRAP_CONTENT);
		inTipoErrores = (CheckGroupOtherFieldInput) new CheckGroupOtherFieldInput(cgTipoErrores)
		.agregar("1",title1,"TIPO_ERROR1")
		.agregar("2",title2,"TIPO_ERROR2")
		.agregar("3",title3,"TIPO_ERROR3")
		.agregar("4",title4,"TIPO_ERROR4")
		.setValorPorDefecto("0")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(inParametros[0]!=null) {
					inParametros[0].setRelevancia(valor.contains("1"));
					inParametros[1].setRelevancia(valor.contains("2"));
					inParametros[2].setRelevancia(valor.contains("3"));
					inParametros[3].setRelevancia(valor.contains("4"));
					if(inParametros[4]!=null) {
						inParametros[4].setRelevancia(valor.contains("5"));
					}
				}								
			}
		})
		;
		if(inParametros[4]!=null) {
			inTipoErrores.agregar("5", "Diligenciamiento","TIPO_ERROR5");
		}
		f.agregar(inTipoErrores);		
				
		/*
		spnUbicacionError = EnahoUtil.getSpinnerField(getActivity(), altoComponente,500);
		inUbicacionError = new SpinnerFieldInput(spnUbicacionError)
		.agregar("1", "Frecuencia")
		.agregar("2", "Cantidad")
		.agregar("3", "Lugar de compra")
		.agregar("4", "Monto")
		;
		if(parent.getTipoItem()==TipoItem.PRODUCTO) {
			f.agregar("UBICACION_ERROR",inUbicacionError);
		}
		*/
		cgUbicacionError = new CheckGroupOtherField(this.getActivity(),"0",altoComponente,WRAP_CONTENT);
		inUbicacionError = (CheckGroupOtherFieldInput) new CheckGroupOtherFieldInput(cgUbicacionError)
		.agregar("1", "Frecuencia","UBICACION_ERROR1")
		.agregar("2", "Cantidad","UBICACION_ERROR2")
		.agregar("3", "Lugar de compra","UBICACION_ERROR3")
		.agregar("4", "Monto","UBICACION_ERROR4")
		.setValorPorDefecto("0");
		if(parent.getTipoItem()==TipoItem.PRODUCTO) {
			f.agregar(inUbicacionError);
		}
		
		
		txtObs = new TextAreaField(getActivity()).size(altoComponente*3, 400).maxLength(250).soloTextoNumero();
		inObs = new TextAreaFieldInput(txtObs);		
		f.agregar("OBSERVACIONES",inObs);	
		
		if(getTipoItem()==TipoItem.PRODUCTO) {
			txtCodigoENAPROM = new TextField(getActivity()).size(altoComponente, 100).readOnly().alfanumerico();
			inCodigoENAPROM = new TextFieldInput(txtCodigoENAPROM).setRequerido(false);		
			f.agregar("PRODUC61",inCodigoENAPROM);
		}
		
		f.addRestriccion(new Restriccion0() {			
			@Override
			public String validar() throws Exception {				
				String cbError = "234";
				String inError = inTipoErrores.getValor();
				if(cbError.matches(".*["+inError+"].*") && inObs.getValor().isEmpty()){
					return "Si Marco las OPCIONES (2,3 ó 4) debe completar OBSERVACIONES";
				}				
				
				if(ultimaVisita.isCerrada())
					return "Debe abrir una visita para poder grabar.";			
				
				if(inParametros[0]!=null) {
					boolean valido = false;
					for(int i=0;i<5;i++) {
						if(inParametros[i]!=null && !inParametros[i].isVacio()) {
							valido = true;
							break;
						}
					}
					if(!valido) {
						return "Debe indicar algún tipo de error";
					}
				}		
				
				return null;
			}
		});		
						
		f.setRequeridoInicial(true);
		inObs.setRequerido(false);
	}
	
	private void procesarInputParametrosHogar(final String codigo) throws Exception {
		DiccionarioItem di = diccionarioService.findDiccionarioItemById(codigo);
		DiccionarioSeccion ds = diccionarioService.findDiccionarioSeccionById(di.seccion+"");
		int n=4;
		if(di.tieneRegla("TI5") || (ds!=null && ds.tieneRegla("TI5"))) {
			n = 5;
		}
		for(int i=0;i<n;i++) {
			List<SupervisionParametrosEvaluacionEntity> lista;
			String opcion = (i+1)+"";
			lista = supervisionService.findSupervisionParametrosEvaluacionByItem_Opcion(codigo,opcion);		
			if(lista.isEmpty() && di.seccion!=null) {
				lista = supervisionService.findSupervisionParametrosEvaluacionBySeccion_Opcion(di.seccion+"",opcion); 
			}
			
			if(!lista.isEmpty()) {
				rgParametros[i] = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente*3);
				rgParametros[i].setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
				inParametros[i] = new RadioGroupOtherFieldInput(rgParametros[i]);
				final String pregunta = "PE"+opcion;
				for(SupervisionParametrosEvaluacionEntity s : lista) {
					if(s.tipo_otro!=null && s.tipo_otro==1) {
						inParametros[i].agregarOtro(s.codigo+"", s.descripcion, new Input1Listener() {
							
							@Override
							public String onSetValor() throws Exception {
								switch(getTipoItem()) {
									case HOGAR:
										return enaho01Service.findDescripcionOtrosHogarById(hogar, pregunta, "1");
									case PERSONA:
										return enaho01AService.findDescripcionOtrosPersonaById(miembro, pregunta, "1");
									case PRODUCTO:
										return enaho01Service.findDescripcionOtrosHogarById(hogar, pregunta, codigo);
									default:
										break;	
								}
								return null;
							}
							
							@Override
							public void onGuardar(String valor) throws Exception {								
								switch(getTipoItem()) {
									case HOGAR:
										enaho01Service.guardarOtrosHogar(hogar, pregunta, "1", valor);
										break;
									case PERSONA:
										enaho01AService.guardarOtrosPersona(miembro, pregunta, "1", valor);
										break;
									case PRODUCTO:	
										enaho01Service.guardarOtrosHogar(hogar, pregunta, codigo, valor);
									default:
										break;	
								}
							}
						});
					}
					else {
						inParametros[i].agregar(s.codigo+"", s.descripcion);
					}
				}
				inParametros[i].setRequerido(false);
				f.agregar(pregunta, inParametros[i]);
			}
		}
	}
		
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		LinearLayout ly;
		contenedor.addView(createQuestionLabel(getTitulo()));
		contenedor.addView(ly=createQuestionSection(R.string.P_sup_tipo_error,cgTipoErrores));
		inTipoErrores.setContenedor(new ContenedorGoneView(ly));
		
		if(inParametros[0]!=null) {
			if(inParametros[0]!=null) {
				contenedor.addView(ly=createQuestionSection(createQuestionLabel("1. Omision"),rgParametros[0]));
				inParametros[0].setContenedor(new ContenedorGoneView(ly));
			}
			if(inParametros[1]!=null) {
				contenedor.addView(ly=createQuestionSection(createQuestionLabel("2. Sondeo"),rgParametros[1]));
				inParametros[1].setContenedor(new ContenedorGoneView(ly));
			}
			if(inParametros[2]!=null) {
				contenedor.addView(ly=createQuestionSection(createQuestionLabel("3. Concepto"),rgParametros[2]));
				inParametros[2].setContenedor(new ContenedorGoneView(ly));
			}
			if(inParametros[3]!=null) {
				contenedor.addView(ly=createQuestionSection(createQuestionLabel("4. Forma de preguntar"),rgParametros[3]));
				inParametros[3].setContenedor(new ContenedorGoneView(ly));
			}
			if(inParametros[4]!=null) {
				contenedor.addView(ly=createQuestionSection(createQuestionLabel("5. Diligenciamiento"),rgParametros[4]));
				inParametros[4].setContenedor(new ContenedorGoneView(ly));
			}
		}
		
		contenedor.addView(ly=createQuestionSection(R.string.P_sup_ubicacion_error,cgUbicacionError));
		inUbicacionError.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(R.string.P_sup_obs_tipo_error,txtObs));
		inObs.setContenedor(new ContenedorGoneView(ly));
		
		if(txtCodigoENAPROM!=null) {
			LinearLayout lyENAPROM = new LinearLayout(getActivity());
			lyENAPROM.addView(new LabelComponent(getActivity()).text(R.string.p601_cod_enaprom).textSize(20));
			lyENAPROM.addView(txtCodigoENAPROM);
			lyENAPROM.setGravity(Gravity.CENTER);
			contenedor.addView(ly=createQuestionSection(lyENAPROM));
			inCodigoENAPROM.setContenedor(new ContenedorGoneView(ly));
		}
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {		
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		parent = (ObservacionEntrevistasPadre)getParent();
		
		//hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		ultimaVisita = hogarService.findUltimaSupervisionByHogar(hogar);
//		ultimaVisita = parent.ultimaVisita;		
//		DiccionarioItem it;
		
		if(Configuracion.FUNCIONALIDAD_SUPERVISION_OBSERVACION_PARAMETROSEVALUACION)
			inTipoErrores.setRelevancia(inParametros[0]==null);
		
		if(inUbicacionError!=null)
			inUbicacionError.setRelevancia(false);
		
		switch(getTipoItem()) {
		case HOGAR:
			SupervisionItemHogar cap1 = supervisionService.findItemHogarByID(hogar, codigo);
			UtilDNCE.entityToFormulario(cap1, f);
			/*
			if(inParametros[0]!=null && cap1!=null) {//por alguna razon el entityToFormulario() no asigna
				inParametros[0].setValor(cap1.pe1);
				inParametros[1].setValor(cap1.pe2);
				inParametros[2].setValor(cap1.pe3);
				inParametros[3].setValor(cap1.pe4);
				if(inParametros[4]!=null) {
					inParametros[4].setValor(cap1.pe5);
				}
			}
			*/
//			it = diccionarioService.findDiccionarioItemById(codigo);
			break;
		case PERSONA:
			SupervisionItemPersona cap2 = supervisionService.findItemPersonaByID(hogar,parent.getP201Seleccionado(), codigo);
			UtilDNCE.entityToFormulario(cap2, f);
			/*
			if(inParametros[0]!=null && cap2!=null) {//por alguna razon el entityToFormulario() no asigna
				inParametros[0].setValor(cap2.pe1);
				inParametros[1].setValor(cap2.pe2);
				inParametros[2].setValor(cap2.pe3);
				inParametros[3].setValor(cap2.pe4);
				if(inParametros[4]!=null) {
					inParametros[4].setValor(cap2.pe5);
				}
			}
			*/
//			it = diccionarioService.findDiccionarioItemById(codigo);
			break;
		case PRODUCTO:
			inUbicacionError.setRelevancia(false);
			String categoria = codigo.substring(0,2);
			String orden = codigo.substring(2,4);			
			List<ProductoEntity> productos = hogarService.findProductosByCategoria(categoria);
			int nOrden = Integer.parseInt(orden);
			if(nOrden <= productos.size()) { //PRODUCTOS SETEADOS EN TABLA			
				precodificado = true;
				SupervisionHogarProducto cap3a = supervisionService.findItemHogarProductoByID(hogar,categoria,orden);
				f.eliminarInput("PRODUC61");
				UtilDNCE.entityToFormulario(cap3a, f);
				
				ProductoEntity p =  hogarService.findProductoByCategoriaCodigo(categoria+orden);
				//produc61 = p.produc61;
				if(p != null) {
					inCodigoENAPROM.setValor(p.produc61);
				}else {
					inCodigoENAPROM.setValor("000000");
				}
				
			}
			else {//PRODUCTOS AGREGADO DE OTROS
				precodificado = false;
				SupervisionHogarAnexo601 cap3b = supervisionService.findItemHogarAnexo601ByID(hogar,categoria,orden);
				UtilDNCE.entityToFormulario(cap3b, f);
				
				String ordenInicial = ObservacionEntrevistasProductosDialog1.calcularOrdenInicialDeAnexo(orden, productos);
				AnexoEntity a =  enaho01Service.findByAnexosByPregunta("601", categoria,ordenInicial);
				//produc61 = a.produc61;
				if(a != null) {
					inCodigoENAPROM.setValor(a.produc61);
				}else {
					inCodigoENAPROM.setValor("000000");
				}
				
			}
			
			/*
			if(inParametros[0]!=null && cap3!=null) {//por alguna razon el entityToFormulario() no asigna
				inParametros[0].setValor(cap3.pe1);
				inParametros[1].setValor(cap3.pe2);
				inParametros[2].setValor(cap3.pe3);
				inParametros[3].setValor(cap3.pe4);
				if(inParametros[4]!=null) {
					inParametros[4].setValor(cap3.pe5);
				}
			}
			*/			
			break;
		default:
			break;		
		}
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		boolean b = f.guardar();
		if(b) {
			parent.onDespuesGuardarSubdialogoItems(getCodigo());
		}
		return b;
	}
	
}
