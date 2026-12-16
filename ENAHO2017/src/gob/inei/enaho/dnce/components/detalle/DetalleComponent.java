package gob.inei.enaho.dnce.components.detalle;

import java.util.List;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupMenu;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.ListViewComponent;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import gob.inei.dnce.interfaces.RespondibleDialog;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;

public class DetalleComponent<D extends IDetailEntityComponent>
{
	
	Fragment fragmento;
	public GridComponentEnaho grid;
	public TableComponentEnaho1 tabla;
	private CuestionarioContext cc;
	private DetalleListener<D> listener;
	
	private boolean relevancia;
	private View viewContenedor;
	
	public DetalleComponent(
			final Fragment fragmento, 
			final CuestionarioContext cc,
			TableComponentEnaho1 tabla
			) {
		this.fragmento = fragmento;
		this.cc = cc;			
		
		grid = new GridComponentEnaho(fragmento.getActivity(),1);
		ButtonComponent btnAgregar = EnahoUtil.getButtonComponent(fragmento.getActivity(), FragmentForm.altoComponente);
		btnAgregar.setText("Agregar");
		grid.addComponent(btnAgregar);
		
		btnAgregar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View arg0) {
				try {
					if(listener!=null) {
						abrirDialogo(listener.crearInstanciaDetalle());
					}
					else {
						DetalleComponent.this.cc.manejarExcepcion(new Exception("Debe definir un listener"));
					}
				}
				catch(Exception ex) {
					cc.manejarExcepcion(ex);
				}
			}
		});
		
//		tabla = new TableComponentEnaho1(fragmento.getActivity(), formComponent, false)
//				.addHeaderProperty(R.string.codigo, 2, "ocurrencia")
//				.addHeaderProperty(R.string.descripcion, 4, "descripcion")
//				;				
//		tabla.size(400, 500);
		this.tabla = tabla;	
	}
	
	public View getView1() {
		return grid.component();
	}
	
	public View getView2() {
		return tabla.getTableView();
	}

	public void cargarDatos() {
		List<D> lista = listener.findItems();
		tabla.setData(lista);
		registerForContextMenu(tabla.getListView());
	}
	
	public boolean tieneDatos() {
		return tabla.getListView().getAdapter().getCount()>0;
	}
	
	private void registerForContextMenu(final ListViewComponent listView) {
		listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
			
			@Override
			public void onItemClick(AdapterView<?> arg0, View view, int pos, long arg3) {				
				PopupMenu popup = new PopupMenu(listView.getContext(), view);				
				Menu menu = popup.getMenu();
				final Object obj = listView.getItemAtPosition(pos);
				onCreateContextMenu(menu,view,obj);
				OnMenuItemClickListener listener = new OnMenuItemClickListener() {
			        @Override
			        public boolean onMenuItemClick(MenuItem item) {			        	
			            onContextItemSelected(item,obj);
			            return true;
			        }
			    };

			    for (int i = 0, n = menu.size(); i < n; i++)
			        menu.getItem(i).setOnMenuItemClickListener(listener);
                popup.show();
			}
		});
	}

	private void onCreateContextMenu(Menu menu, View view, Object obj) {
//		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
		@SuppressWarnings("unchecked")
		D e = (D) obj;
		String nombre = listener.getNombreCorto(e);
		menu.add(0, 1, 1, "Editar "+nombre);
		menu.add(0, 2, 1, "Eliminar "+nombre);		
	}
		
	private boolean onContextItemSelected(MenuItem item, Object obj) {
		try {
			if (!fragmento.getUserVisibleHint())//para evitar que se ejecute  al seleccionar otro MenuItem de otro menu contextual
				return false;					
			
			if (item.getGroupId() == 0) {		
				
				@SuppressWarnings("unchecked")
				final D entity = (D) obj;

				switch (item.getItemId()) {
				case 1:
					abrirDialogo(entity);
					break;
				case 2:
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(fragmento.getActivity(), cc);
					d.setTitle("Eliminar");
					d.setMensaje("¿Está seguro que desea eliminar '"+listener.getNombreCorto(entity)+"'");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {						
						@Override
						public void onCerrar() throws Exception {
							//onActualizarTabla.execute();
						}
						
						@Override
						public void onCancelar() throws Exception {
							
						}
						
						@Override
						public boolean onAceptar() throws Exception {
							try {
								listener.onEliminar(entity);
								cargarDatos();								
							} catch (Exception e) {
								cc.manejarExcepcion(e);
							}
							return true;
						}
					});
					d.show();
					break;			
				}
				
			}	
		}
		catch(Exception e) {
			cc.manejarExcepcion(e);
		}
		return true;
	}
	
	private void abrirDialogo(D entity) {		
		DetalleDialog<D> dt = listener.crearInstanciaDialog();
		if(dt==null) {
			cc.manejarExcepcion(new Exception("Falta definir crearInstanciaDialog()"));
		}
		else {
			FragmentManager fm = fragmento.getFragmentManager();
			dt.setParent(fragmento);
			dt.setEntity(entity);
			dt.show(fm,"DialogTag");
			dt.setTitulo(listener.getNombreCorto(entity));
			dt.setResponsibleListener(new RespondibleDialog() {					
				@Override
				public void onCancel() {
					
				}
				
				@Override
				public void onAccept() {
					try {
						cargarDatos();
					} catch (Exception e) {
						cc.manejarExcepcion(e);
					}
				}
				
				@Override
				public void onCerrar() {
					
				}
			});
		}
	}

	public DetalleListener<D> getListener() {
		return listener;
	}

	public void setListener(DetalleListener<D> listener) {
		this.listener = listener;
	}

	public boolean isRelevancia() {
		return relevancia;
	}

	public void setRelevancia(boolean relevancia) {
		this.relevancia = relevancia;
		if(viewContenedor!=null) {
			if(relevancia) {
				viewContenedor.setVisibility(View.VISIBLE);
			}
			else {
				viewContenedor.setVisibility(View.GONE);
			}
		}
	}

	public View getViewContenedor() {
		return viewContenedor;
	}

	public void setViewContenedor(View viewContenedor) {
		this.viewContenedor = viewContenedor;
	}

	
	
}
