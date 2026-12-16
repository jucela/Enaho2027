package gob.inei.enaho.fragment.enaho01;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.CAMPOENA01_FECHAVISITA;
import gob.inei.enaho.model.entity.Cap100PanelEntity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.ViewUtil;
import util.android.form.ContenedorGoneView;
import util.date.DateUtil;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap100_1Fragment_P101 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "100_1";
	private RegistroImpl rlt;
	
	@FieldAnnotation(orderIndex = 1)
	public SpinnerField spn101;
	public SpinnerFieldInput in101;
	@FieldAnnotation(orderIndex = 2)
	public TextField txt101;
	@FieldAnnotation(orderIndex = 3)
	public RadioGroupOtherField rg102A;
	public Input1 in102A;
	@FieldAnnotation(orderIndex = 4)
	public RadioGroupOtherField rg103;
	public Input1 in103;
	@FieldAnnotation(orderIndex = 5)
	public RadioGroupOtherField rg103A;
	public Input1 in103A;
	@FieldAnnotation(orderIndex = 6)
	public IntegerField txt104;
	public Input1 in104;
	@FieldAnnotation(orderIndex = 7)
	public IntegerField txt104A;
	public Input1 in104A;
	
	private GrupoInputImpl g104B;
	@FieldAnnotation(orderIndex = 8)
	public RadioGroupOtherField rg104B1;
	Input1 in104B1;
	@FieldAnnotation(orderIndex = 9)
	public RadioGroupOtherField rg104B2;
	Input1 in104B2;
	
	public TextView tv;
	
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();
		
	private Formulario f;
	private Hogar hogar;
	
	private ViviendaEntity viv;
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	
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
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				
//				reg.agregar("HOGAR", hogar.getCodigoString());
//				enaho01Service.guardarCap100(reg);
				
				viviendaService.saveOrUpdate(reg);
								
				if (inFecha!=null && inHora!=null) {//Modo digitador
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					enaho01Service.guardarFecha100(getActivity(),hogar, DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
				else  {
					enaho01Service.guardarFecha100(getActivity(),hogar, null);  //Modo Encuestador.docx				
				}
				
				//enaho01Service.guardarFecha100(hogar);//para hogar 1
				
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		//hogar = getActivityParent().getHogar();
		boolean reducir = EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,hogar);
			
		//spn101 = EnahoUtil.getSpinnerField(this.getActivity(), altoComponente);//.callback("onChange101");
		spn101 = new SpinnerField(getActivity()).size(altoComponente+70, 650);		
		in101 = (SpinnerFieldInput) new SpinnerFieldInput(spn101, true);
		in101.agregar("", "--Tipo de Vivienda Particular--");
		in101.agregar("1", "Casa independiente");
		in101.agregar("2", "Departamento en edificio o en Block de condominio");		
		if(!reducir) {
			in101.agregar("3", "Vivienda en quinta");
			in101.agregar("4", "Vivienda en casa de vecindad (callejón, solar o corralón)");
		}
		in101.agregar("5", "Choza o cabaña");
		if(!reducir) {
			in101.agregar("6", "Vivienda improvisada");
			in101.agregar("7", "Local no destinado para habitación humana");
			in101.agregarOtro("8", "Otro",new Input1Listener() {
				
				@Override
				public String onSetValor() throws Exception {
					return enaho01Service.findDescripcionOtrosHogarById(hogar, "P101", "1");
				}
				
				@Override
				public void onGuardar(String valor) throws Exception {
					enaho01Service.guardarOtrosHogar(hogar, "P101", "1", valor);
				}
			})
			.addRestriccionInmediata(new Restriccion1() {			
				@Override
				public String validar(String valor) throws Exception {	
					int estrato = StringUtil.StringtoInt(getActivityParent().getEstrato());
					
					String msj = "Según Estrato " + estrato + ", No relaciona con el Tipo de Vivienda " + valor;
					
					if(valor.equals("5") && (estrato>=1 && estrato<=5)) {
						return msj;
					}				
					if((valor.equals("2") || valor.equals("6")) && (estrato>=6 && estrato<=8)) {
						return msj;
					}
					if((valor.equals("3") || valor.equals("4")) && (estrato>=7 && estrato<=8)) {
						return msj;
					}
					
					return null;
				}
			})
			.addRestriccion(new Restriccion1() {			
				@Override
				public String validar(String valor) throws Exception {	
					if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), hogar)) {
						return null;
					}					
					
					////////////////////////////////////////////////////
					// RELACION. PREGUNTA: 101  EL TIPO DE VIVIENDA ES:
					////////////////////////////////////////////////////
					String p101 = valor;
					String p102a = in102A.getValor();
					String p103a = in103A.getValor();
					Conglomerado c = getActivityParent().getConglomerado();
					
					boolean ok = false;
					
					if(c.isAreaUrbana()) {
						//AREA URBANA: VALORES PERMITIDOS					
						if(p102a.matches("[1-4]") && p103a.matches("[1-3]") && p101.matches("[1-4,7,8]")) {
			                ok = true;
			            }
						else if(p102a.matches("[5-9]") && p103a.matches("[6-8]") && p101.matches("[1,4,6,7,8]")) {
			                ok = true;
			            } 
						else if(p102a.matches("[1-4]") && p103a.matches("[6,7,8]") && p101.matches("[1,4,7,8]")) {
							ok = true;
						}
						else if(p102a.matches("[3]") && p103a.matches("[6]") && p101.matches("[6]")) {
							ok = true;
						}
						else if(p102a.matches("[8,9]") && p103a.matches("[4,5]") && p101.matches("[1,4,6,7,8]")) {
							ok = true;
						}
						else if(p102a.matches("[2,3,7]") && p103a.matches("[4]") && p101.matches("[1,2,3,4,6,7,8]")) {
							ok = true;
						}
						else if(p102a.matches("[1-4]") && p103a.matches("[5]") && p101.matches("[1,3,4,7,8]")) {
							ok = true;
						}
						else if(p102a.matches("[1,4]") && p103a.matches("[4]") && p101.matches("[1,2,3,4,7,8]")) {
							ok = true;
						}
						else if(p102a.matches("[5]") && p103a.matches("[4,5]") && p101.matches("[1,3,4,6,7,8]")) {
							ok = true;
						}
						else if(p102a.matches("[6,7]") && p103a.matches("[3,5]") && p101.matches("[1,4,7,8]")) {
							ok = true;
						}
						else if(p102a.matches("[7]") && p103a.matches("[5]") && p101.matches("[6]")) {
							ok = true;
						}
						else if(p102a.matches("[5]") && p103a.matches("[2]") && p101.matches("[1,2,3,4,7,8]")) {
							ok = true;
						}
						else if(p102a.matches("[7]") && p103a.matches("[2]") && p101.matches("[1,2,3,4,6,7,8]")) {
							ok = true;
						}
						else if(p102a.matches("[9]") && p103a.matches("[2]") && p101.matches("[1,4,6,7,8]")) {
							ok = true;
						}
						else if(p102a.matches("[5]") && p103a.matches("[3]") && p101.matches("[1,3,4,7,8]")) {
							ok = true;
						}
						else if(p102a.matches("[9]") && p103a.matches("[3]") && p101.matches("[1]")) {
							ok = true;
						}
						else if(p102a.matches("[6]") && p103a.matches("[4]") && p101.matches("[1,4,6,7,8]")) {
							ok = true;
						}
					}
					else {
						//AREA RURAL: VALORES PERMITIDOS					
						if(p102a.matches("[1,2]") && p103a.matches("[1-8]") && p101.matches("[1,7,8]")) {
			                ok = true;
			            }
						else if(p102a.matches("[1,3]") && p103a.matches("[3,4]") && p101.matches("[4]")) {
			                ok = true;
			            }
						else if(p102a.matches("[3-9]") && p103a.matches("[3-8]") && p101.matches("[1,5,7,8]")) {
							ok = true;
							
							if(p102a.matches("[8]") && p103a.matches("[3]")) {
								ok = false;
							}
						}
						else if(p102a.matches("[3,4]") && p103a.matches("[2]") && p101.matches("[1,7,8]")) {
			                ok = true;
			            }
						else if(p102a.matches("[5,9]") && p103a.matches("[2]") && p101.matches("[1,5,7,8]")) {
							ok = true;
						}
						else if(p102a.matches("[7]") && p103a.matches("[2]") && p101.matches("[1,4,5,7,8]")) {
							ok = true;
						}
						else if(p102a.matches("[3,4]") && p103a.matches("[1]") && p101.matches("[1]")) {
							ok = true;
						}
					}
					
					//DESACTIVANDO LA VALIDACION
					ok = true;
									
					if(!ok)
			        	//return "Error 101: No se relacionan las paredes, techos y tipo de vivienda";
						return "No se relacionan las paredes, techos y tipo de vivienda";
					
					return null;
				}
			})
			.setOnCambioValorListener(new OnCambioValor1Listener() {			
				@Override
				public void onCambioValor(String valor) throws Exception {
					//PREGUNTA: P104B  ¿LA VIVIENDA QUE OCUPA SU HOGAR:
					//ANTES
					boolean r = !valor.matches("[5-8]");//pedido en Revision - V. 13   -  Caratula Cap.100. 200 (Rev.06).docx 
//					boolean r = !valor.matches("[6-8]"); 
					g104B.setRelevancia(r);
					
					if((!valor.isEmpty()) && cap100panel!=null) {
						if (valor.matches("[2-7]") && cap100panel.p101.equals("1"))
							getCuestionarioContext().mostrarMensaje(in101.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
						
						if (valor.matches("[1,3,4,5,6,7]") && cap100panel.p101.matches("2"))
							getCuestionarioContext().mostrarMensaje(in101.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
						
						if (valor.matches("[1,2,4,5,6,7]") && cap100panel.p101.matches("3"))
							getCuestionarioContext().mostrarMensaje(in101.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");

						if (valor.matches("[1,2,3,4,6,7]") && cap100panel.p101.matches("4"))
							getCuestionarioContext().mostrarMensaje(in101.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
						
						if (valor.matches("[1,2,3,4,6,7]") && cap100panel.p101.matches("5"))
							getCuestionarioContext().mostrarMensaje(in101.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
						
						if (valor.matches("[1,2,3,4,5,7]") && cap100panel.p101.matches("6"))
							getCuestionarioContext().mostrarMensaje(in101.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
						
						if (valor.matches("[1-6]") && cap100panel.p101.matches("7"))
							getCuestionarioContext().mostrarMensaje(in101.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
					}				
				}
			});			
			txt101 = in101.getTxtOTRO().soloTexto();
		}
		else {
			txt101 = new TextField(getActivity());
		}
				
		f.agregar("P101", in101);
		
		
		///////////////////////////////////
		rg102A = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in102A = new RadioGroupOtherFieldInput(rg102A)
		.agregar("1", "¿Ladrillo o bloque de concreto?")
		.agregar("2", "¿Piedra o sillar con cal o cemento?")
		.agregar("3", "¿Adobe?")
		.agregar("4", "¿Tapia?")
		.agregar("5", "¿Quincha (caña con barro)?")
		.agregar("6", "¿Piedra con barro?")
		.agregar("7", "¿Madera (pona, tornillo o similares)?")
		.agregar("8", "¿Triplay/calamina/estera?")		
		.agregarOtro("9", "¿Otro material?",new Input1Listener() {
			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P102-A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P102-A", "1", valor);
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//Cap100PanelEntity cap100 = cap100panel;
				if((!valor.isEmpty()) && cap100panel!=null) {
					if (valor.matches("[2-8]") && cap100panel.p102a.equals("1"))
						getCuestionarioContext().mostrarMensaje(in102A.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
					
					if (valor.matches("[3-8]") && cap100panel.p102a.matches("2"))
						getCuestionarioContext().mostrarMensaje(in102A.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
					
					if (valor.matches("[4-8]") && cap100panel.p102a.matches("3"))
						getCuestionarioContext().mostrarMensaje(in102A.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");

					if (valor.matches("[5-8]") && cap100panel.p102a.matches("4"))
						getCuestionarioContext().mostrarMensaje(in102A.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");					
				}		
			}
		})
		;		
		f.agregar("P102A", in102A);
		///////////////////////////////////////
		
				
		rg103 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		rg103 = new RadioGroupOtherField(getActivity(),null,new int[]{});
		in103 = new RadioGroupOtherFieldInput(rg103)
		.agregar("1", "¿Parquet o madera pulida?")
		.agregar("2", "¿Láminas asfálticas, vinílicos o similares?")
		.agregar("3", "¿Losetas,terrazos,cerámicos o similares?")
		.agregar("4", "¿Madera (pona, tornillo o similares)?")
		.agregar("5", "¿Cemento?")
		.agregar("6", "¿Tierra?")
		.agregarOtro("7", "¿Otro material?",new Input1Listener() {
			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P103", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P103", "1", valor);
			}
		})
		//REGLA. PREGUNTA: 103  EL MATERIAL PREDOMINANTE EN LOS PISOS ES:
		.addRestriccionSinPrefijo(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String p101 = in101.getValor();
				String p102a = in102A.getValor();
				String p103 = in103.getValor();
				String p103a = in103A.getValor();
				
				int ok = 0;
				if(p101.isEmpty()) {
					ok = 1;
				}
				else {
					//TABLA 1: VALORES PERMITIDOS
					if(p101.matches("[23]")) {
			            if(p102a.matches("[1-4]") && p103a.matches("[1]") && p103.matches("[1-5]")) {
			                ok = 1;
			            } else if(p102a.matches("[1,3,4]") && p103a.matches("[2-4]") && p103.matches("[1-5]")) {
			                ok = 1;
			            } else if(p102a.matches("[1,3,4]") && p103a.matches("[5]") && p103.matches("[3-5]")) {
			                ok = 1;
			            } else if(p102a.matches("[2]") && p103a.matches("[2-5]") && p103.matches("[4-5]")) {
			                ok = 1;
			            } else if(p102a.matches("[5]") && p103a.matches("[2]") && p103.matches("[1-5]")) {
			                ok = 1;
			            } else if(p102a.matches("[5]") && p103a.matches("[3-5]") && p103.matches("[4-5]")) {
			                ok = 1;
			            } else if(p102a.matches("[7]") && p103a.matches("[2,4]") && p103.matches("[1-5]")) {
			                ok = 1;
			            }
					}
					
					//TABLA 2: VALORES PERMITIDOS
			        if(p101.matches("[1,4,7,8]")) {//TABLA 2
			            if(p102a.matches("[1-4]") && p103a.matches("[1]") && p103.matches("[1-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[1,3,4]") && p103a.matches("[2-4]") && p103.matches("[1-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[1,3,4]") && p103a.matches("[5]") && p103.matches("[3-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[1-2]") && p103a.matches("[6-8]") && p103.matches("[5-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[2]") && p103a.matches("[2-5]") && p103.matches("[4-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[3-5]") && p103a.matches("[6,8]") && p103.matches("[5-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[3-5]") && p103a.matches("[7]") && p103.matches("[4-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[57]") && p103a.matches("[2]") && p103.matches("[1-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[5-7]") && p103a.matches("[3]") && p103.matches("[4-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[5,6,8,9]") && p103a.matches("[4]") && p103.matches("[4-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[5,7]") && p103a.matches("[5]") && p103.matches("[4-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[6,8,9]") && p103a.matches("[5]") && p103.matches("[5-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[6]") && p103a.matches("[6-8]") && p103.matches("[6-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[7]") && p103a.matches("[6-8]") && p103.matches("[4-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[8,9]") && p103a.matches("[6,8]") && p103.matches("[5-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[8,9]") && p103a.matches("[7]") && p103.matches("[4-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[7]") && p103a.matches("[4]") && p103.matches("[1-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[9]") && p103a.matches("[2]") && p103.matches("[4-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[9]") && p103a.matches("[3]") && p103.matches("[5-7]")) {
			                ok = 1;
			            }
			            //ENAHO2015
			            else if(p102a.matches("[3]") && p103a.matches("[8]") && p103.matches("[2,3]")) {
			                ok = 1;
			            }	            
			        }
			        
			        
			        //TABLA 3: VALORES PERMITIDOS
			        if(p101.matches("[5,6]")) {
			            if(p102a.matches("[5,7,9]") && p103a.matches("[2]") && p103.matches("[4-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[3-7]") && p103a.matches("[3]") && p103.matches("[4-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[2-9]") && p103a.matches("[4]") && p103.matches("[4-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[3-5]") && p103a.matches("[5,7]") && p103.matches("[4-7]")) {
			                ok = 1;
			            //} else if(p102a.matches("[2]") && p103a.matches("[2-5]") && p103.matches("[4-7]")) {//No hay
			            //    ok = 1;
			            } else if(p102a.matches("[3-5]") && p103a.matches("[6,8]") && p103.matches("[5-7]")) {
			                ok = 1;
			            //} else if(p102a.matches("[3-5]") && p103a.matches("[7]") && p103.matches("[4-7]")) {//repetido
			            //    ok = 1;
			            } else if(p102a.matches("[6]") && p103a.matches("[5]") && p103.matches("[5-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[6]") && p103a.matches("[6-8]") && p103.matches("[6-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[7]") && p103a.matches("[5-8]") && p103.matches("[4-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[8,9]") && p103a.matches("[5,6,8]") && p103.matches("[5-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[8,9]") && p103a.matches("[7]") && p103.matches("[4-7]")) {
			                ok = 1;
			            } else if(p102a.matches("[9]") && p103a.matches("[3]") && p103.matches("[5-7]")) {
			                ok = 1;
			            }
			        }
				}
				
		        if(ok!=1)
		        	//return "Error 6: No se relacionan 101,102A,103 y 103A";
		        	return "Revise la relación entre las preguntas 101, 102A, 103 y 103A";
		        
				return null;
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if((!valor.isEmpty()) && cap100panel!=null) {
					if (valor.matches("[2-6]") && cap100panel.p103.equals("1"))
						getCuestionarioContext().mostrarMensaje(in103.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
					
					if (valor.matches("[3-6]") && cap100panel.p103.matches("2"))
						getCuestionarioContext().mostrarMensaje(in103.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
					
					if (valor.matches("[4-6]") && cap100panel.p103.matches("3"))
						getCuestionarioContext().mostrarMensaje(in103.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");

				}		
			}
		})

		;
		f.agregar("P103", in103);
		
		////////////////////////////////////
		
		rg103A = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in103A = new RadioGroupOtherFieldInput(rg103A)
		.agregar("1", "¿Concreto armado?")
		.agregar("2", "¿Madera?")
		.agregar("3", "¿Tejas?")
		.agregar("4", "¿Planchas de calamina, fibra de cemento o similares?")
		.agregar("5", "¿Caña o estera con torta de barro o cemento?")
		.agregar("6", "¿Triplay/estera/carrizo?")
		.agregar("7", "¿Paja, hojas de palmera o similares?")
		.agregarOtro("8", "¿Otro material?",new Input1Listener() {
			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P103A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P103A", "1", valor);
			}
		})
		
				
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(!valor.equals("8") && (!isCargaInicial())  ) ViewUtil.aparecerTeclado(txt104);
				
				if((!valor.isEmpty()) && cap100panel!=null) {
//					Cap100PanelEntity cap100 = cap100panel;
//					Boolean c1 = valor.equals("[2-7]");
//					Boolean c2 = cap100panel.p103a.equals("1");
					if (valor.matches("[2-7]") && cap100panel.p103a.equals("1"))
						getCuestionarioContext().mostrarMensaje(in103A.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
					
					if (valor.matches("[3-7]") && cap100panel.p103a.matches("2"))
						getCuestionarioContext().mostrarMensaje(in103A.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
					
					if (valor.matches("[4-7]") && cap100panel.p103a.matches("3"))
						getCuestionarioContext().mostrarMensaje(in103A.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");

					if (valor.matches("[5-7]") && cap100panel.p103a.matches("4"))
						getCuestionarioContext().mostrarMensaje(in103A.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");
					
					if (valor.matches("[6-7]") && cap100panel.p103a.matches("5"))
						getCuestionarioContext().mostrarMensaje(in103A.getPregunta().getNombre()+": "+"Siendo vivienda panel la información registrada es diferente al año anterior. Verifique respuesta registrada, corrija o registre en observaciones");

					
				}	
				
			}
		})		
		;
		f.agregar("P103A", in103A);
		
		/////////////////////////
		txt104 = EnahoUtil.getIntegerField(this.getActivity(),altoComponente);
		txt104.maxLength(2);
		txt104.setMinValue(0);
		txt104.setMaxValue(15);
		
		in104 = new IntegerFieldInput(txt104)
		.setRequerido(true)
		.setOmitible(false, "99")
		.addAdvertencia(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				//PREGUNTA: P104  SIN CONTAR BAÑO, COCINA, PASADIZOS NI GARAJE, ¿CUÁNTAS HABITACIONES EN TOTAL TIENE LA VIVIENDA?
				String msg = null;
				if(!in101.getValor().isEmpty()) {
					int ok1 = 0;				
					int p101 = StringUtil.StringtoInt(in101.getValor());
					int p104 = StringUtil.StringtoInt(valor);
					
					if(p101 == 1 && (p104 >= 1 && p104 <= 15)) {
				        ok1 = 1;
			        } else if ((p101 >= 2 && p101 <= 3) && (p104 >= 1 && p104 <= 10)) {
			            ok1 = 1;
			        } else if ((p101 == 4 || p101 == 5) && (p104 >= 1 && p104 <= 5)) {
			            ok1 = 1;
			        } else if ((p101 >= 6 && p101 <= 7) && (p104 >= 1 && p104 <= 8)) {
			            ok1 = 1;
			        //ANTES:
			        //} else if ((p101 == 4) && (p104 >= 1 && p104 <= 5)) {
			        //    ok1 = 1;
			        //} else if ((p101 >= 5 && p101 <= 7) && (p104 >= 1 && p104 <= 8)) {
			        //    ok1 = 1;    
			        } else if ((p101 == 8) && (p104 >= 1 && p104 <= 5)) {
			            ok1 = 1;		            
			        }
					
					if(ok1==0) {
						msg = "El Número de Cuartos " + p104 + ", no relaciona con el Tipo de Vivienda = " + p101;		            
					}
				}
				return msg;
			}
		})
		.addAdvertencia(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				//Este codigo bloquea al campo P104 luego de presionar Siguiente.
				//if(!valor.equals("8") && (!isCargaInicial())  ) 
				//	ViewUtil.aparecerTeclado(txt104);
				
				if((!valor.isEmpty()) && cap100panel!=null) {
					if (StringUtil.StringtoInt(valor) < StringUtil.StringtoInt(cap100panel.p104))
						return "Siendo vivienda panel la información registrada es diferente al año anterior.\nVerifique respuesta registrada, corrija o registre en observaciones";						
				}
				return null;
			}
		})
		;		
		f.agregar("P104", in104);
		
		//////////////////////////////////////////////////////////////
		
		txt104A = EnahoUtil.getIntegerField(this.getActivity(),altoComponente);
		txt104A.setMinValue(0);
		txt104A.setMaxValue(15);
		txt104A.maxLength(2);
		
		in104A = new IntegerFieldInput(txt104A)
		.addRestriccion(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				
				//PREGUNTA: P104A ¿CUÁNTAS HABITACIONES SE USAN EXCLUSIVAMENTE PARA DORMIR?
				int p101 = StringUtil.StringtoInt(in101.getValor());
				int p104 = StringUtil.StringtoInt(in104.getValor());
				int p104a = StringUtil.StringtoInt(valor);				
				if(p104a > p104) {
	            	return "El Nº de habitaciones para dormir " + p104a + " debe ser menor que el total de habitaciones " + p104;
				}
				
				int ok2 = 0;
				
				if(p104 == 1 && (p104a >= 0 && p104a <= 1)) {
		            ok2 = 1;
		        } else if (p104 == 2 && (p104a >= 0 && p104a <= 2)) {
		            ok2 = 1;
		        } else if (p104 == 3 && (p104a >= 0 && p104a <= 3)) {
		            ok2 = 1;
		        } else if (p104 == 4 && (p104a >= 0 && p104a <= 4)) {
		            ok2 = 1;
		        } else if (p104 == 5 && (p104a >= 0 && p104a <= 5)) {
		            ok2 = 1;
		        } else if (p104 == 6 && (p104a >= 0 && p104a <= 6)) {
		            ok2 = 1;
		        } else if (p104 == 7 && (p104a >= 1 && p104a <= 7)) {
		            ok2 = 1;
		        } else if (p104 == 8 && (p104a >= 1 && p104a <= 8)) {
		            ok2 = 1;
		        } else if (p104 == 9 && (p104a >= 1 && p104a <= 9)) {
		            ok2 = 1;
		        } else if (p104 == 10 && (p104a >= 1 && p104a <= 10)) {
		            ok2 = 1;
		        } else if (p104 == 11 && (p104a >= 1 && p104a <= 11)) {
		            ok2 = 1;
		        } else if (p104 == 12 && (p104a >= 1 && p104a <= 12)) {
		            ok2 = 1;
		        } else if (p104 == 13 && (p104a >= 1 && p104a <= 13)) {
		            ok2 = 1;
		        } else if (p104 == 14 && (p104a >= 1 && p104a <= 14)) {
		            ok2 = 1;
		        } else if (p104 == 15 && (p104a >= 1 && p104a <= 15)) {
		            ok2 = 1;
		        }

		        if(ok2 == 0) {
		            return "El Número de Cuartos, no relaciona con el Tipo de Vivienda = " + p101;
		        }
				
				return null;
			}
		})
		;
		f.agregar("P104A", in104A);
		
		g104B = new GrupoInputImpl(null);
		rg104B1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);	
		
		rg104B2 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		
		if((Configuracion.nANHO>=2025 && mes>=9)||(Configuracion.nANHO>=2026)){		
			in104B1 = new RadioGroupOtherFieldInput(rg104B1)
			.agregar("1", "Si")
			.agregar("2", "No")
			.agregar("3", "No sabe")
			;
			f.agregar("P104B1", in104B1);
			g104B.agregar(in104B1);
			
			///////////////////////////
			in104B2 = new RadioGroupOtherFieldInput(rg104B2)
			.agregar("1", "Si")
			.agregar("2", "No")
			.agregar("3", "No sabe")
			;
			f.agregar("P104B2", in104B2);
			g104B.agregar(in104B2);
			/////////////////	
			
		}

				
		
		tv = new TextView(getActivity());
		tv.setTextSize(18);
		tv.setPadding(5, 8, 5, 8);
		tv.setGravity(Gravity.CENTER);
		tv.setTypeface(null, Typeface.BOLD);
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,Cap100_1Fragment_P101.this, false);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		
		
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,Cap100_1Fragment_P101.this, false);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);
		}
		
		inicializarFormulario(f);
	}
	
	@Override
	protected void onFinalizarCargaInicial() {
		f.setGuardarOnCambioValor(true);
	}
	
	/*
	public void onChange101(FieldComponent f) {
		try {
			in101.onCambioValor();
		} catch (Exception e) {
			getCuestionarioContext().manejarExcepcion(e);
		}
	}
	*/
	

	@SuppressWarnings("deprecation")
	@SuppressLint("NewApi")
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));
		
		LabelComponent lblSubTitulo = EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.datos_vivienda);
		contenedor.addView(lblSubTitulo);
		
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT);
		params.gravity = Gravity.CENTER;
		LinearLayout ly = new LinearLayout(getActivity());
		ly.setBackgroundColor(getResources().getColor(R.color.amarillo));
		ly.addView(tv);
		ly.setLayoutParams(params);
		tv.setLayoutParams(params);
		contenedor.addView(ly);
		tv.setText("POR OBSERVACIÓN");
		
		LinearLayout lyb = new LinearLayout(getActivity());
		contenedor.addView(ly = createQuestionSection(R.string.P101,in101.getComponente()));
		in101.setContenedor(new ContenedorGoneView(ly));
		lyb = (LinearLayout) contenedor.getChildAt(3); 
		GradientDrawable border = new GradientDrawable();
		border.setColor(0xFFFFFFFF); //white background
		border.setStroke(6,getResources().getColor(R.color.amarillo)); //black border with full opacity
	    if(Build.VERSION.SDK_INT < Build.VERSION_CODES.JELLY_BEAN) {
	    	lyb.setBackgroundDrawable(border);
	    } else {
	    	lyb.setBackground(border);
	    }					
		
		//lyb.setBackgroundColor(getResources().getColor(R.color.celesteclarito));
		contenedor.addView(ly=createQuestionSection(R.string.P102A,rg102A));
		in102A.setContenedor(new ContenedorGoneView(ly));
		contenedor.addView(ly=createQuestionSection(R.string.P103,rg103));
		in103.setContenedor(new ContenedorGoneView(ly));
		contenedor.addView(ly=createQuestionSection(R.string.P103A,rg103A));
		in103A.setContenedor(new ContenedorGoneView(ly));
		contenedor.addView(ly=createQuestionSection(R.string.P104,txt104));
		in104.setContenedor(new ContenedorGoneView(ly));
		contenedor.addView(ly = createQuestionSection(R.string.P104A,txt104A));
		in104A.setContenedor(new ContenedorGoneView(ly));
		
		if((Configuracion.nANHO>=2025 && mes>=9)||(Configuracion.nANHO>=2026)){		
			LinearLayout ly1 = createQuestionSection(R.string.p104b1,rg104B1);
			LinearLayout ly2 = createQuestionSection(R.string.p104b2,rg104B2);
			LinearLayout ly3;
			contenedor.addView(ly3 = createQuestionSection(R.string.p104b,ly1,ly2));
			in104B1.setContenedor(new ContenedorGoneView(ly3));
			in104B2.setContenedor(new ContenedorGoneView(ly3));
		}

		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			contenedor.addView(ly = createQuestionSection(R.string.fecha_entrevista,gridFecha_HoraIni.component()));
			inFecha.setContenedor(new ContenedorGoneView(ly)); // Modo DIGITADOR.docx
		}
	}
	

	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		hogar = getActivityParent().getHogar();
	
		if(hogar.isSecundario()) {//RELACION. PREGUNTA:	VARIOS  P101 - P104A			
			//getActivityParent().grabarYContinuar();
			getActivityParent().avanzar();						
		}
		else {
			viv = viviendaService.findVivienda(hogar.getVivienda().getConglomerado().getCodigo() , hogar.getVivienda().getCodigo());
						
			if(hogarService.ultimoResultadoEsRechazado(hogar) && !viv.tieneP101_P104B()) {
				getActivityParent().retroceder();
			}
			else {
				return true;
			}		
		}			
		return false;
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		//hogar = getActivityParent().getHogar();
		rlt = hogarService.guardarLogTiempo(hogar,null,null,FRAGMENTO);
		
		in101.requestFocus();		
		entityToFormulario(viv, f);		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			inFecha.setRelevancia(true);
			setearRangosFechas();
			CAMPOENA01_FECHAVISITA fv = enaho01Service.findFechaVisitaEntityByHogar(hogar);
			if(fv==null || StringUtil.esVacioONulo(fv.fecha100)) {
				//Date fecha = hogarService.findFechaEntrevista(hogar);
				Date fecha = hogarService.getFechaReferenciaParaRecuperaciones(getActivity(),hogar);
				
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.US);
				Date hora = simpleDateFormat.parse(hogarService.findHoraEntrevista(hogar));
				txtFecha.setValue(fecha);
				txtHora.setValue(hora);
			} else {
				Date fecha = enaho01Service.findFecha100(getActivity(),hogar);
				txtFecha.setValue(fecha);	
				txtHora.setValue(fecha);
			}			
		} else {
			inFecha = null; inHora=null;
			
		} // Modo DIGITADOR.docx
		
		cap100panel = enaho01Service.findCap100PanelByHogar(hogar, (Configuracion.nANHO-1)+"");
		//f.update(enaho01Service.findCap100ByHogar(getActivityParent().getHogar(),f.getNombresInputsEnTotal()));
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			in102A.setRelevanciaFija(false);
			in103.setRelevanciaFija(false);
			in103A.setRelevanciaFija(false);
			in104A.setRelevanciaFija(false);
			if((Configuracion.nANHO>=2025 && mes>=9)||(Configuracion.nANHO>=2026)){
			in104B1.setRelevanciaFija(false);
			in104B2.setRelevanciaFija(false);
			}
		}
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,viv.conglome,viv.vivienda)) {
			//in101.setRelevanciaFija(false);
			in104A.setRelevanciaFija(false);
			if((Configuracion.nANHO>=2025 && mes>=9)||(Configuracion.nANHO>=2026)){
			in104B1.setRelevanciaFija(false);
			in104B2.setRelevanciaFija(false);
			}
		}
	}
	
	public void setearRangosFechas() throws ParseException {
		Calendar fecIni = Calendar.getInstance();
		fecIni.setTime(hogarService.findFechaEntrevistaPrimera(hogar));
		Calendar fecFin = Calendar.getInstance();
		fecFin.setTime(hogarService.findFechaEntrevistaUltima(hogar));
		txtFecha.setRangoMonth(fecFin.get(Calendar.MONTH)+1, fecIni.get(Calendar.MONTH)+1);
		txtFecha.setRangoDay(fecFin.get(Calendar.DAY_OF_MONTH), fecIni.get(Calendar.DAY_OF_MONTH));
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		//AndroidUtil.mostrarToast(getActivity(), JsonUtil.toJSON(f));
		return f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		
		return f.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(getActivityParent().getHogar(), "100", "1", this);
	}
	

}
