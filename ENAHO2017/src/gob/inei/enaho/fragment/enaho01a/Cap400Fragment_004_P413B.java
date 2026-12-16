package gob.inei.enaho.fragment.enaho01a;


import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import org.json.JSONException;

import android.annotation.SuppressLint;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.GridFormComponent.Valor;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.GridFormComponentRestriccion;
import gob.inei.dnce.listeners.OnGuardarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.listeners.OnSetValueEspecifique;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P413BDialog;
import gob.inei.enaho.fragment.enaho01a.dialog.P413DDialog;
import gob.inei.enaho.fragment.enaho01a.dialog.P414Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion0;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap400Fragment_004_P413B 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "400_4";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	private GridFormComponent gridP413B;
	
	public RadioGroupOtherField rgP413F;
	Input1 inP413F;
	
	public IntegerField txtP413F1;	
	Input1 inP413F1;
	
	public RadioGroupOtherField rgP413G;	
	public CheckGroupOtherField cgP413G;
	public CheckGroupOtherFieldInput inP413G;
	
	private GridFormComponent gridP413D;
	
	private GridFormComponent gridP414;
		
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	
	private String p4041;
	private String p4042;
	private String p4043;
	private String p4044;
	private String p4045;
	private String p4046;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_400 cap;
	private LabelComponent lbl414_1;
	private LabelComponent lbl414_2;
	private LabelComponent lbl414_3;
	public Hogar hogar;
	public ConglomeradoEntity conglomerado;
	LinearLayout ly413;
	
	boolean adelantar;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 400";
	}
	
	@SuppressWarnings("unused")
	@Override
	protected void buildFields() throws Exception {
		hogar = this.getActivityParent().getHogar();
		conglomerado = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				enaho01AService.guardarCap400(reg,true);
				hogarService.guadarLogTiempo(rlt);
			}
		});
			
			
		// TODO Inicializar componentes aquí	
		
		/////////////////////////////////////////////////////
		gridP413B = new GridFormComponent(this, altoComponente, 550, P413BDialog.class);
		gridP413B.setMostrarSoloEtiqueta();
		gridP413B.agregar("P4131", R.string.campoena01a_cap_400p413b1);
		gridP413B.agregar("P4133", null, R.string.campoena01a_cap_400p413b2,new OpcionesGridForm().setAlto(100));
		
		gridP413B.setRequerido(true);
		
		/*
		gridP413B.setListener(new GridFormComponentListener() {
			
			@Override
			public void onTodosNo() throws Exception {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void onCambioValor(String codigo, boolean si) throws Exception {
				if("P4133".equals(codigo))
					gridP414.setRelevancia("09", si);
			}
		});
		*/
		
		gridP413B.setOnGuardar(new OnGuardarPregunta() {
		
			@Override
			public void onGuardar(Pregunta pregunta, boolean limpiar) throws Exception {
				
				String p = pregunta.getCodigo();
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				if(pregunta.isRelevante()) {
					String v = pregunta.getRespuesta().getValor();
					reg.agregar(p, v);
				}
				else
					reg.agregar(p, "3");
				
				if(limpiar) {
					reg.agregar(p+"A", (String)null);
				}
				enaho01AService.guardarCap400(reg,true);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				// TODO Auto-generated method stub
				return null;
			}

			@Override
			public void onEliminarOtroDinamico(Pregunta pregunta)
					throws Exception {
				
			}
		});
		
		///////////////////////////////////////////////////////////////////////
//		rgP413F=new RadioGroupOtherField(this.getActivity()).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
//		inP413F =new RadioGroupOtherFieldInput(rgP413F)
//		.agregar("1","Si")
//		.agregar("2","No")
//		.setOnCambioValorListener(new OnCambioValor1Listener() {
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				boolean r = valor.equals("1");				
//				inP413F1.setRelevancia(r);
//				inP413G.setRelevancia(r);
//			}
//		})
//		;
//		f.agregar("P413F",inP413F);
		
//		txtP413F1 = new IntegerField(this.getActivity()).maxLength(2).size(altoComponente, 200);
//		inP413F1 = new IntegerFieldInput(txtP413F1);
//		f.agregar("P413F1",inP413F1);
//			
//		cgP413G = new CheckGroupOtherField(this.getActivity(),"0",altoComponente,WRAP_CONTENT);
//		inP413G = (CheckGroupOtherFieldInput) new CheckGroupOtherFieldInput(cgP413G)
//		.agregar("1","Pagado por algún miembro de este hogar","P413G1")
//		.agregar("2","Donado por alguna institución del estado","P413G2")
//		.agregar("3","Donado por alguna institución privada/otro hogar","P413G3")		
//		.agregar("4","Vacunado en el extranjero","P413G4")
//		.setValorPorDefecto("0")		
//		;
//		f.agregar(inP413G);
		
		///////////////////////////////////////////////////////////////////////
		
		gridP413D = new GridFormComponent(this, altoComponente+10, 550, P413DDialog.class);
		gridP413D.setMostrarSoloEtiqueta();
		gridP413D.setActivarNoCorresponde(true);
		gridP413D.agregar("P4132", R.string.campoena01a_cap_400p413d1);
		gridP413D.agregar("P4134", R.string.campoena01a_cap_400p413d2);
		gridP413D.setRequerido(true);
		gridP413D.setRestriccionInmediata(new GridFormComponentRestriccion() {
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				int edad = StringUtil.StringtoInt(miembro.p208a);
				String ssexo= miembro.p207;
				if (codigo.equals("P4134")){
					if(ssexo.equals("2") && ((edad>=3 && edad<12) || edad>49) && valor!=Valor.NO_CORRESPONDE) {
						return "P413D: Debe elegir No Corresponde";
					}
					else if(ssexo.equals("1") && edad>=3 && valor!=Valor.NO_CORRESPONDE) {
						return "P413D: Debe elegir No Corresponde";
						}
					else if(edad<3 && valor==Valor.NO_CORRESPONDE) {
						return "P413D: Debe elegir de respuesta Si o No";
						}
					
					}
				else if (codigo.equals("P4132")) {
					if(ssexo.equals("2") && edad>=12 && edad<=49 && valor==Valor.NO_CORRESPONDE) {				
					return "P413D: Debe elegir de respuesta Si o No";
					}
					else if(ssexo.equals("1") || (ssexo.equals("2") &&  edad<12 && edad>49) && valor!=Valor.NO_CORRESPONDE) {
						return "P413D: Debe elegir No Corresponde";
						}
					
					}
				
				return null;
				
			}
		});
		gridP413D.setOnGuardar(new OnGuardarPregunta() {		
			@Override
			public void onGuardar(Pregunta pregunta, boolean limpiar) throws Exception {
						
				String p = pregunta.getCodigo();
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				if(pregunta.isRelevante()) {
					String v = pregunta.getRespuesta().getValor();
					reg.agregar(p, v);
				}
				else
					reg.agregar(p, "3");
				
				if(limpiar) {
					reg.agregar(p+"A", (String)null);
				}
				enaho01AService.guardarCap400(reg,true);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				// TODO Auto-generated method stub
				return null;
			}

			@Override
			public void onEliminarOtroDinamico(Pregunta pregunta)
					throws Exception {
				// TODO Auto-generated method stub
				
			}
		});
				
		int mes = StringUtil.StringtoInt(conglomerado.mes);		
		final boolean reentrevista = EnahoUtil.aplicarSubsistemaReentrevista(getActivity());
		//////////////////////////////////////////////////////////////////////////////////////
		gridP414 = new GridFormComponent(this, altoComponente, 850, P414Dialog.class);
		lbl414_1 = gridP414.agregarTitulo(R.string.campoena01a_cap_400p414_01_tit);
		gridP414.agregar("01","01", R.string.campoena01a_cap_400p414_01);
		gridP414.agregar("02","01", R.string.campoena01a_cap_400p414_02, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "02")));
		gridP414.agregar("03","01", R.string.campoena01a_cap_400p414_03, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "03")));
		gridP414.agregar("04","01", R.string.campoena01a_cap_400p414_04, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "04")));
		if(reentrevista) {
			gridP414.agregarEspecifique("05","01", R.string.campoena01a_cap_400p414_05);
		}
		else {
			gridP414.agregarEspecifiqueSoloLectura("05","00", R.string.campoena01a_cap_400p414_05);
		}
		lbl414_2 = gridP414.agregarTitulo(R.string.campoena01a_cap_400p414_06_tit);
		gridP414.agregar("06","01", R.string.campoena01a_cap_400p414_06, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "06")));
		gridP414.agregar("07","01", R.string.campoena01a_cap_400p414_07, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "07")));
		gridP414.agregar("08","01", R.string.campoena01a_cap_400p414_08, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "08")));
		if(Configuracion.nANHO<2022 || (Configuracion.nANHO==2022 && mes<4)) {
			gridP414.agregar("17","01", R.string.campoena01a_cap_400p414_17);//Eliminado para 2.5
		}
		gridP414.agregar("09","01", R.string.campoena01a_cap_400p414_09, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "09")));		
		gridP414.agregar("10","01", R.string.campoena01a_cap_400p414_10);
		gridP414.agregar("11","01", R.string.campoena01a_cap_400p414_11);
		if(reentrevista) {
			gridP414.agregarEspecifique("12","01", R.string.campoena01a_cap_400p414_12);
		}
		else {
			gridP414.agregarEspecifiqueSoloLectura("12","00", R.string.campoena01a_cap_400p414_12);
		}
		
		lbl414_3 = gridP414.agregarTitulo(R.string.campoena01a_cap_400p414_13A_tit);
		gridP414.agregar("13A","01", R.string.campoena01a_cap_400p414_13a, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "13", "01")));
		gridP414.agregar("13B","01", R.string.campoena01a_cap_400p414_13b, new OpcionesGridForm().setBoton(crearBotonSondeo("414", "13", "02")));
		gridP414.agregar("14","01", R.string.campoena01a_cap_400p414_14);
		gridP414.agregar("15","01", R.string.campoena01a_cap_400p414_15);
		
		gridP414.setRequerido(true);
		
		gridP414.setAdvertenciaInmediata(new GridFormComponentRestriccion() {			
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				String c4133 = gridP413B.getValor("P4133");				
				String c401 = StringUtil.StringOVacio(cap.p401);
				String c4025 = StringUtil.StringOVacio(cap.p402a5);
				String p414n = codigo;
				
				if (p414n.equals("11") && (valor==Valor.NO) ){				
					String c4132 = gridP413D.getValor("P4132");
					if(c4132!=null && c4132.equals("1")) {			
						return "P414: Debería declarar gastos en Anticonceptivos, ya que el entrevistado manifestó en la Pregunta 413D ítem 2, que si efectuó consulta";
					}
				}
				
				if(c401.equals("2") && c4025.equals("5")) {
					if(!codigo.equalsIgnoreCase("13A") && !codigo.equalsIgnoreCase("13B")) {
						int n = Integer.parseInt(codigo);
						if(valor==Valor.SI && (n>=1 && n<=5))
							return "No tiene enfermedad crónica, ni tuvo síntomas ni malestar en la semana de referencia";
					}
				}
				if(p414n.equals("09") && valor==Valor.NO) {
					if("1".equals(c4133)) {
						return "En P413B, marcó que si ha efectuado consulta por programa de vacunas.";
					}
				}
				return null;
			}
		});
				
		gridP414.setRestriccionInmediata(new GridFormComponentRestriccion() {
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				String p414n = codigo;
				int edad = StringUtil.StringtoInt(miembro.p208a);
				String sexo = miembro.p207;//1: hombres; 2:mujeres
				boolean esMEF = (edad>=12 && edad<=49);
				String c4133 = gridP413B.getValor("P4133");
				String c4131 = gridP413B.getValor("P4131");
				
				if(valor==Valor.SI) {
					if(p414n.equals("09") || p414n.equals("17")) {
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
						
						/*if(sexo.equals("1")) {
							if(!(edad>=12))
								return "P414: El uso de anticonceptivos es para HOMBRES de 12 años a más de edad";
						}
						if(sexo.equals("2")) {
							if(!(edad>=12 && edad<=49))
								return "P414: El uso de anticonceptivos es para MUJERES de 12 A 49 años de edad";
							
//							String c4132 = gridP413D.getValor("P4132");
//							if(c4132!=null && !c4132.equals("1"))
//								return "P414: No debería declarar gastos en Anticonceptivos, ya que el entrevistado manifestó en la Pregunta 413D ítem 2, que no efectuó consulta";
						}*/		
					}

					
					/*
					Yamile anuló este correo
					
//					De: Yamile Patiño Saldaña 
//					Enviado el: jueves, 31 de mayo de 2018 05:43 p.m.
//					Para: Ramon Delacruz Lazaro; Agustin Beretta Enciso; Gino Maquera Coyla
//					CC: Lucia Gaslac Torres; Marisol Vargas Mulatillo; Hector Paredes Chavez; Adam Carhuas Blanco; Miguel Bolivar Talavera; Marleny Blancas de la Cruz
//					Asunto: Validaciones que no envio metodologia a desarrollo 					
					*/
					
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
					
//					if(p414n.equals("09") || p414n.equals("17")) {
//						String v9 = gridP414.getValor("0901");
//						String v17 = gridP414.getValor("1701");
//						if("2".equals(v9) && "2".equals(v17)) {
//							if(c4133!=null && c4133.equals("1"))
//								return "P414: El informante debería declarar Gastos en vacunas, ya que en la Pregunta 413 ítem 3 declaró recibir Programa de Vacunas";
//						}
//					}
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
				return null;
			}
		});
		
		f.addRestriccion(new Restriccion0() {			
			@Override
			public String validar() throws Exception {
				String c4149  = gridP414.getValor("0901");
				String c41417 = gridP414.getValor("1701");
				String c4133  = gridP413B.getValor("P4133");
				if("2".equals(c4149) && "2".equals(c41417)) {
					if(c4133!=null && c4133.equals("1"))
						return "P414: El informante debería declarar Gastos en vacunas, ya que en la Pregunta 413 ítem 3 declaró recibir Programa de Vacunas";
				}
				if("2".equals(c4149)) {
					if(c4133!=null && c4133.equals("1")) {
						return "En P413B (2. Programa de Vacunas) y P414 (09. VACUNAS) No se relacionan";
					}
				}
				return null;
			}
		});

		gridP414.setOnGuardar(new OnGuardarPregunta() {
			@Override
			public void onGuardar(Pregunta pregunta, boolean limpiar) throws Exception {
				if(!EnahoUtil.aplicar311_312_414_ENAHO01(getActivity(),hogar)) {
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
					if(!EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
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
							if("00".equals(pregunta.getSubCodigo()))
								enaho01AService.eliminar414OtrosAll(hogar, pregunta.getCodigo(), pregunta.getSubCodigo(), "P414A-"+pregunta.getCodigo(),"P414A",pregunta.getCodigo()+pregunta.getSubCodigo(),miembro.p201);
						}
					}
					
					if(pregunta.isEspecifique()) {
						if(reentrevista) {
							String especifique = pregunta.getEspecifique();
							enaho01AService.guardarOtrosPersona(miembro, "P414A", pregunta.getCodigo()+pregunta.getSubCodigo(), especifique);
						}
					}
					
					enaho01AService.guardarCap414(reg);
				}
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
				
		f.setRequeridoInicial(true);
		
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		//contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.datos_vivienda));
		
		LinearLayout ly;
				
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_400p413b, gridP413B.component()));
		gridP413B.setContenedor(ly);
		
//		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_400p413f, rgP413F));
//		inP413F.setContenedor(new ContenedorGoneView(ly));
//		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_400p413f1, Gravity.CENTER,createQuestionLabel(R.string.campoena01a_cap_400p413f1_dosis), txtP413F1));
//		inP413F1.setContenedor(new ContenedorGoneView(ly));
//		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_400p413g, cgP413G));
//		inP413G.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly413 = createQuestionSection(R.string.campoena01a_cap_400p413d, gridP413D.component()));
		gridP413D.setContenedor(ly413);
						
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_400p414, gridP414.component()));
		gridP414.setContenedor(ly);
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		this.adelantar = adelantar;		
		return super.preCargarDatos(adelantar);
	}

	@SuppressWarnings("unused")
	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		cap = enaho01AService.findCap400Entity(miembro);
		p4041 = cap.p4041;
		p4042 = cap.p4042;
		p4043 = cap.p4043;
		p4044 = cap.p4044;
		p4045 = cap.p4045;
		p4046 = cap.p4046;
		entityToFormulario(cap, f);
//		if(cap.p413gEsVacio()) {
//			int p413g = StringUtil.StringtoInt(cap.p413g);
//			if(p413g>0) {
//				inP413G.getCheckBoxInput("P413G"+p413g).setValor(p413g+"");
//			}
//		}
		int edad = StringUtil.StringtoInt(miembro.p208a);
		gridP413B.setRelevancia("P4131", edad>=0 && edad<3);
		if (edad>=3) gridP413B.getFila(0).setVisibility(View.GONE); 
		gridP413B.setValue(new OnSetValue() {			
			@SuppressLint("DefaultLocale")
			@Override
			public String getValue(Pregunta it) throws Exception {				
				return cap.getValorString(it.getCodigo());
			}			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return null;
			}
		});
		
		//MEF: Mujer en edad fertil: 12 a 49
		//if (edad>=3 && edad<=11) gridP413D.setRelevancia(false);
		if (!((miembro.isMujer() && edad>=12 && edad<=49) || ((miembro.isMujer() && edad>=12 && edad<=49) || (edad>=0 && edad<3)))) gridP413D.setRelevancia(false);
		gridP413D.setRelevancia("P4132", miembro.isMujer() && edad>=12 && edad<=49);		
		if (!(miembro.isMujer() && edad>=12 && edad<=49)) gridP413D.getFila(0).setVisibility(View.GONE);
		gridP413D.setRelevancia("P4134", (miembro.isMujer() && edad>=12 && edad<=49) || (edad>=0 && edad<3));
		if (!((miembro.isMujer() && edad>=12 && edad<=49) || (edad>=0 && edad<3))) gridP413D.getFila(1).setVisibility(View.GONE);
		
		gridP413D.setValue(new OnSetValue() {			
			@SuppressLint("DefaultLocale")
			@Override
			public String getValue(Pregunta it) throws Exception {				
				return cap.getValorString(it.getCodigo());
			}
			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return null;
			}
		});
		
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
		
		Date f400 = cap.getFechaEntrevistaCapitulo();
		//Date fnac = cap.getFechaNacimientoDate();
		//Periodo p1 = DateUtil.getUltimasSemanas(4, f400, DateUtil.CAMBIO_SEMANA.SABADO_MEDIODIA);		
		Periodo p1 = DateUtil.getUltimasSemanas(4, f400, DateUtil.CAMBIO_SEMANA.DOMINGO_00HRS);		
		replaceText(lbl414_1, Util.getListHashMap("$","del "+p1.getInicioFinString()));
		
		Periodo p2 = DateUtil.getUltimosMeses(3, f400);
		replaceText(lbl414_2, Util.getListHashMap("$","de "+p2.getInicioFinStringNombreMes_Anho()));
		
		Periodo p3 = DateUtil.getUltimosMeses(12, f400);
		replaceText(lbl414_3, Util.getListHashMap("$","de "+p3.getInicioFinStringNombreMes_Anho()));
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {			
			gridP413B.setRelevanciaFija(false);
			gridP413D.setRelevanciaFija(false);
			if(EnahoUtil.aplicar311_312_414_ENAHO01(getActivity(),hogar)) {
				gridP414.setRelevanciaFija(false);
			}
		}
//		else {
//			f1.setRelevanciaFija(false);
//		}	
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {			
			gridP413B.setRelevanciaFija(false);
			gridP413D.setRelevanciaFija(false);
			gridP414.setRelevancia(!"5".equals(cap.p402a5));
			gridP414.setMostrarDialogo(false);
			
		}
		
		if(!gridP413B.isRelevante() && !gridP413D.isRelevante() && !gridP414.isRelevante()) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
		}
		
		int mes = StringUtil.StringtoInt(conglomerado.mes);
		if(Configuracion.nANHO<2022 || (Configuracion.nANHO==2022 && mes<4)) {
//			inP413F.setRelevanciaFija(false);
//			inP413F1.setRelevanciaFija(false);
//			inP413G.setRelevanciaFija(false);
		}
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		return gridP413B.guardar() && gridP413D.guardar() && gridP414.guardar()				
				&& f.guardar();
				//&& f.guardar();//f.guardar() debe estar al ultimo
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gridP413B.guardarSinValidar() && gridP413D.guardarSinValidar() && gridP414.guardarSinValidar() 
				&& f.guardarSinValidar() ;
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "400", "1", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
	public void actualizarEspecifique() throws Exception {		
		gridP414.setValueEspecifiqueSoloLectura(new OnSetValueEspecifique() {
		@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P414A", it.getCodigo()+it.getSubCodigo());				
			}
		});
	}
	
//	public void actualizarEspecifique(String codigo, String subCodigo) throws Exception {		
//		gridP414.setValueEspecifique(codigo, enaho01AService.findDescripcionOtrosPersonaById(miembro, "P414A", codigo+subCodigo));
//	}
	
}