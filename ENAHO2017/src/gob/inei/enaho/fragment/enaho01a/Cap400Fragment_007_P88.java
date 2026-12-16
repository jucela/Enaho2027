package gob.inei.enaho.fragment.enaho01a;


import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.Cap200AdicionalEntity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap400Fragment_007_P88 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "400_7";
	private RegistroImpl rlt;
	
	private Formulario f;
	private Cap200Entity miembro;
	
	@FieldAnnotation(orderIndex = 1)
	public CheckGroupOtherField cgLenguaEntrevista;
	public Input1 inLenguaEntrevista;

	//private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final HogarService hogarService = AppContext.getServices().getHogarService();

	@Override
	public String getTitulo() {
		return super.getTitulo()+" - FIN";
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
				reg.agregar("P201", miembro.p201);
				enaho01Service.guardarCap200Adicional(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});		
		
	
		
		cgLenguaEntrevista = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		inLenguaEntrevista = new CheckGroupOtherFieldInput(cgLenguaEntrevista)
		.agregar("1", "Castellano","P88_1")
		.agregar("2", "Quechua","P88_2")
		.agregar("3", "Aymara","P88_3")
		.agregarOtro("4", "Lengua Nativa","P88_4",new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P88", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P88", "1", valor);
			}
		})
		.agregarOtro("5", "Otro","P88_5",new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P88", "2");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P88", "2", valor);
			}
		})
		;		
		f.agregar(inLenguaEntrevista);
		
		f.setRequeridoInicial(true);
	}

	@Override
	protected void addComponents(LinearLayout contenedor) {
//		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(), R.string.campoena01a_fin_titulo ));
		contenedor.addView(createQuestionSection(R.string.campoena01a_p881, R.string.campoena01a_p882, cgLenguaEntrevista));
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			if(adelantar)
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_1.ordinal());
			else
				getActivityParent().retroceder();
			return false;
		}
//		miembro = getActivityParent().getMiembro();
//		Conglomerado conglome = segmentacionService.findConglomeradoById(miembro.conglome); 
//		Integer mes = Integer.valueOf(conglome.getMes().getCodigo());
//		Integer year = Configuracion.nANHO;	
//		if ((year == 2018 && mes >= 7) || year>=2019) {
//			return true;
//		} else {
//			getActivityParent().continuar();
//			return false;
////			return true;
//		}
		return true;
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		Cap200AdicionalEntity cap = enaho01Service.findCap200AdicionalEntity(miembro);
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
//		getActivityParent().abrirObservacionesEnaho01(getActivityParent().getHogar(), "100", "1", this);
	}
		
//	@Override
//	public Integer getPaginaAnterior() throws Exception {
//		return null;
//	}
	
//	@Override
//	public Integer getPaginaSiguiente() throws Exception {
//		return FragmentoEnaho.C01A_CARATULA.ordinal();
//	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}

}
