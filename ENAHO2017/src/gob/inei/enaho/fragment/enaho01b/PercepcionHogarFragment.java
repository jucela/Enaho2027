package gob.inei.enaho.fragment.enaho01b;

import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.GridFormComponentInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01BFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01B_B;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.widget.LinearLayout;

public class PercepcionHogarFragment 
	extends Enaho01BFragment {
	Formulario f;
	public Hogar hogar;	
	
	protected Cap200Entity miembro;	
	
	public RadioGroupOtherField rgP0032;
	Input1 inP0032;
	
	GridFormComponent gf024;
	GridFormComponentInput in024;
	
	GrupoInputImpl g020;
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
	
	@Override
	protected void buildFields() throws Exception {
		
		f = new Formulario(getCuestionarioContext());		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				//reg.agregar("COMPLETO", "1");
				
				enaho01BService.guardarCap1BC(reg);
			}
		});		
		
		// eliminar
		rgP0032 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_30p32_1,R.string.campoena01b_cap_30p32_2,R.string.campoena01b_cap_30p32_3,R.string.campoena01b_cap_30p32_4).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP0032 = new RadioGroupOtherFieldInput(rgP0032);
		g020.agregar(inP0032);
		f.agregar("P32", inP0032);
		
		gf024 = new GridFormComponent(this, altoComponente,550,null);
		gf024.setAnchoRadioGroup(270);
		in024 = new GridFormComponentInput(gf024);
		in024.agregar("1", R.string.campoena01b_cap_10p24_1,"P24_1");
		in024.agregar("2", R.string.campoena01b_cap_10p24_2,"P24_2");
		in024.agregar("3", R.string.campoena01b_cap_10p24_3,"P24_3");
		in024.agregar("4", R.string.campoena01b_cap_10p24_4,"P24_4");
		in024.agregar("5", R.string.campoena01b_cap_10p24_5,"P24_5");
		in024.agregar("6", R.string.campoena01b_cap_10p24_6,"P24_6");
		in024.agregar("7", R.string.campoena01b_cap_10p24_7,"P24_7");
		in024.agregar("8", R.string.campoena01b_cap_10p24_8,"P24_8");		
		
		in024.agregarOtro("9", R.string.campoena01b_cap_10p24_9,"P22_9",new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P24", "9");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P24", "9", valor);
			}
		});
		
		in024.agregarOtro("10", R.string.campoena01b_cap_10p24_10,"P22_10",new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P24", "10");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P24", "10", valor);
			}
		});
		gf024.setRequerido(true);
		f.agregar(in024);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(this.getActivity(),R.string.campoena01b_acceso));		
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_30p32,Gravity.LEFT|Gravity.CENTER_VERTICAL, rgP0032));		
		
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		hogar = this.getActivityParent().getHogar();
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,hogar)) {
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
		hogar = this.getActivityParent().getHogar();
		
		CAMPOENA01B_B e = enaho01BService.findCap01BBEntity(hogar);
		if (e==null) e = new CAMPOENA01B_B();	
		/*
		if (e==null || e.NoTieneFechaCap1B()) {
			Calendar fecha = Calendar.getInstance();
			e.año=String.valueOf(fecha.get(Calendar.YEAR));
			e.mes=String.valueOf(fecha.get(Calendar.MONTH)+1);
			e.dia=String.valueOf(fecha.get(Calendar.DAY_OF_MONTH));			
		}
		*/		
		entityToFormulario(e, f);
		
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
	public String getTitulo() {
		return super.getTitulo()+" - ACCESO A LA JUSTICIA";
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01B(miembro, "01B", "03", this);
	}


	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}

}
