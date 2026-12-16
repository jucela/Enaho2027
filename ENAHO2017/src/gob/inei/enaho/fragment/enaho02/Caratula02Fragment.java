package gob.inei.enaho.fragment.enaho02;

import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.FragmentFormEnaho;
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
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class Caratula02Fragment 
extends FragmentFormEnaho {
	
	private TableComponentEnaho1 tcMiembros;
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final CopiaBDService copiaBDService = AppContext.getServices().getCopiaBDService();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	
	private static final int COLOR_DESCARTADO = R.color.celesteclaro;
	private static final int COLOR_FONDO = R.color.blanco;
	
	@Override
	public String getTitulo() {
		return "Cuestionario ENAHO.02 - INGRESO DEL PRODUCTOR AGROPECUARIO";
	}
	
	@Override
	protected void buildFields() throws Exception {

		tcMiembros = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 1000)
				.dataColumHeight(65).headerHeight(65).headerTextSize(19));
		
		TableComponentEnaho1 tcMiembros = getTcMiembros();
		
		tcMiembros.addHeader(R.string.m_nro, 1f);
		tcMiembros.addHeader(R.string.m_nombres, 1f);
		tcMiembros.addHeader(R.string.m_apellidos, 1f);
		tcMiembros.addHeader(R.string.m_sexo, 1f);
		tcMiembros.addHeader(R.string.m_Edad_anhos, 1f);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.campoena02_caratula_titulo,tcMiembros.getTableView()));	
	}

	public void cargarTablaMiembros(Hogar hogar,	TableComponentEnaho1 tcMiembros) {
		List<Cap200Entity> lista = enaho01Service.findCap200EntityParaEnaho02(hogar); 		
		tcMiembros.setData(lista, "p201_orden","getNombres","getApellidos","getSexo","p208a");
		
		int i=0;
		for(Cap200Entity cap200 : lista) {
			if(cap200.completoModulo2==null) {
				tcMiembros.setCellColor(i, -1, COLOR_FONDO , true, 16, COLOR_DESCARTADO);
			}			
			i++;
		}
		
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		Hogar hogar = a.getHogar();
				 				
		cargarTablaMiembros(hogar,tcMiembros);
		
		//Activa el menu que sale al mantener un click prolongado una fila
		registerForContextMenu(tcMiembros.getListView());
		
		copiaBDService.generarEnSDExterna(a);
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {		
		return false;
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return false;
	}
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
				
		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;		
		Cap200Entity miembro = (Cap200Entity) info.targetView.getTag();	
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		a.setMiembro(miembro);
		
		if(a.getMiembro().completoModulo2==null) {
			menu.add(0, 0, 1, "Eliminar miembro "+miembro.p201_orden);
		}
		else {
			abrirMenu(a);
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
						d.setMensaje("¿Está seguro que desea eliminar los datos del miembro Nº "+miembro.p201_orden+" relacionados con la ENAHO02?");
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
								hogarService.eliminarEnaho02(a,miembro);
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

	public TableComponentEnaho1 getTcMiembros() {
		return tcMiembros;
	}
	
	@Override
	public final Integer getPaginaAnterior() throws Exception {
		return null;
	}
	
	protected void abrirMenu(CuestionarioFragmentActivity a) {
		a.irMenuEnaho02();
	}
}