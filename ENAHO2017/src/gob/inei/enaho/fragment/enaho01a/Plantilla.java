package gob.inei.enaho.fragment.enaho01a;


import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class Plantilla 
extends Enaho01AFragment {
	
	// TODO Agregar declaración de componentes aquí
	
		
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
		
	private Formulario f;
	private Cap200Entity miembro;
	//private CAMPOENA01A_CAP_300 cap;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO XXX";
	}
	
	@Override
	protected void buildFields() throws Exception {
		
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
//				enaho01AService.guardarCapxxx(reg);
			}
		});
			
		// TODO Inicializar componentes aquí
		
		
		f.setRequeridoInicial(true);
		
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		//contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.datos_vivienda));
				
	}

	@Override
	
	public void cargarDatosOrThrow() throws Exception {
		miembro = getActivityParent().getMiembro();		
		
//		cap = enaho01AService.findCap300Entity(miembro);
//		entityToFormulario(cap, f);
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "300", "1", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
}
