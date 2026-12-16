package gob.inei.enaho.fragment.enaho01a.dialog;

import android.os.Bundle;
import android.widget.LinearLayout;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.IntegerField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.GridFormComponentInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_015_P558;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500B;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.android.ViewUtil;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class P558Item7Dialog
extends DialogFragmentComponentItem
{	
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private GridFormComponent gridP558;
	GridFormComponentInput inP558;
	private Formulario f;
	
	private Cap200Entity miembro;	
	private CAMPOENA01A_CAP_500B cap;
	
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
	}
	
	@SuppressWarnings("unused")
	@Override
	protected void buildFields(String codigo) throws Exception {
		miembro = ((Enaho01AFragment) this.getParent()).getMiembro();
		Conglomerado conglome = segmentacionService.findConglomeradoById(miembro.conglome); 
		Integer mes = Integer.valueOf(conglome.getMes().getCodigo());
		
		CuestionarioContext context = ((Cap500Fragment_015_P558)getParent()).getCuestionarioContext();
		f = new Formulario(context);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {	
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				boolean b = gridP558.isTodosNo(); 
				if(b) {
					reg.agregar("P5587AA", "2");					
				}
				
				enaho01AService.guardarCap500B(reg);
				
				if(b) {
					((Cap500Fragment_015_P558)getParent()).cargarDatos();
				}
			}
		});
		
		gridP558 = new GridFormComponent(this,altoComponente+10,370,null,false,1);
		inP558 = new GridFormComponentInput(gridP558);
		
		inP558.setOnAgregarListener(new GridFormComponentInput.OnAgregarListener() {			
			@Override
			public void onAgregar(String key, RadioGroupOtherFieldInput in) throws Exception {
				IntegerField txtMonto = new IntegerField(getActivity()).size(altoComponente, 150);
				txtMonto.setHint("Valor S/.");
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
//							if(!isCargaInicial()) {
								inMonto.requestFocus();
								ViewUtil.aparecerTeclado(inMonto.getView());
//							}
						}
					}
				});
			}
		});
		
		if(Configuracion.nANHO>2022 || (Configuracion.nANHO==2022 && mes>=5)) {
			inP558.agregar("8", R.string.campoena01a_cap_500p558_8,"P5588A");
			inP558.agregar("9", R.string.campoena01a_cap_500p558_9,"P5589A");			
		}
		
		if(Configuracion.nANHO>=2024) {
			inP558.agregar("10", R.string.campoena01a_cap_500p558_10,"P55810A");
		}
		
		inP558.agregarOtro("7", R.string.campoena01a_cap_500p558_7,"P5587A",
				new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P558", "1", valor);
			}
		});		
		gridP558.setRequerido(true);
		f.agregar(inP558);
	}	
		
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {		
		contenedor.addView(createQuestionSection(gridP558.component()));		
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		miembro = ((Enaho01AFragment) this.getParent()).getMiembro();

		cap = enaho01AService.findCap500BEntity(miembro);
		((Cap500Fragment_015_P558)getParent()).entityToFormulario(cap, f);		
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
	
	
}
