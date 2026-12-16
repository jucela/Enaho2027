package gob.inei.enaho.fragment.dialog;

import android.widget.LinearLayout;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;

//para usarlo y adecuarlo
public class PlantillaDialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private Hogar hogar;
//	private CAMPOENA01A_CAP_400A cap;
//	private Cap200Entity miembro;
//	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
//	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	public GridFormComponent gridObservacionEntrevistas;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
//		Conglomerado conglome = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo()); 
//		Integer mes = Integer.valueOf(conglome.getMes().getCodigo());
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				//reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("P414", "1");	
				reg.agregar("P414N", codigo);
				reg.agregar("P414N1", getSubCodigo());			
				reg.agregar("COMPLETO", "1");				
//				enaho01AService.guardarCap414(reg);
//				enaho01AService.guardarOtrosPersona(miembro, "P414A", codigo+getSubCodigo(),producto);
			}
		});		
		
		f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {		
		
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		
//		cap = enaho01AService.findCap414(miembro, codigo,getSubCodigo());
//		UtilDNCE.entityToFormulario(cap, f);
		
		
				
	}
	

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
	
	
	
}
