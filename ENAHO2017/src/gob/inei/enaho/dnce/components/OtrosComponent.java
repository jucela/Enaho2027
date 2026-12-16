package gob.inei.enaho.dnce.components;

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
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.interfaces.IFormComponent;
import gob.inei.dnce.interfaces.RespondibleDialog;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.entity.CAMPOENA01A_OTROS_PERSONA;
import gob.inei.enaho2027.R;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.patron.command.Command;
import util.patron.command.Command1;

public class OtrosComponent 
{
	
	Fragment fragmento;
	public GridComponentEnaho grid;
	public TableComponentEnaho1 tabla;
	private CuestionarioContext cc;
	
	OnCambioValor1Listener listenerOnGuardar;
	Command listenerOnCargarDatosTabla;
	Command1<CAMPOENA01A_OTROS_PERSONA> listenerOnEliminar;
	
	public OtrosComponent(final Fragment fragmento, IFormComponent formComponent, CuestionarioContext cc, int anchoAgregar) {
		this.fragmento = fragmento;
		this.cc = cc;
		
		ButtonComponent btnAgregar = EnahoUtil.getButtonComponent(fragmento.getActivity(), FragmentForm.altoComponente);
		btnAgregar.setText("Agregar");
		
		grid = new GridComponentEnaho(fragmento.getActivity(),2);
		grid.addComponent(btnAgregar);		
		final TextField txt = grid.agregarTextField(FragmentForm.altoComponente, anchoAgregar);
		
		btnAgregar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View arg0) {			
				String texto = txt.getText().toString();				
				int n = texto.length();
								
				if(n==0) {
					OtrosComponent.this.cc.mostrarMensaje("Escriba una descripción antes de agregar");
				} else {
					try {
						listenerOnGuardar.onCambioValor(texto);
						listenerOnCargarDatosTabla.execute();
					} catch (Exception e) {
						OtrosComponent.this.cc.manejarExcepcion(e);
					}				
					txt.setText("");
				}
			}
		});
		
		tabla = new TableComponentEnaho1(fragmento.getActivity(), formComponent, false)
				.addHeaderProperty(R.string.codigo, 2, "ocurrencia")
				.addHeaderProperty(R.string.descripcion, 4, "descripcion")
				;				
		tabla.size(400, 500);
	}
	
	public View getView1() {
		return grid.component();
	}
	
	public View getView2() {
		return tabla.getTableView();
	}

	public void cargarDatos(List<CAMPOENA01A_OTROS_PERSONA> data) {
		tabla.setData(data);
		registerForContextMenu(tabla.getListView());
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
		CAMPOENA01A_OTROS_PERSONA t = (CAMPOENA01A_OTROS_PERSONA) obj;
		menu.add(0, 1, 1, "Editar "+t.descripcion);
		menu.add(0, 2, 1, "Eliminar "+t.descripcion);		
	}
		
	private boolean onContextItemSelected(MenuItem item, Object obj) {
		try {
			if (!fragmento.getUserVisibleHint())//para evitar que se ejecute  al seleccionar otro MenuItem de otro menu contextual
				return false;					
			
			if (item.getGroupId() == 0) {		
				
				final CAMPOENA01A_OTROS_PERSONA t = (CAMPOENA01A_OTROS_PERSONA) obj;

				switch (item.getItemId()) {
				case 1:
					FragmentManager fm = fragmento.getFragmentManager();
					OtrosDialog dt = new OtrosDialog();
					dt.setParent(fragmento);
					dt.setEntity(t);
					dt.show(fm,"DialogTag");
					dt.setResponsibleListener(new RespondibleDialog() {					
						@Override
						public void onCancel() {
							
						}
						
						@Override
						public void onAccept() {
							try {
								listenerOnCargarDatosTabla.execute();;
							} catch (Exception e) {
								cc.manejarExcepcion(e);
							}
						}
						
						@Override
						public void onCerrar() {
							
						}
					});
					break;
				case 2:
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(fragmento.getActivity(), cc);
					d.setTitle("Eliminar Otro ");
					d.setMensaje("¿Está seguro que desea eliminar '"+t.descripcion+"'");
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
								listenerOnEliminar.execute(t);
								listenerOnCargarDatosTabla.execute();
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

	public OnCambioValor1Listener getListenerOnGuardar() {
		return listenerOnGuardar;
	}

	public void setListenerOnGuardar(OnCambioValor1Listener listenerOnGuardar) {
		this.listenerOnGuardar = listenerOnGuardar;
	}

	public Command getListenerOnCargarDatosTabla() {
		return listenerOnCargarDatosTabla;
	}

	public void setListenerOnCargarDatosTabla(Command listenerOnCargarDatosTabla) {
		this.listenerOnCargarDatosTabla = listenerOnCargarDatosTabla;
	}

	public Command1<CAMPOENA01A_OTROS_PERSONA> getListenerOnEliminar() {
		return listenerOnEliminar;
	}

	public void setListenerOnEliminar(Command1<CAMPOENA01A_OTROS_PERSONA> listenerOnEliminar) {
		this.listenerOnEliminar = listenerOnEliminar;
	}


	
	
}
