package gob.inei.enaho.fragment.enaho01a.dialog;

import java.util.List;

import android.view.View;
import android.widget.LinearLayout;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.OtrosComponent;
import gob.inei.enaho.fragment.enaho01a.Cap400Fragment_003_P401;
import gob.inei.enaho.model.entity.CAMPOENA01A_OTROS_PERSONA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.patron.command.Command;
import util.patron.command.Command1;

public class P401Dialog
extends DialogFragmentComponentWithoutXML
{
		
	public final Cap400Fragment_003_P401 fragmento;	
	public final Cap200Entity miembro;	

	public OtrosComponent otros;
	public final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
		
	public P401Dialog(Cap400Fragment_003_P401 fragmento,Cap200Entity miembro) {
		this.fragmento = fragmento;
//		this.cap = cap;
		this.setParent(fragmento);
		this.miembro = miembro;
	}
			
	@Override
	protected void buildFields() throws Exception {
		getBtnAceptar().setText("Salir");
		getBtnCancelar().setVisibility(View.GONE);	
		
		otros = new OtrosComponent(this,this,fragmento.getCuestionarioContext(),500);
		otros.setListenerOnGuardar(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				int ocurrencia = enaho01AService.findSiguienteOcurrenciaOtrosPersonaDesde(miembro, "P401",1);
				enaho01AService.guardarOtrosPersona(miembro, "P401", ocurrencia+"", valor);				
			}
		});
		
		otros.setListenerOnCargarDatosTabla(new Command() {			
			@Override
			public void execute() throws Exception {
				List<CAMPOENA01A_OTROS_PERSONA> lista = enaho01AService.findOtrosPersonaDesde(miembro, "P401", 1);
				otros.cargarDatos(lista);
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

	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(
				R.string.campoena01a_cap_400p401_descripciones,otros.getView1(),otros.getView2()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		otros.getListenerOnCargarDatosTabla().execute();		
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return true;
	}
	
}
