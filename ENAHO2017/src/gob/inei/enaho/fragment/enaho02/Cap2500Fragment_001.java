package gob.inei.enaho.fragment.enaho02;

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
import gob.inei.enaho.fragment.enaho02.dialog.P2500BDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ProductoPecuario;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.sql.SQLException;
import java.util.List;

import util.android.form.respuesta.EditTextInput;
import util.android.window.OnAceptarCancelarListener;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class Cap2500Fragment_001 
extends Enaho02Fragment {
	
	private static final String FRAGMENTO = "02_2500_1";
	private RegistroImpl rlt;
	
	private TableComponentEnaho1 tcProdForestal;
	GridComponentEnaho grid2500B;
	public LabelComponent lblTotalProductos;
	public LabelComponent lblTitulo;
	
	ButtonComponent btnP2500B;
	
	public TextField txtP2500A;	
	Input1 inP2500A;
	
	public TextField txtP2500B;
	Input1 inP2500B;
	
	@FieldAnnotation(orderIndex = 1)
	public TextField txtProducto;
	Input1 inProducto;
	
	public Hogar hogar;
	Formulario f;
	protected Cap2000Entity cap2000;
	private String p20001a;
	private String p20001b;
	private String p20001c;
	ButtonComponent btnAgregar;
	
	protected Cap200Entity miembro;
	
	private static final int COLOR_COMPLETO = R.color.green_enapres;
	private static final int COLOR_INCOMPLETO = R.color.red;
	private static final int COLOR_FONDO = R.color.blanco;
	
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 2500";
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
				enaho02Service.guardarCap2500(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		lblTotalProductos = new LabelComponent(getActivity()).size(altoComponente, 220).centrar().colorFondo(R.color.amarillo);;
		
		txtP2500A = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly().centrar();	
		inP2500A = new TextFieldInput(txtP2500A);
		f.agregar("P2500A", inP2500A);
		
		grid2500B = new GridComponentEnaho(this.getActivity(),2);
		
		grid2500B.agregarLabelComponent(R.string.campoena02_cap_2500b, altoComponente, 280);
		txtProducto = grid2500B.agregarTextField(altoComponente, 300).readOnly(true);
		inProducto = new EditTextInput(txtProducto);
		f.agregar("PRODUCTO", inProducto);
		
		
		txtP2500B = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();  
		inP2500B = new EditTextInput(txtP2500B)	;
		f.agregar("P2500B", inP2500B);
		
		btnP2500B = new ButtonComponent(getActivity());
		btnP2500B.setSize(300, altoComponente);
		btnP2500B.setText("Buscar");
		btnP2500B.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				P2500BDialog d = new P2500BDialog(Cap2500Fragment_001.this);
				d.setTitulo("Seleccione una especie ");
				FragmentManager fm = getFragmentManager();	
				d.show(fm, "dialog");
			}
		});	
		
		grid2500B.agregarLabelComponent(0, altoComponente, 200);
		grid2500B.addComponent(btnP2500B);
		
		tcProdForestal = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 700)
				.dataColumHeight(65).headerHeight(65).headerTextSize(17));
				
		tcProdForestal.addHeader(R.string.campoena02_cap_2300_orden, 0.2f);
		tcProdForestal.addHeader(R.string.campoena02_cap_2500c1, 1.5f);
		tcProdForestal.addHeader(R.string.campoena02_cap_2500c2, 0.5f);
	
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setSize(280, altoComponente+10);
		btnAgregar.setText("Agregar Producto");
		btnAgregar.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				try {
					if (inProducto.getValor()==null || inProducto.getValor().equals("")) {
						getCuestionarioContext().mostrarMensaje("Ingrese los campos requeridos");
					}
						 else {
							 inP2500A.setValor(enaho02Service.findSiguienteNumeroCap2500(hogar, miembro.p201));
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
		List<ProductoPecuario> lista = null;
		try {
			lista = enaho02Service.listaProdPecuario(hogar, miembro.p201);			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		tcProdForestal.setData(lista, "id","getDescripcion","p25002o3");
		
		int total_productos = 0;		
		int i=0;
		for(ProductoPecuario cap2600 : lista) {
			int color =0;
			if(cap2600.p25002o3!=null && !cap2600.p25002o3.isEmpty()) {
				color = COLOR_COMPLETO;
			}
			else {
				color = COLOR_INCOMPLETO;
			}			
			String c26002h = cap2600.p25002o3 == null ? "": cap2600.p25002o3;
			if(!c26002h.isEmpty()) {
				total_productos += Integer.parseInt(c26002h);	
			}
			tcProdForestal.setCellColor(i++, -1, COLOR_FONDO , true, 16, color);		
		}
		lblTotalProductos.setText(""+total_productos);
		
	}
	
	protected void abrirMenu(CuestionarioFragmentActivity a) {
		a.irMenuEnaho01B();
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view, ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);				
		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;		
		ProductoPecuario cap2500 = (ProductoPecuario) info.targetView.getTag();	
		menu.add(0, 1, 1, "Modificar Producto Pecuario "+ cap2500.producto);
		menu.add(0, 2, 1, "Eliminar Producto Pecuario "+ cap2500.producto);		
	}
	
	public void onSelectedArbolPanel(String codigo, String descripcion) throws Exception {		
		inP2500B.setValor(codigo);
		//inProducto.setValor(descripcion);
		if (codigo.equals("3900")) {
			inProducto.setValor("");
			getCuestionarioContext().mostrarMensaje("Escriba el producto Otro Pecuario");
			txtProducto.readOnly(false);
			//inProducto.setSoloLectura(false);
		} else inProducto.setValor(descripcion);
	}

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;				
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();			
			if (item.getGroupId() == 0) {											
				final ProductoPecuario p = (ProductoPecuario) info.targetView.getTag();				
				switch (item.getItemId()) {
				case 2:
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Desea eliminar el producto "+ p.producto);
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {						
						@Override
						public void onCerrar() throws Exception {
							cargarTabla();
						}
						
						@Override
						public void onCancelar() throws Exception {
						}
						
						@Override
						public boolean onAceptar() throws Exception {
							
							enaho02Service.deleteCalculos(hogar, miembro.p201, "2500", p.p2500a);
							enaho02Service.deleteCalculos2600(cap2000, p.p2500b);
							enaho02Service.eliminarCap2500PersonaHogar(hogar, miembro.p201, p.p2500a);
							enaho02Service.eliminarCap2600ProductoByProducto(cap2000,p.p2500b);
							
							
							Integer maxCod = enaho02Service.findMaxNumeroPersonaCap2500(hogar, miembro.p201);
							Integer icambio = Integer.valueOf(p.p2500a);
							
							for (int i = icambio+1; i <= maxCod; i++) {
								enaho02Service.updateOrdenarCap2500PersonaHogar(hogar, miembro.p201, i);
								enaho02Service.updateOrdenCalculos(hogar, miembro.p201, "2500", i);
							}
							Integer maxCod2600 = enaho02Service.findMaxNumeroPersonaCap2600(hogar, miembro.p201);
							Integer countCod2600 = enaho02Service.countPersonaCap2600(hogar, miembro.p201);
							Boolean bExiste;
							Boolean bPrimero;
							
							for (int i = 1; i <= countCod2600; i++) {
								bExiste=enaho02Service.findPersonaCap2600ById(hogar, miembro.p201, i);
								if (!bExiste) {
									bPrimero=true;
									for (int j = i+1; j <= maxCod2600; j++) {
										if (enaho02Service.findPersonaCap2600ById(hogar, miembro.p201, j) && bPrimero) {
											enaho02Service.updateOrdenarCap2600PersonaHogar(hogar, miembro.p201, i, j);
											enaho02Service.updateOrdenCalculos(hogar, miembro.p201, "2600", i, j);
											bPrimero=false;
										}
									}
								}
							}
							return true;
						}
					});
					d.show();
					break;
						
				case 1:	
					getActivityParent().setP2500A(p.p2500a);					
					getActivityParent().setId2500(p.id);					
					((CuestionarioFragmentActivity) getActivity()).nextFragment(FragmentoEnaho.CAP2500_2.ordinal());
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
	protected void addComponents(LinearLayout contenedor) throws Exception {
		LabelComponent lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena02_cap_2500);
		contenedor.addView(createQuestionSection(lblTitulo));
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2500_hint,grid2500B.component(),btnAgregar));
		LabelComponent lbl = new LabelComponent(getActivity()).size(altoComponente, 480).negrita().centrar().colorFondo(R.color.celesteclarito);
		lbl.setText("Total Producción Pecuaria S/. : ");
		LinearLayout ly = createLy(LinearLayout.HORIZONTAL,Gravity.CENTER, lbl,lblTotalProductos);
		contenedor.addView(createQuestionSection(0, tcProdForestal.getTableView(),ly));		
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		Integer val = tcProdForestal.getData().size();
		if (val == 0) {
			getCuestionarioContext().mostrarMensaje("Debe ingresar por lo menos un producto pecuario");
			return false;		
		}
		
		Integer faltantes = enaho02Service.EstadoIncompletoCap2500PersonaEntity(hogar, miembro.p201);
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
		return FragmentoEnaho.CAP2600_1.ordinal();
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		cap2000 = enaho02Service.findCap2000Entity(miembro);
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		hogar = a.getHogar();
		inProducto.setValor("");
		cargarTabla();
		registerForContextMenu(tcProdForestal.getListView());		
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(adelantar) {
			miembro = getActivityParent().getMiembro();
			cap2000 = enaho02Service.findCap2000Entity(miembro);
			p20001a  = cap2000.p20001a;  if (p20001a==null) p20001a="";
			p20001b  = cap2000.p20001b;  if (p20001b==null) p20001b="";
			p20001c  = cap2000.p20001c;  if (p20001c==null) p20001c="";	
			
			if(p20001b.equals("2")) {
				return true;
			}
			if( !p20001b.equals("2") ) {
				enaho02Service.limpiar2500(miembro);
				enaho02Service.limpiar2600(miembro);
				enaho02Service.limpiar2700(miembro);
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2500");
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2600");
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2700");
				getActivityParent().nextFragment(FragmentoEnaho.CAP2800_A.ordinal());
			}
		}
		return true;//para que continue con cargarDatosOrThrow()
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho02(miembro, "2500", "01", this);
	}
}
