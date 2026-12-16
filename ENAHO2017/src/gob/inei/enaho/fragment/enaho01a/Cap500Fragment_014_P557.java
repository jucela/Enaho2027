package gob.inei.enaho.fragment.enaho01a;


import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import org.json.JSONException;

import android.widget.LinearLayout;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P557Dialog;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500B;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInput;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorObject;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;

public class Cap500Fragment_014_P557 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_14";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí

	private GridFormComponent gridP557;
	
	public IntegerField txt557;
	Input1 in557;
	public CheckBoxField cb557nr;
	CheckBoxFieldInput in557nr;
		
	//private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Formulario f1;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500B cap;

	private LinearLayout ly557;
	private LinearLayout ly557_reducido;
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
				reg.agregar("COMPLETO", "1");
				enaho01AService.guardarCap500B(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		f1 = new Formulario(this.getCuestionarioContext());
		f1.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				
				if(reducir557()) {
					reg.iterar(new Command1<ValorObject>() {					
						@Override
						public void execute(ValorObject obj) throws Exception {
							enaho01AService.guardarOtrosPersona(miembro, obj.getColumna(), "0", obj.toString());
						}
					});		
				}
			}
		});
			
		// TODO Inicializar componentes aquí
		
		gridP557 = new GridFormComponent(this, altoComponente, 800,  P557Dialog.class);
		gridP557.agregar("1", R.string.campoena01a_cap_500p557_1);
		gridP557.agregar("2", R.string.campoena01a_cap_500p557_2);
		gridP557.agregar("3", R.string.campoena01a_cap_500p557_3);
		gridP557.agregar("4", R.string.campoena01a_cap_500p557_4);
		gridP557.agregar("5", R.string.campoena01a_cap_500p557_5);
		gridP557.agregar("6", R.string.campoena01a_cap_500p557_6);
		gridP557.agregar("7", R.string.campoena01a_cap_500p557_7);
		gridP557.agregarEspecifique("8", R.string.campoena01a_cap_500p557_8);
		gridP557.setRequerido(true);
		
		gridP557.setOnGuardar(new OnGuardarPregunta() {			
			@Override
			public void onGuardar(Pregunta pregunta, boolean limpiar) throws Exception {
				
				String valor = pregunta.getRespuesta().getValor();
				
				f.agregar("P557"+pregunta.getCodigo()+"A", valor);
				
				String especifique = pregunta.getEspecifique();
				
				if(limpiar) {
					RegistroImpl reg = new RegistroImpl();
					reg.agregar("CONGLOME", miembro.conglome);
					reg.agregar("VIVIENDA", miembro.vivienda);
					reg.agregar("HOGAR", miembro.hogar);
					reg.agregar("CODPERSO", miembro.p201);
					reg.agregar("P557"+pregunta.getCodigo()+"B", (String) null);
					reg.agregar("P557"+pregunta.getCodigo()+"C", (String) null);
					enaho01AService.guardarCap500B(reg);
					especifique = null;
				}
				
				if(pregunta.isEspecifique()) {
					enaho01AService.guardarOtrosPersona(miembro, "P557", pregunta.getCodigo(), especifique);
				}
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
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
		
		if(reducir557()) {
			txt557 = new IntegerField(getActivity()).size(altoComponente, 200);
			txt557.setHint("TOTAL");
			in557 = new IntegerFieldInput(txt557)
			.setOmitible(true, Input.MISSING_6)
			.setLongitudMaxima(6)
			;
			f1.agregar("P557",in557);
			
			cb557nr = new CheckBoxField(this.getActivity(), R.string.campoena01a_cap_500p557_nr, "1:0").size(altoComponente, -1);
			in557nr = new CheckBoxFieldInput(cb557nr);		
			in557nr		
			.setOnCambioValorListener(new OnCambioValor1Listener() {			
				@Override
				public void onCambioValor(String valor) throws Exception {
					in557.setRelevancia(!in557nr.isChecked());
				}
			})
			;
			f1.agregar("P557NR",in557nr);
		}
				
		f.setRequeridoInicial(true);
		f1.setRequeridoInicial(true);
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p557_tit));
		contenedor.addView(ly557 = createQuestionSection(R.string.campoena01a_cap_500p557, gridP557.component()));
		gridP557.setContenedor(ly557);		
		
		if(reducir557()) {
			contenedor.addView(ly557_reducido=createQuestionSection(R.string.campoena01a_cap_500p557_reducido,txt557,cb557nr));
		}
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
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();		
		
		//Date fecha = hogarService.getFechaEntrevista(miembro);
		Date fecha = enaho01AService.findFecha500(miembro);
		Periodo p = DateUtil.getUltimosMeses(12, fecha) ;
		
		replaceText(ly557, Util.getListHashMap("$",p.getInicioFinStringNombreMes_Anho()));
		
		cap = enaho01AService.findCap500BEntity(miembro);
		entityToFormulario(cap, f);
		
		gridP557.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {
				return cap.getValorString("P557"+it.getCodigo()+"A");
			}
			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P557", it.getCodigo());
			}
		});
	
	
		if(reducir557()) {
			replaceText(ly557_reducido, Util.getListHashMap("$",p.getInicioFinStringNombreMes_Anho()));
			
			gridP557.setRelevanciaFija(false);
			
			f1.iterar(new Command1<GrupoInput>() {				
				@Override
				public void execute(GrupoInput obj) throws Exception {
					Input1 in = (Input1) obj;
					String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, in.getPregunta().getNombre(), "0");
					in.setValor(val);
				}
			});
		}
		else {
			f1.setRelevancia(false);
		}
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return gridP557.guardar() && f.guardar() && f1.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gridP557.guardarSinValidar() && f.guardarSinValidar() && f1.guardarSinValidar();
	}
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}

	private boolean reducir557() throws SQLException, JSONException {
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(getActivity(),miembro);
		return t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL || t==TipoCuestionario.COVID19_REDUCIDO_AGO;
	}
	
}
