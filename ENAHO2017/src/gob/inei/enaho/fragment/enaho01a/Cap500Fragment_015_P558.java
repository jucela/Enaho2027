package gob.inei.enaho.fragment.enaho01a;

import java.sql.SQLException;
import java.util.Date;

import org.json.JSONException;

import android.view.Gravity;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.GridFormComponentInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P558Item7Dialog;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500B;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.android.ViewUtil;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInput;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorObject;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;

//PREGUNTA 558
public class Cap500Fragment_015_P558 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_15";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	GridFormComponent gridP558;
	GridFormComponentInput inP558;
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgP5581;
	@FieldAnnotation(orderIndex=2)
	public IntegerField	txtP5581b;
	
	@FieldAnnotation(orderIndex=3) 
	public RadioGroupOtherField rgP5582;
	@FieldAnnotation(orderIndex=4)
	public IntegerField	txtP5582b;
	
	@FieldAnnotation(orderIndex=5) 
	public RadioGroupOtherField rgP5583;
	@FieldAnnotation(orderIndex=6)
	public IntegerField	txtP5583b;
	
	@FieldAnnotation(orderIndex=7) 
	public RadioGroupOtherField rgP5584;
	@FieldAnnotation(orderIndex=8)
	public IntegerField	txtP5584b;
	
	@FieldAnnotation(orderIndex=9) 
	public RadioGroupOtherField rgP5585;	
	@FieldAnnotation(orderIndex=10)
	public IntegerField	txtP5585b;
	
	@FieldAnnotation(orderIndex=11) 
	public RadioGroupOtherField rgP5586;	
	@FieldAnnotation(orderIndex=12) 
	public IntegerField	txtP5586b;
	
	@FieldAnnotation(orderIndex=13) 
	public RadioGroupOtherField rgP5587;	
	@FieldAnnotation(orderIndex=14) 
	public IntegerField	txtP5587b;
	
	public IntegerField txt558;
	Input1 in558;
	public CheckBoxField cb558ns;
	CheckBoxFieldInput in558nr;
	
//	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Formulario f1;
	private Cap200Entity miembro;
//	private CAMPOENA01A_CAP_500 cap500;
	private CAMPOENA01A_CAP_500B cap;
	private LinearLayout ly558;
	private LinearLayout ly558_reducido;
	
	ConglomeradoEntity conglomerado;	
	public SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
	}
	
	@SuppressWarnings("unused")
	@Override
	protected void buildFields() throws Exception {
		miembro = getActivityParent().getMiembro();
		conglomerado = segmentacionService.findConglomeradoEntity(miembro.conglome);
		int mes = Integer.parseInt(conglomerado.mes);
		
		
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
				if(reducir558()) {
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
		/////////////////////////////////////
		gridP558 = new GridFormComponent(this,altoComponente,800,null,false,1);
		inP558 = new GridFormComponentInput(gridP558);
		
		inP558.setOnAgregarListener(new GridFormComponentInput.OnAgregarListener() {			
			@Override
			public void onAgregar(String key, RadioGroupOtherFieldInput in) throws Exception {
				IntegerField txtMonto = new IntegerField(getActivity()).size(altoComponente, 150);
				if(key.equals("1")) 					
					txtP5581b = txtMonto;
				else if(key.equals("2")) 					
					txtP5582b = txtMonto;
				else if(key.equals("3")) 					
					txtP5583b = txtMonto;
				else if(key.equals("4")) 					
					txtP5584b = txtMonto;
				else if(key.equals("5")) 					
					txtP5585b = txtMonto;
				else if(key.equals("6")) 					
					txtP5586b = txtMonto;
				else if(key.equals("7")) 					
					txtP5587b = txtMonto;
				//IntegerField txtMonto = new IntegerField(getActivity()).size(altoComponente, 150); 
				txtMonto.setHint("Monto S/.");
				
				if(!key.equals("7A")) {
					gridP558.addComponent(txtMonto);								
				
					final IntegerFieldInput inMonto = new IntegerFieldInput(txtMonto);
					inMonto.setLongitudMaxima(6)
					.setOmitible(true, Input.MISSING_6)
					.addRestriccion(new Restriccion1() {					
						@Override
						public String validar(String valor) throws Exception {
							int v = Integer.parseInt(valor);
							if(v==0)
								return "El monto en S/. no puede ser 0";						
							return null;
						}
					})
					;
					
					in.agregar("P558"+key+"B",inMonto);
					
					in.setOnCambioValorListener(new OnCambioValor1Listener() {
						@Override
						public void onCambioValor(String valor) throws Exception {
							if (valor.equals("2")){
								inMonto.setRelevancia(false);
							} else {
								inMonto.setRelevancia(true);
								if(!isCargaInicial()) {
									inMonto.requestFocus();
									ViewUtil.aparecerTeclado(inMonto.getView());
								}
							}
						}
					});
				}
				
			}
		});	
		
		rgP5581 = inP558.agregar("1", R.string.campoena01a_cap_500p558_1,"P5581A").getView().size(WRAP_CONTENT, 250);		
		//rgP5581.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		rgP5582 = inP558.agregar("2", R.string.campoena01a_cap_500p558_2,"P5582A").getView().size(WRAP_CONTENT, 250);
		rgP5583 = inP558.agregar("3", R.string.campoena01a_cap_500p558_3,"P5583A",crearBotonSondeo("558", "03", "01")).getView().size(WRAP_CONTENT, 250);
		rgP5584 = inP558.agregar("4", R.string.campoena01a_cap_500p558_4,"P5584A").getView().size(WRAP_CONTENT, 250);
		rgP5585 = inP558.agregar("5", R.string.campoena01a_cap_500p558_5,"P5585A").getView().size(WRAP_CONTENT, 250);
		rgP5586 = inP558.agregar("6", R.string.campoena01a_cap_500p558_6,"P5586A").getView().size(WRAP_CONTENT, 250);
		//rgP5586.setSize(300, 200);
		
		if(Configuracion.nANHO<2022 || (Configuracion.nANHO==2022 && mes<5)) {
			rgP5587 = inP558.agregarOtro("7", R.string.campoena01a_cap_500p558_7,"P5587A",
					new Input1Listener() {			
				@Override
				public String onSetValor() throws Exception {
					return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558", "1");
				}
				
				@Override
				public void onGuardar(String valor) throws Exception {
					enaho01AService.guardarOtrosPersona(miembro, "P558", "1", valor);
				}
			}).radioGroup;
		}
		else {
			rgP5587 = inP558.agregar("7A", R.string.campoena01a_cap_500p558_7, "P5587AA",new OpcionesGridForm().setClaseDialogo(P558Item7Dialog.class)).getView().size(WRAP_CONTENT, 250);
		}
		
		gridP558.setRequerido(true);
		
		gridP558.setAlto("6", altoComponente*6);
	
		f.agregar(inP558);
		
		
		if(reducir558()) {
			txt558 = new IntegerField(getActivity()).size(altoComponente, 200);
			txt558.setHint("TOTAL");
			in558 = new IntegerFieldInput(txt558)
			.setOmitible(true, Input.MISSING_6)
			.setLongitudMaxima(6)
			;
			f1.agregar("P558",in558);
			
			cb558ns = new CheckBoxField(this.getActivity(), R.string.campoena01a_cap_500p558_nr, "1:0").size(altoComponente, -1);
			in558nr = new CheckBoxFieldInput(cb558ns);		
			in558nr		
			.setOnCambioValorListener(new OnCambioValor1Listener() {			
				@Override
				public void onCambioValor(String valor) throws Exception {
					in558.setRelevancia(!in558nr.isChecked());
				}
			})
			;
			f1.agregar("P558NR",in558nr);
		}
				
		f.setRequeridoInicial(true);
		f1.setRequeridoInicial(true);
		
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		//contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.datos_vivienda));
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p558_tit));
		//contenedor.addView(EnahoUtil.getAviso(getActivity(), R.string.campoena01a_cap_500p544_hint));
		
		contenedor.addView(ly558=createQuestionSection(R.string.campoena01a_cap_500p558, Gravity.START, gridP558.component() ));
		gridP558.setContenedor(ly558);	
		
		if(reducir558()) {
			contenedor.addView(ly558_reducido=createQuestionSection(R.string.campoena01a_cap_500p558_reducido,txt558,cb558ns));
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
		if(isCargaInicial())
			rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		
		miembro = getActivityParent().getMiembro();	
//		cap500 = enaho01AService.findCap500(getActivityParent().getHogar(), miembro.p201);
		cap = enaho01AService.findCap500BEntity(miembro);
		if(cap!=null && cap.p5587aa==null && cap.p5587a!=null)
			cap.p5587aa = cap.p5587a;
		entityToFormulario(cap, f);
				
		//Date fecha = cap500.getFechaCap500();
		Date fecha = enaho01AService.findFecha500(miembro);
		Periodo p = DateUtil.getUltimosMeses(12, fecha) ;		
		replaceText(ly558, Util.getListHashMap("$",p.getInicioFinStringNombreMes_Anho()));
		
		if(reducir558()) {
			replaceText(ly558_reducido, Util.getListHashMap("$",p.getInicioFinStringNombreMes_Anho()));
			gridP558.setRelevanciaFija(false);
			inP558.setRelevanciaFija(false);
			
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
		return f.guardar() && f1.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar() && f1.guardar();
	}
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}

	private boolean reducir558() throws SQLException, JSONException {
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(getActivity(),miembro);
		return t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL || t==TipoCuestionario.COVID19_REDUCIDO_AGO;
	}
}
