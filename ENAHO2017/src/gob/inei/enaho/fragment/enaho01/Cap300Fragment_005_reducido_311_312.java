package gob.inei.enaho.fragment.enaho01;


import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import android.view.View;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.GridFormComponent.Valor;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.GridFormComponentRestriccion;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P311Dialog;
import gob.inei.enaho.fragment.enaho01a.dialog.P312Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion0;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorObject;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;

public class Cap300Fragment_005_reducido_311_312 
extends Enaho01AFragment {
	

	public Hogar hogar;
	
	@FieldAnnotation(orderIndex=1) 
	public SpinnerField spnP300I; 
	SpinnerFieldInput inP300I;
	
	LinearLayout ly311;
	GridFormComponent gf311;
	@FieldAnnotation(orderIndex=2) 
	public RadioGroupOtherField rg311_1;
	@FieldAnnotation(orderIndex=3) 
	public RadioGroupOtherField rg311_2;
	@FieldAnnotation(orderIndex=4) 
	public RadioGroupOtherField rg311_3;
	@FieldAnnotation(orderIndex=5) 
	public RadioGroupOtherField rg311_4;
	@FieldAnnotation(orderIndex=6) 
	public RadioGroupOtherField rg311_5;
	@FieldAnnotation(orderIndex=7) 
	public RadioGroupOtherField rg311_6;
	@FieldAnnotation(orderIndex=8) 
	public RadioGroupOtherField rg311_7;
	@FieldAnnotation(orderIndex=9) 
	public RadioGroupOtherField rg311_8;
	@FieldAnnotation(orderIndex=10) 
	public RadioGroupOtherField rg311_9;
//	ButtonComponent btnP311;
	
	GridFormComponent gf312;
	@FieldAnnotation(orderIndex=11) 
	public RadioGroupOtherField rg312_1;
	@FieldAnnotation(orderIndex=12) 
	public RadioGroupOtherField rg312_2;
	public TextField textOtro;
	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
	private Formulario f;
	public Cap200Entity miembro;		
	public CAMPOENA01A_CAP_300 cap300;

	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 300";
	}
	
	private void setearMiembro() {
		miembro = enaho01Service.findCap200EntityByID(hogar, "01");//no considerar orden, porque el orden varia
		if(miembro==null) {
			miembro = enaho01Service.findCap200EntityByOrden(hogar, "01");
		}
		getActivityParent().setMiembro(miembro);
	}
	
	@Override
	protected void buildFields() throws Exception {
		hogar = this.getActivityParent().getHogar();
		setearMiembro();
				
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				if(EnahoUtil.aplicarCuestionarioCovidReducido(getParent(),miembro)) {
					reg.iterar(new Command1<ValorObject>() {					
						@Override
						public void execute(ValorObject obj) throws Exception {
							enaho01AService.guardarOtrosPersona(miembro, obj.getColumna(), "0", obj.toString());
						}
					});			
				}
			}
		});
			
		
		spnP300I=EnahoUtil.getSpinnerField(getActivity(), altoComponente,800);
		inP300I = new SpinnerFieldInput(spnP300I);
		f.agregar("CODINFOR_P311",inP300I);
		
		/////////////////////////////////////////////////
		
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(getActivity(), miembro);
		
		gf311 = new GridFormComponent(this, altoComponente, 560, P311Dialog.class);
		
		if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL || t==TipoCuestionario.COVID19_REDUCIDO_AGO) {
			rg311_1 = gf311.agregar("1","02", "Uniformes, calzado escolar, útiles escolares, textos, matrícula, APAFA, mochilas, etc.?");			
		}
		else {			
			rg311_1 = gf311.agregar("1","01", "Uniforme escolar?",new OpcionesGridForm().setBoton(crearBotonSondeo("311", "01")));
			rg311_2 = gf311.agregar("2","01", "Calzado escolar?",new OpcionesGridForm().setBoton(crearBotonSondeo("311", "02")));
			rg311_3 = gf311.agregar("3","01", "Libros y textos?",new OpcionesGridForm().setBoton(crearBotonSondeo("311", "03")));		
			rg311_4 = gf311.agregar("4","01", "Útiles escolares?",new OpcionesGridForm().setBoton(crearBotonSondeo("311", "04")));		
			rg311_5 = gf311.agregar("5","01", "Matrícula?",new OpcionesGridForm().setBoton(crearBotonSondeo("311", "05")));		
			rg311_6 = gf311.agregar("6","01", "APAFA?",new OpcionesGridForm().setBoton(crearBotonSondeo("311", "06")));		
			//textOtro = gf311.agregarEspecifiqueSoloLectura("7","00","Otros (fotocopias, cuotas extraordinarias, etc.)?").textField;
			textOtro = gf311.agregarEspecifiqueSoloLectura("7","00","Otros (fotocopias, cuotas extraordinarias, etc.)?",new OpcionesGridForm().setBoton(crearBotonSondeoEspecial("311", "07"))).textField;
			//gf311.agregarEspecifiqueSoloLectura("7","00","Otros (fotocopias, cuotas extraordinarias, etc.)?").textField.setEnabled(false);
			
			rg311_8 = gf311.agregar("8","01","Laptop del Programa \"Una Laptop por Niño\"?");
			rg311_9 = gf311.agregar("9","01","Tablet - MINEDU");
		}
		
		gf311.setRequerido(true);
			
		gf311.setRestriccionInmediata(new GridFormComponentRestriccion() {
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
//				String c301a = cap300.p301a == null ? "" : cap300.p301a;
//				int n301a = StringUtil.StringtoInt(cap300.p301a);				
				
				return null;
			}
		});	
		
		gf311.setAdvertenciaInmediata(new GridFormComponentRestriccion() {			
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				if(valor==Valor.NO) {
//					String c304a = cap300.p304a; if (c304a==null) c304a="";
//					String c308a = cap300.p308a == null ? "" : cap300.p308a;
//					String c310a = in310A.getValor();
//					
//					if(codigo.equals("3")) {
//						if((c304a!=null && c304a.matches("[123]") || (c308a!=null && c308a.matches("[123]")) ) && (c310a!=null && c310a.equals("1"))) {
//							return "Por responder SI en la Pregunta 310A, podría corresponderle GASTOS POR LIBROS Y TEXTOS";							
//						}							
//					}
				}
				return null;
			}
		});
	
		
		gf311.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public void onLimpiar(Pregunta pregunta) throws Exception {
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("P311N", pregunta.getCodigo());
				reg.agregar("P311N1", pregunta.getSubCodigo());
				
				reg.agregar("P311", pregunta.getRespuesta().getValor());
				reg.agregar("P311A1", null);
				reg.agregar("P311A2", null);
				reg.agregar("P311A3", null);
				reg.agregar("P311A4", null);
				reg.agregar("P311A5", null);
				reg.agregar("P311A6", null);
				reg.agregar("P311A7", null);
				
				reg.agregar("P311B", null);
				reg.agregar("P311C", null);
				reg.agregar("P311D", null);
				reg.agregar("P311E", null);
				
				reg.agregar("COMPLETO", "1");				
				enaho01AService.guardarCap311(reg);
				//enaho01AService.eliminar311OtrosAll(hogar, pregunta.getCodigo(), pregunta.getSubCodigo(), "P311A-"+pregunta.getCodigo(),"P311A",pregunta.getCodigo()+pregunta.getSubCodigo(),miembro.p201);
			}
			
			@Override
			public void onGuardar(Pregunta pregunta) throws Exception {				
				if(pregunta.isEspecifique()) {
					//enaho01AService.guardarOtrosPersona(miembro, "P311", pregunta.getCodigo(), pregunta.getEspecifique());
				}
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				return null;
			}
		});
				
		/////////////////////////////////////////////////
		
		gf312 = new GridFormComponent(this, altoComponente, 560, P312Dialog.class);
		rg312_1 = gf312.agregar("1", "Pensión mensual de enseñanza?");
		if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL || t==TipoCuestionario.COVID19_REDUCIDO_AGO) {
			
		}
		else {
			rg312_2 = gf312.agregar("2", "Movilidad particular al centro de enseñanza?");
		}
		
		gf312.setRequerido(true);
		
		gf312.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public void onLimpiar(Pregunta pregunta) throws Exception {
								
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				String p = "P312"+pregunta.getCodigo();
				reg.agregar(p, pregunta.getRespuesta().getValor());
				
				reg.agregar(p+"A1", null);
				reg.agregar(p+"A2", null);
				reg.agregar(p+"A3", null);
				reg.agregar(p+"A4", null);
				reg.agregar(p+"A5", null);
				reg.agregar(p+"A6", null);
				
				reg.agregar(p+"B", null);
				reg.agregar(p+"C", null);
				reg.agregar(p+"D", null);
				
				enaho01AService.guardarCap300(reg,true);
			}
			
			@Override
			public void onGuardar(Pregunta pregunta) throws Exception {
				
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				return null;
			}
		});
		
		gf312.setRestriccionInmediata(new GridFormComponentRestriccion() {
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
//				String c303 = cap300.p303;   if (c303==null) c303="";
//				String c304a = cap300.p304a;   if (c304a==null) c304a="";
//				String c304d = cap300.p304d == null ? "" : cap300.p304d;
//				String c306  = cap300.p306 == null ? "" : cap300.p306;
//				String c308a = cap300.p308a;  if (c308a==null) c308a="";
//				String c308d = cap300.p308d == null ? "" : cap300.p308d;
//				String c310a = in310A.getValor();
//				
//				PeriodoTrabajo pt = hogarService.findPeriodoTrabajo(miembro.conglome);
				
				
				return null;
			}
		});
		
		
		gf312.setAdvertenciaInmediata(new GridFormComponentRestriccion() {
			
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				// TODO Auto-generated method stub				
				
				return null;
			}
		});
		
		f.addAdvertencia(new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
				List<CAMPOENA01A_CAP_300> lista = enaho01AService.findCap300(hogar);
				for(CAMPOENA01A_CAP_300 c : lista) {
					String c306 = c.p306;
					if("1".equals(c306)) {
						if( "2".equals(gf311.getValor("1")) && "2".equals(gf312.getValor("1")) ) {
							Cap200Entity c200 = enaho01Service.findCap200Entity(c.conglome, c.vivienda, c.hogar, c.codperso);
							return "El miembro '"+c200.getOrdenNombresApellidos()+"' declaró estar matriculado en algún centro o programa de educación básica o superior.";
						}
					}
				}	
				return null;
			}
		});
		
		f.setRequeridoInicial(true);
			
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_300p300i,spnP300I)); 
		LinearLayout ly;
		contenedor.addView(ly311 = createQuestionSection(R.string.campoena01a_cap_300p311A_reducido, gf311.component()));
		gf311.setContenedor(ly311);
		contenedor.addView(ly = createQuestionSection(R.string.campoena01a_cap_300p312A_reducido, gf312.component())); 
		gf312.setContenedor(ly);
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		hogar = this.getActivityParent().getHogar();
		setearMiembro();
		//no considerar orden, sino p201
		if(EnahoUtil.aplicar311_312_414_ENAHO01(this.parent,hogar) && Integer.parseInt(miembro.p201)==1) {
			return super.preCargarDatos(adelantar);			
		} else {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}		
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {		
		setearMiembro();
		cap300 = enaho01AService.findCap300Entity(miembro);
		
//		if(cap300==null) {
//			RegistroImpl reg = new RegistroImpl();
//			reg.agregar("CONGLOME", miembro.conglome);
//			reg.agregar("VIVIENDA", miembro.vivienda);
//			reg.agregar("HOGAR", miembro.hogar);
//			reg.agregar("CODPERSO", miembro.p201);						
//			enaho01AService.guardarCap300(reg);
//			cap300 = enaho01AService.findCap300Entity(miembro);
//		}
		
		List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaCap300(miembro);
		inP300I.setMostrarSoloEtiqueta();
		inP300I.limpiarItems();
//		inP300I.agregar("00", "Omisión de datos");
		inP300I.setMostrarSoloEtiqueta();
		for(Cap200Entity c : lista) {			
			inP300I.agregar(c.p201, c.getOrdenNombresApellidos());
		}
		String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, inP300I.getPregunta().getNombre(), "0");
		inP300I.setValor(val);
		
		/////////////////////
	
		//Date fecha = cap300.getFechaEntrevistaCapitulo();
		Date fecha = enaho01Service.findFecha700A(getActivity(),hogar);
		
		Periodo i12 = DateUtil.getUltimosMeses(12, fecha) ;
		replaceText(ly311, Util.getListHashMap("$",i12.getInicioFinStringNombreMes_Anho()));
		
		final TipoCuestionario t = EnahoUtil.aplicarCuestionario(getActivity(), miembro);
		
		gf311.setValue(new OnSetValue() {
			@Override
			public String getValue(Pregunta it) throws Exception {
				CAMPOENA01A_CAP_300A c;
				if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL || t==TipoCuestionario.COVID19_REDUCIDO_AGO) {
					c = enaho01AService.findCap311(miembro, it.getCodigo(),"02");
				}
				else {
					c = enaho01AService.findCap311(miembro, it.getCodigo());
					//if (it.getCodigo().equals("7")) c300A = c;
				}
				return c!=null ? c.p311: null;
			}			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P311A", it.getCodigo()+it.getSubCodigo());
			}
		});
				
		
		gf312.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {
				if(cap300!=null) {
					String codigo = it.getCodigo();
					if(codigo.equals("1"))
						return cap300.p3121;
					if(codigo.equals("2"))
						return cap300.p3122;
				}
				return null;
			}
			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return null;
			}
		});
		
				
//		entityToFormulario(cap300, f);		
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar() && gf311.guardar() && gf312.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar() && gf311.guardarSinValidar() && gf312.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "300", "1", this);
	}	
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
//	public void actualizarEspecifique() throws Exception {
//		gf311.setValueEspecifiqueSoloLectura(new OnSetValueEspecifique() {		
//			@Override
//			public String getEspecifique(Pregunta it) throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P311A", it.getCodigo()+it.getSubCodigo());
//			}
//		});
//	}	

	public ButtonComponent crearBotonSondeoEspecial(final String pregunta, final String item) {
		ButtonComponent btn = new ButtonComponent(getActivity());
		btn.setSize(200, altoComponente);
		btn.setText("Anexo");
		
		btn.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				String sNivelEducacion="00";
				try {
					sNivelEducacion=enaho01AService.findNivelCap300Entity(miembro);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				if (sNivelEducacion.equals("01") || sNivelEducacion.equals("02") ||sNivelEducacion.equals("03") ||sNivelEducacion.equals("04") ||sNivelEducacion.equals("05") ||sNivelEducacion.equals("06"))
					sNivelEducacion="01";
				else sNivelEducacion="02";
				
				abrirAnexo(pregunta, item, sNivelEducacion);
			}
		});
		return btn;
	}
	
}
