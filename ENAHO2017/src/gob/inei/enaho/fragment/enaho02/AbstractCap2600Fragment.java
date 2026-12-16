package gob.inei.enaho.fragment.enaho02;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.MyUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho02Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2600;
import gob.inei.enaho.model.entity.CAMPOENA02_PRODUCTO;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.sql.SQLException;
import java.util.List;

import util.android.window.OnAceptarCancelarListener;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public abstract class AbstractCap2600Fragment<T extends CAMPOENA02_CAP_2600> 
extends Enaho02Fragment {
	
	public LinearLayout ly2600_subtit;
	public LinearLayout ly2600_tabla;
	
	public LabelComponent lblTitulo;
	public LabelComponent lblTotalSubproductos;
	GridComponentEnaho gridsubproducto;
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgP2600; 
	public Input1 inP2600;
	
	@FieldAnnotation(orderIndex=2) 
	public SpinnerField spnProducto; 
	SpinnerFieldInput inProducto;
	
	@FieldAnnotation(orderIndex=3) 
	public TextField txtSubproducto;
	public TextFieldInput inSubproducto;
	
	public ButtonComponent btnBuscarProducto;
	public ButtonComponent btnAgregarProducto;
	
	public ProductoEntity prodqueso;
	public ProductoEntity prodmantequilla;

	//eliminar boton
	public ButtonComponent btnEliminarSubproductos;	
	
	CAMPOENA02_PRODUCTO subpro;
	
	public TableComponentEnaho1 tabla;

	public Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();

	public Hogar hogar;
		
	Formulario f;
	Formulario f2;
	public String cRenglon;
	protected Cap200Entity miembro;
	//private Cap2000Entity cap;
	private Cap2000Entity cap;
//	private String p20001a;
	private String p20001b;
//	private String p20001c;
	
	private static final int COLOR_COMPLETO = R.color.green_enapres;
	private static final int COLOR_INCOMPLETO = R.color.red;
	private static final int COLOR_FONDO = R.color.blanco;
	
	protected abstract void onDespuesGuardar() throws SQLException;
	
	//@SuppressLint("ClickableViewAccessibility") @Override
	protected void buildFields() throws Exception {
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				enaho02Service.guardarCap2000(reg);
				
				cap = enaho02Service.findCap2000Entity(miembro);
				
				String c2600 = cap.p2600 == null ? "" : cap.p2600;
				if(c2600.equals("2")) {
					enaho02Service.eliminarCap2600ProductoByPersona(cap);					
				}
				
				onDespuesGuardar();
			}
		});
		
		f2 = new Formulario(this.getCuestionarioContext());
		f2.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("P2600A", cRenglon);
				reg.agregar("P2600B", subpro.concatcod);
				//reg.agregar("PRODUCTO", inSubproducto.getValor());
				enaho02Service.guardarCap2600(reg);
								
				RegistroImpl regsub = new RegistroImpl();
				regsub.agregar("CONGLOME", miembro.conglome);
				regsub.agregar("VIVIENDA", miembro.vivienda);
				regsub.agregar("HOGAR", miembro.hogar);
				regsub.agregar("CODPERSO", miembro.p201);
				regsub.agregar("CAPITULO", "2600");
				regsub.agregar("ORDEN", cRenglon);
				regsub.agregar("PRODUCTO", inProducto.getValor());
				regsub.agregar("SUBPRODUCTO", subpro.concatcod);
				regsub.agregar("NOMSUBPRODUCTO", inSubproducto.getValor());								
				enaho02Service.guardarCap2600SubProd(regsub);
			}
		});
		// TODO INICIALIZAR COMPONENTES AQUI
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena02_cap_2600);

		rgP2600=new RadioGroupOtherField(this.getActivity(),R.string.campoena02_cap_2600p0_1,R.string.campoena02_cap_2600p0_2).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inP2600 = new RadioGroupOtherFieldInput(rgP2600)
		.setRequerido(true)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
												
				if(!valor.isEmpty()) {
					boolean val = valor.equals("2");
					if(val) {
						ly2600_subtit.setVisibility(View.GONE);
						ly2600_tabla.setVisibility(View.GONE);
					}
					else {
						
						f.guardar();
						
						ly2600_subtit.setVisibility(View.VISIBLE);
						ly2600_tabla.setVisibility(View.VISIBLE);
					}					
				}
			}
		})
		;
		f.agregar("P2600",inP2600);
		
		
		///////////////////////
		btnAgregarProducto= new ButtonComponent(getActivity());
		btnAgregarProducto.setSize(WRAP_CONTENT, altoComponente+10);
		btnAgregarProducto.setText("Agregar SubProducto");
		btnAgregarProducto.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
				try {	
					String cproducto = inProducto.getValor() == null ? "" : inProducto.getValor();
					String csubproducto = "";
					if(subpro!=null) {
						csubproducto = subpro.concatcod == null ? "" : subpro.concatcod;
					}
					if(!cproducto.isEmpty() && !csubproducto.isEmpty()) {
					
					boolean existe = enaho02Service.findExisteCap2600Subproducto(cap,inProducto.getValor(),subpro.concatcod);
					
					if(existe) {
						getCuestionarioContext().mostrarMensaje("El subproducto ya esta ingresado, ingrese otro");	
						
					}
					else {
					cRenglon = findSiguienteNumeroProductoCap2600(cap);
					//f.guardar();
					boolean b  = f2.guardar();
					if(b) {
						ToastMessage.msgBox(getActivity(), "GUARDADO",
								ToastMessage.MESSAGE_INFO,
								ToastMessage.DURATION_SHORT);//ToastMessage.DURATION_LONG);	
						cargarTabla();
//						String cod_pro="";
						
						inProducto.setValor("");
						subpro = null;
						inSubproducto.setValor("");
						txtSubproducto.readOnly(true);
					}
					
					}
					}
					
					else {
						getCuestionarioContext().mostrarMensaje("Ingrese los campos requeridos");							
					}
										
				} catch (Exception e) {
					getActivityParent().manejarExcepcion(e);
				}
				
				}
		});
		
		
		btnBuscarProducto= new ButtonComponent(getActivity());
		btnBuscarProducto.setSize(120, altoComponente+10);
		btnBuscarProducto.setText("Buscar");
		btnBuscarProducto.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
				try {						
					abrirBusquedaDialog();
				} catch (Exception e) {
					getActivityParent().manejarExcepcion(e);
				}
				
				}
		});
		
		btnEliminarSubproductos= new ButtonComponent(getActivity());
		btnEliminarSubproductos.setSize(280, altoComponente+10);
		btnEliminarSubproductos.setText("Eliminar SubProducto");
		btnEliminarSubproductos.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
				try {	
					enaho02Service.eliminarCap2600SubProducto(cap);
					ToastMessage.msgBox(getActivity(), "ELIMINADO",
							ToastMessage.MESSAGE_INFO,
							ToastMessage.DURATION_SHORT);//ToastMessage.DURATION_LONG);	
					//f.guardar();									
										
				} catch (Exception e) {
					getActivityParent().manejarExcepcion(e);
				}
				
				}
		});
		
		spnProducto = new SpinnerField(getActivity()).size(altoComponente, 350);	
		inProducto = new SpinnerFieldInput(spnProducto);
		
		txtSubproducto = new TextField(getActivity()).size(altoComponente, 280).soloTexto().readOnly(true);
		inSubproducto = new TextFieldInput(txtSubproducto);	
		f2.agregar("PRODUCTO", inSubproducto);
		
		gridsubproducto = new GridComponentEnaho(getActivity(),3);		
		gridsubproducto.agregarLabelComponent(R.string.campoena02_cap_2600p1_producto, altoComponente, 200);
		gridsubproducto.addComponent(2,spnProducto);
		gridsubproducto.agregarLabelComponent(R.string.campoena02_cap_2600p1_subproducto, altoComponente, 200);
		gridsubproducto.addComponent(txtSubproducto);
		gridsubproducto.addComponent(btnBuscarProducto);
		////////////////////////////////////////////////////////////////////////
						
		tabla = new TableComponentEnaho1(getActivity(), this, true)
		
		.addHeaderProperty(R.string.campoena02_cap_2600p1_producto, 4, "getProductoPadre")
		.addHeaderProperty(R.string.campoena02_cap_2600p1_subproducto, 4, "getProducto")
		.addHeaderProperty(R.string.campoena02_cap_2600p2_total, 4, "getP26002h")
		;
		
		tabla.size(400, 700);
		
		lblTotalSubproductos = new LabelComponent(getActivity()).size(altoComponente, 220).centrar().colorFondo(R.color.amarillo);;
		
		f.setRequeridoInicial(true);
	}
	
	protected void onCambioCgGrupo(String valor) throws Exception {
		grabarOrThrow();
	}
	
	
	public String findSiguienteNumeroProductoCap2600(Cap2000Entity cap2000) throws SQLException {
		return enaho02Service.findSiguienteNumeroProductoCap2600(cap2000);
	}	
	
	
	protected void abrirBusquedaDialog() {
		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearBusquedaDialog();
		dialogo.setParent(AbstractCap2600Fragment.this);
		
		dialogo.setTitulo("Busqueda SubProducto");

		dialogo.show(fm, "dialogTag");
	}
	
	protected void abrirP5BDialog(String codigo,String nombre, CAMPOENA02_CAP_2600 cap2600) {
		FragmentManager fm = getFragmentManager();

		DialogFragmentComponentWithoutXML dialogo = crearP2600SubproductoDialog(codigo,cap2600);
		dialogo.setParent(AbstractCap2600Fragment.this);
		
		//dialogo.setTitulo("SubProducto N° "+codigo+" - "+nombre);
		
		dialogo.setTitulo("SubProducto - "+nombre);
		
		dialogo.show(fm, "dialogTag");
	}

	
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		
		hogar = getActivityParent().getHogar();
		miembro = getActivityParent().getMiembro();				
		cap = enaho02Service.findCap2000Entity(miembro);
		
		if(adelantar) {
			MyUtil.llenarProductosPecuarios(getActivity(),enaho02Service,spnProducto,cap);
			entityToFormulario(cap, f);
			
			cargarTabla();
			
			registerForContextMenu(tabla.getListView());	
			
			if(cap!=null) {
//				p20001a  = cap.p20001a == null ? "" : cap.p20001a ;
				p20001b  = cap.p20001b == null ? "" : cap.p20001b ;
//				p20001c  = cap.p20001c == null ? "" : cap.p20001c ;	
			}
			
			if(cap == null || !p20001b.equals("2") ) {
				//enaho01AService.limpiar300A(miembro);
				getActivityParent().nextFragment(FragmentoEnaho.C02_CARATULA.ordinal());
			}
		}
		return true;//para que continue con cargarDatosOrThrow()
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
//		hogar = getActivityParent().getHogar();
//		miembro = getActivityParent().getMiembro();		
//		cap = enaho02Service.findCap2000Entity(miembro);
		
		MyUtil.llenarProductosPecuarios(getActivity(),enaho02Service,spnProducto,cap);
		entityToFormulario(cap, f);
		
		cargarTabla();
		
		registerForContextMenu(tabla.getListView());	
	
	}

	public void cargarTabla() throws SQLException {
		List<T> productos = findCap2600ProductoEntity(cap);	
		int total_subproductos = 0;
		tabla.setData(productos);
		int i=0;
		for(CAMPOENA02_CAP_2600 cap2600 : productos) {
			int color =0;
			if(cap2600.completo!=null && cap2600.completo.equals("1")) {
				color = COLOR_COMPLETO;
			}
			else {
				color = COLOR_INCOMPLETO;
			}
			
			String c26002h = cap2600.p26002h == null ? "": cap2600.p26002h;
			if(!c26002h.isEmpty()) {
				total_subproductos += Integer.parseInt(c26002h);	
			}
			String c2600b = cap2600.p2600b == null ? "" : cap2600.p2600b;
			if(c2600b.equals("4125") && prodqueso == null) {
				prodqueso = new ProductoEntity();
			}						
			else if(c2600b.equals("4119") && prodmantequilla == null) {
				prodmantequilla = new ProductoEntity();
			}
			
			tabla.setCellColor(i++, -1, COLOR_FONDO , true, 16, color);
		
		}
		
		lblTotalSubproductos.setText(""+total_subproductos);
	}
	
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		
		try {

			
			if (view.equals(tabla.getListView())) {				
				menu.add(0, 1, 1, "Modificar Detalle");
				menu.add(0, 2, 2, "Eliminar");
			}
		} catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
	}
	
	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;
				
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
			
			if (item.getGroupId() == 0) {
											
				final CAMPOENA02_CAP_2600 e = (CAMPOENA02_CAP_2600) info.targetView.getTag();
				
				switch (item.getItemId()) {
				case 1:					
					abrirP5BDialog(e.getP2600a(), e.getProducto(),e);
					break;
				case 2:	
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Desea eliminar el subproducto "+e.getProducto());
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						
						@Override
						public void onCerrar() throws Exception {
							cargarTabla();
						}
						
						@Override
						public void onCancelar() throws Exception {
							// TODO Auto-generated method stub
							
						}
						
						@Override
						public boolean onAceptar() throws Exception {
							eliminarCapProducto(cap, e.getP2600a());
						
							if(e.p2600b.equals("4125")) {
								prodqueso = null;
							}						
							else if(e.p2600b.equals("4119")) {
								prodmantequilla = null;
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
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		
		Integer faltantes = enaho02Service.EstadoIncompletoCap2600PersonaEntity(hogar, miembro.p201);
		if (faltantes !=0) {
			getCuestionarioContext().mostrarMensaje("Falta terminar el diligenciamiento de los registros de color rojo");
			return false;
		}
		return f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return true;
	}
	
	public final void limpiarGrupoProgramas() throws Exception {
	}
		
														
	protected abstract List<T> findCap2600ProductoEntity(Cap2000Entity cap) throws SQLException ;
	protected abstract DialogFragmentComponentWithoutXML crearBusquedaDialog();
	protected abstract DialogFragmentComponentWithoutXML crearP2600SubproductoDialog(String codigoRenglon, CAMPOENA02_CAP_2600 cap2600);
	protected abstract void eliminarCapProducto(Cap2000Entity cap2000, String codigo)  throws Exception;

	}