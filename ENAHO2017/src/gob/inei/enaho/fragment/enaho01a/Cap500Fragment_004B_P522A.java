package gob.inei.enaho.fragment.enaho01a;

import java.sql.SQLException;

import org.json.JSONException;

import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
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
import gob.inei.enaho2027.activity.FragmentoEnaho;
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

public class Cap500Fragment_004B_P522A 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_4B";
	private RegistroImpl rlt;
	
	public RadioGroupOtherField rg522A;
	Input1 in522A;
	
	public RadioGroupOtherField rg522B;
	Input1 in522B;
	
	public RadioGroupOtherField rg522C;
	Input1 in522C;
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();

	private Formulario f1;
	private Cap200Entity miembro;
//	private CAMPOENA01A_CAP_500 cap;
	
	ConglomeradoEntity conglomerado;
	int mes;
	public SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
	}
	
	@SuppressWarnings("unused")
	private boolean aplicar522a_522c() throws SQLException, JSONException {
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
					
					String p522c = in522C.getValor();
					
					if("6".equals(p522c)) {
						enaho01AService.limpiar523_536(miembro);
						getActivityParent().nextFragment(FragmentoEnaho.CAP500_F.ordinal());
					}
					
				}
				hogarService.guadarLogTiempo(rlt);
			}
		});
						
		
		rg522A = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT);		
		in522A = new RadioGroupOtherFieldInput(rg522A)
		.agregar("1", "De manera presencial, en su centro de trabajo, todos los días laborales, como de costumbre?")
		.agregar("2", "De manera presencial, en su centro de trabajo, solo algunos días laborales?")
		.agregar("3", "Desde su domicilio, realizando trabajo remoto (usando una computadora, laptop, etc.)?")
		.agregar("4", "Por teletrabajo?")
		.agregar("5", "Estaba de vacaciones, licencia, descanso médico, etc.?")
		.agregarOtro("6", "Otra modalidad?", new Input1Listener() {
			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P522A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P522A", "1", valor);
			}
		})
		.agregar("7", "NO HA PODIDO REALIZAR NINGUNA LABOR?")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				in522B.setRelevancia(valor.equals("7"));
			}
		})
		;
		f1.agregar("P522A",in522A);
		
		
		rg522B = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);		
		in522B = new RadioGroupOtherFieldInput(rg522B)
		.agregar("1", "Su centro de trabajo está cerrado por estado de emergencia.")
		.agregar("2", "Porque en su casa no dispone de equipos para realizar su trabajo")
		.agregarOtro("3", "Otra razón", new Input1Listener() {
			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P522B", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P522B", "1", valor);
			}
		})
		;
		f1.agregar("P522B",in522B);
		
		
		rg522C = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT);		
		in522C = new RadioGroupOtherFieldInput(rg522C)
		.agregar("1", "¿Pago mensual completo?")
		.agregar("2", "¿Pago parcial?")
		.agregar("3", "¿Aún no le pagan, pero le van a pagar?")
		.agregar("4", "¿No sabe si le van a pagar?")
		.agregarOtro("5", "¿Otro?", new Input1Listener() {
			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P522C", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P522C", "1", valor);
			}
		})
		.agregar("6", "NO RECIBIÓ PAGO")
		;
		f1.agregar("P522C",in522C);
		
		f1.setRequeridoInicial(true);		
		
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));
		View ly1,ly2;					
		
		contenedor.addView(ly1=EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p522a_tit));
		contenedor.addView(ly2 = createQuestionSection(R.string.campoena01a_cap_500p522a,Gravity.START, rg522A ));
		in522A.setContenedor(new ContenedorGoneView(ly1,ly2));
		
		contenedor.addView(ly1 = createQuestionSection(R.string.campoena01a_cap_500p522b,Gravity.START, rg522B ));
		in522B.setContenedor(new ContenedorGoneView(ly1));
		
		contenedor.addView(ly1 = createQuestionSection(R.string.campoena01a_cap_500p522c,Gravity.START, rg522C ));
		in522C.setContenedor(new ContenedorGoneView(ly1));
		
		
		f1.iterar(new Command1<GrupoInput>() {				
			@Override
			public void execute(GrupoInput obj) throws Exception {
				Input1 in = (Input1) obj;
				String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, in.getPregunta().getNombre(), "0");
				in.setValor(val);
			}
		});		
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {				
		miembro = getActivityParent().getMiembro();
		
		if(aplicar522a_522c()) {
			return super.preCargarDatos(adelantar);
		}
		else {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}		
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
//		cap = enaho01AService.findCap500Entity(miembro);						
	}
	
		
	@Override
	public boolean grabarOrThrow() throws Exception {
		return f1.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f1.guardarSinValidar();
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
