package gob.inei.enaho.fragment.enaho01;

import java.util.ArrayList;
import java.util.List;

import android.annotation.SuppressLint;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnSetVisibilidad;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho01.dialog.P601_R2Dialog;
import gob.inei.enaho.model.entity.Cap600Entity;
import gob.inei.enaho.model.entity.CategoriaProductoEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;

public class Cap601RecuperacionFragment 
extends Cap601Fragment {
	
	private static final String FRAGMENTO = "601R";

//	private boolean mostrarPreguntasFueraPeriodoReferencia = true;
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public RadioGroupOtherField rgP601_R1;
	public Input1 inP601_R1;
	
	public RadioGroupOtherField rgP601_R1A;
	public Input1 inP601_R1A;
	
	LinearLayout lyP601_R2;
	GridComponentEnaho gridP601_R2;
	public TextField txtP601_R2_codigo;
	public TextField txtP601_R2_producto;
	public ButtonComponent btnP601_R2_buscar;
	public ButtonComponent btnP601_R2_agregar;
	public TableComponentEnaho1 tablaP601_R2;
	
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 601 - RECUPERACION";
	}
	
	@Override
	protected String getFragmento() {
		return FRAGMENTO;
	}
		
	@Override
	protected void buildFields() throws Exception {
		super.buildFields();
		
		boton.setVisibility(View.GONE);//boton de relación de precios
				
		rgP601_R1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP601_R1 = new RadioGroupOtherFieldInput(rgP601_R1)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				RegistroImpl reg = new RegistroImpl(); 
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P601_R1", valor);
				enaho01Service.guardarCap600(reg);
				
				inP601_R1A.setRelevancia("1".equals(valor));
			}
		})
		;		
		
		rgP601_R1A = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP601_R1A = new RadioGroupOtherFieldInput(rgP601_R1A)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(!StringUtil.esVacioONulo(valor)) {
					if("1".equals(valor)) {
						lyP601_R2.setVisibility(View.VISIBLE);
						
						cargarTabla601_R2();
						if(Configuracion.FUNCIONALIDAD_601REC_TABLA_PRODUCTOS) {							
							ly601.setVisibility(View.VISIBLE);
						}
					}
					else {
						ocultarPreguntasExceptoR1();				
					}
										
					RegistroImpl reg = new RegistroImpl(); 
					reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
					reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
					reg.agregar("HOGAR", hogar.getCodigoString());
					reg.agregar("P601_R1A", valor);
					enaho01Service.guardarCap600(reg);
					
					if("2".equals(valor)) {
						gf601.setVisibilidad(new OnSetVisibilidad() {			
							@Override
							public boolean setVisible(Pregunta item) throws Exception {				
								return true;
							}
						});
					}
				}
				else {
					ly601.setVisibility(View.GONE);
				}
			}
		})
		;
		inP601_R1A.setRequerido(true);
		
		gridP601_R2 = new GridComponentEnaho(this.getActivity(),2);
		txtP601_R2_codigo = gridP601_R2.agregarTextField(altoComponente, 200).readOnly();
		TextFieldInput.cambiarColor(txtP601_R2_codigo);
		txtP601_R2_producto = gridP601_R2.agregarTextField(altoComponente, 300).readOnly();
		TextFieldInput.cambiarColor(txtP601_R2_producto);
			
		gridP601_R2.agregarLabelComponent(0, altoComponente, 200);
		btnP601_R2_buscar = new ButtonComponent(getActivity());
		btnP601_R2_buscar.setSize(300, altoComponente);
		btnP601_R2_buscar.setText("Buscar");
		btnP601_R2_buscar.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				P601_R2Dialog d = new P601_R2Dialog(Cap601RecuperacionFragment.this);
				d.setTitulo("Seleccione un producto");
				FragmentManager fm = getFragmentManager();
				d.show(fm, "dialog");
			}
		});		
		
		gridP601_R2.addComponent(btnP601_R2_buscar);
		
		btnP601_R2_agregar = EnahoUtil.getButtonComponent(getActivity(), altoComponente, R.string.p601rec_b_agregar).size(WRAP_CONTENT, WRAP_CONTENT);
		btnP601_R2_agregar.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View arg0) {
				/*
				List<Alimento601> alimentos = enaho01Service.findAlimentosRecuperacion601(hogar);
				int ocurrencia = 1;
				if(!alimentos.isEmpty()) {
					Collections.sort(alimentos, new Comparator<Alimento601>() {
						@Override
						public int compare(Alimento601 arg0, Alimento601 arg1) {						
							return arg0.getCodigo().compareTo(arg1.getCodigo());
						}					
					});
					ocurrencia = alimentos.get(alimentos.size()-1).getCodigo() + 1;
				}
				
				*/
				
				String ocurrencia = txtP601_R2_codigo.getText().toString();
				String descripcion = txtP601_R2_producto.getText().toString();
				
				if("".equals(ocurrencia)) {
					CuestionarioContext cc = (CuestionarioContext) getActivity();
					cc.mostrarMensaje("Debe buscar un producto.");
				}
				else {				
					try {
						enaho01Service.guardarOtrosHogar(hogar, "P601_R2", ocurrencia, descripcion);
						cargarTabla601_R2();
					} catch (Exception e) {
						getActivityParent().manejarExcepcion(e);
					}	
					
					txtP601_R2_codigo.setText("");
					txtP601_R2_producto.setText("");
				}
			}
		});
		
		
		tablaP601_R2 = new TableComponentEnaho1(getActivity(), this, false)
				.addHeaderProperty(R.string.codigo, 4, "codigo")
				.addHeaderProperty(R.string.NOMBRE, 4, "descripcion")
				;				
		tablaP601_R2.size(400, 500);
		
				
	}
	
	public void cargarTabla601_R2() throws Exception {
		if(Configuracion.FUNCIONALIDAD_601REC_TABLA_PRODUCTOS) {
			String p601_r1 = inP601_R1.getValor();
			if("1".equals(p601_r1)) {
				List<CategoriaProductoEntity> alimentos = hogarService.findProductosP601_R2Seleccionados(hogar);				
				//Collections.sort(personas, decending(getComparator(NAME_SORT, ID_SORT)));		
				tablaP601_R2.setData(alimentos);
				
				//Tabla 601		
				final List<String> categoriasSeleccionadas = new ArrayList<String>();
				for(CategoriaProductoEntity c : alimentos) {
					categoriasSeleccionadas.add(c.codigo);
				}		
				gf601.setVisibilidad(new OnSetVisibilidad() {			
					@Override
					public boolean setVisible(Pregunta item) throws Exception {				
						return categoriasSeleccionadas.contains(item.getCodigo());
					}
				});
			}
		}
	}

	@SuppressLint("DefaultLocale")
	public void onP601_R2DialogSeleccionado(CategoriaProductoEntity c) {
		txtP601_R2_codigo.setText(c.codigo);
		txtP601_R2_producto.setText(c.descripcion.trim().toUpperCase());
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(EnahoUtil.getTituloCapitulo(getActivity(), R.string.p601rec_tit)));
		contenedor.addView(createQuestionSection(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.p601rec_a)));
		
		LinearLayout ly;
		contenedor.addView(ly=createQuestionSection(R.string.p601_R1,rgP601_R1));
		inP601_R1.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(R.string.p601_R1A,rgP601_R1A));
		inP601_R1A.setContenedor(new ContenedorGoneView(ly));
		
		//Similar a Cap2100Fragment_001
		contenedor.addView(lyP601_R2=createQuestionSection(R.string.p601_R2
				,gridP601_R2.component()
				,btnP601_R2_agregar
				,tablaP601_R2.getTableView()));
		//contenedor.addView(createQuestionSection(R.string.campoena02_cap_2100p0, grid2003B.component(), btnAgregar, tabla.getTableView(),ly));		
		super.addComponents(contenedor);
		
	}
	
	@Override
	protected int getLabelTabla601(){
		return R.string.p601_rec;
	}
	
	private void ocultarPreguntasExceptoR1() {
		//inP601_R1A.setRelevancia(false);
		lyP601_R2.setVisibility(View.GONE);
		ly601.setVisibility(View.GONE);
	}
	
	@Override
	protected void cargarDatosAdicionales() throws Exception {
		ocultarPreguntasExceptoR1();
		
		Cap600Entity cap600 = enaho01Service.findCap600Entity(hogar);
		inP601_R1.setValor(cap600.p601_r1);
		inP601_R1A.setValor(cap600.p601_r1a);
		
		cargarTabla601_R2();
		registerForContextMenu(tablaP601_R2.getListView());
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
				
		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
		CategoriaProductoEntity c = (CategoriaProductoEntity) info.targetView.getTag();		
		menu.add(0, 1, 1, "Eliminar Producto "+c.codigo+" "+c.descripcion);
				
	}
	
	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())//para evitar que se ejecute  al seleccionar otro MenuItem de otro menu contextual
				return false;
					
			if (item.getGroupId() == 0) {
				
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item
						.getMenuInfo();
				final CategoriaProductoEntity c = (CategoriaProductoEntity) info.targetView.getTag();
//				final CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
	
				switch (item.getItemId()) {		
				case 1:
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());					
					d.setTitle("Eliminar producto");
					d.setMensaje("¿Está seguro que desea eliminar el producto "+c.codigo+" "+c.descripcion);
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						
						@Override
						public void onCerrar() throws Exception {
							
						}
						
						@Override
						public void onCancelar() throws Exception {
							
						}
						
						@Override
						public boolean onAceptar() throws Exception {
							String ocurrencia = c.codigo;
							enaho01Service.eliminarOtrosHogar(hogar, "P601_R2", ocurrencia);
							cargarTabla601_R2();
							return true;
						}
					});
					d.show();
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
