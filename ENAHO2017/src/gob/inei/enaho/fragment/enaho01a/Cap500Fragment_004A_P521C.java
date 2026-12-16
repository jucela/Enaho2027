package gob.inei.enaho.fragment.enaho01a;

import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.android.form.ContenedorGoneView;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap500Fragment_004A_P521C 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_4A";
	private RegistroImpl rlt;
	// TODO Agregar declaración de componentes aquí

	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rg521C;
	Input1 in521C;
	
	@FieldAnnotation(orderIndex=2)
	public RadioGroupOtherField rg521D;
	Input1 in521D;
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
		
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500 cap;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
	}
	
	@Override
	protected void buildFields() throws Exception {
		miembro = getActivityParent().getMiembro();
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				reg.agregar("COMPLETO", "1");//ultimo fragmento de Cap500
				
				enaho01AService.guardarCap500(reg,true);
				hogarService.guadarLogTiempo(rlt);
			}
		});
							
		// TODO Inicializar componentes aquí
		
		rg521C = new RadioGroupOtherField(getActivity(),R.string.si,R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);		
		in521C = new RadioGroupOtherFieldInput(rg521C)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				String c521c = valor;
				in521D.setRelevancia(c521c.equals("1"));
			}
		})
		;
		f.agregar("P521C",in521C);
		
		///////////////////////////////////////
		rg521D = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p521d_1,R.string.campoena01a_cap_500p521d_2,R.string.campoena01a_cap_500p521d_3,R.string.campoena01a_cap_500p521d_4,R.string.campoena01a_cap_500p521d_5,R.string.campoena01a_cap_500p521d_6).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);		
		in521D = new RadioGroupOtherFieldInput(rg521D)
		.agregarOtro("6", new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P521D", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P521D", "1", valor);
			}
		})
		;
		f.agregar("P521D",in521D);		
		f.setRequeridoInicial(true);
					
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));
		View ly1,ly2;
		contenedor.addView(ly1=EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p521c_tit));		
		contenedor.addView(ly2=createQuestionSection(R.string.campoena01a_cap_500p521c,Gravity.START, rg521C ));
		in521C.setContenedor(new ContenedorGoneView(ly1,ly2));
		
		LinearLayout ly;
		contenedor.addView(ly = createQuestionSection(R.string.campoena01a_cap_500p521d,Gravity.START, rg521D ));
		in521D.setContenedor(new ContenedorGoneView(ly));
						
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		miembro = getActivityParent().getMiembro();
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,miembro)
			|| EnahoUtil.aplicarSubsistemaReentrevista(this.parent)	
				) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
		
		return super.preCargarDatos(adelantar);
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		cap = enaho01AService.findCap500Entity(miembro);
		entityToFormulario(cap, f);
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			in521C.setRelevanciaFija(false);
			in521D.setRelevanciaFija(false);
		}		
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

}
