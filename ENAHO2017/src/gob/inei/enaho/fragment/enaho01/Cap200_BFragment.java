package gob.inei.enaho.fragment.enaho01;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.DialogComponent;
import gob.inei.dnce.components.DialogComponent.TIPO_DIALOGO;
import gob.inei.dnce.components.DialogComponent.TIPO_ICONO;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.dnce.interfaces.Respondible;
import gob.inei.dnce.interfaces.RespondibleDialog;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.controller.Cap200Controller;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.FragmentFormEnaho;
import gob.inei.enaho.fragment.enaho01.dialog.TelefonoDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300_A;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.CAMPOENA01_FECHAVISITA;
import gob.inei.enaho.model.entity.Cap1Entity;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Enaho01ObservacionesEntity;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import gob.inei.enaho.model.entity.TelefonoEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.Booleano;
import util.BooleanoListener;
import util.StringUtil;
import util.android.ViewUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.AdvertenciaListener;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command;

public class Cap200_BFragment 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "200_B";
	private RegistroImpl rlt;
	
	Cap200Controller cap200Controller;
//	ButtonComponent btnP208a;
	
	TextField txt201_orden;
	GridComponentEnaho grid202;
	TextField txtNombre;
	TextField txtApellidoP;
	TextField txtApellidoM;
	
	@FieldAnnotation(orderIndex = 1)
	public CheckBoxField chbInformante;
	Input1 inInformante;
		
	@FieldAnnotation(orderIndex = 2)
	public RadioGroupOtherField rg204;
	Input1 in204;
	
	@FieldAnnotation(orderIndex = 3)
	public RadioGroupOtherField rg205;
	Input1 in205;
	
	@FieldAnnotation(orderIndex = 4)
	public RadioGroupOtherField rg206;
	Input1 in206;
	
	@FieldAnnotation(orderIndex = 5)
	public RadioGroupOtherField rg207;
	Input1 in207;
	Booleano mismoSexo = new Booleano();
	ButtonComponent btnP207Observacion;
	
	GrupoInputImpl g208;
	GridComponentEnaho grid208;
	@FieldAnnotation(orderIndex = 6)
	public IntegerField txt208anhos;
	Input1 in208anhos;
	@FieldAnnotation(orderIndex = 7)
	public IntegerField txt208meses;
	Input1 in208meses;		
	
	GrupoInputImpl g208a;
	//public GridComponentEnaho grid208a;
	@FieldAnnotation(orderIndex = 8)
	public CheckBoxField cb208a1;
	Input1 in208a1;
	
	/*
	UbigeoComponent ub208a;	
	//TextField txt208a2;
	@FieldAnnotation(orderIndex = 9)
	public TextField txt208a;
	Input1 in208a2;
	*/
	@FieldAnnotation(orderIndex = 9)
	public SpinnerField spn209;
	Input1 in209;
	ButtonComponent btnP209Observacion;
	
//	GrupoInput g5_17;
	
	@FieldAnnotation(orderIndex = 10)
	public RadioGroupOtherField rg210;
	Input1 in210;
	TextView tv210_fecha;
	LinearLayout ly210;
	
	@FieldAnnotation(orderIndex = 11)
	public RadioGroupOtherField rg211a;
	Input1 in211a;
	LinearLayout ly211a;
		
	@FieldAnnotation(orderIndex = 12)
	public TextField txt211c;
	TextView tv211c_fecha;
	Input1 in211c;
	LinearLayout ly211c;
	
	@FieldAnnotation(orderIndex = 13)
	public IntegerField txt211d;
	Input1 in211d;
	LinearLayout ly211d;
	
	public CheckBoxField chb212;
	Input1 in212;
	
	public CheckBoxField chb213;
	Input1 in213;
	
	public CheckBoxField chb214;
	Input1 in214;
	
	public IntegerField txt215;
	Input1 in215;
	
	LinearLayout ly200t;
	TextView tv200t_nota;
	public RadioGroupOtherField rg200t;
	Input1 in200t;
	
	LinearLayout ly200tabla;	
	GridComponentEnaho grid200T;
	public TableComponentEnaho1 tabla200T;
	
	Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	HogarService hogarService = AppContext.getServices().getHogarService();
	SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
			
	Formulario f;
	Hogar hogar;
	Cap200Entity cap200;
	CAMPOENA01A_CAP_300 cap300;
	CAMPOENA01A_CAP_500 cap500;
	Conglomerado cong;
	
	String c201;
	String c203;
	String c203a;
	String c203b;
	
	private GrupoInputImpl grupo;
	
	boolean pasarValidacion209;
	//boolean focusTop;
	private PersonaPanelEntity personaPanelSeleccionada = null;
	
	private Integer siguientePagina;

	private LinearLayout ly215;
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 200 B";
	}
	
	@Override
	protected void buildFields() throws Exception {
		hogar = getActivityParent().getHogar();
		cong = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo());
		
		cap200Controller = new Cap200Controller(this, this.getCuestionarioContext());
		grupo = new GrupoInputImpl(null);
		
		txt201_orden = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();
		grid202 = new GridComponentEnaho(this.getActivity(),2);
		
		grid202.agregarLabelComponent(R.string.P12_nom, altoComponente, 200);
		txtNombre = grid202.agregarTextField(altoComponente, 300).readOnly();

		grid202.agregarLabelComponent(R.string.P12_ape1, altoComponente, 200);
		txtApellidoP = grid202.agregarTextField(altoComponente, 300).readOnly();
		
		grid202.agregarLabelComponent(R.string.P12_ape2, altoComponente, 200);
		txtApellidoM = grid202.agregarTextField(altoComponente, 300).readOnly();
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", cap200.conglome);
				reg.agregar("VIVIENDA", cap200.vivienda);
				reg.agregar("HOGAR", cap200.hogar);
				reg.agregar("P201", cap200.p201);
				
				if(f.isValido())
					reg.agregar("COMPLETO", "1");
				else
					reg.agregar("COMPLETO", null);
				
				enaho01Service.guardarCap200(reg,true);	
				
				//if(siguientePagina!=null) {
				//	//Actualiza el objeto Miembro para que sea usado por los fragmentos del Cap400
				//	getActivityParent().setMiembro(enaho01Service.findCap200Entity(hogar, cap200.p201));
				//}
				
				//eliminarCapitulosEnah01A();
												
				if (inFecha!=null && inHora!=null){
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					enaho01Service.guardarFecha200(getActivity(),hogar, DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
				else enaho01Service.guardarFecha200(getActivity(),hogar, null);  //Modo DIGITADOR.docx
				
				hogarService.guadarLogTiempo(rlt);				
			}
		});
		
		/*
		f.setRestriccion(new Restriccion0() {			
			@Override
			public String validar() throws Exception {
				if(cong.isPanel()) {	
					//Cap200Entity cap = enaho01Service.findCap200Entity(hogar,cap200.p201);
					String c217 = in217.getValor();
					if(c217!=null && !c217.isEmpty()) {
					}
				}
				return null;
			}
		})
		*/
		
		hogar = getActivityParent().getHogar();
		
		chbInformante = new CheckBoxField(this.getActivity())		
		.text(R.string.p200_informante)
		.sizeText(20).negrita()
		.callback("onChangeInformante")		
		;
		chbInformante.setTag("1:0");
				
		inInformante = new CheckBoxFieldInput(chbInformante)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if(valor.equals("1")) {
					if(in208anhos.isVacio()) {
						in208anhos.requestFocus();
						return "Falta indicar la edad del informante";
					}
					
					if(in204.isVacio()) {
						in204.requestFocus();
						return "Falta indicar P204";
					}
					else {
						String c204 = in204.getValor();
						if(c204.equals("2")) {
							return "El informante debe ser un miembro del Hogar";
						}
					}
					
					//if(in206.isVacio()) {
					//	in206.requestFocus();
					//	return "Falta indicar P206";
					//}
					
					int n208 = Integer.parseInt(in208anhos.getValor());
					int n204 = Integer.parseInt(in204.getValor());
					//int n206 = Integer.parseInt(in206.getValor());
					int n206 = StringUtil.StringtoInt(in206.getValor());
					
					
					//PREGUNTA: P208A  ¿QUE EDAD TIENE EN AÑOS CUMPLIDOS?
					boolean ok = (n208>=14) && (n204==1 || (n204==2 && n206==1)); 
					if(!ok)
						return "Error 208: Edad del informante no corresponde";
				}
				else {
					List<Cap200Entity> lista = enaho01Service.findCap200ByHogar(hogar);		
					if(lista.size()==1) {
						Cap200Entity inf = enaho01Service.getInformanteCap200(hogar);
						if(inf==null) {
							return "Falta indicar el informante del cap. 200";
						}
					}
				}
				
				return null;
			}
		})
		;		
		f.agregar("INFORMANTE", inInformante);
		grupo.agregar(inInformante);
		
		rg204 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in204 = new RadioGroupOtherFieldInput(rg204)
		.agregar("1", "SI")
		.agregar("2", "NO")	
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor!=null && valor.equals("1");
				in205.setRelevancia(r);
				in206.setRelevancia(!r);
				
				actualizar212_213_214();
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				//String c203 = cap200.p203;
				//String c201 = cap200.p201;
				//String c203a = cap200.p203a;
				//String c204 = in204.getValor();
				String c204 = valor;
				
				int n203a = StringUtil.StringtoInt(cap200.p203a);
				
				if(c204.equals("1")) {			
					//PREGUNTA: P204  ¿ES MIEMBRO DEL HOGAR FAMILIAR?
					//VERIFICACION: Si P203 = 8 --> P204 = 2
					if(c203!=null && c203.equals("8")) {
						//return "La trabajadora del hogar no es miembro del hogar";
						return "El (la) trabajador(a) del hogar no es miembro del hogar";
					}
					if(c203!=null && c203.equals("9")) {
						return "El Pensionista no es miembro del hogar";
					}					
				}
				
				//PREGUNTA: P204 ¿ES MIEMBRO DEL HOGAR FAMILIAR? 
				//Jefe de hogar y conyugues deben ser miembros del hogar
				if(c204.equals("2")) {
					if(c203!=null && c203.matches("[12]"))
						return "Debe ser miembro del hogar, por el parentesco = " + c203;
				}
				
				
				if(n203a>0) {
					List<Cap200Entity> lista = enaho01Service.findCap200ByHogar(hogar);
					//P203A ='" & c203a & "' And P204 <> '" & c204 & "' And P204 <> ' ' And P201 <> '" & c201 & "'"
					for(Cap200Entity c : lista) {
						if(c.p203a==null || c.p204==null) {
							continue;
						}						
						if(c.p203a.equals(c203a) && !c.p204.equals(c204) && !c.p204.equals("") && !c.p201.equals(c201)) {
							return "En un mismo núcleo familiar no pueden haber Miembros y No Miembros. O son todos Miembros, o son todos No Miembros";
						}
					}
				}
				return null;
			}
		})
		;
		f.agregar("P204", in204);
		grupo.agregar(in204);
		
		rg205 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in205 = new RadioGroupOtherFieldInput(rg205)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				in206.setRelevancia(valor!=null && !valor.matches("[12]"));
				
				if(!in206.isRelevante())
					rg207.requestFocus();
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(valor!=null && valor.equals("1")) {
					List<Cap200Entity> lista = enaho01Service.findCap200ByHogar(hogar);
					int n = lista.size();
					if(n==1) {
						return "En el hogar unipersonal la pregunta 205 siempre es 2=No";
					}
				}
				return null;
			}
		});
		f.agregar("P205", in205);
		grupo.agregar(in205);
		
		rg206 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in206 = new RadioGroupOtherFieldInput(rg206)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener(){
			@Override
			public void onCambioValor(String valor) throws Exception {
				actualizar212_213_214();
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {				
				//PREGUNTA: P204 ¿ES MIEMBRO DEL HOGAR FAMILIAR? 
				//VERIFICACION: Si P203 = 8  &  P204 = 2 --> P206 = 1
				String c206 = valor;
				if(c206!=null && c206.equals("2")) {
					//String c203 = cap200.p203;
					String c204 = in204.getValor();
					if("8".equals(c203) && "2".equals(c204)) {
						//return "Las trabajadoras del hogar con cama afuera no deben registrarse";
						return "El (la) trabajador(a) del hogar con cama afuera no debe registrarse";
					}
				}
				return null;
			}
		})
		;
		f.agregar("P206", in206);
		grupo.agregar(in206);

		
		mismoSexo.setListener(new BooleanoListener() {			
			@Override
			public void onCambioValor(boolean valor) {
				btnP207Observacion.setEnabled(valor);
				btnP209Observacion.setEnabled(valor);
			}
		})
		;
		
		rg207 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in207 = new RadioGroupOtherFieldInput(rg207)
		.agregar("1", "HOMBRE")
		.agregar("2", "MUJER")
		.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(mismoSexo.getValor()) {
					return mismoSexo.getMensaje();
				}
				return null;
			}
		}, new AdvertenciaListener() {			
			@Override
			public void onAceptarAdvertencia() throws Exception {
				abrirObservaciones207();
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(!valor.isEmpty() && !isCargaInicial()) {
					ViewUtil.aparecerTeclado(txt208anhos);
				}
								
				String c203b = cap200.p203b;				
				if(c203b!=null && c203b.equals("2")) {
					String Sexo_Conyuge = in207.getValor();
					String Nucleo_Conyuge = cap200.p203a;
					Cap200Entity c = enaho01Service.findJefeHogarByNucleo(hogar, Nucleo_Conyuge);
					if(c!=null) {
						String Sexo_Jefe = c.p207;
						mismoSexo.setValor(Sexo_Jefe.equals(Sexo_Conyuge));
						mismoSexo.setMensaje("El jefe del núcleo familiar Nº " + Nucleo_Conyuge + "' y su conyuge tienen el mismo sexo, Sexo del Jefe = " + Sexo_Jefe + ", Sexo del Conyuge = " + Sexo_Conyuge);
						
//						if(!isCargaInicial() && mismoSexo.getValor()) {
//							abrirObservaciones207();
//						}
					}
				}				
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(mismoSexo.getValor()) {
					Enaho01ObservacionesEntity e = new Enaho01ObservacionesEntity();				
					e.conglome = hogar.getVivienda().getConglomerado().getCodigo();
					e.vivienda = hogar.getVivienda().getCodigo();
					e.hogar = hogar.getCodigoString();
					e.modulo = "207";
					e.ocurrencia = cap200.p201_orden;							
					Enaho01ObservacionesEntity bean = enaho01Service.findObservacionesEntityById(e);					
					if(bean==null || StringUtil.esVacioONulo(bean.descripcion))
						return "Falta registrar observación cuando se trata de una pareja del mismo sexo";
				}
				return null;
			}
		})
		.addAdvertencia(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {//PANEL	8.SEXO DE LA PERSONA PANEL (P207)
				// TODO Auto-generated method stub
				String msg = null;
				personaPanelSeleccionada = hogarService.findPersonaPanel(cap200);
				if(personaPanelSeleccionada!= null && personaPanelSeleccionada.p207!=null) {
					//int edad = StringUtil.StringtoInt(personaPanelSeleccionada.p208a);
						if(!valor.equals(personaPanelSeleccionada.p207)){
						  msg = "Verificar el sexo de la persona panel,El año actual tiene un codigo de sexo distinto al año anterior";
							
					}
				}
				return msg;
			}
		})
		;
		f.agregar("P207", in207);
		grupo.agregar(in207);		
		btnP207Observacion = new ButtonComponent(getActivity());
		btnP207Observacion.setSize(200, altoComponente);
		btnP207Observacion.setText("Observación");
		btnP207Observacion.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				abrirObservaciones207();
			}
		});
			
		txt208anhos = EnahoUtil
				.getIntegerField(getActivity(), altoComponente)
				.callback("onChange208Anhos")
				.maxLength(2)
				;
				
		g208 = new GrupoInputImpl(null);
		grupo.agregar(g208);
		
		in208anhos = new IntegerFieldInput(txt208anhos)
		.setEtiquetaCorta("Años")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				int edad = actualizar212_213_214();
				
				//PREGUNTA: P209 ¿CUAL ES SU ESTADO CIVIL O CONYUGAL?
				//VERIFICACION: Si P208A >= 12 --> P209 = 1:6   
				if (edad>=12) in209.setRelevancia(true); else in209.setRelevancia(false);   
				//in209.setRelevancia(edad>=12);
								
				boolean edad5_17 = (edad>=5 && edad<=17); //Observacion
				//PREGUNTA: P210  LA SEMANA  PASADA:
				
				in210.setRelevancia(edad5_17);
	
				//PREGUNTA: P211A  LA SEMANA PASADA… ¿LA TAREA QUE REALIZÓ FUE?
				if(!edad5_17) {
					in211a.setRelevancia(false);				
					in211c.setRelevancia(false);
					in211d.setRelevancia(false);
				}
				
				in200t.setRelevancia(edad>=14);
			}
		})		
		.addAdvertencia(new Restriccion1() {		//PANEL	4.EDAD DE LA PERSONA PANEL (P208A)	
			@Override
			public String validar(String valor) throws Exception {
				String msg = null;
				personaPanelSeleccionada = hogarService.findPersonaPanel(cap200);
				if(personaPanelSeleccionada!=null && personaPanelSeleccionada.p208a!=null) {
					int edad = StringUtil.StringtoInt(personaPanelSeleccionada.p208a);
					if (edad+1<StringUtil.StringtoInt(valor)) {
						//msg = "Ha seleccionado una edad mayor que la tabla panel";
                        msg = "La persona Panel presenta una diferencia de edad de 2 Años o más respecto al año anterior";
					} 					 
				} 
				return msg;
			}
		})		
		.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String msg = null;
				personaPanelSeleccionada = hogarService.findPersonaPanel(cap200);
				if(personaPanelSeleccionada!=null && personaPanelSeleccionada.p208a!=null) {
					int edad = StringUtil.StringtoInt(personaPanelSeleccionada.p208a);
					if (edad>StringUtil.StringtoInt(valor)) {
						msg = "Ha seleccionado una edad menor que la tabla panel";
					} 					 
				} 
				return msg;
			}
		})		
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int edad = StringUtil.StringtoInt(valor);
				//String c201 = cap200.p201;
				//String c203 = cap200.p203;
				
				if(!(edad>=1 && edad<=99)) {
					return "La edad debe estar entre 1 y 98 años ó 99 si es omisión";
				}
				
				if(c203!=null) {
					
					//PREGUNTA: P208A  ¿QUE EDAD TIENE EN AÑOS CUMPLIDOS?
					if(c203.equals("1")) {
						if(edad<14) {
							return "La edad del Jefe del hogar debe ser mayor o igual a 14 años";
						}
					}
					
					if(c203b!=null && c203b.equals("1")) {						
						//Yamile: Cuando el menor de edad forma núcleo cero, en la relación que tiene en  parentesco con núcleo del hogar, tiene que aceptarse como al menor como Jefe de Hogar
						//Sistema de Entrevistas - Cap 200 - Jefa del hogar de 13 años con hija.docx
						//if(edad<14 && !c203a.equals("0")) {
						if(edad<12 && !c203a.equals("0")) {
							return "La edad del Jefe del hogar nuclear debe ser mayor o igual a 12 años";
						}
					}
					
					//PREGUNTA: P208A ¿QUE EDAD TIENE EN AÑOS CUMPLIDOS? 
					if(c203.equals("2")) {
						if(edad<12) {
							return "El conyuge debe tener 12 años o más";
						}
					}
					
					//PREGUNTA: P208A  ¿QUE EDAD TIENE EN AÑOS CUMPLIDOS? 
					if(c203.equals("3")) {
						Cap200Entity jefe = enaho01Service.findJefeHogar(hogar);
						if(!StringUtil.esVacioONulo(jefe.p208a)) {
							int edad_jefe = Integer.parseInt(jefe.p208a);
							if(!(edad_jefe - edad >= 12))
								return "Error 208: La diferencia de edades del jefe del hogar y el hijo debe ser mayor o igual a 12";
						}
					}
					
					//PREGUNTA: P208A ¿QUE EDAD TIENE EN AÑOS CUMPLIDOS? 
					if(c203.equals("4")) {
						if(edad<12 || edad>80) {
							return "La edad del yerno o nuera debe estar entre 12 y 80 años";
						}
					}
					
					//PREGUNTA: P208A  ¿QUE EDAD TIENE EN AÑOS CUMPLIDOS? 
					if(c203.equals("5")) {
						Cap200Entity jefe = enaho01Service.findJefeHogar(hogar);
						int edad_jefe = Integer.parseInt(jefe.p208a);
						if(!StringUtil.esVacioONulo(jefe.p208a)) {
							if(!(edad_jefe - edad >= 30))
								return "Error 21: La diferencia de edades del jefe del hogar y el nieto debe ser mayor o igual a 30";
						}
					}
					
					//PREGUNTA: P208A ¿QUE EDAD TIENE EN AÑOS CUMPLIDOS? 
					if(c203.equals("6")) {
						if(edad<33) {
							return "La edad de los padres o suegros deben ser mayor o igual a 33 años";
						}
					}
					
					//PREGUNTA: P208A ¿QUE EDAD TIENE EN AÑOS CUMPLIDOS? 
					if(c203.equals("8")) {
						if(edad<6) {
							return "La edad de la trabajadora del hogar debe ser mayor o igual a 6 años";
						}
					}				
				}
				
				
				if(valor.equals(Input.MISSING_2)) {//MISSING
					CAMPOENA01A_CAP_300 c300 = enaho01AService.findCap300(hogar,c201);
					if(c300!=null) {
						return "No le corresponde Capítulo 300 Educación por ser omisión de edad, elimine primero el capítulo 300 antes de cambiar la edad";
					}
					
					CAMPOENA01A_CAP_500 c500 = enaho01AService.findCap500(hogar,c201);
					if(c500!=null) {
						return "No le corresponde Capítulo 500 Empleo por ser omisión de edad, elimine primero el capítulo 500 antes de cambiar la edad";
					}
					
					Cap2000Entity c2000 = enaho02Service.findCap2000(hogar,c201);
					if(c2000!=null) {
						return "No le corresponde ENAHO.02 por ser omisión de edad, elimine primero la ENAHO.02 antes de cambiar la edad";
					}
					
					Cap1Entity c1 = enaho04Service.findCap1(hogar,c201);
					if(c1!=null) {
						return "No le corresponde ENAHO.04 por ser omisión de edad, elimine primero ENAHO.04 antes de cambiar la edad";
					}
				}
				return null;
			}
		}).addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int edad  = StringUtil.StringtoInt(valor);
				int p208a = StringUtil.StringtoInt(cap200.p208a);
				if(cap300!=null){
					String estado300 = cap300.completo;
					if(p208a>=3 && edad<3 && estado300.equals("1")){
						return "SE MODIFICO EDAD,SE ELIMINARA CAP300";
					}
				}
				return null;
			}
		}).addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int edad  = StringUtil.StringtoInt(valor);
				int p208a = StringUtil.StringtoInt(cap200.p208a);				
				if(cap500!=null){
					String estado500 = cap500.completo;
					if(p208a>=14 && edad<14 && estado500.equals("1")){
						return "SE MODIFICO EDAD,SE ELIMINARA CAP500";
					}
				}
				return null;
			}
		})		
		;
		f.agregar("P208A", in208anhos);	
		g208.agregar(in208anhos);
		
		txt208meses = EnahoUtil.getIntegerField(getActivity(), altoComponente)
				.maxLength(2);		
		in208meses = new IntegerFieldInput(txt208meses)
		//PREGUNTA: P208A  ¿QUE EDAD TIENE EN AÑOS CUMPLIDOS? 
		//VERIFICACION: Si P208A (años) > 0  -->  P208A (meses) = Blanco ó Saltar a P208A1
		.excluir((IntegerFieldInput)in208anhos)
		.setEtiquetaCorta("Meses")
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int meses = StringUtil.StringtoInt(valor);
				
				int n208a = StringUtil.StringtoInt(in208anhos.getValor());
				if(!valor.isEmpty()) {
					if(c203!=null && c203.equals("1")) {
						if(meses>=0) {
							return "La edad del Jefe del Hogar no puede ser menor de 14 años";
						}	
					}
					
					if(c203!=null && c203.equals("2")) {
						if(meses>=0) {
							return "El conyuge debe tener 12 años o más";
						}	
					}
					
					if(!((meses>=0 && meses<=11) || meses==99)) {
						return "La edad debe estar entre 0 y 11 meses, ó 99 si es omisión";
					}
				}
				
				if(c203!=null && c203.equals("3")) {
					Cap200Entity jefe = enaho01Service.findJefeHogar(hogar);
					int Edad_Jefe = StringUtil.StringtoInt(jefe.p208a);
					
					int Edad_Hijo = 0; 
					try {
						Edad_Hijo = StringUtil.StringtoInt(in208anhos.getValor());					
					}
					catch(Exception e) {
						
					}
					
					if(Edad_Jefe != 99 && Edad_Hijo != 99) {
						if(Edad_Jefe - Edad_Hijo < 12) {
							return "Revise la diferencia de edades entre el jefe del hogar y su hijo (Edad Jefe del Hogar " + Edad_Jefe + " años, Edad del Hijo " + Edad_Hijo + " años). En el caso de los hijastros, efectuar un intercambio de personas P1 y P2";
						}
					}
					
				}
				
				if(c203!=null && c203.equals("6")) {
					if(n208a<33) {
						return "Los padres o suegros debe tener 33 años o más";
					}
				}
				
				if(c203!=null && c203.equals("8")) {
					if(n208a<6) {
						return "El trabajador del hogar no debe ser menor de 6 años";
					}
				}
				
				if(n208a<3) {
					CAMPOENA01A_CAP_300 c300 = enaho01AService.findCap300(hogar, c201);
					if(c300!=null) {
						return "No le corresponde Capítulo 300 Educación por ser menor de 3 años, elimine primero el capítulo 300 antes de cambiar la edad";
					}
				}
				
				if(n208a<14) {
					CAMPOENA01A_CAP_500 c500 = enaho01AService.findCap500(hogar, c201);
					if(c500!=null) {
						return "No le corresponde el Capítulo 500 Empleo por ser menor de 14 años, elimine primero el capítulo 500 antes de cambiar la edad";
					}
					Cap2000Entity c2000 = enaho02Service.findCap2000(hogar, c201);
					if(c2000!=null) {
						return "No le corresponde ENAHO.02 por ser menor de 14 años, elimine primero ENAHO.02 antes de cambiar la edad";
					}
					Cap1Entity c1 = enaho04Service.findCap1(hogar, c201);
					if(c1!=null) {
						return "No le corresponde ENAHO.04 por ser menor de 14 años, elimine primero ENAHO.04 antes de cambiar la edad";
					}
				}
				
				return null;
			}
		})
		;
		f.agregar("P208B", in208meses);
		g208.agregar(in208meses);
		
		grid208 = new GridComponentEnaho(this.getActivity(),2);		
		grid208.agregarLabelComponent(R.string.anhos, altoComponente, 200);
		grid208.addComponent(txt208anhos);
		grid208.agregarLabelComponent(R.string.meses, altoComponente, 200);
		grid208.addComponent(txt208meses);

		/////////////////////////////////////////////////////////
		g208a = new GrupoInputImpl(null);
		grupo.agregar(g208a);
		
		cb208a1 = new CheckBoxField(this.getActivity())
		.size(altoComponente, 350)
		.callback("onChangeNacioDistrito");
		cb208a1.setTag("1:0");
		cb208a1.setText(R.string.p208a1);
		in208a1 = new CheckBoxFieldInput(cb208a1);
		f.agregar("P208A1",in208a1);
		g208a.agregar(in208a1);
		
		//PREGUNTA: P208-A  ¿EN QUE PROVINCIA Y DISTRITO NACIO? 
		//VERIFICACION: Si P208A1 = 1  -->  P208A2 = UBIGEO 
		//VERIFICACION: Si P208A1 = 0  -->  P208A2 < > UBIGEO
					
		/*
		ub208a = new UbigeoComponent(this,altoComponente, true);
						
		txt208a = ub208a.getTxtUBIGEO();
		in208a2 = new UbigeoComponentInput(ub208a)		
		.setOmitible(true)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				in208anhos.onCambioValor();//actualizando segun la edad
			}
		});		
		f.agregar("P208A2",in208a2);
		g208a.agregar(in208a2);
		*/
		/*
		grid208a = new GridComponentEnaho(this.getActivity(),2);
		grid208a.agregarLabelComponent(R.string.p208a1, altoComponente, 400);				
		grid208a.addComponent(cb208a1);
		grid208a.agregarLabelComponent(R.string.ubigeo,altoComponente, 400);
		grid208a.addComponent(u208a.getTxtUBIGEO());		
		grid208a.agregarLabelComponent(R.string.departamento,altoComponente, 400);		
		grid208a.addComponent(u208a.getSpnDEPARTAMENTO());
		grid208a.agregarLabelComponent(R.string.provincia,altoComponente, 400);				
		grid208a.addComponent(u208a.getSpnPROVINCIA());
		grid208a.agregarLabelComponent(R.string.distrito,altoComponente, 400);				
		grid208a.addComponent(u208a.getSpnDISTRITO());
		grid208a.agregarLabelComponent(R.string.p208a_extranjero,altoComponente, 400);				
		grid208a.addComponent(u208a.getCbEXTRANJERO());
		grid208a.agregarLabelComponent(R.string.continente,altoComponente, 400);
		grid208a.addComponent(u208a.getSpnCONTINENTE());
		grid208a.agregarLabelComponent(R.string.pais,altoComponente, 400);				
		grid208a.addComponent(u208a.getSpnPAIS());
		*/
		
		btnP209Observacion = new ButtonComponent(getActivity());
		btnP209Observacion.setSize(200, altoComponente);
		btnP209Observacion.setText("Observación");
		btnP209Observacion.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				abrirObservaciones209();
			}
		});
		
		spn209 = EnahoUtil.getSpinnerField(getActivity(), altoComponente);		
		in209 = new SpinnerFieldInput(spn209)
		.agregar("", "")
		.agregar("1", "Conviviente")
		.agregar("2", "Casado(a)")
		.agregar("3", "Viudo(a)")
		.agregar("4", "Divorciado(a)")
		.agregar("5", "Separado(a)")
		.agregar("6", "Soltero(a)")		
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(final String valor) throws Exception {
				List<Cap200Entity> lista = enaho01Service.findCap200ByHogar(hogar);
								
				String c209 = valor;
				int n208 = Integer.parseInt(in208anhos.getValor());
				
				//PREGUNTA: P209 ¿CUAL ES SU ESTADO CIVIL O CONYUGAL?		
				if(c209.equals("1")) {
					if(n208<12)
						return "Error 209: Edad y/o estado civil no corresponde";
				}				
				
				//PREGUNTA: P209  ¿CUAL ES SU ESTADO CIVIL O CONYUGAL?
				if(c209.matches("[2-5]"))
					if(n208<14)
						return "Estado civil no corresponde";
				
				
				String p209_1 = null;
				String p209_2 = null;				         
				String p201_1 = "";
				String p201_2 = "";
				if(c203b!=null && c203b.equals("1")) {
					p209_1 = in209.getValorRelevante();	
					for(Cap200Entity c : lista) {								
						if(c.p203b!=null && c.p203a!=null 
								&& c.p203b.equals("2") && c.p203a.equals(c203a) && !c.p203a.equals("0")) {
							p209_2 = c.p209;
							p201_2 = c.p201;
							break;
						}						
					}
				}
				
				if(c203b!=null && c203b.equals("2")) {
					p209_2 = in209.getValorRelevante();	
					for(Cap200Entity c : lista) {									
						if(c.p203b!=null && c.p203a!=null && 
								c.p203b.equals("1") && c.p203a.equals(c203a) && !c.p203a.equals("0")) {
							p209_1 = c.p209;
							p201_1 = c.p201;
							break;
						}
					}
				}
				
				//PREGUNTA: P209  ¿CUAL ES SU ESTADO CIVIL O CONYUGAL?
				//VERIFICACION: Si P203 (1) = 1 y P203(n) = 2 --> P209 (1) = P209(n)
				if(p209_1!=null && p209_2!=null && !p209_1.isEmpty() && !p209_1.equals(p209_2)) {
					if (valor.equals("1") || valor.equals("2")) {
						final String e01 = p209_1;
						final String p01 = p201_1;
						final String p02 = p201_2;					
						AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
						d.setTitle("P209");
						d.setMensaje("Desea actualizar el estado civil del conyuge/esposo(a)?");
						d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
							@Override
							public void onCerrar() throws Exception {
							}			
							@Override
							public void onCancelar() throws Exception {							
							}
							@Override
							public boolean onAceptar() throws Exception {
								if (valor.equals(e01)) enaho01Service.ActualizarEstadoCivilCap200(hogar, p02, valor);
									else enaho01Service.ActualizarEstadoCivilCap200(hogar, p01, valor);
								return true;
							}
						});
						d.show();
					}
					return "En el núcleo " + c203a + ", el Jefe/jefa del hogar debe tener el mismo estado civil que su esposa/esposo";
				}
				
				Cap200Entity jefe = enaho01Service.findJefeHogar(hogar);
				if(c203!=null) {
					if(c203.equals("2")) {
						//PREGUNTA: P209  ¿CUAL ES SU ESTADO CIVIL O CONYUGAL? 
						if(!c209.matches("[1,2]"))
							return "Error 209: Estado civil no corresponde";
						
						String Estado_Civil_Jefe = jefe.p209;
						String Estado_Civil_Conyuge = in209.getValor();
						
						if(!Estado_Civil_Jefe.equals(Estado_Civil_Conyuge)) {
							return "El jefe del hogar y su conyuge no pueden tener diferente estado civil, Estado civil jefe = " + Estado_Civil_Jefe + " y Estado civil Conyuge = " + Estado_Civil_Conyuge;
						}
						
						if(Estado_Civil_Jefe.equals("3") && Estado_Civil_Conyuge.equals("3")) {
							return "El jefe del hogar y su conyuge no pueden tener estado civil 3 Viudo, Estado civil jefe = " + Estado_Civil_Jefe + " y Estado civil Conyuge = " + Estado_Civil_Conyuge;
						}
						
						if(Estado_Civil_Jefe.equals("5") && Estado_Civil_Conyuge.equals("5")) {
							return "El jefe del hogar y su conyuge no pueden tener estado civil 5 Separado, Estado civil jefe = " + Estado_Civil_Jefe + " y Estado civil Conyuge = " + Estado_Civil_Conyuge;
						}
						
						if(Estado_Civil_Jefe.equals("6") && Estado_Civil_Conyuge.equals("6")) {
							return "El jefe del hogar y su conyuge no pueden tener estado civil 6 Soltero, Estado civil jefe = " + Estado_Civil_Jefe + " y Estado civil Conyuge = " + Estado_Civil_Conyuge;
						}
					}
									
					if(c203.equals("4")) {									
						//PREGUNTA: P209  ¿CUAL ES SU ESTADO CIVIL O CONYUGAL? 
						if(!c209.matches("[1-5]"))
							return "Error 209: Estado civil de yerno/nuera no corresponde";
					}					
					
					if(c203.equals("3") || c203.equals("7")) {
						if(c203a.equals(jefe.p203a) && !c203a.equals("0")) {
							if(!c209.equals("6")) {
								String nParentesco = "";
								if(c203.equals("3")) {
									nParentesco = "hijos";
								}
								if(c203.equals("7")) {
									nParentesco = "hermanos";
								}
								
								return "Los " + nParentesco + " en el Núcleo Familiar del Jefe del Hogar (p203=1) sólo pueden tener como Estado Civil = 6 (Soltero)";
							}
						}
					}
				}
				
				
				
				int n209 = StringUtil.StringtoInt(c209);
				int n208a = StringUtil.StringtoInt(in208anhos.getValor());
				if(n209>=2 && n209<=5) {
					if(n208a<14) {
						
						if(!pasarValidacion209) {
							Respondible r = new Respondible() {
								@Override
								public void onCancel() {
									
								}
								
								@Override
								public void onAccept() {
									pasarValidacion209 = true;
									//grabar();
									getActivityParent().continuar();
								}
							}; 
							
							String mensaje = "¿Acepta la edad " + n208a + " para el Estado Civil " + c209;
							DialogComponent dialog= new DialogComponent(getActivity(), r,
					                TIPO_DIALOGO.YES_NO, getResources().getString(R.string.app_name),
					                mensaje, TIPO_ICONO.ALERT);  
					  		dialog.showDialog();
					  		return "";
						}				  		
				  		
					}
				}
				
				return null;
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(mismoSexo.getValor() && "2".equals(valor)) {
					Enaho01ObservacionesEntity e = new Enaho01ObservacionesEntity();				
					e.conglome = hogar.getVivienda().getConglomerado().getCodigo();
					e.vivienda = hogar.getVivienda().getCodigo();
					e.hogar = hogar.getCodigoString();
					e.modulo = "209";
					e.ocurrencia = cap200.p201_orden;							
					Enaho01ObservacionesEntity bean = enaho01Service.findObservacionesEntityById(e);					
					if(bean==null || StringUtil.esVacioONulo(bean.descripcion))
						return "Falta registrar el país donde contrajeron matrimonio";
				}				
				return null;
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(!isCargaInicial() && mismoSexo.getValor() && "2".equals(valor)) {
					abrirObservaciones209();
				}
			}
		})
		;
		f.agregar("P209", in209);
		grupo.agregar(in209);

//		g5_17 = new GrupoInput(null);
		
		rg210 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in210 = new RadioGroupOtherFieldInput(rg210)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//PREGUNTA: P211A  LA SEMANA PASADA:
				if(!valor.isEmpty()) {
					//in211a.setRelevancia(valor!=null && !valor.equals("1"));
					if(valor.equals("1")) {
						in211a.setRelevancia(false);
						in211c.setRelevancia(true);
						in211d.setRelevancia(true);
					}
					else {
						in211a.setRelevancia(true);
					}
				}
			}
		})
		;
//		g5_17.agregar(in210);
		f.agregar("P210", in210);
		grupo.agregar(in210);
		
		rg211a = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in211a = new RadioGroupOtherFieldInput(rg211a)
		.agregar("1", "¿Ayudó en el negocio de la casa o de un familiar?")
		.agregar("2", "¿Ayudó realizando labores domésticas en otra vivienda?")
		.agregar("3", "¿Ayudó a elaborar productos para la venta?")
		.agregar("4", "¿Ayudó en la chacra o pastoreo de animales?")
		.agregar("5", "¿Vendió productos: caramelos, dulces, etc.?")
		.agregar("6", "¿Prestó servicios: Lavando carros, lustrando calzado, etc.?")
		.agregar("7", "¿Elaboró productos: chompas, etc.?")
		.agregar("8", "¿Sólo realizó quehaceres del hogar?")
		.agregar("9", "¿Sólo estuvo estudiando?")
		.agregarOtro("10", "¿Otro?", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P211", cap200.p201);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P211", cap200.p201, valor);			
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(!valor.isEmpty()) {
					boolean r = !(valor.equals("8") || valor.equals("9") || valor.equals("10"));  
					//PREGUNTA: P211C  LA SEMANA PASADA… ¿QUE TAREAS REALIZÓ?
					in211c.setRelevancia(r);					
					in211d.setRelevancia(r);
				}
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String c211a = valor;
				
				//PREGUNTA: P211A  LA SEMANA PASADA:
				if(c203.equals("8"))
					if(!c211a.equals("6"))
						return "Para P203=8, P211A debe ser 6";
				return null;
			}
		})
		;
//		g5_17.agregar(in211a);
		f.agregar("P211A", in211a);
		grupo.agregar(in211a);
		
		txt211c = new TextField(getActivity())
		.maxLength(250)
		.size(altoComponente*2, 760)
		;		
		in211c = new TextFieldInput(txt211c);
//		g5_17.agregar(in211c);
		f.agregar("P211C", in211c);
		grupo.agregar(in211c);
		
		txt211d = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in211d = new IntegerFieldInput(txt211d)		
		.setLongitudMaxima(3)
		.setOmitible(true)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				//PREGUNTA: P211D  ¿CUANTAS HORAS EN TOTAL REALIZÓ ESTA TAREA?
				int n211d = StringUtil.StringtoInt(valor);
				if(!(n211d>0 && n211d<121))
					return "P211D debe ser mayor que cero y menor que 121";
				return null;
			}
		})
		;
//		g5_17.agregar(in211d);
		f.agregar("P211D", in211d);
		grupo.agregar(in211d);
		
		chb212= new CheckBoxField(this.getActivity())
		.text(R.string.p212)
		.sizeText(20)
		.readOnly()
		;
		chb212.setTag("1:0");				
		in212 = new CheckBoxFieldInput(chb212);
		f.agregar("P212", in212);
		grupo.agregar(in212);
		
		chb213 = new CheckBoxField(this.getActivity())
		.text(R.string.p213)
		.sizeText(20)
		.readOnly()
		;
		chb213.setTag("1:0");				
		in213 = new CheckBoxFieldInput(chb213);
		f.agregar("P213", in213);
		grupo.agregar(in213);
		
		chb214= new CheckBoxField(this.getActivity())
		.text(R.string.p214)
		.sizeText(20)
		.readOnly()
		;
		chb214.setTag("1:0");				
		in214 = new CheckBoxFieldInput(chb214);
		f.agregar("P214", in214);
		grupo.agregar(in214);
		
		txt215 = new IntegerField(getActivity()).size(altoComponente, 150).readOnly();
		in215 = new IntegerFieldInput(txt215);
//		f.agregar("P215", in215);//No porque este valor se guarda en CAP200A. Aquí solo se lee
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,Cap200_BFragment.this,false);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,Cap200_BFragment.this,false);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);
		}

//		TextField txt200t1 = new TextField(this.getActivity()).size(altoComponente, 500).soloTelefono();
		rg200t = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rg200t.setOrientation(ORIENTATION.VERTICAL);
		in200t = new RadioGroupOtherFieldInput(rg200t)
		.agregar("1", "El número es")
		.agregar("2", "No quiere dar el número del teléfono")
		.agregar("3", "No tiene teléfono celular")
//		.agregarOtro("4", "Otra razón", new Input1Listener() {
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(cap200, "P200T", "1");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(cap200, "P200T", "1", valor);
//			}
//		})
		.agregar("4", "No sabe")	
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {				
				ly200tabla.setVisibility(valor.equals("1") ? View.VISIBLE : View.GONE);				
			}
		})
		.addRestriccion(new Restriccion1() {//No poner inmediata, porque sino ya no se ejecuta onCambioValor() al poner 1		
			@Override
			public String validar(String valor) throws Exception {
				List<TelefonoEntity> lista = enaho01Service.findTelefonos(cap200,2);
				if(valor.equals("1")) {					
					if(lista.isEmpty())
						return "Debe ingresar por lo menos un teléfono";
				}
				else {
					if(!lista.isEmpty())
						return "Existen teléfonos registrados";
				}
				return null;
			}
		})
		;
//		validarOtroDeTelefonos((RadioGroupOtherFieldInput)in200t);
		f.agregar("P200T",in200t);
		
		grid200T = crearGridTelefono(getActivityParent(), new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				enaho01Service.guardarTelefono(cap200, 2, valor);
				cargarTabla200T();				
			}
		});		
		tabla200T = crearTablaTelefono(this);
				
		inicializarFormulario(f);
	}
	
	public static void menusTelefono(ContextMenu menu, ContextMenuInfo menuInfo) {
		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
		TelefonoEntity t = (TelefonoEntity) info.targetView.getTag();
		menu.add(0, 1, 1, "Editar teléfono "+t.telefono);
		menu.add(0, 2, 1, "Eliminar teléfono "+t.telefono);		
	}
	
	public static void seleccionarMenusTelefono(MenuItem item, final FragmentFormEnaho f, Cap200Entity miembro, int cap, final Command onActualizarTabla) {
		if (item.getGroupId() == 0) {			
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item
					.getMenuInfo();
			final TelefonoEntity t = (TelefonoEntity) info.targetView.getTag();
//			final CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());

			switch (item.getItemId()) {
			case 1:
				FragmentManager fm = f.getFragmentManager();
				TelefonoDialog dt = new TelefonoDialog();
				dt.setMiembro(miembro);
				dt.setParent(f);
				dt.setCap(cap);
				dt.setEntity(t);
				dt.show(fm,"DialogTag");
				dt.setResponsibleListener(new RespondibleDialog() {					
					@Override
					public void onCancel() {
						// TODO Auto-generated method stub
						
					}
					
					@Override
					public void onAccept() {
						try {
							onActualizarTabla.execute();
						} catch (Exception e) {
							f.getCuestionarioContext().manejarExcepcion(e);
						}
					}
					
					@Override
					public void onCerrar() {
						// TODO Auto-generated method stub
						
					}
				});
				break;
			case 2:
				AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(f.getActivity(), f.getCuestionarioContext());					
				d.setTitle("Eliminar teléfono ");
				d.setMensaje("¿Está seguro que desea eliminar el teléfono Nº "+t.telefono);
				d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
					Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
					
					@Override
					public void onCerrar() throws Exception {
						onActualizarTabla.execute();
					}
					
					@Override
					public void onCancelar() throws Exception {
						
					}
					
					@Override
					public boolean onAceptar() throws Exception {
						enaho01Service.eliminarTelefono(t);
						return true;
					}
				});
				d.show();
				break;			
			}
			
		}	
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		menusTelefono(menu,menuInfo);			
	}
	
	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())//para evitar que se ejecute  al seleccionar otro MenuItem de otro menu contextual
				return false;
					
			seleccionarMenusTelefono(item,this,cap200,2,new Command() {				
				@Override
				public void execute() throws Exception {
					cargarTabla200T();
				}
			});
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}
	
	public void cargarTabla200T() throws Exception {
		List<TelefonoEntity> lista = enaho01Service.findTelefonos(cap200,2);	
		tabla200T.setData(lista);
		registerForContextMenu(tabla200T.getListView());
	}
	
	public static GridComponentEnaho crearGridTelefono(
			final CuestionarioFragmentActivity activity,
			final OnCambioValor1Listener listenerOnAgregarTelefono
			) {
		ButtonComponent btnAgregar = EnahoUtil.getButtonComponent(activity, altoComponente, R.string.p200t_agregar);
		GridComponentEnaho grid = new GridComponentEnaho(activity,2);
		grid.addComponent(btnAgregar);
		final TextField txt = grid.agregarTextField(altoComponente, 200);
		txt.soloTelefono();
		txt.maxLength(9);
		
		btnAgregar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View arg0) {			
				String texto = txt.getText().toString();				
				int n = texto.length();
				CuestionarioContext cc = activity;
								
				if(n==0) {
					cc.mostrarMensaje("Escriba un número antes de agregar");
				}
				//if(!(n==6 || n==7 || n==9)) {
				else if(!(n==9)) {					
					//cc.mostrarMensaje("El teléfono '"+texto+"' debe tener 6, 7 u 9 dígitos");
					cc.mostrarMensaje("El teléfono '"+texto+"' debe tener 9 dígitos");
				}
				else {
					try {
						listenerOnAgregarTelefono.onCambioValor(texto);						
					} catch (Exception e) {
						activity.manejarExcepcion(e);
					}				
					txt.setText("");
				}
			}
		});
				
		return grid;
	}
	
	public static TableComponentEnaho1 crearTablaTelefono(FragmentFormEnaho f) {
		TableComponentEnaho1 tablaT = new TableComponentEnaho1(f.getActivity(), f, false)
				.addHeaderProperty(R.string.TELEFONO, 4, "telefono")
				;				
		tablaT.size(400, 500);
		return tablaT; 
	}
	
//	public static void validarOtroDeTelefonos(RadioGroupOtherFieldInput in) {
//		EditTextInput in1 = in.getByKey("1").inOtro;
//		TextField t = (TextField)(in1.getView());
//		t.soloTelefonos();
//		in1.addRestriccionInmediata(new Restriccion1() {			
//			@Override
//			public String validar(String valor) throws Exception {
//				String valores[] = valor.split(" ");
//				for(String v : valores) {
//					int n = v.length();
//					if(!(n==6 || n==7 || n==9))
//						return "El teléfono '"+v+"' debe tener 6, 7 u 9 dígitos";
//				}
//				return null;
//			}
//		});
//	}
	
	@Override
	protected void onFinalizarCargaInicial() {
		//f.setGuardarOnCambioValor(true);
	}
		
	//public void onChange208Anhos(FieldComponent field) {
	public void onChange208Anhos() {//BUG: IntegerField no reconoce callbacks con argumento
		try {
			in208anhos.onCambioValor();
		} catch (Exception e) {
			getCuestionarioContext().manejarExcepcion(e);
		}
	}
	
	/*
	public void onChangeNacioDistrito(FieldComponent field) {
		CheckBoxField cb = (CheckBoxField)field;
		if(cb.isChecked()) {
			try {
				ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
				in208a2.setValor(c.dpto+c.prov+c.dist);
				ub208a.lockView(true);
			} catch (Exception e) {
				getCuestionarioContext().manejarExcepcion(e);
			}
		}
		else {
				ub208a.lockView(false);
		}
	}
	*/
	
	public void onChangeInformante(FieldComponent field) {
		//AndroidUtil.mostrarToast(getActivity(), "onChangeInformante");
		
		if(chbInformante.isChecked()) {
			Cap200Entity inf = enaho01Service.getInformanteCap200(hogar);
			
			if(inf!=null && !inf.p201.equals(cap200.p201)) {
				getCuestionarioContext().mostrarMensaje("Ya existe un informante del Cap 200");
				chbInformante.setChecked(false);
			}
		}
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		LinearLayout ly = null;		
		contenedor.addView(createQuestionSection(R.string.p201,txt201_orden));
		
		contenedor.addView(ly=createQuestionSection(0, Gravity.CENTER,LinearLayout.HORIZONTAL,chbInformante));
		inInformante.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(createQuestionSection(R.string.p202,grid202.component()));
		
		contenedor.addView(ly=createQuestionSection(R.string.p204,rg204));
		in204.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(R.string.p205,rg205));
		in205.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(R.string.p206,rg206));
		in206.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(R.string.p207,rg207,btnP207Observacion));
		in207.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(R.string.p208,grid208.component()));
		g208.setContenedor(new ContenedorGoneView(ly));
		
		//contenedor.addView(ly=createQuestionSection(R.string.p208a,cb208a1,ub208a.getBtnBuscarDistrito(),ub208a.getComponent() ));//UBIGEO
		//g208a.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(R.string.p209,spn209,btnP209Observacion));
		in209.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly200t=createQuestionSection(R.string.p200t,rg200t,tv200t_nota=createQuestionLabel(R.string.p200t_nota)));
		contenedor.addView(ly200tabla=createQuestionSection(grid200T.component()
				,tabla200T.getTableView()));
		in200t.setContenedor(new ContenedorGoneView(ly200t,ly200tabla));
		
				
		tv210_fecha = createQuestionLabel(R.string.fecha_referencia);
		contenedor.addView(ly210 = createQuestionSection(R.string.p210, tv210_fecha, rg210));
		in210.setContenedor(new ContenedorGoneView(ly210));
		
		contenedor.addView(ly211a = createQuestionSection(R.string.p211a,rg211a));
		in211a.setContenedor(new ContenedorGoneView(ly211a));
		
		tv211c_fecha = createQuestionLabel(R.string.fecha_referencia);
		contenedor.addView(ly211c = createQuestionSection(R.string.p211c, tv211c_fecha, createQuestionLabel(R.string.p211c_hint1), txt211c));
		in211c.setContenedor(new ContenedorGoneView(ly211c));
		
		contenedor.addView(ly211d = createQuestionSection(R.string.p211d, createQuestionLabel(R.string.p211d_hint), txt211d));
		in211d.setContenedor(new ContenedorGoneView(ly211d));
		
		contenedor.addView(ly=createQuestionSection(chb212));
		in212.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(chb213));
		in213.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(chb214));
		in214.setContenedor(new ContenedorGoneView(ly));	
		
		contenedor.addView(ly215=createQuestionSection(R.string.p215,txt215));
		in215.setContenedor(new ContenedorGoneView(ly215));
		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			contenedor.addView(ly = createQuestionSection(R.string.fecha_entrevista,gridFecha_HoraIni.component()));
			inFecha.setContenedor(new ContenedorGoneView(ly)); // Modo DIGITADOR.docx
		}
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		
		mismoSexo.setValor(false);
		
//		f.setGuardarOnCambioValor(false);
		hogar = getActivityParent().getHogar();
		siguientePagina = null;
		
		cap200 = getActivityParent().getMiembro();
		cap300 = enaho01AService.findCap300Entity(cap200);
		cap500 = enaho01AService.findCap500Entity(cap200);
		cargarTabla200T();
		
		//SOLO PARA PANEL
		String anho_pasado = String.valueOf(Configuracion.nANHO-1);				
		replaceText(ly215, Util.getListHashMap("$", anho_pasado));
		in215.setRelevancia(cong.isPanel() && !cap200.isPersonaNueva());	
		
		if(cap200!=null) {									
			txt201_orden.setValue(cap200.p201_orden);
			txtNombre.setValue(cap200.p202a);
			txtApellidoP.setValue(cap200.p202b);
			txtApellidoM.setValue(StringUtil.StringOVacio(cap200.p202c));
//			txt215.setValue(cap200.p215);
			in215.setValor(cap200.p215);
			
			TextView view = (TextView)ly200t.getChildAt(0);
			view.setText(getResources().getString(R.string.p200t));
			replaceText(ly200t, Util.getListHashMap("$", cap200.p202a));
			
			List<TelefonoEntity> lista300 = enaho01Service.findTelefonos(cap200,3);
			if(lista300.isEmpty())
				tv200t_nota.setVisibility(View.GONE);
			else {
				tv200t_nota.setVisibility(View.VISIBLE);
				StringBuilder sb = new StringBuilder();
				for(TelefonoEntity t: lista300)
					sb.append(t.telefono).append(" ");
				tv200t_nota.setText("(Nota: en 300T hay estos teléfonos: "+sb.toString()+")");
			}
			
			if(cap200.viveEnElHogar()) {
				grupo.setRelevancia(true);
				
				//Date fecha = hogarService.getFechaEntrevista(hogar);		
				Date fecha200 = enaho01Service.findFecha200(getActivity(),hogar);		
				Periodo sem_pas = DateUtil.getSemanaPasadaDesdeDomingo(fecha200);
				
				String semanaPasada = sem_pas.getInicioFinString();
				String fecha_entrevista = DateUtil.DateToString(fecha200);				 
				
				view = (TextView)ly210.getChildAt(0);
				view.setText(getResources().getString(R.string.p210));
				replaceText(ly210, Util.getListHashMap("$", semanaPasada, "#", cap200.p202a));
								
				replaceText(tv210_fecha, Util.getListHashMap("$", fecha_entrevista));
				
				view = (TextView)ly211a.getChildAt(0);
				view.setText(getResources().getString(R.string.p211a));
				replaceText(ly211a, Util.getListHashMap("$", semanaPasada, "#", cap200.p202a));				
				
				view = (TextView)ly211c.getChildAt(0);
				view.setText(getResources().getString(R.string.p211c));
				replaceText(ly211c, Util.getListHashMap("$", semanaPasada, "#", cap200.p202a));
				
				replaceText(tv211c_fecha, Util.getListHashMap("$", fecha_entrevista));
				
				view = (TextView)ly211d.getChildAt(0);
				view.setText(getResources().getString(R.string.p211d));
				replaceText(ly211d, Util.getListHashMap("$", semanaPasada, "#", cap200.p202a));
				
				c201 = cap200.p201;
				c203 = cap200.p203;
				c203a = cap200.p203a==null ? "" : cap200.p203a;
				c203b = cap200.p203b==null ? "" : cap200.p203b;
				
				f.limpiar();
				
				entityToFormulario(cap200, f);				

				
				//ViewUtil.requestFocus(txt201);
				ViewUtil.requestFocus(chbInformante);	
				chbInformante.clearFocus();//para eliminar la franja verde
				
				pasarValidacion209 = false;
				
				//Abre el fragmento con la edad P208A
				Integer p208a = getActivityParent().getP208A();
				if(p208a!=null) {
					in208anhos.setValor(p208a+"");
					in208anhos.requestFocus();				
					getActivityParent().mostrarMensaje("Guarde la nueva edad");
					
					getActivityParent().setP208A(null);
					siguientePagina = FragmentoEnaho.CAP400_1.ordinal();			
				}
				
//				if (cap200!=null && cap200.p208a1!=null && cap200.p208a1.equals("1")) 
//					ub208a.lockView(true);
//				else 
//					ub208a.lockView(false);
				
			}
			else {
				grupo.setRelevancia(false);//esconde inInformante y otras preguntas
			}		
		}
		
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
	
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,hogar)) {
			in210.setRelevanciaFija(false);
			in211a.setRelevanciaFija(false);
			in211c.setRelevanciaFija(false);
			in211d.setRelevanciaFija(false);
//			in212.setRelevanciaFija(false);
//			in213.setRelevanciaFija(false);
//			in214.setRelevanciaFija(false);
//			in215.setRelevanciaFija(false);
		}
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			in209.setRelevanciaFija(false);
			in200t.setRelevanciaFija(false);
			in211a.setRelevanciaFija(false);
			in211c.setRelevanciaFija(false);
			in211d.setRelevanciaFija(false);			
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
	
	/*
	public void onSelectedUbigeo(UbigeoEntity u) throws Exception {		
		in208a2.setValor(u.ubigeo);		
	}*/

	@Override
	public boolean grabarOrThrow() throws Exception {
		actualizar212_213_214();
		return f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		actualizar212_213_214();
		return f.guardarSinValidar();
	}

	@Override
	public Integer getPaginaAnterior() {
		int n201_orden = StringUtil.StringtoInt(cap200.p201_orden);
		
		if(n201_orden==1) {
			return FragmentoEnaho.CAP200.ordinal();
		}
		else {
			String p201_orden = (n201_orden-1)+"";				
			return cap200(p201_orden);
		}
	}
	
	@Override
	public Integer getPaginaSiguiente() throws SQLException {
		if(siguientePagina!=null) {
			//Actualiza el objeto Miembro para que sea usado por los fragmentos del Cap400
			getActivityParent().setMiembro(enaho01Service.findCap200EntityByOrden(hogar, cap200.p201_orden));
			return siguientePagina;
		}
		
		Cap200Entity cap200Ultimo = enaho01Service.findCap200UltimoOrdenByHogar(hogar);
		
		if(cap200Ultimo!=null) {
			String p201 = cap200Ultimo.p201;
			if(cap200.p201.equals(p201)) {
				return FragmentoEnaho.CAP200.ordinal();
			}
		}
		
		int n201_orden = StringUtil.StringtoInt(txt201_orden.getText().toString());
		String p201_orden = (n201_orden+1)+"";		
		return cap200(p201_orden);
	}
	
	private int cap200(String p201_orden) {
		Cap200Entity c  = enaho01Service.findCap200EntityByOrden(
				cap200.conglome,
				cap200.vivienda,
				cap200.hogar, 
				p201_orden);
		this.getActivityParent().setMiembro(c);
		return FragmentoEnaho.CAP200_B.ordinal();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "200", cap200.p201_orden, this);
	}	
	
//	private void eliminarCapitulosEnaho01A() throws Exception {
//		//Eliminando capitulos no relevantes de ENAHO.01A
//		Cap200Entity miembro = enaho01Service.findCap200Entity(hogar, cap200.p201);				
//		
//		if(!miembro.correspondeCap300())
//			enaho01AService.eliminarCap300(miembro);
//		if(!miembro.correspondeCap400())
//			enaho01AService.eliminarCap400(miembro);
//		if(!miembro.correspondeCap500())
//			enaho01AService.eliminarCap500(miembro);
//	}
	
	private int actualizar212_213_214() throws Exception {
		String c204 = in204.getValorRelevante();				
		String c206 = in206.getValorRelevante();				
		
		if(c204==null) c204="";
		if(c206==null) c206="";
			
		int edad = 0;
		String valor = in208anhos.getValor();
		if(valor!=null && !valor.trim().isEmpty()) {
			edad = StringUtil.StringtoInt(valor);					
		}
		
		//PREGUNTA: P212  CAPITULO 300 EDUCACION
		in212.setValor( (c204.equals("1") || (c204.equals("2") && c206!=null && c206.equals("1"))) && edad >= 3 ? "1" : "0" );
		//PREGUNTA: P213  CAPITULO 400 SALUD
		in213.setValor( (c204.equals("1") || (c204.equals("2") && c206!=null && c206.equals("1"))) && edad >= 0 ? "1" : "0" );
		//PREGUNTA: P214  CAPITULO 500 EMPLEO E INGRESO
		in214.setValor( (c204.equals("1") || (c204.equals("2") && c206!=null && c206.equals("1"))) && edad >= 14 ? "1" : "0" );
		
		return edad;
	}
	
	public void abrirObservaciones207() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "207", cap200.p201_orden, this);
	}
	
	public void abrirObservaciones209() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "209", cap200.p201_orden, this);
	}

	
}
