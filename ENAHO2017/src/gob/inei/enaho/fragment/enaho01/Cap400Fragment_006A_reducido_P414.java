package gob.inei.enaho.fragment.enaho01;


import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import org.json.JSONException;

import android.util.Log;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.GridFormComponent.Valor;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.GridFormComponentRestriccion;
import gob.inei.dnce.listeners.OnGuardarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P414Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion0;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorObject;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;

public class Cap400Fragment_006A_reducido_P414 
extends Enaho01AFragment {
			
	@FieldAnnotation(orderIndex=1) 
	public SpinnerField spnP400I; 
	SpinnerFieldInput inP400I;
	
	private GridFormComponent gridP414;	
	private LabelComponent lbl414_1;
	private LabelComponent lbl414_2;
	private LabelComponent lbl414_3;
	
	public Hogar hogar;
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();	
	private Cap200Entity miembro;
//	private CAMPOENA01A_CAP_400 cap;
	private Formulario f;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 400";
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
					
					CAMPOENA01A_CAP_400 c400 = enaho01AService.findCap400Entity(miembro); 
					if(c400==null) {
						RegistroImpl r = new RegistroImpl();
						r.agregar("CONGLOME", miembro.conglome);
						r.agregar("VIVIENDA", miembro.vivienda);
						r.agregar("HOGAR", miembro.hogar);
						r.agregar("CODPERSO", miembro.p201);					
						enaho01AService.guardarCap400(r,true);
					}
				}
			}
		});
		
		spnP400I=EnahoUtil.getSpinnerField(getActivity(), altoComponente,800);
		inP400I = new SpinnerFieldInput(spnP400I);
		f.agregar("CODINFOR_P414",inP400I);
		
		//////////////////////////////////////////////////////////////////////////////////////
		gridP414 = new GridFormComponent(this, altoComponente, 850, P414Dialog.class);
		lbl414_1 = gridP414.agregarTitulo(R.string.campoena01a_cap_400p414_01_tit);
		
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(getActivity(), miembro);
		if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL || t==TipoCuestionario.COVID19_REDUCIDO_AGO) {			
			gridP414.agregar("1A","02", "Consulta, medicinas, análisis, rayos X, otros exámenes, etc.? ");
			lbl414_2 = gridP414.agregarTitulo(R.string.campoena01a_cap_400p414_06_tit);
			gridP414.agregar("6A","02", "Servicio dental, servicio oftalmológico, compra de lentes, vacunas, anticonceptivos, medicina por prevención, otros, etc.?");
			lbl414_3 = gridP414.agregarTitulo(R.string.campoena01a_cap_400p414_13A_tit);
			gridP414.agregar("13C","02", "Hospitalización, intervención quirúrgica, controles de embarazo y atenciones de parto?");		
		}
		else {
			gridP414.agregar("01","01", R.string.campoena01a_cap_400p414_01);
			gridP414.agregar("02","01", R.string.campoena01a_cap_400p414_02, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "02")));
			gridP414.agregar("03","01", R.string.campoena01a_cap_400p414_03, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "03")));
			gridP414.agregar("04","01", R.string.campoena01a_cap_400p414_04, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "04")));
			gridP414.agregarEspecifiqueSoloLectura("05","00", R.string.campoena01a_cap_400p414_05);
			lbl414_2 = gridP414.agregarTitulo(R.string.campoena01a_cap_400p414_06_tit);
			gridP414.agregar("06","01", R.string.campoena01a_cap_400p414_06, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "06")));
			gridP414.agregar("07","01", R.string.campoena01a_cap_400p414_07, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "07")));
			gridP414.agregar("08","01", R.string.campoena01a_cap_400p414_08, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "08")));
			gridP414.agregar("09","01", R.string.campoena01a_cap_400p414_09, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "09")));
			gridP414.agregar("10","01", R.string.campoena01a_cap_400p414_10);
			gridP414.agregar("11","01", R.string.campoena01a_cap_400p414_11);
			gridP414.agregarEspecifiqueSoloLectura("12","00", R.string.campoena01a_cap_400p414_12);
			lbl414_3 = gridP414.agregarTitulo(R.string.campoena01a_cap_400p414_13A_tit);
			gridP414.agregar("13A","01", R.string.campoena01a_cap_400p414_13a, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "13", "01")));
			gridP414.agregar("13B","01", R.string.campoena01a_cap_400p414_13b, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "13", "02")));
			gridP414.agregar("14","01", R.string.campoena01a_cap_400p414_14);
			gridP414.agregar("15","01", R.string.campoena01a_cap_400p414_15);
		}
		gridP414.setRequerido(true);
		
		gridP414.setAdvertenciaInmediata(new GridFormComponentRestriccion() {			
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {				
//				String c401 = StringUtil.StringOVacio(cap.p401);
//				String c4025 = StringUtil.StringOVacio(cap.p402a5);
//				String p414n = codigo;
//				
//				if (p414n.equals("11") && (valor==Valor.NO) ){				
//					String c4132 = gridP413D.getValor("P4132");
//					if(c4132!=null && c4132.equals("1")) {			
//						return "P414: Debería declarar gastos en Anticonceptivos, ya que el entrevistado manifestó en la Pregunta 413D ítem 2, que si efectuó consulta";
//					}
//				}
//				
//				if(c401.equals("2") && c4025.equals("5")) {
//					if(!codigo.equalsIgnoreCase("13A") && !codigo.equalsIgnoreCase("13B")) {
//						int n = Integer.parseInt(codigo);
//						if(valor==Valor.SI && (n>=1 && n<=5))
//							return "No tiene enfermedad crónica, ni tuvo síntomas ni malestar en la semana de referencia";
//					}
//				}
				return null;
			}
		});
		
		gridP414.setRestriccionInmediata(new GridFormComponentRestriccion() {
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				/*
				String p414n = codigo;
				int edad = StringUtil.StringtoInt(miembro.p208a);
				String sexo = miembro.p207;//1: hombres; 2:mujeres
				boolean esMEF = (edad>=12 && edad<=49);
				String c4133 = gridP413B.getValor("P4133");
				String c4131 = gridP413B.getValor("P4131");
				
				if(valor==Valor.SI) {
					if(p414n.equals("09")) {
						if(c4133!=null && !c4133.equals("1")) // Revision - Enaho 2017 - vers  06-01-2017
							return "P414: No debe declarar Gastos en vacunas, ya que el entrevistado manifestó en la Pregunta 413 ítem 3 que no recibió Programa de Vacunas";
					}
		
					if(p414n.equals("10")) {						
						if(edad>3)
							return "Si tiene de 3 años a más, no debe declarar Gastos en Control de Salud de Niños";
						
						if(c4131!=null && !c4131.equals("1"))
							return "P414: No debe declarar gastos en Control de Salud de los niños, ya que el entrevistado manifestó en la Pregunta 413 ítem 1, que no efectuó consulta";
					}
					
					if(p414n.equals("11")) {
						
						
					}
					
					if(p414n.equals("14")) {
						if(sexo.equals("1")) {
							return "P414: Por ser hombre, no puede declarar gastos en Controles por Embarazo";
						}
						if(sexo.equals("2")) {
							if(!esMEF)
								return "P414: Por no ser mujer en Edad Fértil, no puede declarar gastos en Controles por Embarazo";
						}
					}
					
					if(p414n.equals("15")) {
						if(sexo.equals("1")) {
							return "P414: Por ser hombre, no puede declarar gastos en Atenciones de Parto";
						}
						if(sexo.equals("2")) {
							if(!esMEF)
								return "P414: Por no ser mujer en Edad Fértil, no puede declarar gastos en Atenciones de Parto";
						}
					}
					
				}
				else {
					if(p414n.equals("09")) {
						if(c4133!=null && c4133.equals("1"))
							return "P414: El informante debería declarar Gastos en vacunas, ya que en la Pregunta 413 ítem 3 declaró recibir Programa de Vacunas";
					}
					if(p414n.equals("10")) {					
						if(c4131!=null && c4131.equals("1"))
							return "P414: El informante debería declarar Control de Salud de los niños, ya que en la Pregunta 413 ítem 1, declaró que si efectuó consulta";
					}
					String c4041 = p4041 == null ? "" : p4041 ;
					String c4042 = p4042 == null ? "" : p4042 ;
					String c4043 = p4043 == null ? "" : p4043 ;
					String c4044 = p4044 == null ? "" : p4044 ;
					String c4045 = p4045 == null ? "" : p4045 ;
					String c4046 = p4046 == null ? "" : p4046 ;
					
					if(p414n.equals("01") && (c4041.equals("1")||c4042.equals("2")||c4043.equals("3")||
							c4044.equals("4")||c4045.equals("5")||c4046.equals("6"))) {
						return "P414: No hay relación con la pregunta P404";
					}
				}
				*/
				return null;
			}
		});

		gridP414.setOnGuardar(new OnGuardarPregunta() {
			@Override
			public void onGuardar(Pregunta pregunta, boolean limpiar) throws Exception {
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("P414N", pregunta.getCodigo());
				reg.agregar("P414N1", pregunta.getSubCodigo());
				reg.agregar("P414", pregunta.getRespuesta().getValor());
				reg.agregar("COMPLETO", "1");
									
				//String especifique = pregunta.getEspecifique();
				
				if(limpiar) {
					reg.agregar("P4151", null);
					reg.agregar("P4152", null);
					reg.agregar("P4153", null);
					reg.agregar("P4154", null);
					reg.agregar("P4155", null);
					reg.agregar("P4156", null);
					reg.agregar("P4157", null);
					reg.agregar("P4158", null);
					reg.agregar("P4159", null);					
					reg.agregar("P416", null);
					reg.agregar("P417", null);
					reg.agregar("P418", null);
					
					//especifique = null;
					//enaho01AService.eliminar414OtrosAll(hogar, pregunta.getCodigo(), pregunta.getSubCodigo(), "P414A-"+pregunta.getCodigo(),"P414A",pregunta.getCodigo()+pregunta.getSubCodigo(),miembro.p201);
				}
				
				if(pregunta.isEspecifique()) {
					//enaho01AService.guardarOtrosPersona(miembro, "P414", pregunta.getCodigo(), especifique);
				}
				
				enaho01AService.guardarCap414(reg);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public List<CAMPOENA01A_CAP_400A> onAntesGuardar() throws Exception {
				return enaho01AService.findCap414Entity(miembro);
			}

			@Override
			public void onEliminarOtroDinamico(Pregunta pregunta)
					throws Exception {
				// TODO Auto-generated method stub
				
			}
		});
		
		////////////////////////////////////////////////
		
		
		f.addAdvertencia(new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
				List<CAMPOENA01A_CAP_400> lista = enaho01AService.findCap400(hogar);
				for(CAMPOENA01A_CAP_400 c : lista) {
					if(c.p402a5!=null && !c.p402a5.equals("5")) {
						if( "2".equals(gridP414.getValor("1A"))) {
							Cap200Entity c200 = enaho01Service.findCap200Entity(c.conglome, c.vivienda, c.hogar, c.codperso);
							return "P1A=2 y el miembro '"+c200.getOrdenNombresApellidos()+"' declaró haber presentado algún síntoma, enfermedad, recaída, accidente o síntomas de COVID 19.";
						}
					}
					
				}
				return null;
			}
		});
		
		
		f.addAdvertencia(new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
				List<Cap200Entity> lista = enaho01Service.findCap200ByHogar(hogar);
				for(Cap200Entity c : lista) {
					if(!StringUtil.esVacioONulo(c.p208b) && StringUtil.StringtoInt(c.p208b)<12) {
						if( "2".equals(gridP414.getValor("13C"))) {							
							return "P13C=2 y el miembro '"+c.getOrdenNombresApellidos()+"' es un menor de 1 año de edad.";
						}
					}					
				}
				return null;
			}
		});
				
		f.setRequeridoInicial(true);
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_400p400i,spnP400I)); 
		LinearLayout ly;		
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_400p414_reducido, gridP414.component()));
		gridP414.setContenedor(ly);
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		hogar = this.getActivityParent().getHogar();
		Log.e("PRUEBA_414_1:",""+hogar); 
		setearMiembro();
		//no considerar orden, sino p201
		Log.e("PRUEBA_414_2:",""+EnahoUtil.aplicar311_312_414_ENAHO01(this.parent,hogar)); 
		Log.e("PRUEBA_414_3:",""+Integer.parseInt(miembro.p201)); 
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
//		cap = enaho01AService.findCap400Entity(miembro);
		
//		if(cap==null) {
//			RegistroImpl reg = new RegistroImpl();
//			reg.agregar("CONGLOME", miembro.conglome);
//			reg.agregar("VIVIENDA", miembro.vivienda);
//			reg.agregar("HOGAR", miembro.hogar);
//			reg.agregar("CODPERSO", miembro.p201);						
//			enaho01AService.guardarCap400(reg);
//			cap = enaho01AService.findCap400Entity(miembro);
//		}
		
		List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaCap400(miembro);
		inP400I.setMostrarSoloEtiqueta();
		inP400I.limpiarItems();
		inP400I.setMostrarSoloEtiqueta();
		for(Cap200Entity c : lista) {			
			inP400I.agregar(c.p201, c.getOrdenNombresApellidos());
		}
		String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, inP400I.getPregunta().getNombre(), "0");
		inP400I.setValor(val);
				
		gridP414.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {
				CAMPOENA01A_CAP_400A cap = enaho01AService.findCap414Entity(miembro, it.getCodigo());
				return cap!=null ? cap.p414 : null;
			}
			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P414A", it.getCodigo()+it.getSubCodigo());				
			}
		});		
		
		//////////////////////////////////////////////////////
		
		//Date f400 = cap.getFechaEntrevistaCapitulo();
		Date fecha = enaho01Service.findFecha700A(getActivity(),hogar);
		
		Periodo p1 = DateUtil.getUltimasSemanas(4, fecha, DateUtil.CAMBIO_SEMANA.DOMINGO_00HRS);		
		replaceText(lbl414_1, Util.getListHashMap("$","del "+p1.getInicioFinString()));
		
		Periodo p2 = DateUtil.getUltimosMeses(3, fecha);
		replaceText(lbl414_2, Util.getListHashMap("$","de "+p2.getInicioFinStringNombreMes_Anho()));
		
		Periodo p3 = DateUtil.getUltimosMeses(12, fecha);
		replaceText(lbl414_3, Util.getListHashMap("$","de "+p3.getInicioFinStringNombreMes_Anho()));		
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		return gridP414.guardar() && f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gridP414.guardarSinValidar() && f.guardarSinValidar();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "400", "1", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
//	public void actualizarEspecifique() throws Exception {		
//		gridP414.setValueEspecifiqueSoloLectura(new OnSetValueEspecifique() {
//		@Override
//			public String getEspecifique(Pregunta it) throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P414A", it.getCodigo()+it.getSubCodigo());				
//			}
//		});
//	}

	@Override
	public Integer getPaginaSiguiente() throws Exception {
		return FragmentoEnaho.C01A_CARATULA.ordinal();
	}
	
	
}