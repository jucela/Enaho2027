package gob.inei.enaho.fragment.enaho01a;


import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P560Dialog;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500E;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;

import java.util.List;

import util.form.respuesta.RegistroImpl;
import android.widget.LinearLayout;

public class Cap500Fragment_020_P560 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_20";
	private RegistroImpl rlt;
	
	GridFormComponent gf560;
	LinearLayout ly560;
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	HogarService hogarService = AppContext.getServices().getHogarService();
	
	//private Formulario f;
	private Cap200Entity miembro;
//	private CAMPOENA01A_CAP_500E cap;
	
	LinearLayout ly560f;
	protected Item item;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
	}
	
	@Override
	protected void buildFields() throws Exception {
		
		/*
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				return;
			}
		});
		*/
			
		gf560 = new GridFormComponent(this, altoComponente+10, 800, P560Dialog.class);
		gf560.setMostrarSoloEtiqueta();
		LabelComponent lbltitulo = gf560.agregarTitulo("1. TRANSPORTE PÚBLICO URBANO E INTERURBANO?");
		lbltitulo.setBackgroundColor(getResources().getColor(R.color.griscabece));
		lbltitulo.alinearIzquierda();
		gf560.agregar("1", "1.1. Mototaxi");
		gf560.agregar("2", "1.2. Microbus");
		gf560.agregar("3", "1.3. Ómnibus");
		gf560.agregar("4", "1.4. Camioneta Rural (combi, custer)");		
		gf560.agregar("5", "1.5. Colectivo");		
		gf560.agregar("6", "1.6. Taxi");
		gf560.agregar("11", "1.8. Tren Eléctrico");
		gf560.agregarEspecifique("7","1.7. Otro");
		gf560.agregar("8", "2. TELEFONO PÚBLICO O FIJO usando tarjetas telefónicas (147, Hola Perú, AT&T. etc)");		
		gf560.agregar("9", "3. TELÉFONO PÚBLICO usando monedas (monedero, locutorio, alquiler de celular, etc.)");		
		gf560.agregar("10", "4. RADIOCOMUNICACIÓN");		
		
		gf560.setRequerido(true);
		gf560.setOmitible(false);
		
		gf560.setOnGuardar(new OnGuardarPregunta() {			
			@Override
			public void onGuardar(Pregunta pregunta, boolean limpiar) throws Exception {
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("P560N", pregunta.getCodigo());
				reg.agregar("P560", pregunta.getRespuesta().getValor());
				reg.agregar("COMPLETO", "1");
									
				String especifique = pregunta.getEspecifique();
				
				if(limpiar) {
					
					reg.agregar("P560A1", null);
					reg.agregar("P560A", null);
					reg.agregar("P560C", null);
					reg.agregar("P560D", null);
					reg.agregar("P560E", null);
					reg.agregar("P560F1", null);
					reg.agregar("P560F2", null);
					
					especifique = null;
				}
				
				if(pregunta.isEspecifique()) {
					enaho01AService.guardarOtrosPersona(miembro, "P560", pregunta.getCodigo(), especifique);
				}
				
				enaho01AService.guardarCap500E(reg);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				hogarService.guadarLogTiempo(rlt);
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				return null;
			}

			@Override
			public void onEliminarOtroDinamico(Pregunta pregunta)
					throws Exception {
				// TODO Auto-generated method stub
				
			}

		});
				
		//f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(),R.string.campoena01a_cap_500p560_tit));
		contenedor.addView(ly560 = createQuestionSection(R.string.campoena01a_cap_500p560_1, gf560.component()));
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
		return super.preCargarDatos(adelantar);
	}
	
	@Override
	public void cargarDatosOrThrow( ) throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();		
		gf560.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {
				CAMPOENA01A_CAP_500E c = enaho01AService.findCap500EEntity(miembro, it.getCodigo());
				return c!=null ? c.p560: null;
			}			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P560", it.getCodigo());
			}
		});
		
		CAMPOENA01A_CAP_500 cap = enaho01AService.findCap500Entity(miembro);	
		
//		Date hoy = new Date();				
//		String fecha500 = DateUtil.DateToString(hoy, CAMPOENA01A_CAP_500.PATRON_FECHA_CAP500);
				
//		Periodo p = DateUtil.getUltimasSemanas_SabadoMediodia(1, hoy);
//		
//		String fec[];
//		fec = p.getInicioString().split("/");
//		
//		
//		fec = p.getFinString().split("/");

		if(cap==null)
			cap = new CAMPOENA01A_CAP_500();
		
	
		replaceText(ly560, Util.getListHashMap("$",cap.getInicioPeriodoReferencia(),"#",cap.getFinPeriodoReferencia()));
		//entityToFormulario(cap, f);
		
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return gf560.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf560.guardarSinValidar();
	}
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}

	//Si se activa esto, la transicion de 560 a C01A_FIN no activa cargarDatos()
//	@Override
//	public Integer getPaginaSiguiente() throws Exception {
//		return FragmentoEnaho.C01A_FIN.ordinal();
//	}
	
	
}
