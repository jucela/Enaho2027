package gob.inei.enaho.fragment.enaho04;

import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.AbstractCaratulaPersonaFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.CopiaBDService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.util.List;

import util.android.window.OnAceptarCancelarListener;

import android.view.ContextMenu;
import android.view.MenuItem;
import android.widget.AdapterView;

public class Caratula04Fragment 
extends AbstractCaratulaPersonaFragment {
	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	//private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final CopiaBDService copiaBDService = AppContext.getServices().getCopiaBDService();
	
	private static final int COLOR_COMPLETO = R.color.green_enapres;
	private static final int COLOR_INCOMPLETO = R.color.red;
	private static final int COLOR_DESCARTADO = R.color.celesteclaro;
	private static final int COLOR_FONDO = R.color.blanco;
	
	@Override
	public String getTitulo() {
		return "Cuestionario ENAHO.04 - INGRESO DEL TRABAJADOR INDEPENDIENTE";
	}
	
	@Override
	protected void buildFields() throws Exception {
		super.buildFields();
		
		TableComponentEnaho1 tcMiembros = getTcMiembros();
		
		tcMiembros.addHeader(R.string.m_nro, 1f);
		tcMiembros.addHeader(R.string.m_nombres, 1f);
		tcMiembros.addHeader(R.string.m_apellidos, 1f);
		tcMiembros.addHeader(R.string.m_sexo, 1f);
		tcMiembros.addHeader(R.string.m_Edad_anhos, 1f);
		//@Observacion obs1 Yamile 26-01-2016.docx, 2da obs
		//tcMiembros.addHeader(R.string.m_Edad_meses, 1f);
		tcMiembros.addHeader(R.string.m_actividad, 1f);
		
	}
	

	@Override
	protected void cargarTablaMiembros(Hogar hogar,	TableComponentEnaho1 tcMiembros) {
		List<Cap200Entity> lista = enaho01Service.findCap200EntityParaEnaho04(hogar); 
		//tcMiembros.setData(lista, "p201_orden","getNombres","getApellidos","getSexo","p208a","p208b", "getActivdesc");	
		tcMiembros.setData(lista, "p201_orden","getNombres","getApellidos","getSexo","p208a", "getActivdesc");
		int i=0;
		for(Cap200Entity cap200 : lista) {
			int color =0;
			if(cap200.completoModulo4!=null && cap200.completoModulo4.equals("1")) {
				color = COLOR_COMPLETO;
			}
			else if(cap200.completoModulo4==null) {
				color = COLOR_DESCARTADO;
			}
			else {
				color = COLOR_INCOMPLETO;
			}			
					
			tcMiembros.setCellColor(i++, -1, COLOR_FONDO , true, 16, color);		
		}
		
		copiaBDService.generarEnSDExterna(getActivity());
	}

	@Override
	protected void abrirMenu(ContextMenu menu, CuestionarioFragmentActivity a) {
		if(a.getMiembro().completoModulo4==null) {
			menu.add(0, 0, 1, "Eliminar miembro "+a.getMiembro().p201_orden);
		}
		else {
			a.irMenuEnaho04();
		}
	}
	
	
	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())//para evitar que se ejecute  al seleccionar otro MenuItem de otro menu contextual
				return false;
					
			if (item.getGroupId() == 0) {
				
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item
						.getMenuInfo();
				final Cap200Entity miembro = (Cap200Entity) info.targetView.getTag();
				final CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
				
				if (item.getGroupId() == 0) {
					switch (item.getItemId()) {
					case 0:
						AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());					
						d.setTitle("Eliminar miembro "+miembro.p201_orden);
						d.setMensaje("¿Está seguro que desea eliminar los datos del miembro Nº "+miembro.p201_orden+" relacionados con la ENAHO04?");
						d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
							
							@Override
							public void onCerrar() throws Exception {
								cargarDatosOrThrow();
							}
							
							@Override
							public void onCancelar() throws Exception {
								
							}
							
							@Override
							public boolean onAceptar() throws Exception {
								hogarService.eliminarEnaho04(a,miembro);
								return true;
							}
						});
						d.show();
						break;			
					}
				}
			}
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}

}
