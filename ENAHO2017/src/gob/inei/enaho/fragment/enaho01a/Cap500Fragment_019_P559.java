package gob.inei.enaho.fragment.enaho01a;


import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.EspecifiqueDinamicoListener;
import gob.inei.dnce.listeners.GridFormComponentListener;
import gob.inei.dnce.listeners.OnGuardarPregunta;
import gob.inei.dnce.listeners.OnMostrarCodigo;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.util.EspecifiqueDinamico;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.dnce.util.RespuestaRadioGroup;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P559Dialog;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500C;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.List;

import util.Booleano;
import util.BooleanoListener;
import util.StringUtil;
import util.form.respuesta.RegistroImpl;
import android.view.View;
import android.widget.LinearLayout;

public class Cap500Fragment_019_P559 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_19";
	private RegistroImpl rlt;
	
	GridFormComponent gf559;
	private LinearLayout ly559;
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	HogarService hogarService = AppContext.getServices().getHogarService();
		
	//private Formulario f;
	private Cap200Entity miembro;
//	private CAMPOENA01A_CAP_500C cap;
	
//	LinearLayout ly559f;
	protected Item item;
		
	Booleano agregarOtros = new Booleano(); 
	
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
		
		gf559 = new GridFormComponent(this, altoComponente, 550, P559Dialog.class);
		//gf559.setMostrarSoloEtiqueta();
//		gf559.agregar("1", R.string.campoena01a_cap_500p559_1, new OpcionesGridForm().setClaseDialogo(P559ItemsDialog.class));
//		gf559.agregar("2", R.string.campoena01a_cap_500p559_2, new OpcionesGridForm().setClaseDialogo(P559ItemsDialog.class));
//		gf559.agregar("3", R.string.campoena01a_cap_500p559_3, new OpcionesGridForm().setClaseDialogo(P559ItemsDialog.class));		
		gf559.agregar("1", R.string.campoena01a_cap_500p559_1);
		gf559.agregar("2", R.string.campoena01a_cap_500p559_2);
		gf559.agregar("3", R.string.campoena01a_cap_500p559_3);
		gf559.agregar("4", R.string.campoena01a_cap_500p559_4,new OpcionesGridForm().setMostrarDialogo(false));
		
		gf559.setListener(new GridFormComponentListener() {			
			
			@Override
			public void onTodosNo() throws Exception {
				
			}
			
			@Override
			public void onCambioValor(String codigo, String subcodigo, boolean si) throws Exception {
//				System.out.println("V="+codigo+" si="+si);	
				if(codigo.equals("4") && si) {						
					if(isCargaInicial()) {

					}
					else {
						if(!agregarOtros.getValor())
							if(gf559.getOnClickAgregarOtros()!=null) {			
								agregarOtros.setValor(true);
								gf559.getOnClickAgregarOtros().onClick(null);								
							}
					}
					
				}
			}
		});
		
		agregarOtros.setListener(new BooleanoListener() {			
			@Override
			public void onCambioValor(boolean valor) {
				if(gf559.getLyAgregarOtros()!=null) {
					if(valor)
						gf559.getLyAgregarOtros().setVisibility(View.VISIBLE);
					else
						gf559.getLyAgregarOtros().setVisibility(View.GONE);
				}
			}
		});
				
		gf559.setRequerido(true);
		gf559.setOmitible(false);
		
		final int N = CAMPOENA01A_CAP_500C.P509N_PRIMER_OTRO;
		gf559.setOnMostrarCodigo(new OnMostrarCodigo() {		
			@Override
			public String getCodigo(String codigo, String subcodigo) {
				int n = Integer.parseInt(codigo);
				if(n>=N) {					
					return "4."+(n-N+1);
				}
				return codigo;
			}
		});
						
		//gf559.agregarEspecifique(new EspecifiqueDinamico(TipoOpciones.DIALOG, null, new EspecifiqueDinamicoListener() {
		int n = gf559.agregarEspecifique(new EspecifiqueDinamico(new EspecifiqueDinamicoListener() {
			@Override
			public String onGenerarCodigo(int nFila, String codigoAnterior) {
				return nFila+"";
			}

			@Override
			public List<CAMPOENA01A_CAP_500C> onGetItemsIniciales(Pregunta itemPadre) throws SQLException {
				List<CAMPOENA01A_CAP_500C> lista = enaho01AService.findCap500CEntity(getActivityParent().getMiembro(), true); 
				return lista;
			}

			@Override
			public void onRespuestaRadioGroupCreado(RespuestaRadioGroup r) {
				// TODO Auto-generated method stub
				
			}
		}).setAceptarComasEnDescripcion(true));
		
		agregarOtros.setValor(n>0);
							
				
		gf559.setOnGuardar(new OnGuardarPregunta() {			
			@Override
			public void onGuardar(Pregunta pregunta, boolean limpiar) throws Exception {
				int n = StringUtil.StringtoInt(pregunta.getCodigo());
				boolean limpiarOtros = n>=CAMPOENA01A_CAP_500C.P509N_PRIMER_OTRO && gf559.getValor("4").equals("2");
				
				if(limpiarOtros) {
					enaho01AService.eliminarCap500C_Otros(miembro,pregunta.getCodigo());
				}
				else {
					RegistroImpl reg = new RegistroImpl();
					reg.agregar("CONGLOME", miembro.conglome);
					reg.agregar("VIVIENDA", miembro.vivienda);
					reg.agregar("HOGAR", miembro.hogar);
					reg.agregar("CODPERSO", miembro.p201);
					reg.agregar("P559N", pregunta.getCodigo());
					reg.agregar("P559", pregunta.getRespuesta().getValor());
					reg.agregar("COMPLETO", "1");
										
					String especifique = pregunta.getEspecifique();
					
					if(limpiar) {						
						reg.agregar("P559A", null);
						reg.agregar("P559B", null);
						reg.agregar("P559C", null);
						reg.agregar("P559D", null);
						reg.agregar("P559E", null);
						reg.agregar("P559F1", null);
						reg.agregar("P559F2", null);
						
						especifique = null;
					}
					
					if(pregunta.isEspecifique()) {
						enaho01AService.guardarOtrosPersona(miembro, "P559", pregunta.getCodigo(), especifique);
					}
					enaho01AService.guardarCap500C(reg);
				}
				
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				enaho01AService.corregirP500C_Otros(miembro);
				hogarService.guadarLogTiempo(rlt);
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				return null;
			}

			@Override
			public void onEliminarOtroDinamico(Pregunta pregunta)
					throws Exception {				
				enaho01AService.eliminarCap500C_Otros(miembro,pregunta.getCodigo());
			}

		});				
		//f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(),R.string.campoena01a_cap_500p559_tit));
		contenedor.addView(ly559 = createQuestionSection(R.string.campoena01a_cap_500p559, gf559.component()));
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
								
		gf559.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {				
				CAMPOENA01A_CAP_500C c = enaho01AService.findCap500CEntity(miembro, it.getCodigo());
				return c!=null ? c.p559: null;
			}			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P559", it.getCodigo());
			}
		});
		
		CAMPOENA01A_CAP_500 cap = enaho01AService.findCap500Entity(miembro);	
		if(cap==null)
			cap = new CAMPOENA01A_CAP_500();
	
		replaceText(ly559, Util.getListHashMap("$",cap.getInicioPeriodoReferencia(),"#",cap.getFinPeriodoReferencia()));
			
		//entityToFormulario(cap, f);		
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return gf559.guardar(); //&& f.guardar() ;
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf559.guardarSinValidar();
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
