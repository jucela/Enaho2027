package gob.inei.enaho.fragment.enaho01;


import java.util.List;

import android.view.View;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.Cap100PanelEntity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.ViewUtil;
import util.android.form.ContenedorGoneView;
import util.form.pregunta.ItemsOtro;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap100_3Fragment_P110 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "100_3";
	private RegistroImpl rlt;
	
	@FieldAnnotation(orderIndex = 1)
	public RadioGroupOtherField rg110;
	public Input1 in110;
	
	ButtonComponent btnP11Observacion;
	ButtonComponent btnP111bservacion;
	
	@FieldAnnotation(orderIndex = 2)
	public RadioGroupOtherField rg110B;
	public RadioGroupOtherFieldInput in110B;
	
	@FieldAnnotation(orderIndex = 3)
	public RadioGroupOtherField rg110C;
	public RadioGroupOtherFieldInput in110C;
	
	@FieldAnnotation(orderIndex = 4)
	public IntegerField txt110C1;
	public Input1 in110c1;
	
	@FieldAnnotation(orderIndex = 5)
	public IntegerField txt110C2;
	public Input1 in110c2;
	
	@FieldAnnotation(orderIndex = 6)
	public IntegerField txt110C3;
	public Input1 in110c3;
	
	@FieldAnnotation(orderIndex = 7)
	public RadioGroupOtherField rg110f;
	Input1 in110f;

	@FieldAnnotation(orderIndex = 8)
	public RadioGroupOtherField rg110g;
	Input1 in110g;
	
	
	@FieldAnnotation(orderIndex = 9)
	public RadioGroupOtherField rg111;
	public RadioGroupOtherFieldInput in111;
	@FieldAnnotation(orderIndex = 10)
	public CheckGroupOtherField cg112;
	public CheckGroupOtherFieldInput in112;
	
	@FieldAnnotation(orderIndex = 11)
	public RadioGroupOtherField rg112A;
	public Input1 in112A;
	@FieldAnnotation(orderIndex = 12)
	public CheckGroupOtherField cg113;
	public CheckGroupOtherFieldInput in113;	
	
	//@FieldAnnotation(orderIndex = 5)
	//public CheckBoxField chb113_8;
	public Input1 in113_frecuencia;
	@FieldAnnotation(orderIndex = 13)
	public CheckGroupOtherField cg114;
	public CheckGroupOtherFieldInput in114;
	
	public RadioGroupOtherField rg114B;
	public Input1 in114B;
	
	public CheckGroupOtherField cg114b;
	public CheckGroupOtherFieldInput incg114b;
	
	@FieldAnnotation(orderIndex = 14)
	public RadioGroupOtherField rg114A;
	public Input1 in114A;

	//@FieldAnnotation(orderIndex = 7)
	//public CheckBoxField chb114_5;

	
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	
	private Formulario f;
	private Hogar hogar;
//	private Formulario f1;
		
	public Cap100PanelEntity cap100panel;
		
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private ConglomeradoEntity conglomerado;
	private int mes;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 100";
	}
	
	@Override
	protected void buildFields() throws Exception {	
		hogar = getActivityParent().getHogar();
		conglomerado = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
		mes = Integer.parseInt(conglomerado.mes);
		
		final String estrato = getEstrato();
		//final String numHogar = getNumHogar();
				
		f = new Formulario(this.getCuestionarioContext());				
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				
				reg.agregar("COMPLETO", "1");
				enaho01Service.guardarCap100(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
//		f1 = new Formulario(this.getCuestionarioContext());
//		f1.setOnGuardarListener(new OnGuardarRegistroListener() {
//			@Override
//			public void onGuardar(RegistroImpl reg) throws Exception {				
//				if(EnahoUtil.aplicarPreguntaRescate114A(getActivity(),hogar.getVivienda().getConglomerado().getCodigo())) {
//					reg.iterar(new Command1<ValorObject>() {					
//						@Override
//						public void execute(ValorObject obj) throws Exception {
//							enaho01Service.guardarOtrosHogar(hogar, obj.getColumna(), "0", obj.toString());
//						}
//					});			
//				}
//			}
//		});
		
		//110A: EVALUACION DEL NIVEL DE CLORO
		
		btnP11Observacion = new ButtonComponent(getActivity());
		btnP11Observacion.setSize(200, altoComponente);
		btnP11Observacion.setText("Observación");
		btnP11Observacion.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				abrirObservacionesP110();
			}
		});
		
		rg110 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in110 = new RadioGroupOtherFieldInput(rg110)
		.agregar("1", "¿Red pública, dentro de la vivienda?")
		.agregar("2", "¿Red pública, fuera de la vivienda pero dentro del edificio?")
		.agregar("3", "¿Pilón o pileta de uso público?")
		.agregar("4", "¿Camión cisterna u otro similar?")
		.agregar("5", "¿Pozo (agua subterranea)?")
		.agregar("6", "¿Manantial o puquio?")
		.agregar("8", "¿Río, acequia, lago, laguna?")
		.agregarOtro("7", "¿Otra?",new Input1Listener() {
			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P110", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P110", "1", valor);
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {				
//				String c101 = enaho01Service.findCap100ValorByColumna(hogar, "P101");
				String c101 = viviendaService.findVivienda(hogar).p101;	
				
				if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), hogar)) {
					return null;
				}
				
				if(c101!=null) {			
					String c110 = valor;
					
					///////////////////////
					//PREGUNTA: P110 EL ABASTECIMIENTO DE AGUA EN SU HOGAR PROCEDE DE:					
					////////////////////////
					
					Conglomerado c = getActivityParent().getConglomerado();
					if(c.isAreaRural()) {
						boolean ok = false;
						if(c101.matches("[1,7,8]"))
							ok = true;
						if(c101.equals("4") && c110.equals("6"))
							ok = true;												
						if(c101.equals("5") && c110.matches("[3-8]"))
							ok = true;				
						
						//@Observacion {Observaciones V 1.6.docx} {obs1} Se agregó tipo de selección
						if(!ok && c.getTipoSeleccion()!=null  && c.getTipoSeleccion().equals("5") )
							return "Error 110: No se relacionan P101=("+c101+") y P110=("+c110+")";
					}					
					////////////////////////
					
					if(!EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), hogar)) {
						//if(numHogar.equals("1")) {
							if(c101.equals("1") && c110.equals("2")) {
								return "Para el tipo de vivienda p101=(" + c101 + "), no puede indicar p110=(2)";
					        }
						//}
					}
										
					int ok = 0;
					if(estrato.matches("[1-5]")) {
						
						if(c101.matches("[1234678]") && c110.matches("[1-8]")) {
							ok = 1;
						}
	
		                if(ok==0) {
		                    return "En el Estrato = " + estrato + ", No relaciona con el Tipo de Vivienda = " + c101;
		                }
					}
					else {
						if(c101.matches("[134]") && c110.matches("[1-8]")) {
		                    ok = 1;
						} else if(c101.matches("[5]") && c110.matches("[1,3-8]")) {
		                    ok = 1;
						} else if(c101.matches("[7-8]") && c110.matches("[1-8]")) {
		                    ok = 1;
						}
	
		                if(ok==0) {
		                    return "En el Estrato " + estrato + ", No relaciona con el Tipo de Vivienda = " + c101;
		                }
					}
				}
				return null;
			}			
		})
		/*
		.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(!valor.isEmpty() && cap100panel!=null) {
					if (valor.equals("2") && cap100panel.p110.equals("1"))
						return "Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones";
					if (valor.matches("[3-7]") && cap100panel.p110.matches("[1-2]"))
						return "Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones";					
				}
				return null;
			}
		})
		*/
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {				
				
				if(!valor.isEmpty()) {
					if(cap100panel!=null) {
						if (valor.equals("2") && cap100panel.p110.equals("1"))
							getCuestionarioContext().mostrarMensaje(in110.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
						
						if (valor.matches("[3-7]") && cap100panel.p110.matches("[1-2]"))
							getCuestionarioContext().mostrarMensaje(in110.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
					}
					in110B.setRelevancia(valor.matches("[1-3]"));
					in110C.setRelevancia(valor.matches("[1-3]"));					
					in110c1.setRelevancia(valor.matches("[1-3]"));
					in110c2.setRelevancia(valor.matches("[1-3]"));
					in110c3.setRelevancia(valor.matches("[1-3]"));
					//in110f.setRelevancia(valor.matches("[1-3]"));
					//in110g.setRelevancia(valor.matches("[1-3]"));					
					if(valor.matches("[1-3]")) {
						in110B.requestFocus();					
					}	
					else {
						if(valor.matches("[4,7]")) {
							in110B.setRelevancia(false);
							in110C.setRelevancia(false);					
							in110c1.setRelevancia(false);
							in110c2.setRelevancia(false);
							in110c3.setRelevancia(false);
							//in110f.setRelevancia(true);
							//in110g.setRelevancia(true);
						} else in111.requestFocus();
					}
					if(!in110C.isVacio() && in110C.getValor().equals("1")) {
						in110c1.setRelevancia(true);
						in110c2.setRelevancia(false);
						in110c3.setRelevancia(false);
					}
					if(!in110C.isVacio() && in110C.getValor().equals("2")) {
						in110c1.setRelevancia(false);		
						in110c2.setRelevancia(true);
						in110c3.setRelevancia(true);
					}
					
				}
				
			}
		})		
		;
		f.agregar("P110",in110);
		
		///////////////////////////
		rg110B = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in110B = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg110B)
		.agregar("1", "Si")
		.agregar("2", "No")
		
		.setEtiquetaCorta("110B")
		;
		f.agregar("P110A",in110B);
		
		rg110C = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in110C = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg110C)
		.agregar("1", "Si")
		.agregar("2", "No")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(valor.equals("1")) {
					in110c1.setRelevancia(true);
					in110c2.setRelevancia(false);
					in110c3.setRelevancia(false);					
					ViewUtil.aparecerTeclado(txt110C1);
				}
				else {
					in110c1.setRelevancia(false);		
					in110c2.setRelevancia(true);
					in110c3.setRelevancia(true);
				}
			}
		})
		.setEtiquetaCorta("110C")
		;
		f.agregar("P110C",in110C);
		
		txt110C1 = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in110c1 = new IntegerFieldInput(txt110C1)
		.setMinimo(1)
		.setLongitudMaxima(2)
		//.setOmitible(true,Input.MISSING_2)
		.setPositivo()
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				Integer n110c1 = StringUtil.StringtoInt(valor);
				if (n110c1>24) return "DEBE INGRESAR UN NUMERO ENTRE 1 Y 24";
				return null;
			}
		})
		;
		f.agregar("P110C1",in110c1);
		
		txt110C2 = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in110c2 = new IntegerFieldInput(txt110C2)
		.setMinimo(1)
		.setLongitudMaxima(1)
		//.setOmitible(true,Input.MISSING_1)
		.setPositivo()
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				Integer n110c2 = StringUtil.StringtoInt(valor);
				if (n110c2>6) return "DEBE INGRESAR UN NUMERO ENTRE 1 Y 6";
				return null;
			}
		})
		;
		f.agregar("P110C2",in110c2);
		
		txt110C3 = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in110c3 = new IntegerFieldInput(txt110C3)
		.setMinimo(1)
		.setLongitudMaxima(2)
		//.setOmitible(true,Input.MISSING_2)
		.setPositivo()
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				Integer n110c3 = StringUtil.StringtoInt(valor);
				if (n110c3>24) return "DEBE INGRESAR UN NUMERO ENTRE 1 Y 24";
				return null;
			}
		})
		;
		f.agregar("P110C3",in110c3);
		
		rg110f = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		in110f = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg110f)
//		.agregar("1", "Sí")
//		.agregar("2", "No")
//		.setOnCambioValorListener(new OnCambioValor1Listener() {
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				if(valor.equals("1")) {
//					//in110g.setRelevancia(true);
//				}
//				else {
//					//in110g.setRelevancia(false);
//				}
//			}
//		});
//		f.agregar("P110F",in110f);
		
		rg110g = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		in110g = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg110g)
//		.agregar("1", "Empresa prestadora de servicios (EPS-SEDA-EMAPA)")
//		.agregar("2", "Municipalidad")
//		.agregar("3", "Organización comunal")
//		.agregar("4", "Camión cisterna (pago directo)")		
//		.agregarOtro("5", "¿Otro?",new Input1Listener() {
//			
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P110G", "1");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01Service.guardarOtrosHogar(hogar, "P110G", "1", valor);
//			}
//		})
//		;
//		f.agregar("P110G",in110g);
		
		////////////////////
		
		
		rg111 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in111 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg111)
		.agregar("1", "¿Red pública de desagüe dentro de la vivienda?")
		.agregar("2", "¿Red pública de desagüe fuera de la vivienda, pero dentro del edificio?")
		.agregar("3", "¿Letrina (con tratamiento)?")
		.agregar("4", "¿Pozo séptico, tanque séptico o biodigestor?")
		.agregar("5", "¿Pozo ciego o negro?")
		.agregar("6", "¿Río, acequia, canal o similar?")
		.agregar("9", "¿Campo abierto o al aire libre?")
		.agregarOtro("7", "¿Otra?",new Input1Listener() {		
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P111", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P111", "1", valor);
			}
		}, 
		new ItemsOtro(this, new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {				
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P111", "2");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P111", "2", valor);
			}
		})
		.agregar("7.1", "Letrina sin tratamiento")
		.agregar("7.2", "Letrina Compostera")
		.agregar("7.3", "")
		)
		//.agregar("8", "No tiene")
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
//				String c101 = enaho01Service.findCap100ValorByColumna(hogar, "P101");
				String c101 = viviendaService.findVivienda(hogar).p101;
				
				String c110 = in110.getValor();
				String c111 = valor;
								
				
				if(c101!=null) {//numHogar.equals("1")) {
					
					if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), hogar)) {
						return null;
					}

					//A. DEL DOCUMENTO DE RELACIONES LOGICAS
					///////////////
					//PREGUNTA: P111A EL SERVICIO HIGIÉNICO QUE TIENE SU HOGAR ESTA CONECTADO A:
					/////////////					
					Conglomerado c = getActivityParent().getConglomerado();
					
					boolean ok = false;
					if(c.isAreaUrbana()) {
						if(c101.matches("[1,3,4,6,7,8]"))
							ok = true;
						if(c101.equals("2") && c111.matches("[1,2,8,9]"))
							ok = true;												
					}
					else {
						if(c101.matches("[1,7,8]"))
							ok = true;
						if(c101.matches("[4]") && c111.matches("[2,6,8,9]"))
							ok = true;
						if(c101.matches("[5]") && c111.matches("[3-8,9]"))
							ok = true;
						if(c101.matches("[6]") && c111.matches("[8,9]"))
							ok = true;
					}
					
					if(!ok)
						return "No se relacionan P101=("+c101+") y P111=("+c111+")";
					////////////////////////	
					
					
					if(c101.equals("1") && c111.matches("2")){
						return "Para el tipo de vivienda p101=(" + c101 + "), no puede indicar p111=(2)"; 
					}
					
					
					//B. DEL PDA:
					//ok = false;
					if(estrato.matches("[1-5]")) {
				
						//Reemplazado por Documento de Relaciones Logicas
						/*						 
		                if(c101.matches("[134,6-8]") && c111.matches("[1-7]")) {
		                    ok = true;
		                } else if(c101.equals("2") && c111.matches("[126]")) {
		                    ok = true;
						}
						*/
	
		                if(c101.equals("3")) {
		                    if(c110.equals("2") || c111.equals("2")) {
		                        ok = false;
		                	}
		                }
	
		                if(c101.equals("4")) {
		                    if(c110.equals("1") && c111.equals("1")) {
		                        ok = false;
		                	}
		                }
	
		                if(!ok) {
		                    return "En el Estrato = " + estrato + ", el Tipo de Vivienda = " + c101 + " no tiene correspondencia con las preguntas P110 = " + c110 + " y P111 = " + c111;
		                }

					} else {

						//Reemplazado por Documento de Relaciones Logicas
						/*
		                if(c101.matches("[134,7-8]") && c111.matches("[1-7]")) {
		                    ok = true;
		                } else if (c101.matches("[5]") && c111.matches("[1,3-7]")) {
		                    ok = true;
						}
						*/
	
		                if(!ok) {
		                    return "En el Estrato = " + estrato + ", No relaciona con el Tipo de Vivienda = " + c101;
		                }

					}
					
				}
				
				return null;
			}
		})
		.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String sp110 = in110.getValor() == null ? "" : in110.getValor();
				if(!valor.isEmpty() && (valor.equals("1") || valor.equals("2") ) && !(sp110.equals("1") || sp110.equals("2") ) ) {
						mensaje = "El abastecimiento de Agua (P110) es diferente a Red Pública.\n ¿Está seguro que el servicio higiénico (P111)\n está conectado a Red Pública?”";
						return mensaje;
					}
				return null;
			}
		})
		;
		
		in111.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				if((!valor.isEmpty()) && cap100panel!=null) {
					if (valor.equals("2") && cap100panel.p111.equals("1"))
						getCuestionarioContext().mostrarMensaje(in111.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
					
					if (valor.matches("[3-8]") && cap100panel.p111.matches("[1-2]"))
						getCuestionarioContext().mostrarMensaje(in111.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
				} //else 	rg112A.requestFocus();
			}
		});
		
		f.agregar("P111",in111);
		
		btnP111bservacion = new ButtonComponent(getActivity());
		btnP111bservacion.setSize(200, altoComponente);
		btnP111bservacion.setText("Observación");
		btnP111bservacion.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				abrirObservacionesP111();
			}
		});
		
		///////////////////////////////////////////
		
		cg112 = new CheckGroupOtherField(this.getActivity(),"0",altoComponente,WRAP_CONTENT);
		in112 = (CheckGroupOtherFieldInput) new CheckGroupOtherFieldInput(cg112)
		.agregar("1", "¿Electricidad?","P112_1")
		//.agregar("2", "¿Kerosene (mechero/lamparín)?","P112_2")
		//Version2017
		.agregar("3", "¿Petróleo/gas (lámpara)?","P112_3")
		.agregar("4", "¿Vela?","P112_4")
		.agregar("5", "¿Generador?","P112_5")
		.agregarOtro("6", "¿Otro?","P112_6", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P112", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P112", "1", valor);				
			}
		})
		//PREGUNTA: P112  ¿CUAL ES EL TIPO DE ALUMBRADO QUE TIENE SU HOGAR? 
		//Si (P112 (7) <> blanco --> P (1:6) = blanco) OR  Si (P112 (1:6) <> blanco --> P112 (7) = blanco) (TABLET)
		.agregarExclusivo("7", "No utiliza","P112_7")
		.setEtiquetaCorta("P112")
		.setValorPorDefecto("0")
		.setOnCambioValorListener(new OnCambioValor1Listener() {		
			@Override
			public void onCambioValor(String valor) throws Exception {
				//p112a.getInput().setRelevancia(valor.equals("1"));
				in112A.setRelevancia(valor.contains("1"));
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
//				String c101 = enaho01Service.findCap100ValorByColumna(hogar, "P101");
				String c101 = viviendaService.findVivienda(hogar).p101;
				
				if(c101!=null) {//(numHogar.equals("1")) {
					int e = Integer.parseInt(estrato);
					
					String c112 = valor;
					
					////////////////
					// PREGUNTA: P112   ¿CUAL ES EL TIPO DE ALUMBRADO QUE TIENE SU HOGAR? 
					///////////////
					boolean ok = false;
					Conglomerado c = getActivityParent().getConglomerado();
					if(c.isAreaUrbana()) {
						ok = true;
					}
					else {
						if(c101.matches("[3,4]")) {
							if(c112.contains("7"))
								ok = false;
							else 
								ok = true;
						} else {
							ok = true;
						}
					}
					
					if(!ok)
						return "Error 112: No se relacionan P101=("+c101+") y P112=("+c112+")";
					
					///////////////////////////////

					
					//if(c112_1 = "1" Or c112_2 = "2" Or c112_3 = "3" Or c112_4 = "4" Or c112_5 = "5" Or c112_6 = "6" Or c112_7 = "7") Then
					if(c112.contains("1") || c112.contains("2") || c112.contains("3") || c112.contains("4") || c112.contains("5") || c112.contains("6") || c112.contains("7")) {
			            if(e>= 1 && e<= 5) {			                		            	
		                    if(c101.equals("5")) {
		                    	return "En el Estrato = " + estrato + ", No se relaciona con el Tipo de Vivienda = " + c101;
		                    }
			            } else {
		                    if(c101.equals("26")) {
		                        return "En el Estrato = " + estrato + ", No se relaciona con el Tipo de Vivienda = " + c101;
		                    }
			            }
					}					
				}				
				return null;
			}
		})
		.addAdvertencia(new Restriccion1() {	//PANEL	1. TIPO DE ALUMBRADO DE LA VIVIENDA (P112_1)	
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				//String c112 = valor;
				if((!valor.isEmpty()) && cap100panel!=null) {
					String x1 = (cap100panel.p112_1 != null) ? cap100panel.p112_1 : "0";
					String x2 = (cap100panel.p112_2 != null) ? cap100panel.p112_2 : "0";
					String x3 = (cap100panel.p112_3 != null) ? cap100panel.p112_3 : "0";
					String x4 = (cap100panel.p112_4 != null) ? cap100panel.p112_4 : "0";
					String x5 = (cap100panel.p112_5 != null) ? cap100panel.p112_5 : "0";
					String x6 = (cap100panel.p112_6 != null) ? cap100panel.p112_6 : "0";
					if (
						((valor.equals("3")|| valor.equals("4")|| valor.equals("5")|| valor.equals("6")|| valor.equals("7")) && x1.equals("1"))||
						((x1.equals("1")|| x3.equals("1")|| x4.equals("1")|| x5.equals("1")|| x6.equals("1")) && valor.equals("7"))
					    )
						return "Siendo vivienda panel la información registrada es diferente al año anterior.\nVerifique respuesta registrada, corrija o registre en observaciones.";						
				}
				return null;
			}
		})
		;		
		f.agregar(in112);
		
		//cb112a = cg112.getCheckBoxField("7");		
		
		//////////////////////////////////////////////
		
		rg112A = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rg112A.setOrientation(RadioGroupOtherField.VERTICAL);
		
		in112A = new RadioGroupOtherFieldInput(rg112A)
		.agregar("1", "Con medidor de uso exclusivo para la vivienda?")
		.agregar("2", "Con medidor de uso colectivo (para varias viviendas)?")
		.agregarOtro("3", "Otro?",new Input1Listener() {
			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P112A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P112A", "1", valor);
			}
		})
		;
		f.agregar("P112A",in112A);
		
		////////////////////////////////
		cg113 = new CheckGroupOtherField(getActivity(), "0", altoComponente, 600);
		 in113 = new CheckGroupOtherFieldInput(cg113);		
		in113
		.agregar("1", "Electricidad?","P113_1")
		.agregar("2", "Gas (balón GLP)?","P113_2")
		.agregar("3", "Gas natural (sistema de tuberías)?","P113_3")
		//.agregar("4", "Kerosene?","P113_4")
		//Version2017
		.agregar("5", "Carbón?","P113_5")
		.agregar("6", "Leña?","P113_6")
		.agregar("9", "Bosta, estiércol?","P113_9")
		.agregarOtro("7", "Otros (residuos, agrícolas, etc.)?","P113_7", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P113", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P113", "1", valor);				
			}
		})
		//PREGUNTA: P113 ¿CUAL ES EL COMBUSTIBLE QUE USAN EN EL HOGAR PARA COCINAR SUS ALIMENTOS? 
		//Si (P113 (8) <> blanco -->P113 (1:7) = blanco) OR  Si (P113 (1:7) <> blanco --> P113 (8) = blanco)…. (TABLET)
		.agregarExclusivo("8","No cocinan","P113_8")
		.agregarSelectOne("Mayor Frecuencia","P113A")
		.setEtiquetaCorta("P113")
		.addRestriccionSinPrefijo(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
//				String c101 = enaho01Service.findCap100ValorByColumna(hogar, "P101");
				String c101 = viviendaService.findVivienda(hogar).p101;
				
				if(c101!=null) {					
					String c113 = valor;
					String c112 = in112.getValor();
					
					/*
					// ME PARECE QUE ES VALIDACION REPETIDA
					if(c101.matches("[12345678]") && (c112.contains("2") || c112.contains("3") || c112.contains("4") || c112.contains("5") || c112.contains("6"))) {
			            if(c113.contains("1")) {
			                //return "Las preguntas 101="+c101+" 112="+c112+" y 113="+c113+" no se relacionan";
			            	return "Las preguntas 101="+c101+", 112 y 113 no se relacionan";
						}
					}
					*/
					
					//PREGUNTA: P113 ¿CUAL ES EL COMBUSTIBLE QUE USAN EN EL HOGAR PARA COCINAR SUS ALIMENTOS?
					//VERIFICACION: Si P112 (1) = 0 --> P113 (1) = 0
					if(!c112.contains("1")) {
						if(c113.contains("1"))
							return "P112(1) y P113(1) no se relacionan";
					}
					
					
					//////////////////////
					// PREGUNTA: P113 ¿CUAL ES EL COMBUSTIBLE QUE USAN EN EL HOGAR PARA COCINAR SUS ALIMENTOS? 
					/////////////////////
					boolean ok = false;
					if(c101.matches("[1]")) {
						if(c112.matches(".*[1].*"))
							ok = c113.matches(".*[1-9].*");
						else if(c112.matches(".*[2-6].*"))//.* Cualquier caracter, cero o mas veces
							ok = !c113.contains("1");
						else if(c112.matches(".*[7].*"))
							//ok = c113.contains("2") || c113.contains("4") || c113.contains("5") || c113.contains("6") || c113.contains("7");
							ok = c113.matches(".*[2-7].*");
					}
					else if(c101.matches("[2,3,4,6,7,8,9]")) {
						ok = c113.matches(".*[1-9].*");
					}
					else if(c101.matches("[5]")) {
						if(c112.matches(".*[7].*"))
							ok = c113.contains("5") || c113.contains("6") ;
						else
							ok = !c113.contains("1");
					}
					
					//* Se considera las combinaciones de no utiliza alumbrado ni combustible para cocinar
					if(c112.matches(".*[7].*") && c113.matches("[8]"))
						ok = true;
					
					if(!ok)
						return "P101="+c101+", P112 y P113 no se relacionan";
					
					//////////////////////
				}
				
				return null;
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				in113_frecuencia.setRelevancia(!valor.contains("8"));
			}
		})
		.addAdvertencia(new Restriccion1() {//PANEL	2. ENERGIA O COMUSTIBLE QUE MAS USA PARA COCINAR ALIMENTOS (P113A)	
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				if((!valor.isEmpty()) && cap100panel!=null) {
					if(cap100panel.p113a!=null) {
						if ((cap100panel.p113a.equals("1") && (in113.getSelectOne().getValor().equals("2")|| in113.getSelectOne().getValor().equals("3")|| in113.getSelectOne().getValor().equals("5")|| in113.getSelectOne().getValor().equals("6")|| in113.getSelectOne().getValor().equals("7")|| in113.getSelectOne().getValor().equals("8") || in113.getSelectOne().getValor().equals("9")))||
							((cap100panel.p113a.equals("1") || cap100panel.p113a.equals("2") || cap100panel.p113a.equals("3") || cap100panel.p113a.equals("5") || cap100panel.p113a.equals("6") || cap100panel.p113a.equals("7") || cap100panel.p113a.equals("9")) && (in113.getSelectOne().getValor().equals("8"))	)
						   )
							return "Siendo vivienda panel la información registrada es diferente al año anterior.\nVerifique respuesta registrada, corrija o registre en observaciones";
					}				
				}
				return null;
			}
		})
		;
		
		f.agregar(in113);
		//chb113_8 = cg112.getCheckBoxField("7");
		in113_frecuencia = in113.getSelectOne();
		
		///////////////////////////////////////////
		cg114 = new CheckGroupOtherField(this.getActivity(),"0",altoComponente,600);
		in114 = (CheckGroupOtherFieldInput) new CheckGroupOtherFieldInput(cg114)
		.agregar("1", "¿Teléfono (fijo)?","P114_1")
		.agregar("2", "¿Teléfono celular?","P114_2")
		.agregar("3", "¿Conexión a TV. por cable o satelital?","P114_3")
		.agregar("4", "¿Conexión a internet (fijo/móvil)?","P114_4")
		.agregar("6", "¿Televisión Digital Terrestre?","P114_6")
		//.agregar("6", "¿Televisión digital terrestre (TDT)?","P114_6") //la columna ya está creada. Solo falta activar 114_6 en Cap100Entity
		//PREGUNTA: P114  SU HOGAR TIENE:
		//Si (P114 (5) <> blanco --> P114 (1:4) = blanco) OR  Si (P114 (1:4) <> blanco --> P114 (5) = blanco) ... (TABLET)
		.agregarExclusivo("5", "No tiene","P114_5")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//String p114_2 = f.getRegistro().getValorString("P114_2");
				String p114_3 = f.getRegistro().getValorString("P114_3");
				//in114A.setRelevancia(!"3".contains(p114_3));
				String p114_4 = f.getRegistro().getValorString("P114_4");
				
				//boolean r = "4".contains(p114_4) || "2".contains(p114_2);
				boolean r = "4".contains(p114_4);
				in114B.setRelevancia(r );
				incg114b.setRelevancia(r);
			}
		})
		;
		f.agregar(in114);
		//chb114_5 = cg114.getCheckBoxField("5");
		
		rg114A = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rg114A.setOrientation(ORIENTATION.VERTICAL);
//		in114A = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg114A)
//		.agregar("1", "¿Televisión Digital Terrestre?")
//		.agregar("2", "NO TIENE")
//		;
//		f.agregar("P114A",in114A);
		
		//Antigua pregunta
		rg114B = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rg114B.setOrientation(ORIENTATION.VERTICAL);
		in114B = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg114B)
		.agregar("1", "¿A través de conexión hogar?")
		.agregar("2", "¿A través de conexión con plan de datos?")
		;
		f.agregar("P114B",in114B);
		
		cg114b = new CheckGroupOtherField(this.getActivity(),"0",altoComponente,600);
		incg114b = (CheckGroupOtherFieldInput) new CheckGroupOtherFieldInput(cg114b)
		.agregar("1", "¿Conexión fija?","P114B_1")
		.agregar("2", "¿Conexión móvil post pago/control?","P114B_2")
		.agregar("3", "¿Conexión móvil prepago?","P114B_3")		
		;
		f.agregar(incg114b);
		
		inicializarFormulario(f);
		
		//////////////////////////////////////////////////
		
		
		
	}
	
	@Override
	protected void onFinalizarCargaInicial() {
		f.setGuardarOnCambioValor(true);
	}
			
	@SuppressWarnings("unused")
	@Override
	protected void addComponents(LinearLayout contenedor) {
		LinearLayout ly;
		LinearLayout ly110;
		LinearLayout ly110c;
		LinearLayout ly110c1;
		LinearLayout ly110c2;
		LinearLayout ly110c3;
		LinearLayout ly110f;
		LinearLayout ly110g;
		
		LabelComponent lblTitulo = EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.datos_hogar);
		
		contenedor.addView(lblTitulo);	
		ly = createQuestionSection(R.string.p110b,rg110B);
		contenedor.addView(ly110=createQuestionSection(R.string.p110,rg110,btnP11Observacion,ly));
		in110.setContenedor(new ContenedorGoneView(ly110));
		in110B.setContenedor(new ContenedorGoneView(ly));
		
		ly110c1 = createQuestionSection(R.string.p110c1,txt110C1);
		ly110c2 = createQuestionSection(R.string.p110c2,txt110C2);
		ly110c3 = createQuestionSection(R.string.p110c3,txt110C3);			
		//contenedor.addView(ly110c = createQuestionSection(R.string.p110c,rg110C,ly110c1,ly110c2,ly110c3,ly110f,ly110g));
		contenedor.addView(ly110c = createQuestionSection(R.string.p110c,rg110C,ly110c1,ly110c2,ly110c3));
		//contenedor.addView(ly110f = createQuestionSection(R.string.p110f,rg110f));
		//contenedor.addView(ly110g = createQuestionSection(R.string.p110g,rg110g));				
		in110C.setContenedor(new ContenedorGoneView(ly110c));
		in110c1.setContenedor(new ContenedorGoneView(ly110c1));
		in110c2.setContenedor(new ContenedorGoneView(ly110c2));
		in110c3.setContenedor(new ContenedorGoneView(ly110c3));		
		//in110f.setContenedor(new ContenedorGoneView(ly110f));
		//in110g.setContenedor(new ContenedorGoneView(ly110g));
		
		contenedor.addView(ly=createQuestionSection(R.string.p111,rg111,btnP111bservacion));
		in111.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(R.string.p112,cg112));
		in112.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(R.string.p112a,rg112A));
		in112A.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(R.string.p113, cg113));
		in113.setContenedor(new ContenedorGoneView(ly));
		
		View v1,v2;
		if(Configuracion.nANHO<2022 || (Configuracion.nANHO==2022 && mes<7)) {
			v1 = createQuestionLabel(R.string.p114b_old);
			v2 = rg114B;
			incg114b.setRelevanciaFija(false);
		}
		else {
			v1 = createQuestionLabel(R.string.p114b);
			v2 = cg114b;
			in114B.setRelevanciaFija(false);
		}
		
		contenedor.addView(ly=createQuestionSection(R.string.p114,cg114,v1,v2));
		in114.setContenedor(new ContenedorGoneView(ly));
		in114B.setContenedor(new ContenedorGoneView(v1,v2));
		incg114b.setContenedor(new ContenedorGoneView(v1,v2));
		
//		contenedor.addView(ly=createQuestionSection(R.string.p114a,rg114A));
//		in114A.setContenedor(new ContenedorGoneView(ly));
		
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		hogar = getActivityParent().getHogar();
		rlt = hogarService.guardarLogTiempo(hogar,null,null,FRAGMENTO);
		
		List<String> columnas = f.getNombresInputsEnTotal();
		RegistroImpl r = enaho01Service.findCap100ByHogar(getActivityParent().getHogar(),columnas);
		f.update(r);
				
//		String c101 = enaho01Service.findCap100ValorByColumna(hogar, "P101");
		String c101 = viviendaService.findVivienda(hogar).p101;
		
		if(c101!=null) {
			Conglomerado c = getActivityParent().getConglomerado();
			
			//PREGUNTA: P110 EL ABASTECIMIENTO DE AGUA EN SU HOGAR PROCEDE DE
			if(c.isAreaUrbana()) {
				if(c101.equals("5"))
					in110.setRelevancia(false);
				    in110B.setRelevancia(false);
			}
			else {
				if(c101.matches("[2,3,6]"))
					in110.setRelevancia(false);
				    in110B.setRelevancia(false);
			}
			
			//PREGUNTA: P111A EL SERVICIO HIGIÉNICO QUE TIENE SU HOGAR ESTA CONECTADO A:
			if(c.isAreaUrbana()) {
				if(c101.equals("5"))
					in111.setRelevancia(false);
			}
			else {
				if(c101.matches("[2,3]"))
					in111.setRelevancia(false);
			}
			
			//PREGUNTA: P112   ¿CUAL ES EL TIPO DE ALUMBRADO QUE TIENE SU HOGAR? 
			if(c.isAreaUrbana()) {
				if(c101.equals("5"))
					in112.setRelevancia(false);
			}
			else {
				if(c101.matches("[2,6]"))
					in112.setRelevancia(false);
			}
		}
		
		cap100panel = enaho01Service.findCap100PanelByHogar(hogar, (Configuracion.nANHO-1)+"");
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			in110B.setRelevanciaFija(false);
			in110C.setRelevanciaFija(false);
			in110c1.setRelevanciaFija(false);
			in110c2.setRelevanciaFija(false);
			in110c3.setRelevanciaFija(false);
			//in110f.setRelevanciaFija(false);
			//in110g.setRelevanciaFija(false);
			in112.setRelevanciaFija(false);
			in112A.setRelevanciaFija(false);
			in113.setRelevanciaFija(false);
			//in114A.setRelevanciaFija(false);
		}
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,hogar)) {
			in110C.setRelevanciaFija(false);
			in110c1.setRelevanciaFija(false);
			in110c2.setRelevanciaFija(false);
			in110c3.setRelevanciaFija(false);
			//in110f.setRelevanciaFija(false);
			//in110g.setRelevanciaFija(false);
			in112A.setRelevanciaFija(false);
		}
		if(EnahoUtil.aplicarPreguntaRescate114A(getActivity(), hogar.getVivienda().getConglomerado().getCodigo())) {
//			f1.iterar(new Command1<GrupoInput>() {
//				@Override
//				public void execute(GrupoInput obj) throws Exception {
//					Input1 in = (Input1) obj;
//					String val = enaho01Service.findDescripcionOtrosHogarById(hogar, in.getPregunta().getNombre(), "0");
//					in.setValor(val);
//				}
//			});
		}
		else {
			//f1.setRelevanciaFija(false);
			//in114A.setRelevanciaFija(false);
		}
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar();//&& f1.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();// && f1.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(getActivityParent().getHogar(), "100", "1", this);
	}
	
	public void abrirObservacionesP110() {
		getActivityParent().abrirObservacionesEnaho01(getActivityParent().getHogar(), "P110", "1", this);
	}
	
	public void abrirObservacionesP111() {
		getActivityParent().abrirObservacionesEnaho01(getActivityParent().getHogar(), "P111", "1", this);
	}
}
