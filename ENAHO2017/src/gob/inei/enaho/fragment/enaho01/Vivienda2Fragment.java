package gob.inei.enaho.fragment.enaho01;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.IntercambioHogarDialog;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.sql.SQLException;
import java.util.List;

import util.android.AndroidUtil;
import util.android.window.OnAceptarCancelarListener;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class Vivienda2Fragment
extends Enaho01Fragment {
	
	private LinearLayout lyVivienda;
	public TextField txtCONGLOMERADO;
	public TextField txtVIVIENDA;
	public TextField txtSELECCION;
	public TextField txtDIRECCION;
	public ViviendaEntity v;
	
	private TableComponentEnaho1 tcHogares;
	
	private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
		
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - APERTURA DE VIVIENDA";
	}
	
	@Override
	public String getSubtitulo() {
		return getSubtituloVivienda();
	}
	
	@Override
	protected void buildFields() throws Exception {
		
		GridComponentEnaho tblVivienda = new GridComponentEnaho(this.getActivity(), 6);						
		tblVivienda.agregarLabelComponent(R.string.Pconglomerado, altoComponente, 100);
		txtCONGLOMERADO = tblVivienda.agregarTextField(altoComponente,120).readOnly();
		
		tblVivienda.agregarLabelComponent(R.string.Pvivienda, altoComponente, 100);
		txtVIVIENDA = tblVivienda.agregarTextField(altoComponente,130).readOnly();
		
		tblVivienda.agregarLabelComponent(R.string.Pseleccion, altoComponente, 100);		
		txtSELECCION = tblVivienda.agregarTextField(altoComponente,130).readOnly();
		
		tblVivienda.agregarLabelComponent(R.string.Pdireccion, altoComponente, 150);		
		txtDIRECCION  = tblVivienda.agregarTextField(altoComponente,130,5).readOnly();
		
		tblVivienda.component();
		
		lyVivienda = createQuestionSection(tblVivienda);
		
		tcHogares = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(300, 900)
				.dataColumHeight(65).headerHeight(65).headerTextSize(19));
		tcHogares.addHeader(R.string.m_hogar, 0.5f);
		tcHogares.addHeader(R.string.h_jefe, 1.5f);
		tcHogares.addHeader(R.string.m_resultado, 1f, ALIGN.LEFT);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(lyVivienda);
		contenedor.addView(createQuestionSection(tcHogares.getTableView()));	
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		String conglomerado = a.getCodigoConglomerado();
		String vivienda = a.getVivienda();
		
		v = viviendaService.findViviendaConDireccion(conglomerado, vivienda);		
		txtCONGLOMERADO.setValue(v.conglome);	
		txtVIVIENDA.setValue(v.nrovivienda);
		txtSELECCION.setValue(v.vivienda);
		txtDIRECCION.setValue(v.getViviendaBean().getDireccion());
		
		crearHogares();
	}
	

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return false;
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return true;
	}
	
	private void crearHogares() {
		try {
			CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
			String conglomerado = a.getCodigoConglomerado();
			String vivienda = a.getVivienda();				
			hogarService.crearHogares(conglomerado,vivienda);
			
			actualizarListaHogares();
							
		} catch (SQLException e) {
			AndroidUtil.mostrarExcepcionEnToast(getActivity(), e);
		}
	}
	
	public void actualizarListaHogares() throws SQLException {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		String conglomerado = a.getCodigoConglomerado();
		String vivienda = a.getVivienda();
	
		List<HogarEntity> lista = hogarService.findEntitiesByViviendaParaListaEnApertura(conglomerado,vivienda); 
		
		tcHogares.setData(lista, "getOrdenHogar","getJefe","getResultado");		
		//Activa el menu que sale al mantener un click prolongado una fila
		registerForContextMenu(tcHogares.getListView());
		
	}

	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
				
		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
		HogarEntity h = (HogarEntity) info.targetView.getTag();
		
		menu.add(0, 0, 1, "Aperturar Hogar "+h.getOrdenHogar());
		menu.add(0, 1, 1, "Eliminar Hogar "+h.getOrdenHogar());
		menu.add(0, 2, 1, "Intercambiar");
		menu.add(0, 3, 1, "Eliminar Vivienda");
				
	}
	
	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())//para evitar que se ejecute  al seleccionar otro MenuItem de otro menu contextual
				return false;
					
			if (item.getGroupId() == 0) {
				
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item
						.getMenuInfo();
				final HogarEntity hog = (HogarEntity) info.targetView.getTag();
				final CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
	
				switch (item.getItemId()) {
				case 0:
					a.irAperturarHogar(hog);
					break;
				case 1:
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());					
					d.setTitle("Eliminar el hogar Nº "+hog.getOrdenHogar()+"");
					d.setMensaje("¿Está seguro que desea eliminar el hogar Nº "+hog.getOrdenHogar()+" y \ntodos sus capítulos ingresados hasta el momento, en todos los cuestionarios?");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						
						@Override
						public void onCerrar() throws Exception {
							actualizarListaHogares();
						}
						
						@Override
						public void onCancelar() throws Exception {
							
						}
						
						@Override
						public boolean onAceptar() throws Exception {
							hogarService.eliminarHogar(a,hog.getHogarBean());
							return true;
						}
					});
					d.show();
					break;
				case 2:
					verIntercambio(hog);
					break;
				case 3:
					AceptarCancelarDialogEnaho f = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());					
					f.setTitle("Eliminar la vivienda");
					f.setMensaje("¿Está seguro que desea eliminar todos los datos de la \nVivienda Sel. "+v.vivienda+" Nro. "+v.nrovivienda+"?. Se borraran los datos \ningresados de todos los cuestionarios.");
					f.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						
						@Override
						public void onCerrar() throws Exception {							
						}
						
						@Override
						public void onCancelar() throws Exception {
						}
						
						@Override
						public boolean onAceptar() throws Exception {
							viviendaService.eliminarVivienda(getActivity(),v);							
							((CuestionarioFragmentActivity) getActivity()).nextFragment(FragmentoEnaho.MARCO.ordinal());
							return true;
						}
					});
					f.show();
					break;	
				}
				
			}
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}
	
	protected void verIntercambio(HogarEntity c) {
		FragmentManager fm = getFragmentManager();
		DialogFragmentComponentWithoutXML dialogo = crearDialog(c);
		dialogo.setParent(this);
		dialogo.setTitulo("Intercambio de Hogares");
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentWithoutXML crearDialog(HogarEntity c) {
		IntercambioHogarDialog d = new IntercambioHogarDialog(Vivienda2Fragment.this);
		d.setPersona(c.getJefe());
		d.setActualHogarOrden(c.getOrdenHogar());
		d.setActualHogar(c.getHogar());
		return d;
	}

	@Override
	public void abrirObservaciones() {
	}	
}