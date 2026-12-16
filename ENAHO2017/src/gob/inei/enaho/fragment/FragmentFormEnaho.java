package gob.inei.enaho.fragment;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.GridFormComponent.Data;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.FragmentFormDNCE;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import android.view.View;

public abstract class FragmentFormEnaho 
extends FragmentFormDNCE
{
	
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	public String getEstrato() throws Exception {
		Hogar hogar = getActivityParent().getHogar();
		Conglomerado c = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo());
		return c.getEstrato();
	}
	
	public ButtonComponent crearBotonSondeo(String pregunta, String item) {
		return crearBotonSondeo(pregunta,item,"01");
	}
	
	public ButtonComponent crearBotonSondeoItems(String pregunta, String item) {
		return crearBotonSondeo(pregunta,item,null);
	}	
			
	public ButtonComponent crearBotonSondeoSeleccionar(final String pregunta, final String item, final String orden) {
		final ButtonComponent btn = new ButtonComponent(getActivity());
		btn.setSize(100, altoComponente);
		btn.setText("+");
		btn.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				Data data = (Data) btn.getTag();
				abrirAnexoSeleccionar(data,pregunta, item, orden);
			}
		});
		return btn;
	}
	
	public ButtonComponent crearBotonSondeo(final String pregunta, final String item, final String orden) {
		ButtonComponent btn = new ButtonComponent(getActivity());
		btn.setSize(200, altoComponente);
		btn.setText("Anexo");
		btn.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {				
				abrirAnexo(pregunta, item, orden);
			}
		});
		return btn;
	}
	
	public final void abrirAnexoSeleccionar(final Data data,String pregunta, String grupo, String orden) {
		getActivityParent().abrirSeleccionarAnexo(data,pregunta, grupo, orden, this);		
	}
	
	public final void abrirAnexo(String pregunta, String grupo, String orden) {
		getActivityParent().abrirAnexo(pregunta, grupo, orden, this);		
	}
	
	public String getNumHogar() {
		return getActivityParent().getHogar().getCodigoString();
	}
	
	public CuestionarioFragmentActivity getActivityParent() {
		return (CuestionarioFragmentActivity)super.getActivity();
	}
		
	@Override
	public String getSubtitulo() {
		return getSubtituloHogar();
	}
	
	protected final String getSubtituloHogar() {
		CuestionarioFragmentActivity c = this.getActivityParent();
		return getSubtituloVivienda()+"     Hogar N°= "+c.getOrdenHogar();
	}
	
	protected final String getSubtituloVivienda() {
		CuestionarioFragmentActivity c = this.getActivityParent();
		return "Con. N°= "+c.getCodigoConglomerado()
				+"     Sel. N°= "+c.getVivienda();
	}
	
/*
	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		// TODO Auto-generated method stub
		
	}
*/
	
}
