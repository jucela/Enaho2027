package gob.inei.enaho.fragment.enaho01a.dialog;

import java.util.List;

import android.widget.LinearLayout;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.OtrosComponent;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.fragment.enaho01a.Cap400Fragment_003_P401;
import gob.inei.enaho.model.entity.CAMPOENA01A_OTROS_PERSONA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import util.android.form.respuesta.CheckBoxInput;
import util.form.pregunta.Restriccion0;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInput;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorObject;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command;
import util.patron.command.Command1;

public class P407LDialog
extends DialogFragmentComponentWithoutXML
{
		
	public final Cap400Fragment_003_P401 fragmento;	
//	private CAMPOENA01A_CAP_400 cap;
	public final Cap200Entity miembro;	
	public CheckGroupOtherField cgP407L;
	public Input1 in407L;
//	public TableComponentEnaho1 tabla1;
	public OtrosComponent otros;
	public final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private Formulario f1;
	
	public P407LDialog(Cap400Fragment_003_P401 fragmento,Cap200Entity miembro) {
		this.fragmento = fragmento;
//		this.cap = cap;
		this.setParent(fragmento);
		this.miembro = miembro;
	}
			
	@Override
	protected void buildFields() throws Exception {
//		getBtnAceptar().setText("Salir");
//		getBtnCancelar().setVisibility(View.GONE);	
		
		f1 = new Formulario(fragmento.getCuestionarioContext());
		f1.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {				
				if(EnahoUtil.aplicarCuestionarioCovid(fragmento.getActivity(),miembro)) {
					reg.iterar(new Command1<ValorObject>() {					
						@Override
						public void execute(ValorObject obj) throws Exception {
							enaho01AService.guardarOtrosPersona(miembro, obj.getColumna(), "0", obj.toString());
						}
					});			
				}
			}
		});
		
		cgP407L = new CheckGroupOtherField(getActivity(), "0", altoComponente, 700);	
		in407L = new CheckGroupOtherFieldInput(cgP407L)
		.setLongitudOpcion(2, "0")
		.agregar("14", "Otro: Dióxido de cloro?","P407L14")
		.agregar("15", "Otro: Bicarbonato de sodio?","P407L15")		
		;
		f1.agregar(in407L);
		
		otros = new OtrosComponent(this,this,fragmento.getCuestionarioContext(),400);
		//registerForContextMenu(cgP407L);
		otros.setListenerOnGuardar(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				int ocurrencia = enaho01AService.findSiguienteOcurrenciaOtrosPersonaDesde(miembro, "P407L",16);
				enaho01AService.guardarOtrosPersona(miembro, "P407L", ocurrencia+"", valor);				
			}
		});
		
		otros.setListenerOnCargarDatosTabla(new Command() {			
			@Override
			public void execute() throws Exception {
				List<CAMPOENA01A_OTROS_PERSONA> lista = enaho01AService.findOtrosPersonaDesde(miembro, "P407L", 16);
				otros.cargarDatos(lista);
				in407L.setRequerido(lista.isEmpty());
			}
		});
		
		otros.setListenerOnEliminar(new Command1<CAMPOENA01A_OTROS_PERSONA>() {			
			@Override
			public void execute(CAMPOENA01A_OTROS_PERSONA entity) throws Exception {
				Cap200Entity miembro = new Cap200Entity();
				miembro.conglome = entity.conglome;
				miembro.vivienda = entity.vivienda;
				miembro.hogar = entity.hogar;
				miembro.p201 = entity.codperso;
				enaho01AService.eliminarOtrosPersona(miembro, entity.pregunta, entity.ocurrencia);			
			}
		});

		f1.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(
				R.string.campoena01a_cap_400p407L,
				createQuestionLabel(R.string.acepte_alternativas),cgP407L,otros.getView1(),otros.getView2()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {	
		
		f1.iterar(new Command1<GrupoInput>() {			
			@Override
			public void execute(GrupoInput obj) throws Exception {
				if(obj instanceof CheckGroupOtherFieldInput) {
					CheckGroupOtherFieldInput in = (CheckGroupOtherFieldInput) obj;
					in.iterarButtons(new Command1<CheckBoxInput>() {							
						@Override
						public void execute(CheckBoxInput obj) throws Exception {
							String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, obj.getPregunta().getNombre(), "0");
							obj.setValor(val);
						}
					});					
				}
				else {
					Input1 in = (Input1) obj;
					String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, in.getPregunta().getNombre(), "0");
					in.setValor(val);
				}
			}
		});
		
		otros.getListenerOnCargarDatosTabla().execute();		
	}

	@Override
	protected boolean onAceptar() throws Exception {	
		return f1.guardar();
	}
	
}
