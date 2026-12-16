package gob.inei.enaho.fragment.enaho02;

import java.sql.SQLException;
import java.util.List;

import android.content.Context;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho02Fragment;
import gob.inei.enaho.fragment.enaho02.dialog.P2300BDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ProductoForestal;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.android.form.respuesta.EditTextInput;
import util.android.window.OnAceptarCancelarListener;
import util.exception.ManejarExcepcion;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap2300Fragment_001 
extends Enaho02Fragment {
	
	private static final String FRAGMENTO = "02_2300_1";
	private RegistroImpl rlt;
	
	private TableComponentEnaho1 tcProdForestal;
	GridComponentEnaho grid2003B;
	public Hogar hogar;
	public LabelComponent lblTotalProductos;
	
	protected Cap2000Entity cap2000;
	private String p20001a;
	private String p20001b;
	private String p20001c;
	
	ButtonComponent btnAgregar;
	public LabelComponent lblTitulo;
	ButtonComponent btnP2300B;
	
	public TextField txtP2300A;
	Input1 inP2003A;
	
	public TextField txtP2300B;
	Input1 inP2003B;
	
	private static final int COLOR_COMPLETO = R.color.green_enapres;
	private static final int COLOR_INCOMPLETO = R.color.red;
	private static final int COLOR_FONDO = R.color.blanco;
	
	@FieldAnnotation(orderIndex = 1)
	public TextField txtProducto;
	Input1 inProducto;
	
	protected Cap200Entity miembro;
	Formulario f;
	
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 2300";
	}
	
	@Override
	protected void buildFields() throws Exception {
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				String c = hogar.getVivienda().getConglomerado().getCodigo();
				String v = hogar.getVivienda().getCodigo();
				String h = hogar.getCodigoString();				
				reg.agregar("CONGLOME", c);
				reg.agregar("VIVIENDA", v);
				reg.agregar("HOGAR", h);
				reg.agregar("CODPERSO", miembro.p201);
				enaho02Service.guardarCap2300(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		lblTotalProductos = new LabelComponent(getActivity()).size(altoComponente, 220).centrar().colorFondo(R.color.amarillo);
		
		tcProdForestal = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 780)
				.dataColumHeight(65).headerHeight(65).headerTextSize(16));
				
		tcProdForestal.addHeader(R.string.campoena02_cap_2300_orden, 0.1f);
		tcProdForestal.addHeader(R.string.campoena02_cap_2300_arbol, 0.7f);
		tcProdForestal.addHeader(R.string.campoena02_cap_2300_venta, 0.3f);
		tcProdForestal.addHeader(R.string.campoena02_cap_2300_consumo, 0.3f);
		tcProdForestal.addHeader(R.string.campoena02_cap_2300_total, 0.3f);
		
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena02_cap_2300);
		
		txtP2300A = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly().centrar();	
		inP2003A = new TextFieldInput(txtP2300A)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				return null;
			}
		})
		;
		f.agregar("P2300A", inP2003A);
		
		grid2003B = new GridComponentEnaho(this.getActivity(),2);		
		grid2003B.agregarLabelComponent(R.string.campoena02_cap_2300b_nombre_arbol, altoComponente, 280);
		txtProducto = grid2003B.agregarTextField(altoComponente, 300).readOnly(true);
		inProducto = new EditTextInput(txtProducto);
		f.agregar("PRODUCTO", inProducto);
		
		txtP2300B = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();  
		inP2003B = new EditTextInput(txtP2300B)	;
		f.agregar("P2300B", inP2003B);
		
		btnP2300B = new ButtonComponent(getActivity());
		btnP2300B.setSize(300, altoComponente);
		btnP2300B.setText("Buscar");
		btnP2300B.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
					P2300BDialog d = new P2300BDialog(Cap2300Fragment_001.this);
					d.setTitulo("Seleccione un árbol");
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
			}
		});	
		
		grid2003B.agregarLabelComponent(0, altoComponente, 200);
		grid2003B.addComponent(btnP2300B);
		
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setSize(280, altoComponente+10);
		btnAgregar.setText("Agregar Producto");
		btnAgregar.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				try {
					//getActivityParent().setP2300A("");
					if (inProducto.getValor()==null || inProducto.getValor().equals("")) {
						getCuestionarioContext().mostrarMensaje("Ingrese los campos requeridos");
					}
						 else {
							 inP2003A.setValor(enaho02Service.findSiguienteNumeroCap2300(hogar, miembro.p201));
							 boolean b  = f.guardar();
								if(b) {
										ToastMessage.msgBox(getActivity(), "GUARDADO",
										ToastMessage.MESSAGE_INFO,
										ToastMessage.DURATION_SHORT);//ToastMessage.DURATION_LONG);	
									cargarTabla();
									inProducto.setValor("");
									txtProducto.readOnly(true);
									}
								}					
					}	
				catch(Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
			}
		});
		
		
		
	}

	public void cargarTabla() {
		List<ProductoForestal> lista = null;
		try {
			lista = enaho02Service.listaProdForestal(hogar, miembro.p201);			
		} catch (SQLException e) {
			e.printStackTrace();
		}		
		tcProdForestal.setData(lista, "id","getDescripcion","p23002a","p23002b","p23002c");
		
		int total_productos = 0;		
		int i=0;
		for(ProductoForestal cap2600 : lista) {
			int color =0;
			if(cap2600.p23002c!=null && !cap2600.p23002c.isEmpty()) {
				color = COLOR_COMPLETO;
			}
			else {
				color = COLOR_INCOMPLETO;
			}			
			String c26002h = cap2600.p23002c == null ? "": cap2600.p23002c;
			if(!c26002h.isEmpty()) {
				total_productos += Integer.parseInt(c26002h);	
			}
			tcProdForestal.setCellColor(i++, -1, COLOR_FONDO , true, 16, color);		
		}
		lblTotalProductos.setText(""+total_productos);
	}
	
	public void onSelectedArbolPanel(String codigo, String descripcion) throws Exception {		
		inP2003B.setValor(codigo);
		if (codigo.equals("2099")) {
			inProducto.setValor("");
			getCuestionarioContext().mostrarMensaje("Escriba el producto Otro Forestal");
			txtProducto.readOnly(false);
			//inProducto.setSoloLectura(false);
		} else inProducto.setValor(descripcion);
	}
	
	protected void abrirMenu(CuestionarioFragmentActivity a) {
		a.irMenuEnaho01B();
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view, ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);				
		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;		
		ProductoForestal cap2600 = (ProductoForestal) info.targetView.getTag();	
		menu.add(0, 1, 1, "Modificar Producto Forestal "+ cap2600.getDescripcion());
		menu.add(0, 2, 1, "Eliminar Producto Forestal "+ cap2600.getDescripcion());		
	}
	

	@Override
	public boolean onContextItemSelected(MenuItem item) {
//		CuestionarioContext cc = (CuestionarioContext) getActivity();
		try {
			if (!getUserVisibleHint())
				return false;				
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();			
			if (item.getGroupId() == 0) {											
				ProductoForestal p = (ProductoForestal) info.targetView.getTag();	
				getActivityParent().setP2300A(p.p2300a);
				
				switch (item.getItemId()) {
				case 2:
					DialogoEliminar d = new DialogoEliminar(getActivity(), getCuestionarioContext(),p,this);
					d.setTitle("Desea eliminar el producto forestal "+ p.getDescripcion());
					d.setOnAceptarCancelarListener(d);
					d.show();
					break;
					
					//cc.mostrarMensaje("Producto forestal: "+p.getDescripcion()+" eliminado");
						
				case 1:	
					
					getActivityParent().setId2300(p.id);
					((CuestionarioFragmentActivity) getActivity()).nextFragment(FragmentoEnaho.CAP2300_2.ordinal());
					break;	
				}
			}			
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}
	
	private static class DialogoEliminar extends AceptarCancelarDialogEnaho 
	implements OnAceptarCancelarListener
	{
		ProductoForestal p;
		Cap2300Fragment_001 f;

		public DialogoEliminar(Context context,	ManejarExcepcion manejarExcepcion,ProductoForestal p, Cap2300Fragment_001 f) {
			super(context, manejarExcepcion);
			this.p=p;
			this.f=f;
		}
		
		@Override
		public void onCerrar() throws Exception {
			f.cargarTabla();
		}
		@Override
		public void onCancelar() throws Exception {
		}
		@Override
		public boolean onAceptar() throws Exception {
			f.enaho02Service.eliminarCap2300PersonaHogar(f.hogar, f.miembro.p201, p.p2300a);
			f.enaho02Service.deleteCalculos(f.hogar, f.miembro.p201, "2300", p.p2300a);
			
			Integer maxCod = f.enaho02Service.findMaxNumeroPersonaCap2300(f.hogar, f.miembro.p201);
			Integer icambio = Integer.valueOf(p.p2300a);
			
			for (int i = icambio+1; i <= maxCod; i++) {
				f.enaho02Service.updateOrdenarCap2300PersonaHogar(f.hogar, f.miembro.p201, i);
				f.enaho02Service.updateOrdenCalculos(f.hogar, f.miembro.p201, "2300", i);
			}
			return true;
		}	
		
	}

	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		contenedor.addView(createQuestionSection(lblTitulo));
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2300_subtit,grid2003B.component(),btnAgregar));
		
		LabelComponent lbl = new LabelComponent(getActivity()).size(altoComponente, 480).negrita().centrar().colorFondo(R.color.celesteclarito);
		lbl.setText("Total Producción Forestal S/. : ");
		LinearLayout ly = createLy(LinearLayout.HORIZONTAL,Gravity.CENTER, lbl,lblTotalProductos);
		contenedor.addView(createQuestionSection(0, tcProdForestal.getTableView(),ly));
		//contenedor.addView(createQuestionSection(0, Gravity.CENTER, LinearLayout.HORIZONTAL,btnAgregar));
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		Integer val = tcProdForestal.getData().size();
		if (val == 0) {
			getCuestionarioContext().mostrarMensaje("Debe ingresar por lo menos un producto forestal");
			return false;		
		}
		
		Integer faltantes = enaho02Service.EstadoIncompletoCap2300PersonaEntity(hogar, miembro.p201);
		if (faltantes !=0) {
			getCuestionarioContext().mostrarMensaje("Falta terminar el diligenciamiento de los registros de color rojo");
			return false;		
		}
		
		return true;		
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return true;
	}
	
	@Override
	public Integer getPaginaSiguiente() throws Exception {
		return FragmentoEnaho.CAP2400_1.ordinal();
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		hogar = a.getHogar();				 				
		cargarTabla();
		inProducto.setValor("");
		registerForContextMenu(tcProdForestal.getListView());
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		miembro = getActivityParent().getMiembro();
		cap2000 = enaho02Service.findCap2000Entity(miembro);
		p20001a  = cap2000.p20001a;  if (p20001a==null) p20001a="";
		p20001b  = cap2000.p20001b;  if (p20001b==null) p20001b="";
		p20001c  = cap2000.p20001c;  if (p20001c==null) p20001c="";	
		
		if(adelantar) {
			if(p20001c.equals("3")) {
				return true;
			}
			if(!p20001c.equals("3") && p20001b.equals("2") && p20001a.equals("1")) {
				enaho02Service.limpiar2300(miembro);
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2300");
				getActivityParent().nextFragment(FragmentoEnaho.CAP2400_1.ordinal());
			}
			if(!p20001c.equals("3") && !p20001b.equals("2")) {
				enaho02Service.limpiar2300(miembro);
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2300");
				getActivityParent().nextFragment(FragmentoEnaho.CAP2400_1.ordinal());
			}
		}
		else {
			if(p20001a.equals("1") && !p20001c.equals("3")) {
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2300");
				enaho02Service.limpiar2300(miembro);
				getActivityParent().nextFragment(FragmentoEnaho.CAP2200_1.ordinal());
				return true;
			}
		}
		return true;//para que continue con cargarDatosOrThrow()
	}
	
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho02(miembro, "2300", "01", this);
	}	
}
