package gob.inei.enaho.fragment.enaho01a;

import java.sql.SQLException;

import org.json.JSONException;

import android.view.View;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.android.form.ContenedorGoneView;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInput;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorObject;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;

public class Cap500Fragment_005A_P529H 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_5A";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rg529H;
	Input1 in529H;
	
	@FieldAnnotation(orderIndex=2)
	public RadioGroupOtherField rg529I;
	Input1 in529I;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rg529J;
	Input1 in529J;	
	
		
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
		
	private Formulario f1;
	private Cap200Entity miembro;
	
//	private CAMPOENA01A_CAP_500 cap500;
//	private CAMPOENA01A_CAP_500A cap;
	
	ConglomeradoEntity conglomerado;
	int mes;
	public SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
	}
	
	@SuppressWarnings("unused")
	private boolean aplicar529h_529j() throws SQLException, JSONException {
		return !EnahoUtil.aplicarSubsistemaReentrevista(this.parent)
				&& EnahoUtil.aplicarCuestionarioCovid(this.parent,miembro)
				&& (Configuracion.nANHO<2022 ||(Configuracion.nANHO==2022 && mes<7))
				;
	}
	
	@Override
	protected void buildFields() throws Exception {
		miembro = getActivityParent().getMiembro();
		conglomerado = segmentacionService.findConglomeradoEntity(miembro.conglome);
		mes = Integer.parseInt(conglomerado.mes);
				
		f1 = new Formulario(this.getCuestionarioContext());
		f1.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {				
				if(EnahoUtil.aplicarCuestionarioCovid(getParent(),miembro)) {
					reg.iterar(new Command1<ValorObject>() {					
						@Override
						public void execute(ValorObject obj) throws Exception {
							enaho01AService.guardarOtrosPersona(miembro, obj.getColumna(), "0", obj.toString());
						}
					});
					
					//SALTO
//					String p529i = in529I.getValor();
//					if("4".equals(p529i)) {
//						enaho01AService.limpiar530_555(miembro);
//						getActivityParent().nextFragment(FragmentoEnaho.CAP500_13.ordinal());
//					}
				}
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		if(EnahoUtil.aplicarCuestionarioCovid(getActivity(), miembro)) {
			rg529H = new RadioGroupOtherField(getActivity()).orientation(ORIENTATION.HORIZONTAL);
			in529H = new RadioGroupOtherFieldInput(rg529H)
			.agregar("1", "SI")
			.agregar("2", "NO")
			.setOnCambioValorListener(new OnCambioValor1Listener() {			
				@Override
				public void onCambioValor(String valor) throws Exception {				
					boolean r = "1".equals(valor);
					in529I.setRelevancia(r);
					in529J.setRelevancia(r);
				}
			})
			;
			f1.agregar("P529H",in529H);
			
			rg529I = new RadioGroupOtherField(getActivity()).orientation(ORIENTATION.VERTICAL);
			in529I = new RadioGroupOtherFieldInput(rg529I)
			.agregar("1", "Más altos de lo habitual?")
			.agregar("2", "Lo mismo de siempre?")
			.agregar("3", "Menos de lo habitual?")
			.agregar("4", "NO TIENE GANANCIAS")
			.setOnCambioValorListener(new OnCambioValor1Listener() {			
				@Override
				public void onCambioValor(String valor) throws Exception {				
					in529J.setRelevancia(valor.equals("3") || valor.equals("4"));
				}
			})
			;
			f1.agregar("P529I",in529I);
			
			rg529J = new RadioGroupOtherField(getActivity()).orientation(ORIENTATION.VERTICAL);
			in529J = new RadioGroupOtherFieldInput(rg529J)
			.agregar("1", "Por cierre temporal de negocio propio, por aislamiento social obligatorio por coronavirus")
			.agregar("2", "Por disminución de clientes, por aislamiento social por coronavirus")
			.agregar("3", "Por reducción de horas de atención en su negocio, por toque de queda")
			.agregar("4", "No puede abastecer su negocio (comercio) por falta de transporte")
			.agregar("5", "Por salud (dio positivo a coronavirus)")
			.agregar("6", "Por salud (enfermedades comunes/otras enfermedades)")
			.agregar("7", "Por dedicar parte de su tiempo a cuidar a familiar con coronavirus")
			.agregarOtro("8", "Otra razón", new Input1Listener() {				
				@Override
				public String onSetValor() throws Exception {
					return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P529J", "1");
				}
				
				@Override
				public void onGuardar(String valor) throws Exception {
					enaho01AService.guardarOtrosPersona(miembro, "P529J", "1", valor);
				}
			})
			;
			f1.agregar("P529J",in529J);
		}
		
		
		f1.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {		
		if(EnahoUtil.aplicarCuestionarioCovid(getActivity(), miembro)) {
			View ly,ly1;
			
			contenedor.addView(ly1=EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p529H_tit1));			
			contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_500p529H,rg529H));
			in529H.setContenedor(new ContenedorGoneView(ly1,ly));
			
			contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_500p529I,rg529I));
			in529I.setContenedor(new ContenedorGoneView(ly));
			
			contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_500p529J,rg529J));
			in529J.setContenedor(new ContenedorGoneView(ly));
		}
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		miembro = getActivityParent().getMiembro();		
	
		if(aplicar529h_529j()) {
			return true;
		}
		else {
			if(adelantar) {
				getActivityParent().avanzar();
			}
			else {
				getActivityParent().retroceder();
			}
			return false;
		}
		
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();		
		
//		cap500 = enaho01AService.findCap500(getActivityParent().getHogar(), miembro.p201);
//		cap = enaho01AService.findCap500AEntity(miembro);
						
		if(EnahoUtil.aplicarCuestionarioCovid(getActivity(), miembro)) {
			
			f1.iterar(new Command1<GrupoInput>() {				
				@Override
				public void execute(GrupoInput obj) throws Exception {
					Input1 in = (Input1) obj;
					String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, in.getPregunta().getNombre(), "0");
					in.setValor(val);
				}
			});
			
		}
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f1.guardarSinValidar();
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return f1.guardar();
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
