package gob.inei.enaho.fragment.rutas;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.entity.MensajesEntity;
import gob.inei.enaho.model.entity.PersonalEntity;
import gob.inei.enaho.model.entity.PlanDeRutaEntity;
import gob.inei.enaho.service.EnahoWebService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.PersonalService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.List;

import util.form.respuesta.RegistroImpl;
import android.app.ProgressDialog;
import android.widget.LinearLayout;

public class MensajesFragment 
extends AbstractPlanRutaFragment {
	
	private static final int COLOR_CELDA = R.color.celeste_claro;	
	private static final int COLOR_TEXTO = R.color.blue;	
		
	private TableComponentEnaho1 tcCobertura;
	public String totalMensajes;	
	
	public ProgressDialog prgDialog;
	
	public List<MensajesEntity> lista;	
	public List<MensajesEntity> listaTotal;
	private PersonalService personalService = AppContext.getServices().getPersonalService();
	private MarcoService marcoService = AppContext.getServices().getMarcoService();
	private EnahoWebService enahoWebService = AppContext.getServices().getEnahoWebService();
	
	public MensajesFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	protected void construirListado() {
		getLblTitulo().text("BUZON");
		
		tcCobertura = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(800, 1200)
				.dataColumHeight(100).headerHeight(65).headerTextSize(19));
		tcCobertura.addHeader(R.string.me_id, 0.4f);
		tcCobertura.addHeader(R.string.me_mensaje, 4.0f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.me_fecha, 0.6f, ALIGN.LEFT);		
		tcCobertura.addHeader(R.string.me_usuario, 0.7f, ALIGN.LEFT);
	}	
	
	@Override
	protected void createUI(LinearLayout form) {		
		LinearLayout qListado = createQuestionSection(tcCobertura.getTableView());
		form.addView(qListado);
	}	
	
	@Override
	protected void llenarListado() throws Exception {		
		String usuario = AppContext.getNombreUsuarioLogueado();
		PersonalEntity persona = personalService.findByUsuario(usuario);	
		enahoWebService.invokeConsultaTotalMensajes(this,persona);
		Integer total = 0;
		try {
			total = marcoService.totalMensajes();
		} catch (Exception e) {			
			e.printStackTrace();
		}
		Integer totalServidor = Integer.valueOf(totalMensajes) - total;		
		if (totalServidor>0) {
			enahoWebService.invokeConsultaListaMensajes(this,persona, totalServidor);
			RegistroImpl r = new RegistroImpl();			
			for (MensajesEntity item: lista) {
				r.agregar("IDMENSAJE", item.idMensaje);
				r.agregar("MENSAJE", item.mensaje);
				r.agregar("FECHA", item.fecha);
				r.agregar("USUARIO", item.usuario);
				r.agregar("ODEI01", item.odei01);
				r.agregar("RESULTADO", "1");
				marcoService.saveorupdateMensajes(r);				
			}
		}
		listaTotal = marcoService.getListaMensajes();
		tcCobertura.setData(listaTotal, "idMensaje", "mensaje","fecha","usuario");
		Integer ii=0;
		for (MensajesEntity item:lista) {				
			tcCobertura.setCellColor(ii, -1, COLOR_CELDA, true, 16, COLOR_TEXTO);			
			ii++;
		}
		registerForContextMenu(tcCobertura.getListView());
	}

	@Override
	public void cargarDatos() {
	}
	
	
	
	

	/*
	protected void abrirDialog(Boolean nuevo, PlanDeRutaEntity plan) {		
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentWithoutXML dialogo = crearDialog(nuevo, plan);
		dialogo.setParent(this);
		if (nuevo) {
			dialogo.setTitulo("Agregar Ruta");			
		} else {
			dialogo.setTitulo("Editar Ruta");
		}
		
		dialogo.show(fm, "dialogTag");
	}
	*/
	protected DialogFragmentComponentWithoutXML crearDialog(Boolean nuevo, PlanDeRutaEntity plan) {
		MensajesDialog d = new MensajesDialog(MensajesFragment.this);
		d.setNuevo(nuevo);
		d.setRutaEdicion(plan);
		//if (nuevo) d.setUltimaRuta(lista.get(0));
		return d;
	}
	
	
	
}
