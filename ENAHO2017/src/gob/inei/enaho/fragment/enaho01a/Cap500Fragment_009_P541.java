package gob.inei.enaho.fragment.enaho01a;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.android.form.ContenedorGoneView;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap500Fragment_009_P541 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_9";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	
	
	@FieldAnnotation(orderIndex=1)
	public IntegerField txt541a;
	Input1 in541a;
	
	ButtonComponent boton541;
	
	@FieldAnnotation(orderIndex=2)
	public CheckBoxField cb541b;
	CheckBoxFieldInput in541b;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rg542;
	Input1 in542;
	
	@FieldAnnotation(orderIndex=4)
	public IntegerField txt543;
	Input1 in543;
	
	ButtonComponent boton543;
		
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Cap200Entity miembro;
	
	private CAMPOENA01A_CAP_500 cap500;
	private CAMPOENA01A_CAP_500A cap;
	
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
				
				enaho01AService.guardarCap500A(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
			
		// TODO Inicializar componentes aquí
		txt541a = new IntegerField(getActivity()).size(altoComponente, 200);
		in541a = new IntegerFieldInput(txt541a)
		.setOmitible(true, Input.MISSING_6)
		.setLongitudMaxima(6)
		;
		f.agregar("P541A",in541a);
		
		boton541 = new ButtonComponent(getActivity());
		boton541.setSize(360, altoComponente);
		accionBoton(boton541,in541a);
		
		/////////////////////////////////
		
		cb541b = new CheckBoxField(this.getActivity(), R.string.campoena01a_cap_500p541_ns, "1:0").size(altoComponente, -1);
		in541b = new CheckBoxFieldInput(cb541b);		
		in541b
		.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String c517b = cap500.p517b == null ? "" : cap500.p517b; 
				String c517c = cap500.p517c == null ? "" : cap500.p517c; 
				if(c517b.equals("1") && (c517c.equals("1") || c517c.equals("2")) ) { //obs3 Yamile 21-01-2016.docx
					if(in541a.isMissing())
						return "Cuando P517B=1 y P517C=1 se debe ingresar necesariamente la ganancia neta. Si el informante no quiere dar la informanción ¿Desea omitir los Datos?";
				}
				return null;
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(!in541a.isMissing())
					if(in541b.isChecked())
						return "El informante no puede declarar tener ganancia neta y No sabe/No tiene ganancia, a la vez";
				
				String c517 = cap500.p517 == null ? "" : cap500.p517; 
				String c517b = cap500.p517b == null ? "" : cap500.p517b;  
				String c517c = cap500.p517c == null ? "" : cap500.p517c;  
				String c5378 = cap.p5378 == null ? "" : cap.p5378; 
				
				if(c517.matches("[12]")) {
					if(c5378.equals("8") && !in541a.isMissing())
						return  "Error 173: Preguntas 517, 537 y 541 no se relacionan";
				}
				
				if(c517b.equals("1") && c517c.equals("1")) {
					
				}	
				else {
					if(!in541a.isMissing())
						return "Aplicar Enaho.04";
				}
				
				return null;
			}
		})		
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(in541b.isChecked())
					in541a.setMissing();
			}
		})
		;
		f.agregar("P541B",in541b);
		
		rg542 = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p542_1,R.string.campoena01a_cap_500p542_2,R.string.campoena01a_cap_500p542_3).orientation(ORIENTATION.VERTICAL);
		in542 = new RadioGroupOtherFieldInput(rg542)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				in543.setRelevancia(r);
			}
		})
		;
		f.agregar("P542",in542);
				
		txt543 = new IntegerField(getActivity()).size(altoComponente, 200);
		in543 = new IntegerFieldInput(txt543)
		.setOmitible(true, Input.MISSING_6)
		.setLongitudMaxima(6)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				
				String c517b = cap500.p517b == null ? "" : cap500.p517b;   
//				String c517c = cap500.p517c == null ? "" : cap500.p517c;  
				
				if(c517b.equals("1")) { //@observacion Enaho01A - 530 y 546.docx
				//if(c517b.equals("1") && c517c.equals("1")) {
						
				}
				else {
					//if(!in543.isMissing()) {
						return "Aplicar Enaho.04";//No estoy seguro si esto va
					//}
				}	
				
				return null;
			}
		})
		;
		f.agregar("P543",in543);
		
		boton543 = new ButtonComponent(getActivity());
		boton543.setSize(360, altoComponente);
		accionBoton(boton543,in543);
		
		f.setRequeridoInicial(true);
		
	}
	
	
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p541_tit));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p541,txt541a, cb541b, boton541));
		LinearLayout ly542;
		contenedor.addView(ly542 = createQuestionSection(R.string.campoena01a_cap_500p542,rg542));
		in542.setContenedor(new ContenedorGoneView(ly542));
		LinearLayout ly543;
		contenedor.addView(ly543=createQuestionSection(R.string.campoena01a_cap_500p543,txt543, boton543));
		in543.setContenedor(new ContenedorGoneView(ly543));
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
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,miembro)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}		
		
		CAMPOENA01A_CAP_500A cap500A = enaho01AService.findCap500AEntity(miembro);		
		//if ((!(cap500A.p5377==null) && cap500A.p5377.equals("7")) || (!(cap500A.p5378==null) && cap500A.p5378.equals("8")) || (!(cap500A.p53710==null) && cap500A.p53710.equals("10"))) { // Yamile ultimate observation 22-01-2016 17:50pm			
		if ((!(cap500A.p5377==null) && cap500A.p5377.equals("7")) || (!(cap500A.p5378==null) && cap500A.p5378.equals("8")) ) { // Revisión V 1.7.6-ENAHO-01-A-02-04 (04-02-2016).docx item 2
		} else {
			if(adelantar)
				getActivityParent().continuar();
			else
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_10.ordinal());
			return false;
		}
		return true;
	}
	
	
	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();			
		cap500 = enaho01AService.findCap500(getActivityParent().getHogar(), miembro.p201);
//		CAMPOENA01A_CAP_500A cap500A = enaho01AService.findCap500AEntity(miembro);
		/*
		if (!cap500A.p53710.equals("10")) // Yamile ultimate observation 22-01-2016 17:50pm
		if(cap500.isDependiente()) {
			in542.setRelevancia(false);
			in543.setRelevancia(false);
		}
		*/
		cap = enaho01AService.findCap500AEntity(miembro);				
		entityToFormulario(cap, f);		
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
	public Integer getPaginaSiguiente() throws Exception {
		
		String c542 = in542.getValor();
		
		if(c542.matches("[2,3]")) {            
            if(!cap.correspondeP544(getActivity(),cap500)) {
            	enaho01AService.limpiar544(miembro);
            	return FragmentoEnaho.CAP500_G.ordinal();
            }
		}
		
		return super.getPaginaSiguiente();
	}
	
	
	
	@Override
	public Integer getPaginaAnterior() throws Exception {
		CAMPOENA01A_CAP_500A cap500A = enaho01AService.findCap500AEntity(miembro);
		
		if(cap500A.tieneP538_P540()) {
			return FragmentoEnaho.CAP500_8.ordinal();
		}
		else if(cap500A.tieneP537()) {
			return FragmentoEnaho.CAP500_7.ordinal();
		}
		
		return FragmentoEnaho.CAP500_6.ordinal();
	}

	public void accionBoton(ButtonComponent boton, final Input1 in) {		
		boton.setText("VER ENAHO 02 O ENAHO 04");
		boton.setSize(WRAP_CONTENT, WRAP_CONTENT);
		boton.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				try {
					in.setValor(Input.MISSING_6);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});		
		
	}
	
	
	

	
}
	