package gob.inei.enaho.fragment.enaho01;

import android.widget.LinearLayout;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap612AEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap612IFragment 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "612I";
	private RegistroImpl rlt;

	GridFormComponent gf612I;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	
	Formulario f;
	
	public RadioGroupOtherField rg612I11;
	//Input1 in612I11;
	
	public IntegerField txt612I12;
	//Input1 in612I12;
	
	public RadioGroupOtherField rg612I21;
	//Input1 in612I21;
	
	public IntegerField txt612I22;
	//Input1 in612I22;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 612-I";
	}
	
	@Override
	protected void buildFields() throws Exception {		
		f = new Formulario(this.getCuestionarioContext());
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("COMPLETO", "1");
				enaho01Service.guardarCap612I(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		gf612I = new GridFormComponent(this, altoComponente, 350, null, false, 1);		
		agregar("P612I11",rg612I11,"P612I12",txt612I12,"1", "Bienes Raíces (vivienda, terrenos, propiedad rural, etc.)?");
		agregar("P612I21",rg612I21,"P612I22",txt612I22,"2", "Equipos del Hogar (auto, tv, cocina, etc.)?");
		
		gf612I.setRequerido(true);
		gf612I.setOmitible(false);
	
		f.setRequeridoInicial(true);
	}
	
	private void agregar(String nombre1, RadioGroupOtherField rg, String nombre2, IntegerField txt, String valor, String etiqueta) throws Exception {
		rg = gf612I.agregar(valor, etiqueta);	
				
		txt = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		txt.setHint("Valor S/.");
		txt.maxLength(6);
		gf612I.addComponent(txt);
		
		final Input1 inTXT = new IntegerFieldInput(txt)
		.setEtiquetaCorta(etiqueta)
		.setOmitible(true, Input1.MISSING_6)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int n = Integer.parseInt(valor);				
				if(!(n>0))
					return "Debe ingresar un monto mayor que cero";				
				return null;
			}
		})
		;
		
		Input1 inRG = new RadioGroupOtherFieldInput(rg)		
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//PREGUNTA: P612_I
				inTXT.setRelevancia(valor.equals("1"));
			}
		})
		.setEtiquetaCorta(etiqueta)
		//.setOmitible(true,"9")
		.setPreguntarSiOmitir(false)
		;
		
		f.agregar(nombre1,inRG);
		f.agregar(nombre2,inTXT);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.c612i, gf612I.component() ));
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
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();		
		Cap612AEntity e = enaho01Service.findCap612IByHogar(hogar);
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
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "612I", "1", this);
	}
	
	
}
