package gob.inei.enaho.fragment.enaho01;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import android.support.v4.app.FragmentManager;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.MyUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.P202ADialog;
import gob.inei.enaho.fragment.enaho01.dialog.P202ADialogListener;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.CAMPOENA01_FECHAVISITA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import rmdl.util.tipodato.estructurado.string.decorator.general.StringDecorator;
import util.NumberUtil;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.EditTextInput;
import util.date.DateUtil;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.EventoListener;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.StringInput;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap200_AFragment 
extends Enaho01Fragment 
implements P202ADialogListener
{
	
	private static final String FRAGMENTO = "200_A";
	private RegistroImpl rlt;
		
	@FieldAnnotation(orderIndex = 1)
	public TextField txt201_orden;
	Input1 in201;
	Input1 in201_orden;
	GridComponentEnaho grid202;
	ButtonComponent btnP202S;
	ButtonComponent btnP202A;
	public TextField txtP201P;
	EditTextInput inP201P;
	@FieldAnnotation(orderIndex = 2)
	public TextField txtNombre;
	Input1 inNombre;
	@FieldAnnotation(orderIndex = 3)
	public TextField txtApellidoPaterno;
	Input1 inApellidoPaterno;
	@FieldAnnotation(orderIndex = 4)
	public TextField txtApellidoMaterno;
	Input1 inApellidoMaterno;
	
//	@FieldAnnotation(orderIndex = 4)
//	public SpinnerField spnPersonaPanel;
	public CheckBoxField cb216;	
	Input1 in216;
	@FieldAnnotation(orderIndex = 5)
	public RadioGroupOtherField rgViveHogar;
	Input1 inViveHogar;// NO PERSISTE EN BD
	@FieldAnnotation(orderIndex = 6)
	public SpinnerField spn203;
	Input1 in203;
	@FieldAnnotation(orderIndex = 7)
	public IntegerField txt203a;
	Input1 in203a;
	@FieldAnnotation(orderIndex = 8)
	public SpinnerField spn203b;
	Input1 in203b;
	
	//InputString in215;	
	@FieldAnnotation(orderIndex = 9)
	public RadioGroupOtherField rg217;
	Input1 in217;	
	
	LinearLayout ly216;
	LinearLayout ly217;
	
	Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	HogarService hogarService = AppContext.getServices().getHogarService();
	SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
			
	Formulario f;
	Hogar hogar;
	Conglomerado cong;
	Cap200Entity cap200;
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	
	private PersonaPanelEntity personaPanelSeleccionada = null;
//	private boolean modificarInsertar = false;
//	private boolean ignorarOnChangePersonaPanel = false;
	private boolean usarPersonaPanelAlmacenada;
		
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 200 A";
	}
	
	@Override
	public Integer getPaginaSiguiente() {
		return FragmentoEnaho.CAP200.ordinal();
	}

	@Override
	protected void buildFields() throws Exception {
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				String c = hogar.getVivienda().getConglomerado().getCodigo();
				String v = hogar.getVivienda().getCodigo();
				String h = hogar.getCodigoString();				
				reg.agregar("CONGLOME", c);
				reg.agregar("VIVIENDA", v);
				reg.agregar("HOGAR", h);
				
				if(f.isValido()) {					
					Cap200Entity miembro = cap200;
					if(miembro==null) {
						miembro = new Cap200Entity();
						miembro.conglome = c;
						miembro.vivienda = v;
						miembro.hogar = h;
						formularioToEntity(f, miembro);
					}
					enaho01Service.actualizarP201P_p215_216(miembro, personaPanelSeleccionada, usarPersonaPanelAlmacenada);
					reg.agregar("P215", miembro.p215);
					//if (modificarInsertar) {
					//miembro.p201p = miembro.p201p.substring(0,13) + miembro.p201_orden;
					reg.agregar("P201P", miembro.p201p);
					//} else reg.agregar("P201P", miembro.p201p);
					
					
					if("2".equals( inViveHogar.getValor() )) {//ya no vive
						reg.agregar("P212", "0");
						reg.agregar("P213", "0");
						reg.agregar("P214", "0");
					}
				}
				else {
					in201.registrarValor(reg, false);
				}								
				enaho01Service.guardarCap200(reg,true);	
				
				if (inFecha!=null && inHora!=null) {
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					enaho01Service.guardarFecha200(getActivity(),hogar, DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
				else 
					enaho01Service.guardarFecha200(getActivity(),hogar, null);  //Modo DIGITADOR.docx				
				
				//Actualizando datos del jefe del hogar de APERTURA DE HOGAR
				String c203 = in203.getValor();				
				if(c203!=null && c203.equals("1")) {
					RegistroImpl rHogar = new RegistroImpl();
					rHogar.agregar("CONGLOME", c);
					rHogar.agregar("VIVIENDA", v);
					rHogar.agregar("HOGAR", h);
					rHogar.agregar("NOMBRE_JEFE", inNombre.getValor());
					rHogar.agregar("APELLIDO_JEFE", inApellidoPaterno.getValor());
					rHogar.agregar("APELLIDO2_JEFE", inApellidoMaterno.getValor());
					hogarService.saveOrUpdateHogar(rHogar);
				}
				
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		hogar = getActivityParent().getHogar();
		cong = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo());
			
		in201 = new StringInput();
		f.agregar("P201", in201);
		
		txt201_orden = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();	
		in201_orden = new TextFieldInput(txt201_orden)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String c201 = in201.getValor();
				
//				if (!modificarInsertar) {
					HogarEntity h = enaho01Service.getHogarAsignado(personaPanelSeleccionada, null, c201); 
					if(h!=null)
						return "La persona panel ya fue seleccionada en el hogar Nº "+h.hogar_orden;
//				}
				return null;
			}
		})
		;
		f.agregar("P201_ORDEN", in201_orden);
				
		grid202 = new GridComponentEnaho(this.getActivity(),2);
		
		grid202.agregarLabelComponent(R.string.P12_codpanel, altoComponente, 250);		
		txtP201P = grid202.agregarTextField(altoComponente,120).readOnly();
		TextFieldInput.cambiarColor(txtP201P);
		inP201P = new EditTextInput(txtP201P);
		inP201P.setRequerido(false);
		inP201P.setOnLimpiarListener(new EventoListener() {			
			@Override
			public void onProcesar() throws Exception {
				onSelectedPersonaPanel(null,null);
				usarPersonaPanelAlmacenada = false;
			}
		});
		/*
		inP201P.setOnCambioValorListener(new OnCambioValor1Listener() {		
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(valor.isEmpty()) {
					onSelectedPersonaPanel(null,null);
					usarPersonaPanelAlmacenada = false;
				}
			}
		});
		*/
		f.agregar("P201P", inP201P);
		
		grid202.agregarLabelComponent(R.string.P12_nom, altoComponente, 200);
		txtNombre = grid202.agregarTextField(altoComponente, 300);
		txtNombre.soloTexto();
		inNombre = new EditTextInput(txtNombre)	;
		f.agregar("P202A", inNombre);

		grid202.agregarLabelComponent(R.string.P12_ape1, altoComponente, 200);
		txtApellidoPaterno = grid202.agregarTextField(altoComponente, 300);
		txtApellidoPaterno.soloTexto();
		inApellidoPaterno = new EditTextInput(txtApellidoPaterno);
		f.agregar("P202B", inApellidoPaterno);
		
		grid202.agregarLabelComponent(R.string.P12_ape2, altoComponente, 200);
		txtApellidoMaterno = grid202.agregarTextField(altoComponente, 300);
		txtApellidoMaterno.soloTexto();
		inApellidoMaterno = new EditTextInput(txtApellidoMaterno);
		f.agregar("P202C", inApellidoMaterno);
		
		btnP202S = new ButtonComponent(getActivity());
		btnP202S.setSize(250, altoComponente);
		btnP202S.setText("Separar apellidos");
		btnP202S.setOnClickListener(new View.OnClickListener() {		
			@Override
			public void onClick(View v) {
				try {
					MyUtil.separarApellidos(inApellidoPaterno,inApellidoMaterno);					
				} catch (Exception e) {
					getActivityParent().manejarExcepcion(e);
				}		
			}
		});
		
		btnP202A = new ButtonComponent(getActivity());
		btnP202A.setSize(300, altoComponente);
		btnP202A.setText("Buscar Persona");
		btnP202A.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
					P202ADialog d = new P202ADialog(Cap200_AFragment.this,Cap200_AFragment.this);
					d.setTitulo("Seleccione un miembro del hogar");
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");				
			}
		});
		
		
		if(cong.isPanel()) {
//			spnPersonaPanel = EnahoUtil.getSpinnerField(getActivity(), altoComponente).callback("onChangePersonaPanel");		
			//grid202.agregarLabelComponent(R.string.p202_persona_panel, altoComponente, 200);
			//grid202.agregarLabelComponent(0, altoComponente, 200);
			grid202.addComponent(btnP202S);
			grid202.addComponent(btnP202A);
		}
		
		spn203 = EnahoUtil.getSpinnerField(getActivity(), altoComponente);
		in203  = new SpinnerFieldInput(spn203)
		//.agregar("0", "")
		.agregar("", "")
		.agregar("1", "Jefe/Jefa")
		.agregar("2", "Esposa(o)/compañero(a)")		
		.agregar("3", "Hijo(a)/hijastro(a)")		
		.agregar("4", "Yerno/Nuera")		
		.agregar("5", "Nieto(a)")		
		.agregar("6", "Padres/Suegros")
		.agregar("11", "Hermano(a)")
		.agregar("7", "Otros parientes")		
		.agregar("8", "Trabaj. hogar")		
		.agregar("9", "Pensionista")		
		.agregar("10", "Otros No Parientes")		

		//GINO
		/*
		.setRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(valor!=null && valor.equals("1")) {
					List<Cap200Entity> lista = enaho01Service.findCap200ByHogar(hogar);
					int n = lista.size();
					if(n>0) {
						return "En el hogar unipersonal el nucleo debe ser 0";
					}
					
					
				}
				return null;
			}
		});
		*/		
		;
		f.agregar("P203", in203);
		
				
		rgViveHogar = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inViveHogar = new RadioGroupOtherFieldInput(rgViveHogar)
		.agregar("1", "SI").agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(valor.equals("2")) {
					//in203.setValor("0").setSoloLectura(true);
					in203.setRelevancia(false);
					in203a.setRelevancia(false);
					in203b.setRelevancia(false);
					
					String temp ="", tempPreg ="";
					TextView view = (TextView)ly217.getChildAt(0);
					temp = view.getText().toString();				
					tempPreg = getResources().getString(R.string.p217);
					replaceText(ly217, Util.getListHashMap(temp, tempPreg));
					replaceText(ly217, Util.getListHashMap("$", inNombre.getValor()));
					in217.setRelevancia(true);
					in217.requestFocus();
				}
				else {
					//in203.setSoloLectura(false);
					in203.setRelevancia(true);
					in203a.setRelevancia(true);
					in203b.setRelevancia(true);
					in217.setRelevancia(false);
				}				
			}
		})
		;
		
		txt203a = EnahoUtil.getIntegerField(getActivity(),altoComponente);		
		txt203a.setMinValue(0);
		txt203a.setMaxValue(9);
		in203a = new IntegerFieldInput(txt203a).setLongitud(1);
		;
		f.agregar("P203A", in203a);
				
		spn203b = EnahoUtil.getSpinnerField(getActivity(), altoComponente);
		in203b = new SpinnerFieldInput(spn203b)
		.agregar("", "")
		.agregar("1", "Jefe/Jefa")
		.agregar("2", "Esposa(o)/compañero(a)")		
		.agregar("3", "Hijo(a)/hijastro(a)")		
		.agregar("4", "Yerno/Nuera")		
		.agregar("5", "Nieto(a)")		
		.agregar("6", "Padres/Suegros")
		.agregar("11", "Hermano(a)")
		.agregar("7", "Otros parientes")		
		.agregar("8", "Trabaj. hogar")		
		.agregar("9", "Pensionista")		
		.agregar("10", "Otros No Parientes")
		
		;
		f.agregar("P203B", in203b);
		
		in203b.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				
				//Cap200Entity cap = enaho01Service.findCap200Entity(hogar,in201.getValorRelevante());
				//if(cap.viveEnElHogar()) {//equivalente a Not F_HayContenido(c217)
					int c201 = StringUtil.StringtoInt(in201.getValorRelevante());
					int c201_orden = StringUtil.StringtoInt(in201_orden.getValorRelevante());
					if(c201_orden>1) {
						//Cap200Entity miembro_anterior = enaho01Service.findCap200EntityByOrden(hogar, (c201_orden-1)+"");
						//Cap200Entity miembro_posterior = enaho01Service.findCap200EntityByOrden(hogar, (c201_orden+1)+"");
						Cap200Entity miembro_anterior = enaho01Service.findMiembroAnterior(hogar,c201_orden);
						Cap200Entity miembro_posterior = enaho01Service.findMiembroPosterior(hogar,c201_orden);
						
						int n203a = StringUtil.StringtoInt(in203a.getValorRelevante());;
						int n203a_Anterior =  miembro_anterior!=null? StringUtil.StringtoInt(miembro_anterior.p203a) : 0;
						
						if(n203a_Anterior > 0 && n203a > 0) {
	                        if(n203a_Anterior != n203a) {
	                            if(n203a_Anterior != n203a - 1) {
	                                return "Los Núcleos Familiares deben ser correlativos. Debe ser "+(n203a_Anterior + 1);
	                            }
	                        }
						}
						
						//Sistema de Entrevistas - validacion en formacion de nucleos (DESCARTADO)
						//Validación dehabilitada a petición de Yamilé, el 03/10/2016. 
						//La coordinadora de Tacna tenia un caso que requeria poner un nucleo no cero despues de un nucleo cero
						//if(n203a_Anterior == 0 && n203a != 0) {
						//	return "No puede registrar un nucleo familar despues del nucleo 0";	
						//}
						
						if(miembro_posterior!=null) {
							int n203a_Posterior =  StringUtil.StringtoInt(miembro_posterior.p203a);
							if(n203a_Posterior > 0 && n203a > 0) {
		                        if(n203a_Posterior != n203a) {
		                            if(n203a_Posterior != n203a + 1) {
		                                return "Los Núcleos Familiares deben ser correlativos. Debe ser "+(n203a_Posterior - 1);
		                            }
		                        }
							}
						}
					}
					
					List<Cap200Entity>  listaParentesco;
					int c203 = StringUtil.StringtoInt(in203.getValorRelevante());
					switch(c203) {
					case 1:
						//PREGUNTA: P203 PARENTESCO
						//VERIFICACION: Si P203 (1) = 1 and (P203(n) = 1 or P203(n+1)=1…. or P203 (n+n)=1)
						listaParentesco = enaho01Service.findCap200EntityByHogarParentesco(hogar,"1");
						
						if(c201_orden>1 //Observaciones - 01 - apertura -Cap.100.docx: Regla	203	203-A 203-B 
								&& !listaParentesco.isEmpty()) {
							return "Error P203-2: Debe haber sólo un jefe(a) del hogar";
						}
						break;
					case 2:
						//PREGUNTA: P203 PARENTESCO
						//VERIFICACION: Si P203 (1) = 2 and (P203(n) = 2 or P203(n+1)=2…. or P203 (n+n)=2)
						listaParentesco = enaho01Service.findCap200EntityByHogarParentesco(hogar,"2");
						if(!listaParentesco.isEmpty()) {
							Cap200Entity c = listaParentesco.get(0);
							int p201_orden = StringUtil.StringtoInt(c.p201_orden);
							if(p201_orden!=c201_orden)
								return "Error P203-3: Debe haber sólo una esposa(o)";
							if(c201_orden!=2)
								return "El esposo(a)/compañero(a) debe tener orden 2";
						}
						break;
					case 6:
						//PREGUNTA: P203 PARENTESCO
						//VERIFICACION: Si P203 (1) = 6 and (P203(n) = 6 or P203(n+1)=6…. or P203 (n+n)=6)
						//PDA: Linea 173 de Modulo200_9B.vb
						listaParentesco = enaho01Service.findCap200EntityByHogarParentesco(hogar,"6");
						if(listaParentesco.size()>4) {
							return "Error P203-4: No pueden haber más de 4 personas con parentesco 6 Padres/Suegros";
						}
						break;
					}
					
					//'Consistencias P203A Núcleo Familiar'
					if(c201_orden==1) {
						if(c203!=0 && c203!=1) {
							return "Error P203A-1: El primer núcleo familiar debe ser 0 ó 1";
						}
					}
					
					int c203a = StringUtil.StringtoInt( in203a.getValorRelevante());
					Cap200Entity jefe = null;
					
					listaParentesco = enaho01Service.findCap200EntityByHogarParentesco(hogar, "1");
					if(!listaParentesco.isEmpty()) {
						jefe = listaParentesco.get(0);
						
						if(c203==2) {						
							int nucleoJefe = StringUtil.StringtoInt(jefe.p203a);
							if(nucleoJefe != c203a) {
								return "Error P203A-2: El jefe del hogar y su esposa deben pertenecer al mismo Nucleo Familiar";
							}
						}
					}
					
					//List<Cap200Entity> listaTodos = enaho01Service.findCap200EntityByHogar(hogar);
					List<Cap200Entity> listaTodos = enaho01Service.findCap200ByHogarExcepto(hogar,cap200);
					
					int nroPersonas = listaTodos.size();
					if(nroPersonas>2) {
						if(c203a!=0) {
							for(Cap200Entity c : listaTodos) {								
								int p203a = StringUtil.StringtoInt(c.p203a);
								if(StringUtil.StringtoInt(c.p201_orden)<c201_orden && p203a>c203a && p203a!=0)
									return "Error P203A-3: El Nº de Orden del núcleo familiar debe ser correlativo";
							}	
						}
					}
					
					if(c203==1) {
						if(!(c203a==0 || c203a==1)) {
							return "Error P203A-4: Para el Jefe/Jefa del hogar, los núcleos familiares sólo pueden ser 0 ó 1";
						}
					}
					
					int c203a_jefe = -1;
					if(jefe!=null) {
						c203a_jefe = StringUtil.StringtoInt(jefe.p203a);
						if(c203==4 || c203==5 || c203==8 || c203==9 || c203==10) {						 
							if(c203a_jefe == c203a && c203a != 0) {
								return "Error P203A-5: Debido a su parestesco la persona no puede pertenecer al mismo núcleo del Jefe del Hogar";
							}
						}
					}

					if(c203==8) {
						 for(Cap200Entity cap : listaTodos) {
							 int p201 = StringUtil.StringtoInt(cap.p201);
							 int p203 = StringUtil.StringtoInt(cap.p203);
							 int p203a = StringUtil.StringtoInt(cap.p203a);
							 if( ((p203>=1 && p203<=6) || (p203==8)) && p203a==c203a && p203a!=0 && p201!=c201) {
								 return "El parentesco 8 solo puede formar núcleo familiar con P203=7,9,10";
							 }
						 }						 
					}
										 
					 //'Consistencia P203B Relación de Parentesco'
					int c203b = StringUtil.StringtoInt(in203b.getValorRelevante());
					if(c203==1) {
					    if(!(c203b==1)) {
					    	return "Error P203B-1: El jefe(a) del hogar es también el jefe(a) del primer núcleo familiar";
					    }
					}
					
					if(c203==2) {
						if(!(c203b==2)) {
							return "Error P203B-2: La esposa o esposo de jefe del hogar también debe serlo en el primer núcleo familiar";
						}
					}

					if(c203a==0) {
						if(!(c203b==1)) {
							return "Error P203B-3: Si el Núcleo Familiar es 0, el parentesco necesariamente es 1 Jefe/Jefa del Hogar";
						}
					}
					
					if(jefe!=null) {
						if(c203==3 && c203b==3) {
			                if(c203a_jefe != c203a && c203a !=0) {
			                	return "Error P203B-4: El hijo con P203B=3, deben pertenecer al mismo núcleo que su padre (jefe del hogar)";
			                }
						}
					}
					
					if(c203==1 && c203a==0 && c203b==1) {
						for(Cap200Entity cap : listaTodos) {
							int p203 = StringUtil.StringtoInt(cap.p203);
							int p203a = StringUtil.StringtoInt(cap.p203a);
							int p203b = StringUtil.StringtoInt(cap.p203b);
							if(p203==3 && p203b==3 && p203a==1) {
								return "Error P203B-5: No puede cambiar el núcleo del jefe del hogar, por que tiene hijos para el núcleo 1";
							}
						}
					}
					
					 if(c203==3) {
						 if(jefe!=null) {
			                //int c203a_Jefe = StringUtil.StringtoInt(jefe.p203a); 
			                if(c203a_jefe==c203a && c203a !=0) {
			                    if(c203b!=3) {
			                    	return "Error P203B-6: Si el hijo del jefe del hogar pertenece al mismo núcleo familiar del padre, entonces la p203b debe ser 3=Hijo";
			                    }
			                }
						 }
					 }
					 
					 if(c203==6 && (c203b==1 || c203b==2)) {	
						 if(jefe!=null) {
			                if(c203a_jefe==c203a && c203a!=0) {
			                    return "Error P203B-7: La p203b no puede ser 1 ó 2, cuando el parentesco es 6 Padres/suegros en el mismo núcleo familiar";
			                }
						 }
					 }
					
					 
					 //'Relaciones Válidas de Parentesco con respecto al Jefe del Hogar y de Parentesco con 
			         //'respecto al Jefe en el Nucleo Familiar.

					 String s_c203b = c203b+"";
					 if(c203==1 && !s_c203b.matches("[12]") ) {
						 return "Error P203B-7A: Para el Jefe del Hogar la P203B sólo puede ser 1 ó 2";
					 }
					 
					 if(c203==2 && !s_c203b.matches("[12]") ) {
						 return "Error P203B-7B: Para el conyuge del jefe del hogar la P203B sólo puede ser 1 ó 2";
					 }
					 
					 if(c203==3 && !s_c203b.matches("[123]") ) {
						 return "Error P203B-7C: Para el hijo/hija del Jefe del Hogar la P203B sólo puede ser 1,2 ó 3";
					 }
					 
					 if(c203==4 && !s_c203b.matches("[12]") ) {
						 return "Error P203B-7D: Para el yerno/nuera del Jefe del Hogar la P203B sólo puede ser 1 ó 2";
					 }
					 
					 if(c203==5 && !s_c203b.matches("[1-3,7]") ) {
						 return "Error P203B-7E: Para el nieto/nieta del Jefe del Hogar la P203B sólo puede ser 1,2,3 ó 7";
					 }
					 
					 if(c203==6 && !s_c203b.matches("[1,2,6,7]") ) {
						 return "Error P203B-7F: Para los padres/suegros del Jefe del Hogar la P203B sólo puede ser 1,2,6 ó 7";
					 }
					 
					 if(c203==7 && !s_c203b.matches("[1-3,7]") ) {
						 return "Error P203B-7G: Para otros parientes del Jefe del Hogar la P203B sólo puede ser 1,2,3 ó 7";
					 }
					 
					 if(c203==8 && !s_c203b.matches("[1-3,6,7]") ) {
						 return "Error P203B-7H: Para la trabajadora del hogar la P203B sólo puede ser 1,2,3,6 ó 7";
					 }
					 
					 if(c203==9 && !s_c203b.matches("[1-3,6,7]") ) {
						 return "Error P203B-7I: Para el pensionista la P203B sólo puede ser 1,2,3,6 ó 7";
					 }
					 
					 if(c203==10 && !s_c203b.matches("[1-3,6,7]") ) {
						 return "Error P203B-7J: Para otros no parientes la P203B sólo puede ser 1,2,3,6 ó 7";
					 }

					 if(c203==3 && c203a!=1) {
						 if(!(c203b==1 || c203b==2)) {
							 return "Error P203B-8: Si el hijo del jefe(a) del hogar no pertenece al primer núcleo, entonces debe ser jefe o conyuge de un nuevo núcleo";
						 }
					 }
					 
					 if(c203b==1) {
						 for(Cap200Entity cap : listaTodos) {
							 int p201 = StringUtil.StringtoInt(cap.p201);
							 int p203a = StringUtil.StringtoInt(cap.p203a);
							 int p203b = StringUtil.StringtoInt(cap.p203b);
							 if(p203b==1 && p203a==c203a && p203a!=0 && p201!=c201)
								 return "P203B-9: Sólo debe haber un Jefe o Jefa por Núcleo Familiar";
						 }
					 }
					 
					 if(c203b==2) {
						 for(Cap200Entity cap : listaTodos) {
							 int p201 = StringUtil.StringtoInt(cap.p201);							 
							 int p203a = StringUtil.StringtoInt(cap.p203a);
							 int p203b = StringUtil.StringtoInt(cap.p203b);
							 if(p203b==2 && p203a==c203a && p203a!=0 && p201!=c201)
								 return "P203B-10: Sólo debe haber una esposa(o) por Núcleo Familiar";
						 }
					 }
					 
					 if(c203b==7) {
						 for(Cap200Entity cap : listaTodos) {
							 //int p201 = StringUtil.StringtoInt(cap.p201);
							 int p203a = StringUtil.StringtoInt(cap.p203a);
							 int p203b = StringUtil.StringtoInt(cap.p203b);
							 if(p203a==c203a && p203a!=0 && p203b==3)
								 return "P203B-11: En un mismo núcleo familiar no pueden existir de manera simultánea los valores 3 y 7 para la P203B";
						 }
					 }

					 if(c203==3) {
						 for(Cap200Entity cap : listaTodos) {
							 int p203a = StringUtil.StringtoInt(cap.p203a);
							 int p203 = StringUtil.StringtoInt(cap.p203);
							 if(p203a==c203a && p203a!=0 && (p203==6 || p203==7))
								 return "Error P203B-12: Las personas con parentesco 6 y 7 del grupo " + c203a + " deben formar un nuevo Núcleo";
						 }
					 }
				           
					 if(c203==6 || c203==7) {
						 
						 boolean existe1 = false;
						 for(Cap200Entity cap : listaTodos) {
							 int p201 = StringUtil.StringtoInt(cap.p201);							 
							 int p203 = StringUtil.StringtoInt(cap.p203);
							 int p203a = StringUtil.StringtoInt(cap.p203a);
							 if(p203a==c203a && p203a!=0 && p203==1 && p201!=c201) {
								 existe1 = true;
								 break;
							 }
						 }
						 
						 if(existe1) {							 
							 boolean existe2 = false;
							 for(Cap200Entity cap : listaTodos) {
								 int p201 = StringUtil.StringtoInt(cap.p201);
								 int p203 = StringUtil.StringtoInt(cap.p203);
								 int p203a = StringUtil.StringtoInt(cap.p203a);
								 if(p203a==c203a && p203a!=0 && p203==2 && p201!=c201) {
									 existe2 = true;
									 return "Error P203B-13: Las personas con parentesco 6 ó 7 del grupo " + c203a + " deben formar un nuevo Núcleo"; 
								 }
							 }
							 
							 if(!existe2) {
								 for(Cap200Entity cap : listaTodos) {
									 int p201 = StringUtil.StringtoInt(cap.p201);
									 int p203 = StringUtil.StringtoInt(cap.p203);
									 int p203a = StringUtil.StringtoInt(cap.p203a);
									 if(p203a==c203a && p203a!=0 && p203==3 && p201!=c201) {
										 return "Error P203B-13: Las personas con parentesco 6 ó 7 del grupo " + c203a + " deben formar un nuevo Núcleo";
									 }
								 }
							 }
						 }		                
	                    
					 }
					 					 
				//}
					 
				/*
				 //Linea 453 del Modulo_200_9B: No lo incluyo porque me parece que ya esta implementado en las reglas
				 
				If NroPersonas > 2 Then

            SQL_Select = "Select Count(*) As Total From Modulo_200 Where Conglome ='" & Conglome & "' And Vivienda='" & Vivienda & "' And Hogar='" & Hogar & "' And P203='2'"
            If F_Existe(SQL_Select) Then
	                Dim P203_Jefe = Blank, P203_Esposa = Blank, P203A_Jefe = Blank, P203A_Esposa = Blank
	
	                SQL_Select = "Select P203 as Valor From Modulo_200 Where Conglome ='" & Conglome & "' And Vivienda='" & Vivienda & "' And Hogar='" & Hogar & "' And RTRIM(LTRIM(P203))='1'"
	                P203_Jefe = Lee_Valor(SQL_Select)
	
	                SQL_Select = "Select P203A as Valor From Modulo_200 Where Conglome ='" & Conglome & "' And Vivienda='" & Vivienda & "' And Hogar='" & Hogar & "' And RTRIM(LTRIM(P203))='1'"
	                P203A_Jefe = Lee_Valor(SQL_Select)
	
	                SQL_Select = "Select P203 as Valor From Modulo_200 Where Conglome ='" & Conglome & "' And Vivienda='" & Vivienda & "' And Hogar='" & Hogar & "' And RTRIM(LTRIM(P203))='2'"
	                P203_Esposa = Lee_Valor(SQL_Select)
	
	                SQL_Select = "Select P203A as Valor From Modulo_200 Where Conglome ='" & Conglome & "' And Vivienda='" & Vivienda & "' And Hogar='" & Hogar & "' And RTRIM(LTRIM(P203))='2'"
	                P203A_Esposa = Lee_Valor(SQL_Select)
	
	                If P203_Jefe = 1 And P203_Esposa = 2 Then
	                    If Not (P203A_Jefe = P203A_Esposa) Then
	                        Mensaje_Usuario("El jefe del hogar y su esposa, deben pertenecer al núcleo 1")
	                        Exit Sub
	                    End If
	                End If
	
	            End If
	
	        End If 
				 */
				return null;
			}
		});

		///////// SI ES PANEL ///////////
		
		//in215 = new InputString();
		//f.agregar("P215", in215);

		cb216 = new CheckBoxField(this.getActivity());		
		cb216.setTag("1:0");
		Util.lockView(getActivity(), cb216);
		
		in216 = new CheckBoxFieldInput(cb216)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
//				if(cong.isPanel()) {
					//inViveHogar.setValor("");//para que se activen las relevancias respectivas 
					
					//V_GR_Revision - V.15 Caratula, 100, 200 -  Consolidado Rev. 07.docx
					//Si es una persona nueva en una vivienda panel, la pregunta "¿Vive en Hogar?" no tiene porqué hacerlo.				
					inViveHogar.setRelevancia(!valor.equals("1"));
//				}
			}
		})
		;
		f.agregar("P216", in216);
		
		rg217 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);		
		in217 = new RadioGroupOtherFieldInput(rg217)
		.agregar("1", "Viaje")
		.agregar("2", "Se fue a otro hogar")
		.agregar("3", "Falleció")
		.agregarOtro("4", "Otro?", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P217", in201.getValor());
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P217", in201.getValor(), valor);				
			}
		})
		;
		f.agregar("P217", in217);
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,Cap200_AFragment.this,false);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,Cap200_AFragment.this,false);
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
		//NOTA: NO ACTIVAR, sino se crean miembros Cap200 automaticamente
		//f.setGuardarOnCambioValor(true);//DESACTIVADO
	}
	
	@Override
	public void onSelectedPersonaPanel(PersonaPanelEntity p, Cap200Entity cap) throws Exception {		
		if(p==null || p.p201==null) {//Es Persona nueva			
			//inNombre.limpiar();
			//inApellidos.limpiar();
			in216.setValor("1");
			personaPanelSeleccionada = null;
		}
		else {//Es Persona panel
			if(cap200==null) {				
				inNombre.setValor(p.p202a);
				inApellidoPaterno.setValor(p.p202b);
				inApellidoMaterno.setValor(StringUtil.StringOVacio(p.p202c));
			}
			
			if(!new StringDecorator(p.codpanel).esVacioONulo() 
					&& !inP201P.getValor().equals(p.codpanel)) {
				inP201P.setValor(p.codpanel);
			}
				
			in216.setValor("0");
			
			personaPanelSeleccionada = p;
//			ignorarOnChangePersonaPanel = true;
//			spnPersonaPanel.setSelection(0);
		}
		if(inViveHogar.isRelevante())
			inViveHogar.requestFocus();
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		LinearLayout ly = null;
		
		contenedor.addView(createQuestionSection(R.string.p201,txt201_orden));
		contenedor.addView(createQuestionSection(
				R.string.p202,
				createQuestionLabel(R.string.p202_hint)
				,grid202.component()));		
		
		contenedor.addView(ly216=createQuestionSection(R.string.p216,cb216));
		in216.setContenedor(new ContenedorGoneView(ly216));
		
		contenedor.addView(ly=createQuestionSection(R.string.p_vive_hogar,rgViveHogar));
		inViveHogar.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly217 = createQuestionSection(R.string.p217,rg217));
		in217.setContenedor(new ContenedorGoneView(ly217));
		
		contenedor.addView(ly = createQuestionSection(R.string.p203,spn203));
		in203.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly = createQuestionSection(R.string.p203a,txt203a));
		in203a.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly = createQuestionSection(R.string.p203b,spn203b));
		in203b.setContenedor(new ContenedorGoneView(ly));
		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			contenedor.addView(ly = createQuestionSection(R.string.fecha_entrevista,gridFecha_HoraIni.component()));
			inFecha.setContenedor(new ContenedorGoneView(ly)); // Modo DIGITADOR.docx
		}		
	}

	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(adelantar) {
			cap200 = getActivityParent().getMiembro();		
			
			if(cap200==null) {	//NUEVO
							
				String p201Ultimo = enaho01Service.getUltimoIdByHogar(hogar);
				p201Ultimo = p201Ultimo==null? "01" : NumberUtil.intToString(StringUtil.StringtoInt(p201Ultimo)+1, 2);
				
				Cap200Entity cap200UltimoOrden = enaho01Service.findCap200UltimoOrdenByHogar(hogar);			
				Integer n = cap200UltimoOrden==null ? 1 : StringUtil.StringtoInt(cap200UltimoOrden.p201_orden)+1;
				String p201_orden = NumberUtil.intToString(n, 2);
				
				in201.setValor(p201Ultimo);
				in201_orden.setValor(p201_orden);
				
				txtP201P.setValue("");
				txtNombre.setValue("");
				txtApellidoPaterno.setValue("");
				txtApellidoMaterno.setValue("");
				inViveHogar.setValor("");//Esto debe ir antes de setear in216
				in216.setValor("1");
				//inViveHogar.setValor("1");//El encuestador debe llenar esto cuando es nuevo
				//inViveHogar.setRelevancia(true);//Comentado por observacion de Yamilé "observaciones aplicativo 2019.docx"
				//inViveHogar.setValor("");//Comentado por observacion de Yamilé "observaciones aplicativo 2019.docx"				
				in217.setValor("");
				in203.setValor("0");			
				in203a.setValor("");
				in203b.setValor("");
				
				txtNombre.requestFocus();			
			} else {
				if (cap200.p202a == null || cap200.p202a.equals("")) {
	//				modificarInsertar = true;
					txtP201P.setValue("");
					txtNombre.setValue("");
					txtApellidoPaterno.setValue("");
					txtApellidoMaterno.setValue("");
					in216.setValor("1");				
					inViveHogar.setValor("");
					in217.setValor("");
					if (cap200.p201_orden.equals("01")) in203.setValor("1");  
						else in203.setValor("0");			
	//				in203.setValor("0");
					in203a.setValor("");
					in203b.setValor("");			
					txtNombre.requestFocus();
				}
			}
		}
		
		return true;//para que continue con cargarDatosOrThrow() 
	}

	//Modulo_200_9B.RegistroPersonas_Load
	@Override
	public void cargarDatosOrThrow() throws Exception {
		//Hogar hogar = getActivityParent().getHogar() ;
//		cap200 = getActivityParent().getMiembro();
				
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
				
		personaPanelSeleccionada = null;
		usarPersonaPanelAlmacenada = true;
		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			inFecha.setRelevancia(true);
			setearRangosFechas();
			CAMPOENA01_FECHAVISITA fv = enaho01Service.findFechaVisitaEntityByHogar(hogar);
			if(fv==null || StringUtil.esVacioONulo(fv.fecha200)) {
				Date fecha = hogarService.findFechaEntrevista(hogar);
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.US);
				Date hora = simpleDateFormat.parse(hogarService.findHoraEntrevista(hogar));
				txtFecha.setValue(fecha);
				txtHora.setValue(hora);
			} else {
				Date fecha = enaho01Service.findFecha200(getActivity(),hogar);
				txtFecha.setValue(fecha);	
				txtHora.setValue(fecha);
			}			
		} else {
			inFecha = null; inHora=null;
			
		} // Modo DIGITADOR.docx
		
		boolean isPanel = cong.isPanel();
		//in217.setRelevancia(isPanel);
		if(isPanel) {
			String anho_pasado = String.valueOf(Configuracion.nANHO-1);				
			replaceText(ly216, Util.getListHashMap("$", anho_pasado));
			replaceText(ly217, Util.getListHashMap("$", inNombre.getValorRelevante()));
		} else{
			in216.setRelevancia(false);
			inViveHogar.setRelevancia(false);
			in217.setRelevanciaFija(false);			
		}
		
		in203.setSoloLectura(false);
		
		if(cap200!=null) {//MODIFICAR
			
			if(cap200.p201_orden.equals("01")) {
				in203.setSoloLectura(true);
			}			
			
			/////////////////////////////////
			//SOLO PARA VIVIENDA PANEL
			////////////////////////////////
			Cap200Entity cap = enaho01Service.findCap200EntityByOrden(hogar,cap200.p201_orden);
			if(isPanel) {		
				
				if(!cap.viveEnElHogar()) {//equivalente a F_HayContenido(c217)
					inViveHogar.setValor("2");
					in217.setRelevancia(true);
				}
				else {
					inViveHogar.setValor("1");
					in217.setRelevancia(false);
				}
				
				personaPanelSeleccionada = hogarService.findPersonaPanel(cap);
				onSelectedPersonaPanel(personaPanelSeleccionada,cap);
			}
			
			entityToFormulario(cap200, f);
			inApellidoMaterno.setValor(StringUtil.StringOVacio(cap200.p202c));
			inViveHogar.setValor( StringUtil.esVacioONulo(cap200.p217) ? "1":"2" );
		}
		
		int anho = StringUtil.StringtoInt(cong.getAnho());
		int mes = StringUtil.StringtoInt(cong.getMes().getCodigo());
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,hogar) && anho<=2021 && mes<7) {
			in203a.setRelevanciaFija(false);
			in203b.setRelevanciaFija(false);
			//in217.setRelevanciaFija(false);
		}
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			in203a.setRelevanciaFija(false);
			in203b.setRelevanciaFija(false);
			in217.setRelevanciaFija(false);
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
		return f.guardar();//cuando es nuevo crea un nuevo miembro en tabla cap200 
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return false;//No debe grabarse parcialmente, porque se necesitan todos los datos para crear un nuevo miembro 
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "200", cap200.p201_orden, this);
	}
	
}
