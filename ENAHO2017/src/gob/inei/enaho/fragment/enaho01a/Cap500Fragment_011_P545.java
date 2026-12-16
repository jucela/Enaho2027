package gob.inei.enaho.fragment.enaho01a;

import android.view.Gravity;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500B;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.android.form.ContenedorGoneView;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

//PREGUNTA 545
public class Cap500Fragment_011_P545 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_11";
	private RegistroImpl rlt;
	private LinearLayout ly545a;
	
	// TODO Agregar declaración de componentes aquí
	@FieldAnnotation(orderIndex=7) 
	public RadioGroupOtherField rgP545A; 
	Input1 inP545A;
	
	@FieldAnnotation(orderIndex=8) 
	public RadioGroupOtherField rgP545B; 
	Input1 inP545B;
	
	@FieldAnnotation(orderIndex=9) 
	public RadioGroupOtherField rgP545C; 
	Input1 inP545C;
	
//	@FieldAnnotation(orderIndex=10) 
//	public RadioGroupOtherField rgP545D; 
//	Input1 inP545D;
	
//	@FieldAnnotation(orderIndex=10) 
	CheckGroupOtherField cgP545D;
	CheckGroupOtherFieldInput inCgP45D;
	public Input1 in545D_masImportante;
	
	@FieldAnnotation(orderIndex=10) 
	public RadioGroupOtherField rgP545E; 
	Input1 inP545E;
	
	@FieldAnnotation(orderIndex=11) 
	public IntegerField txtP545F;
	Input1 inP545F;
	
		
	@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rgP545; 
	Input1 inP545; 
	
	@FieldAnnotation(orderIndex=2) 
	public RadioGroupOtherField rgP546; 
	Input1 inP546;
	
	@FieldAnnotation(orderIndex=3) 
	public RadioGroupOtherField rgP547; 
	Input1 inP547; 

	@FieldAnnotation(orderIndex=4) 
	public RadioGroupOtherField rgP548; 
	Input1 inP548;
	
	@FieldAnnotation(orderIndex=12) 
	public RadioGroupOtherField rgP548A; 
	Input1 inP548A;
	
	@FieldAnnotation(orderIndex=5) 
	public RadioGroupOtherField rgP549; 
	Input1 inP549; 

	//2019
//	@FieldAnnotation(orderIndex=6) 
//	public RadioGroupOtherField rgP550; 
//	Input1 inP550;
	//@FieldAnnotation(orderIndex=6)

	
	CheckGroupOtherField cgP550;
	CheckGroupOtherFieldInput inCgP550;
	public Input1 in550_masImportante;

	@FieldAnnotation(orderIndex=6) 
	public IntegerField txtP551;
	Input1 inP551; 
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500 cap500;
	private CAMPOENA01A_CAP_500A cap500A;
	private CAMPOENA01A_CAP_500B cap;
	public LabelComponent lblP551;
	public LabelComponent lblP545F;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
	}
	
	@Override
	protected void buildFields() throws Exception {
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				enaho01AService.guardarCap500B(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		/*INICIO P545A*/	
		rgP545A = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		inP545A = new RadioGroupOtherFieldInput(rgP545A)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("2");
				inP545B.setRelevancia(r);
				inP545C.setRelevancia(r);
				//inP545D.setRelevancia(r);
			}
		})
		;
		f.agregar("P545A",inP545A);
		/*FIN P545A*/
		
		/*INICIO P545B*/	
		rgP545B = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT);
		inP545B = new RadioGroupOtherFieldInput(rgP545B)
		.agregar("1", "Hizo trámites, buscó local, gestionó préstamos para establecer su propio negocio?")
		.agregar("2", "Reparando sus activos (local, máquina, equipo?")
		.agregar("3", "Estaba esperando para comenzar un nuevo trabajo o negocio?")
		.agregar("4", "Estudiando?")
		.agregar("5", "Quehaceres del hogar?")
		.agregar("6", "Vivía de su pensión o jubilación u otras rentas?")
		.agregar("7", "Razones de salud?")
		.agregar("8", "No hay trabajo?")
		.agregar("9", "Se cansó de buscar?")
		.agregar("10", "Por su edad?")
		.agregar("11", "Falta de experiencia?")
		.agregar("12", "Falta de capital?")
		.agregarOtro("13", "Otro?  (Especifique)", new Input1Listener() {				
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P545B", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P545B", "1", valor);
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(valor.equals("1") || valor.equals("2") || valor.equals("3")) {
					inP545C.setRelevancia(true);
					//inP545D.setRelevancia(true);
					inCgP45D.setRelevancia(true);
					inP545E.setRelevancia(true);
					inP545F.setRelevancia(true);
					
				}else {
					inP545C.setRelevancia(false);
					//inP545D.setRelevancia(false);
					inCgP45D.setRelevancia(false);
					inP545E.setRelevancia(false);
					inP545F.setRelevancia(false);
				}
			}
		})
		;
		f.agregar("P545B",inP545B);
		/*FIN P545B*/
		
		/*INICIO P545C*/	
		rgP545C = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
		inP545C = new RadioGroupOtherFieldInput(rgP545C)
		.agregar("1", "Un mes o menos")
		.agregar("2", "Más de un mes y hasta tres meses")
		.agregar("3", "Más de tres meses")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {

			}
		})
		;
		f.agregar("P545C",inP545C);
		/*FIN P545C*/
		
		/*INICIO P545D*/	
//		rgP545D = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT);
//		inP545D = new RadioGroupOtherFieldInput(rgP545D)
//		.agregar("1", "Empleador / patrono")
//		.agregar("2", "Agencia de empleo")
//		.agregar("3", "Bolsa de trabajo de Instituciones públicas")
//		.agregar("4", "Bolsa de trabajo de Instituciones privadas ")
//		.agregar("5", "Amigos y/o parientes ")
//		.agregar("6", "Diarios, revistas o anuncios")
//		.agregar("7", "Envío su currículum vitae a empresas o instituciones")
//		.agregar("8", "Publicó avisos en diarios, revistas o anuncios")
//		.agregar("9", "Buscó clientes o pedidos")
//		.agregarOtro("10", "Otro?  (Especifique)", new Input1Listener() {				
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P545D", "1");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P545D", "1", valor);
//			}
//		})
//		.setOnCambioValorListener(new OnCambioValor1Listener() {			
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//
//			}
//		})
//		;
//		f.agregar("P545D",inP545D);
		//////////////////////////////////////////////////////
		cgP545D = new CheckGroupOtherField(getActivity(), "0", altoComponente, WRAP_CONTENT);
		inCgP45D = new CheckGroupOtherFieldInput(cgP545D)
		.agregar("1", getResources().getString(R.string.campoena01a_cap_500p545d_1), "P545D_1")
		.agregar("2", getResources().getString(R.string.campoena01a_cap_500p545d_2), "P545D_2")
		.agregar("3", getResources().getString(R.string.campoena01a_cap_500p545d_3), "P545D_3")
		.agregar("4", getResources().getString(R.string.campoena01a_cap_500p545d_4), "P545D_4")
		.agregar("5", getResources().getString(R.string.campoena01a_cap_500p545d_5), "P545D_5")
		.agregar("6", getResources().getString(R.string.campoena01a_cap_500p545d_6), "P545D_6")
		.agregar("7", getResources().getString(R.string.campoena01a_cap_500p545d_7), "P545D_7")
		.agregar("8", getResources().getString(R.string.campoena01a_cap_500p545d_8), "P545D_8")
		.agregar("9", getResources().getString(R.string.campoena01a_cap_500p545d_9), "P545D_9")
		.agregarOtro("10", getResources().getString(R.string.campoena01a_cap_500p545d_10), "P545D_10", new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P545D", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P545D", "1", valor);				
			}
		})
		//.agregarExclusivo("7", getResources().getString(R.string.campoena01a_cap_500p550_7), "P550_7")
		.agregarSelectOne("Gestión más importante:","P545D_GI")
		;
		
				
		inCgP45D.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//boolean r = !(valor.contains("10"));
				//inCgP45D.setRelevancia(r);
				
				//if(in545D_masImportante!=null)
				//	in545D_masImportante.setRelevancia(r);
			}
		});
		f.agregar(inCgP45D);
		in545D_masImportante = inCgP45D.getSelectOne();	
	
		/*FIN P545D*/
		
		/*INICIO P545E*/	
		rgP545E = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);
		inP545E = new RadioGroupOtherFieldInput(rgP545E)
		.agregar("1", "Presencial")
		.agregar("2", "Por Teléfono")
		.agregar("3", "Internet (páginas web, redes sociales, etc.)")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {

			}
		})
		;
		f.agregar("P545E",inP545E);
		/*FIN P545E*/
		
		/*INICIO P545F*/
		lblP545F = new LabelComponent(this.getActivity())
		.size(altoComponente, 300)
		.text("Número de Semanas");
		
		txtP545F = new IntegerField(this.getActivity()).maxLength(2).size(altoComponente, 100);
		inP545F = new IntegerFieldInput(txtP545F)
		.setOmitible(true,Input.MISSING_2)
		;
		f.agregar("P545F",inP545F);
		/*FIN P545F*/
		

		/*INICIO P545*/
		rgP545 = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		inP545 = new RadioGroupOtherFieldInput(rgP545)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
//				boolean r = valor.equals("2");
//				inP546.setRelevancia(r);
//				inP547.setRelevancia(r);
//				inP548.setRelevancia(r);
//				inP548A.setRelevancia(r);
//				inP549.setRelevancia(r);
//				inCgP550.setRelevancia(true);	
				
			}
		})
		;
		f.agregar("P545",inP545);
		/*FIN P545*/

		/*INICIO P546*/
		rgP546 = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p546_1,R.string.campoena01a_cap_500p546_2,R.string.campoena01a_cap_500p546_3,R.string.campoena01a_cap_500p546_4,R.string.campoena01a_cap_500p546_5,R.string.campoena01a_cap_500p546_6,R.string.campoena01a_cap_500p546_7,R.string.campoena01a_cap_500p546_8).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);		
		inP546 = new RadioGroupOtherFieldInput(rgP546)
		.agregarOtro("8", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P546", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P546", "1", valor);
			}
		})
//		.setOnCambioValorListener(new OnCambioValor1Listener() {			
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				
//				if(!valor.isEmpty()) {
//				boolean r = !(valor.matches("[1-2]"));
//				inP547.setRelevancia(r);
//				inP548.setRelevancia(r);
//				inP548A.setRelevancia(r);
//				inP549.setRelevancia(r);
//				inCgP550.setRelevancia(r);
//				}
//			}
//		})
		;
		f.agregar("P546",inP546);
		/*FIN P546*/

		/*INICIO P547*/
		rgP547 = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		inP547 = new RadioGroupOtherFieldInput(rgP547)
//		.setOnCambioValorListener(new OnCambioValor1Listener() {			
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				if(!valor.isEmpty()) {
//				boolean r = valor.equals("1");
//				inP548.setRelevancia(r);
//				inP548A.setRelevancia(r);
//				inP549.setRelevancia(r);
//				inCgP550.setRelevancia(r);
//				inP551.setRelevancia(r);
//				}
//			}
//		})
		;
		f.agregar("P547",inP547);
		/*FIN P547*/
		
		/*INICIO P548*/
		rgP548 = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		inP548 = new RadioGroupOtherFieldInput(rgP548)
//		.setOnCambioValorListener(new OnCambioValor1Listener() {			
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				if(!valor.isEmpty()) {
//				boolean r = valor.equals("1");
//				inP548A.setRelevancia(r);
//				inP549.setRelevancia(r);
//				//inP550.setRelevancia(r);
//				if(r==true) {		/*ES NESESARIO YA QUE CUANDO SE MARCABA 547 SE HABILITA 550, LUEGO 549=7 DESPUES 548=1 Y SE HABILITABA 550*/			
//					if(inP549.getValor().equals("11")) {
//						inCgP550.setRelevancia(r);
//					}else {
//						inCgP550.setRelevancia(false);
//					}
//				}else {
//					inCgP550.setRelevancia(r);
//				}
//				
//				inP551.setRelevancia(r);
//				}
//			}
//		})
		;
		f.agregar("P548",inP548);
		/*FIN P548*/
		
		/*INICIO P548A*/	
		rgP548A = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		inP548A = new RadioGroupOtherFieldInput(rgP548A)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("2");
			}
		})
		;
		f.agregar("P548A",inP548A);
		/*FIN P548A*/
		
		/*INICIO P549*/
		rgP549 = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);		
		inP549 = new RadioGroupOtherFieldInput(rgP549)
		.setEtiquetarSinValor(true)
		.agregar("1", R.string.campoena01a_cap_500p549_1)
		.agregar("2", R.string.campoena01a_cap_500p549_2)
		.agregar("3", R.string.campoena01a_cap_500p549_3)
		.agregar("4", R.string.campoena01a_cap_500p549_4)
		.agregar("5", R.string.campoena01a_cap_500p549_5)
		.agregar("6", R.string.campoena01a_cap_500p549_6)
		.agregar("7", R.string.campoena01a_cap_500p549_7)
		.agregar("8", R.string.campoena01a_cap_500p549_8)
		.agregar("12", R.string.campoena01a_cap_500p549_12)
		.agregar("9", R.string.campoena01a_cap_500p549_9)
		.agregarOtro("9", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P549", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P549", "1", valor);
			}
		})
		.agregar("10", R.string.campoena01a_cap_500p549_10)
		.agregar("11", R.string.campoena01a_cap_500p549_11)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r550 = true;
				boolean r551 = true;
				
				if(valor.matches("[1-9]") || valor.equals("12")) {
					r550 = false;
					r551 = false;
				}
				else if(valor.equals("10")) {
					r550 = false;
				}
				
				//inP550.setRelevancia(r550);
				inCgP550.setRelevancia(r550);
				inP551.setRelevancia(r551);
			}
		})
		;
		f.agregar("P549",inP549);
		/*FIN P549*/
		
		/*
		//2019
		rgP550 = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p550_1,R.string.campoena01a_cap_500p550_2,R.string.campoena01a_cap_500p550_3,R.string.campoena01a_cap_500p550_4,R.string.campoena01a_cap_500p550_5,R.string.campoena01a_cap_500p550_6,R.string.campoena01a_cap_500p550_7).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);		
		inP550 = new RadioGroupOtherFieldInput(rgP550)
		.agregarOtro("6", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P550", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P550", "1", valor);
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = !(valor.equals("7"));
				inP551.setRelevancia(r);
			}
		})
		;
		f.agregar("P550",inP550);
		*/
		/*INICIO P550*/
		cgP550 = new CheckGroupOtherField(getActivity(), "0", altoComponente, WRAP_CONTENT);
		inCgP550 = new CheckGroupOtherFieldInput(cgP550)
		.agregar("1", getResources().getString(R.string.campoena01a_cap_500p550_1), "P550_1")
		.agregar("2", getResources().getString(R.string.campoena01a_cap_500p550_2), "P550_2")
		.agregar("3", getResources().getString(R.string.campoena01a_cap_500p550_3), "P550_3")
		.agregar("4", getResources().getString(R.string.campoena01a_cap_500p550_4), "P550_4")
		.agregar("5", getResources().getString(R.string.campoena01a_cap_500p550_5), "P550_5")
		.agregarOtro("6", getResources().getString(R.string.campoena01a_cap_500p550_6), "P550_6", new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P550", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P550", "1", valor);				
			}
		})
		.agregarExclusivo("7", getResources().getString(R.string.campoena01a_cap_500p550_7), "P550_7")
		.agregarSelectOne("Gestión más importante:","P550_GI")
		;
		
				
		inCgP550.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = !(valor.contains("7"));
				inP551.setRelevancia(r);
				
				if(in550_masImportante!=null)
					in550_masImportante.setRelevancia(r);
			}
		});
		f.agregar(inCgP550);
		in550_masImportante = inCgP550.getSelectOne();	
		/*FIN P550*/
		
		/*INICIO P551*/
		lblP551 = new LabelComponent(this.getActivity())
		.size(altoComponente, 300)
		.text("Número de Semanas");
		
		txtP551 = new IntegerField(this.getActivity()).maxLength(2).size(altoComponente, 100);
		inP551 = new IntegerFieldInput(txtP551)
		.setOmitible(true,Input.MISSING_2)
		//.setEtiquetaCorta("Día de nacimiento")
		;
		f.agregar("P551",inP551);
		/*FIN P551*/
		
		// TODO Inicializar componentes aquí		
		f.setRequeridoInicial(true);
		
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		//contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.datos_vivienda));
		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p545_tit));
		contenedor.addView(ly545a=createQuestionSection(R.string.campoena01a_cap_500p545a,Gravity.START, rgP545A));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p545b,Gravity.START, rgP545B));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p545c,Gravity.START, rgP545C));
		LinearLayout ly545D;
		contenedor.addView(ly545D=createQuestionSection(R.string.campoena01a_cap_500p545d,Gravity.START, cgP545D));
		inCgP45D.setContenedor(new ContenedorGoneView(ly545D));
		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p545e,Gravity.START, rgP545E));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p545f,Gravity.CENTER, LinearLayout.HORIZONTAL, new LabelComponent(this.getActivity()).negrita().text("Número de Semanas"),txtP545F));
		
		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p545,Gravity.START, rgP545));	
		LinearLayout ly546;
		contenedor.addView(ly546 = createQuestionSection(R.string.campoena01a_cap_500p546, Gravity.START|Gravity.CENTER_VERTICAL, rgP546));		
		inP546.setContenedor(new ContenedorGoneView(ly546));
		LinearLayout ly547;
		contenedor.addView(ly547 = createQuestionSection(R.string.campoena01a_cap_500p547, Gravity.START|Gravity.CENTER_VERTICAL, rgP547));		
		inP547.setContenedor(new ContenedorGoneView(ly547));
		LinearLayout ly548;
		contenedor.addView(ly548 = createQuestionSection(R.string.campoena01a_cap_500p548, Gravity.START|Gravity.CENTER_VERTICAL, rgP548));		
		inP548.setContenedor(new ContenedorGoneView(ly548));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p548a,Gravity.START, rgP548A));
		LinearLayout ly549;
		contenedor.addView(ly549 = createQuestionSection(R.string.campoena01a_cap_500p549,Gravity.START, rgP549));
		inP549.setContenedor(new ContenedorGoneView(ly549));
		LinearLayout ly550;
//		contenedor.addView(ly550 = createQuestionSection(R.string.campoena01a_cap_500p550,Gravity.START, rgP550));
//		inP550.setContenedor(new ContenedorGoneView(ly550));
		contenedor.addView(ly550 = createQuestionSection(R.string.campoena01a_cap_500p550,Gravity.START, cgP550));
		inCgP550.setContenedor(new ContenedorGoneView(ly550));
		LinearLayout ly551;
		contenedor.addView(ly551 = createQuestionSection(R.string.campoena01a_cap_500p551,Gravity.CENTER, LinearLayout.HORIZONTAL, new LabelComponent(this.getActivity()).negrita().text("Número de Semanas"),txtP551));
		inP551.setContenedor(new ContenedorGoneView(ly551));
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
		
		miembro = getActivityParent().getMiembro();	
		cap = enaho01AService.findCap500BEntity(miembro);
		
		if(!adelantar) {
			if(!cap.tieneP545_P551()) {
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_G.ordinal());
				return false;
			}
		}
		
		return true;
	}
	
	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		
		cap500  = enaho01AService.findCap500Entity(miembro);
		cap500A = enaho01AService.findCap500AEntity(miembro);
		
//		cap = enaho01AService.findCap500BEntity(miembro);		
		entityToFormulario(cap, f);
		
//		TipoCuestionario t = EnahoUtil.aplicarCuestionario(getActivity(), miembro);
//		if(t==TipoCuestionario.NORMAL) {
//			in550_masImportante.setRelevanciaFija(false);
//		}
//		else {
//			
//		}
		//replaceText(ly545a, Util.getListHashMap("$",cap500.getInicioPeriodoReferencia(),"#",cap500.getFinPeriodoReferencia()));
		Periodo p = DateUtil.getUltimasSemanas(4, cap500.getFechaEntrevistaCapitulo(), DateUtil.CAMBIO_SEMANA.DOMINGO_00HRS);		
		replaceText(ly545a, Util.getListHashMap("$",p.getInicioString(),"#",p.getFinString()));

	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}

	@Override
	public Integer getPaginaAnterior() throws Exception {
		if(cap500.saltoA545())
			return FragmentoEnaho.CAP500_1.ordinal();
		
		if(cap500A.tieneP544()) {
			return FragmentoEnaho.CAP500_10.ordinal();
		}
		else {
			return FragmentoEnaho.CAP500_9.ordinal();
		}
		
		//return super.getPaginaAnterior();
	}
	
	
	
}
