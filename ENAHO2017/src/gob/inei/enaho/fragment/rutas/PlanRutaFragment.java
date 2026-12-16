package gob.inei.enaho.fragment.rutas;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.http.HttpParams;
import gob.inei.enaho.model.entity.PersonalEntity;
import gob.inei.enaho.model.entity.PlanDeRutaEntity;
import gob.inei.enaho.service.EnahoWebService;
import gob.inei.enaho.service.PersonalService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.List;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.support.v4.app.FragmentManager;
import android.util.Log;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

import com.loopj.android.http.RequestParams;

public class PlanRutaFragment 
extends AbstractPlanRutaFragment {
		
	public TableComponentEnaho1 tcCobertura;
	
	ButtonComponent btnGrabar;	
	
//	public ProgressDialog prgDialog;
	
	
	public List<PlanDeRutaEntity> lista;
	
	private PersonalService personalService = AppContext.getServices().getPersonalService();
	private EnahoWebService enahoWebService = AppContext.getServices().getEnahoWebService();
	
	public PlanRutaFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	protected void construirListado() {
		getLblTitulo().text("PLAN DE RECORRIDO DIARIO.");
		
		tcCobertura = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 1200)
				.dataColumHeight(65).headerHeight(65).headerTextSize(16));
		tcCobertura.addHeader(R.string.pr_id, 0.5f);
		//tcCobertura.addHeader(R.string.pr_usuario, 1.2f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pr_actividad, 1.2f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pr_conglome, 1.0f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pr_vivienda, 0.6f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pr_fecha, 1.0f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pr_hora, 0.6f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pr_fechafin, 1.0f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pr_horafin, 0.6f, ALIGN.LEFT);
		//tcCobertura.addHeader(R.string.pr_resultado, 0.5f, ALIGN.CENTER);
		tcCobertura.addHeader(R.string.pr_observacion, 1.2f, ALIGN.LEFT);
		
		btnGrabar = new ButtonComponent(getActivity(),
				gob.inei.dnce.R.style.btnStyleButtonGreen).text(
				R.string.pr_nuevo).size(180, 60);
		btnGrabar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				try {
					EnahoUtil.verificarGpsActivado(getActivity());
					abrirDialog(true, null);
				}
				catch(Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
			}
		});		
	}	
	
	@Override
	protected void createUI(LinearLayout form) {		
		LinearLayout qListado = createQuestionSection(btnGrabar,tcCobertura.getTableView());
		form.addView(qListado);
	}	
	
	@Override
	protected void llenarListado() throws SQLException {
		//RequestParams params = new RequestParams();
		HttpParams params = new HttpParams();
		String usuario = AppContext.getNombreUsuarioLogueado();
		PersonalEntity persona = personalService.findByUsuario(usuario);
		params.put("usuario", usuario);
		if(persona!=null) {
			params.put("dni", persona.dni);
		}
		
		enahoWebService.invokeConsultaUploadPlanRuta(this, params);	
	}

	@Override
	public void cargarDatos() {
	}
	
	public AlertDialog dialogoExporta(String titulo,String mensaje) {
		AlertDialog alertDialog = new AlertDialog.Builder(getActivity()).create();
    	alertDialog.setTitle(titulo);
    	alertDialog.setMessage(mensaje);
    	alertDialog.setButton(AlertDialog.BUTTON_NEUTRAL, "OK",
    	    new DialogInterface.OnClickListener() {
    	        public void onClick(DialogInterface dialog, int which) {
    	            dialog.dismiss();
    	        }
    	    });
    	return alertDialog;
	}
	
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
	
	protected DialogFragmentComponentWithoutXML crearDialog(Boolean nuevo, PlanDeRutaEntity plan) {
		NuevaRutaDialog d = new NuevaRutaDialog(PlanRutaFragment.this);
		d.setNuevo(nuevo);
		d.setRutaEdicion(plan);
		//if (nuevo) d.setUltimaRuta(lista.get(0));
		return d;
	}

	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);			
		menu.add(0, 1, 1, "Editar Ruta");		
	}
	

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;				
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();			
			if (item.getGroupId() == 0) {											
				final PlanDeRutaEntity e = (PlanDeRutaEntity) info.targetView.getTag();				
				switch (item.getItemId()) {
				case 1:					
					abrirDialog(false, e);
					break;	
				case 2:	
					break;	
				}
			}			
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}
	
}
