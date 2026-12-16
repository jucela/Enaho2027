package gob.inei.enaho.fragment.agua;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.FechaCapituloInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.EnahoAguaFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.CapAguaEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.util.List;

import util.StringUtil;
import util.android.ViewUtil;
import util.android.form.ContenedorGoneView;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

@Deprecated
public class CapAguaFragment 
extends EnahoAguaFragment {

	@Override
	public boolean grabarSinValidar() throws Exception {
		// TODO Auto-generated method stub
		return false;
	}
/*
	public SpinnerField spnInformante;
	SpinnerFieldInput inInformante;
	TextView tvEntrevista;
	
	FechaCapituloInput inFechaCap;

	ButtonComponent btnFecha600;

	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	
	
	GridFormComponent gf02;
	public GridComponentEnaho gridServDias;
	public GridComponentEnaho gridServHoras;
	public GridComponentEnaho gridServMomento;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	
	@FieldAnnotation(orderIndex = 1)
	public RadioGroupOtherField rg01;
	public Input1 in01;
	
	@FieldAnnotation(orderIndex = 2)
	public IntegerField txt01a;
	public Input1 in01a;
	
	@FieldAnnotation(orderIndex = 3)
	public RadioGroupOtherField rg021a;
	public Input1 in021a;
	
	@FieldAnnotation(orderIndex = 4)
	public RadioGroupOtherField rg022a;
	public Input1 in022a;
	
	@FieldAnnotation(orderIndex = 5)
	public RadioGroupOtherField rg023a;
	public Input1 in023a;
	
	@FieldAnnotation(orderIndex = 6)
	public RadioGroupOtherField rg024a;
	public Input1 in024a;
	
	@FieldAnnotation(orderIndex = 7)
	public RadioGroupOtherField rg025a;
	public Input1 in025a;
	
	@FieldAnnotation(orderIndex = 8)
	public RadioGroupOtherField rg026a;
	public Input1 in026a;
	
	@FieldAnnotation(orderIndex = 9)
	public RadioGroupOtherField rg027a;
	public Input1 in027a;
	
	@FieldAnnotation(orderIndex = 10)
	public RadioGroupOtherField rg03;
	public Input1 in03;
	
	@FieldAnnotation(orderIndex = 11)
	public RadioGroupOtherField rg04;
	public Input1 in04;
	
	@FieldAnnotation(orderIndex = 12)
	public RadioGroupOtherField rg05;
	public Input1 in05;
	
	public GrupoInputImpl g001;
	public LabelComponent lblP110;
	
	public Input1 inGrupo;
	public IntegerField txtGrupo;
	Formulario f;

	@Override
	public String getTitulo() {
		return super.getTitulo()+"EVALUACION DEL NIVEL DE CLORO";
	}
	
	@Override
	protected void buildFields() throws Exception {
		f = new Formulario(getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("COMPLETO", "1");				
				if (in01a.getValor()!=null && in01a.getValor().equals("24")){
					reg.agregar("AGUA311", null);
					reg.agregar("AGUA321", null);
					reg.agregar("AGUA331", null);
					reg.agregar("AGUA341", null);
					reg.agregar("AGUA351", null);
					reg.agregar("AGUA361", null);
					reg.agregar("AGUA371", null);
				}
				enaho01Service.guardarCapAgua(reg);
			}
		});
		
		spnInformante = new SpinnerField(getActivity()).size(altoComponente+20, 650);
		inInformante = new SpinnerFieldInput(spnInformante);
		f.agregar("CODPERSO", inInformante);

		g001 = new GrupoInputImpl(null);
		rg01 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);				
		in01 = new RadioGroupOtherFieldInput(rg01)
		.agregar("1", "Sí")
		.agregar("2", "No")		
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(valor.equals("1")) {
					in01a.setRelevancia(true);
					ViewUtil.aparecerTeclado(txt01a);
				}
				else in01a.setRelevancia(false);		
			}
		})
		;
		f.agregar("AGUA1",in01);
		g001.agregar(in01);
		
		txt01a = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in01a = new IntegerFieldInput(txt01a)
		.setLongitudMaxima(2)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(valor!=null && !valor.isEmpty() ) {
					Integer n01a = StringUtil.StringtoInt(valor);
				    if (n01a>24) getCuestionarioContext().mostrarMensaje("NO PUEDE INGRESAR UN VALOR MAYOR A 24");
				    if (n01a==24) {				    	
				    	inGrupo.setRelevancia(false);
				    	gf02.setRelevancia(false);
				    	in03.setRelevancia(true);
				    }
				    if (n01a>0 && n01a<24) {				    	
				    	inGrupo.setRelevancia(true);
				    	gf02.setRelevancia(true);
				    	in03.setRelevancia(true);
				    }
				}				
			}
		})
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				Integer n01a = StringUtil.StringtoInt(valor);
			    if (n01a==0) return "DEBE INGRESAR UN VALOR MAYOR A CERO";
				return null;
			}
		})
		;
		f.agregar("AGUA2",in01a);
		g001.agregar(in01a);
				
		gf02 = new GridFormComponent(this, altoComponente, 400, Agua02Dialog.class);
		gf02.setAnchoRadioGroup(200);
		
		rg021a = gf02.agregar("1", getResources().getString(R.string.agua_p3_1));
		rg022a = gf02.agregar("2", getResources().getString(R.string.agua_p3_2));
		rg023a = gf02.agregar("3", getResources().getString(R.string.agua_p3_3));
		rg024a = gf02.agregar("4", getResources().getString(R.string.agua_p3_4));
		rg025a = gf02.agregar("5", getResources().getString(R.string.agua_p3_5));
		rg026a = gf02.agregar("6", getResources().getString(R.string.agua_p3_6));
		rg027a = gf02.agregar("7", getResources().getString(R.string.agua_p3_7));
		gf02.setOnGuardar(new OnGuardarLimpiarPregunta() {			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {			
				return null;
			}			
			@Override
			public void onDespuesGuardar() throws Exception {				
			}			
			@Override
			public void onGuardar(Pregunta item) throws Exception {
			}			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());				
				reg.agregar("AGUA3"+item.getCodigo()+"1", "2");
				reg.agregar("AGUA3"+item.getCodigo()+"2", null);
				reg.agregar("AGUA3"+item.getCodigo()+"3", null);
				reg.agregar("AGUA3"+item.getCodigo()+"4", null);
				reg.agregar("AGUA3"+item.getCodigo()+"5", null);
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				enaho01Service.guardarCapAgua(reg);			
			}			
		});
		gf02.setRequerido(true);
		
		rg03 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in03 = new RadioGroupOtherFieldInput(rg03)
		.agregar("1", "Sí")
		.agregar("2", "No")
		;
		f.agregar("AGUA4",in03);
		//g001.agregar(in03);
		
		rg04 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in04 = new RadioGroupOtherFieldInput(rg04)
		.agregar("1", "El funcionario de la encuesta")
		.agregar("2", "El informante")
		;
		f.agregar("AGUA5",in04);
		
		rg05 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in05 = new RadioGroupOtherFieldInput(rg05)
		.agregar("1", "¿Grifo o caño?") 
		.agregar("2", "¿Cilindro de metal?")
		.agregar("3", "¿Balde o batea de plástico?")
		.agregar("4", "¿Tanque (sin filtro)?")
		.agregar("5", "¿Tanque (con filtro)?")
		.agregar("6", "¿Bidón, botella, etc.?")
		.agregarOtro("7","¿Otro?" ,new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "agua05", "1"); 
			}			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "agua05", "1", valor); 
			}
		})
		;
		f.agregar("AGUA6",in05);
		
		lblP110 = new LabelComponent(this.getActivity())
		.size(FragmentForm.WRAP_CONTENT, FragmentForm.MATCH_PARENT)
		.text("").textSize(18).centrar().negrita().colorFondo(R.color.amarillo);
		
		txtGrupo = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		inGrupo = new IntegerFieldInput(txtGrupo);
		
		f.setRequeridoInicial(true);		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.agua_titulo));
		LabelComponent lblSubTitulo = EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.agua_subtitulo);
		contenedor.addView(createQuestionSection(R.string.informante,spnInformante));
		contenedor.addView(lblSubTitulo);
		contenedor.addView(lblP110);
		LinearLayout ly1;
		contenedor.addView(ly1 = createQuestionSection(R.string.agua_p1,rg01));
		in01.setContenedor(new ContenedorGoneView(ly1));
		LinearLayout ly2;
		contenedor.addView(ly2 = createQuestionSection(R.string.agua_p2,txt01a));
		in01a.setContenedor(new ContenedorGoneView(ly2));
		LinearLayout ly3;
		contenedor.addView(ly3 = createQuestionSection(R.string.agua_p3,Gravity.CENTER_HORIZONTAL|Gravity.CENTER_VERTICAL,gf02.component()));		
		inGrupo.setContenedor(new ContenedorGoneView(ly3));
		LinearLayout ly4;
		contenedor.addView(ly4 = createQuestionSection(R.string.agua_p4,rg03));
		in03.setContenedor(new ContenedorGoneView(ly4));
		contenedor.addView(createQuestionSection(R.string.agua_p5,rg04));
		contenedor.addView(createQuestionSection(R.string.agua_p6,rg05));		
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		f.limpiar();
		hogar = this.getActivityParent().getHogar();
		String p110 =  enaho01Service.findCap100ValorByColumna(hogar, "P110");
		String p110Texto = "";
		switch (Integer.valueOf(p110)) {
			case 1:	p110Texto = "P110: "+p110+". Red pública, dentro de la vivienda"; break;
			case 2:	p110Texto = "P110: "+p110+". Red pública, fuera de la vivienda pero dentro del edificio"; break;
			case 3:	p110Texto = "P110: "+p110+". Pilón de uso público"; break;
			case 4:	p110Texto = "P110: "+p110+". Camión cisterna u otro similar"; break;
			case 5:	p110Texto = "P110: "+p110+". Pozo"; break;
			case 6:	p110Texto = "P110: "+p110+". Río, acequia, manantial o similar"; break;
			case 7:	p110Texto = "P110: "+p110+". Otra: "+enaho01Service.findDescripcionOtrosHogarById(hogar, "P110", "1"); break;
			default:break;
		}
		lblP110.setText(p110Texto);
		
		final CapAguaEntity e = enaho01Service.findCapAguaEntity(hogar);
		if (p110.matches("[4567]")) {
			in03.setRelevancia(false);
			g001.setRelevancia(false);
			inGrupo.setRelevancia(false);
			gf02.setRelevancia(false);
		} else {
			if (e!=null) {
				gf02.setValue(new OnSetValue() {			
					@Override
					public String getValue(Pregunta it) throws Exception {
						String codigo = it.getCodigo();
						if(codigo.equals("1")) return e.agua311;					
						if(codigo.equals("2")) return e.agua321;					
						if(codigo.equals("3")) return e.agua331;
						if(codigo.equals("4")) return e.agua341;					
						if(codigo.equals("5")) return e.agua351;
						if(codigo.equals("6")) return e.agua361;					
						if(codigo.equals("7")) return e.agua371;			
						return null;
					}			
					@Override
					public String getEspecifique(Pregunta it) throws Exception {				
						return null; 
					}
				});
			}
		}
		List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaSpinner(hogar);
		inInformante.setMostrarSoloEtiqueta();
		inInformante.limpiarItems();
		for(Cap200Entity c : lista) {
			inInformante.agregar(c.p201,c.getOrdenNombresApellidos());
		}		
		entityToFormulario(e, f);
		
	}
	

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return gf02.guardar() && f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf02.guardar() && f.guardar();
	}

	@Override
	public void abrirObservaciones() {
		//getActivityParent().abrirObservacionesEnaho01(hogar, "600", "1", this);
	}
	
	@Override
	public Integer getPaginaAnterior() throws Exception {
		return FragmentoEnaho.MARCO.ordinal();
	}
	
	@Override
	public Integer getPaginaSiguiente() throws Exception {
		return FragmentoEnaho.MARCO.ordinal();
	}
	*/
}