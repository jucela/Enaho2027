package gob.inei.enaho.fragment.enaho01b;


import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01BFragment;
import gob.inei.enaho.fragment.enaho01b.dialog.P2BDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01B_A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;

import java.util.List;

import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

@Deprecated
public class GobernabilidadCorrupcionFragment 
extends Enaho01BFragment {
	
	Formulario f;	
	public Hogar hogar;
	protected Cap200Entity miembro;	
	
	
	GridFormComponent gf02;
	
	public LinearLayout ly22;
		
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
				reg.agregar("COMPLETO","1");
				enaho01BService.guardarCap1BA(reg);
			}
		});
				
		gf02 = new GridFormComponent(this, altoComponente, 550, P2BDialog.class);
		gf02.setAnchoRadioGroup(200);
		gf02.agregarTitulo("INSTITUCIONES:");
		gf02.agregarTitulo("A. TRÁMITES EN:").alinearIzquierda();
		gf02.agregar("1", getResources().getString(R.string.campoena01b_cap_10p2b_1));
		gf02.agregar("2", getResources().getString(R.string.campoena01b_cap_10p2b_2));
		gf02.agregar("3", getResources().getString(R.string.campoena01b_cap_10p2b_3));
		gf02.agregar("4", getResources().getString(R.string.campoena01b_cap_10p2b_4));
		gf02.agregar("5", getResources().getString(R.string.campoena01b_cap_10p2b_5));
		gf02.agregar("6", getResources().getString(R.string.campoena01b_cap_10p2b_6));
		gf02.agregar("7", getResources().getString(R.string.campoena01b_cap_10p2b_7));
		gf02.agregarTitulo("B. SOLICITUDES EN:").alinearIzquierda();
		gf02.agregar("8", getResources().getString(R.string.campoena01b_cap_10p2b_8));
		gf02.agregar("9", getResources().getString(R.string.campoena01b_cap_10p2b_9));
		gf02.agregar("10", getResources().getString(R.string.campoena01b_cap_10p2b_10));
		gf02.agregar("11", getResources().getString(R.string.campoena01b_cap_10p2b_11));
		gf02.agregar("12", getResources().getString(R.string.campoena01b_cap_10p2b_12));
		gf02.agregar("13", getResources().getString(R.string.campoena01b_cap_10p2b_13));
		gf02.agregar("14", getResources().getString(R.string.campoena01b_cap_10p2b_14));
		gf02.agregarTitulo("C. ATENCIONES EN:").alinearIzquierda();
		gf02.agregar("15", getResources().getString(R.string.campoena01b_cap_10p2b_15));
		gf02.agregar("16", getResources().getString(R.string.campoena01b_cap_10p2b_16));
		gf02.agregarEspecifique("17", getResources().getString(R.string.campoena01b_cap_10p2b_17));
		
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
				if(item.isEspecifique()) {
					enaho01BService.guardarOtrosHogar(hogar, "P2B17", "1", item.getEspecifique());
				}
			}			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P2B"+item.getCodigo(), "2");
				reg.agregar("P2C"+item.getCodigo(), null);				
				reg.agregar("P2D"+item.getCodigo(), null);
				reg.agregar("P2E"+item.getCodigo(), null);
				reg.agregar("P2F"+item.getCodigo(), null);				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");	
				enaho01BService.guardarCap1BA(reg);
			}			

		});
		gf02.setRequerido(true);
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(this.getActivity(), R.string.campoena01b_cap_10p2b_sub));
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.campoena01b_cap_10p2b_hint));
		contenedor.addView(ly22 = createQuestionSection(R.string.campoena01b_cap_10p2b, gf02.component()));
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		miembro = getActivityParent().getMiembro();
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,miembro)) {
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
		miembro = getActivityParent().getMiembro();
		final CAMPOENA01B_A e = enaho01BService.findCap01BAEntity(hogar);
		entityToFormulario(e, f);
		
		gf02.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {
				String codigo = it.getCodigo();
				if(codigo.equals("1")) return e.p2b1;
				if(codigo.equals("2")) return e.p2b2;					
				if(codigo.equals("3")) return e.p2b3;					
				if(codigo.equals("4")) return e.p2b4;
				if(codigo.equals("5")) return e.p2b5;					
				if(codigo.equals("6")) return e.p2b6;
				if(codigo.equals("7")) return e.p2b7;					
				if(codigo.equals("8")) return e.p2b8;
				if(codigo.equals("9")) return e.p2b9;
				if(codigo.equals("10")) return e.p2b10;
				if(codigo.equals("11")) return e.p2b11;
				if(codigo.equals("12")) return e.p2b12;					
				if(codigo.equals("13")) return e.p2b13;					
				if(codigo.equals("14")) return e.p2b14;
				if(codigo.equals("15")) return e.p2b15;					
				if(codigo.equals("16")) return e.p2b16;
				if(codigo.equals("17")) return e.p2b17;
				return null;
			}
			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {				
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P2B17", "1"); 
			}
		});
		
	}
	
	

	@Override
	public boolean grabarOrThrow() throws Exception {
		return gf02.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf02.guardarSinValidar();
	}

	@Override
	public String getTitulo() {
		return super.getTitulo()+" - GOBERNABILIDAD";	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01B(miembro, "01B", "01", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}	
	
}

