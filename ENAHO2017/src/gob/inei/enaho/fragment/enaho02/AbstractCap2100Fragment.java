package gob.inei.enaho.fragment.enaho02;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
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
import gob.inei.enaho.fragment.enaho02.dialog.P2100BDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2100;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ProductoE02_601;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import util.android.form.respuesta.EditTextInput;
import util.android.window.OnAceptarCancelarListener;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.annotation.SuppressLint;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;

public abstract class AbstractCap2100Fragment<T extends CAMPOENA02_CAP_2100> 
extends Enaho02Fragment {
	
	public LabelComponent lblTitulo;
	
	ButtonComponent btnP2100;
	GridComponentEnaho grid2003B;
	
	ButtonComponent btnAgregar;
	
	public TextField txtP2300A;
	Input1 inP2003A;
	
	public TextField txtP2300B;
	Input1 inP2003B;
	
	public ButtonComponent btnAgregarProducto;
	public TableComponentEnaho1 tabla;
	
	
	@FieldAnnotation(orderIndex = 1)
	public TextField txtProducto;
	Input1 inProducto;

	public Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();

	public Hogar hogar;
	public LabelComponent lblTotalProductos;
	
	Formulario f;
	protected Cap200Entity miembro;
	private CAMPOENA02_CAP_2100 cap;
	
	private static final int COLOR_COMPLETO = R.color.green_enapres;
	private static final int COLOR_INCOMPLETO = R.color.red;
	private static final int COLOR_FONDO = R.color.blanco;
	private static final int COLOR_FONDO_601 = R.color.super_light_sky;
	
	protected abstract void onDespuesGuardar() throws SQLException;

	@SuppressLint("ClickableViewAccessibility") @Override
	protected void buildFields() throws Exception {
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				enaho02Service.guardarCap2100(reg);
				onDespuesGuardar();
			}
		});
		// TODO INICIALIZAR COMPONENTES AQUI
		txtP2300A = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly().centrar();	
		inP2003A = new TextFieldInput(txtP2300A)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				
				return null;
			}
		})
		;
		f.agregar("P2100A", inP2003A);
		
		grid2003B = new GridComponentEnaho(this.getActivity(),2);		
		grid2003B.agregarLabelComponent(R.string.campoena02_cap_2100p0a, altoComponente, 200);
		txtProducto = grid2003B.agregarTextField(altoComponente, 300).readOnly();
		inProducto = new EditTextInput(txtProducto);

		f.agregar("PRODUCTO", inProducto);
		
		txtP2300B = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();  
		inP2003B = new EditTextInput(txtP2300B)	;
		f.agregar("P2100B", inP2003B);
		
		btnP2100 = new ButtonComponent(getActivity());
		btnP2100.setSize(300, altoComponente);
		btnP2100.setText("Buscar");
		btnP2100.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
					P2100BDialog d = new P2100BDialog(AbstractCap2100Fragment.this);
					d.setTitulo("Seleccione un cultivo");
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
			}
		});	
		
		grid2003B.agregarLabelComponent(0, altoComponente, 200);
		grid2003B.addComponent(btnP2100);
		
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
							 inP2003A.setValor(enaho02Service.findSiguienteNumeroCap2100(hogar, miembro.p201));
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
		
		///
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena02_cap_2100);
		
		//1
		btnAgregarProducto= new ButtonComponent(getActivity());
		btnAgregarProducto.setSize(280, altoComponente+10);
		btnAgregarProducto.setText("Agregar Producto");
		btnAgregarProducto.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
				try {	
					String cRenglon = findSiguienteNumeroPersonaCap2100(hogar, miembro.p201);
					abrirP1ADialog(cRenglon);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
		});
		//2
		tabla = new TableComponentEnaho1(getActivity(), this, true)
		.addHeaderProperty(R.string.campoena02_cap_2100p0a, 4, "producto")
		;
		tabla.size(400, 750);
		//
		lblTotalProductos = new LabelComponent(getActivity()).size(altoComponente, 220).centrar().colorFondo(R.color.amarillo);
	}
	
	protected void onCambioCgGrupo(String valor) throws Exception {
		grabarOrThrow();
	}
	
	protected abstract String findSiguienteNumeroPersonaCap2100(Hogar hogar, String codperso) throws SQLException;

	
	protected void abrirP1ADialog(String codigo) {
		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearP1ADialog(codigo);
		dialogo.setParent(AbstractCap2100Fragment.this);

		dialogo.setTitulo("Producción N° "+codigo);

		dialogo.show(fm, "dialogTag");
	}

	protected void abrirP1BDialog(String codigo, String producto) {
		FragmentManager fm = getFragmentManager();

		DialogFragmentComponentWithoutXML dialogo = crearCap2100ProdDialog(codigo);
		dialogo.setParent(AbstractCap2100Fragment.this);

		dialogo.setTitulo(producto);

		dialogo.show(fm, "dialogTag");
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		
		hogar = this.getActivityParent().getHogar();
		miembro = getActivityParent().getMiembro();
		cap = enaho02Service.findCap2100Entity(miembro);
		entityToFormulario(cap, f);
		inProducto.setValor("");
		cargarTabla();
		registerForContextMenu(tabla.getListView());

	}
	public final void cargarTabla() throws SQLException {
		List<T> personas = findCap2100PersonaEntity(hogar);	
		tabla.setData(personas);
		//Pintar
		int total_productos = 0;
		int i=0;
		Boolean mensaje601 = false;
		for(T cap2100 : personas) {
			int color =0;
			if(cap2100.p21002m!=null) {
				color = COLOR_COMPLETO;
			}
			else {
				color = COLOR_INCOMPLETO;
			}
			String c21002n = cap2100.p21002n == null ? "": cap2100.p21002n;
			if(!c21002n.isEmpty()) {
				total_productos += Integer.parseInt(c21002n);
			}
			//tabla.setCellColor(i++, -1, COLOR_FONDO , true, 16, color);	
			
			if(cap2100.p21002m!=null) {
				try {
					if (findProductos601(hogar, cap2100.p21002e, cap2100.p2100b) > 0) 
					{
						tabla.setCellColor(i, -1, COLOR_FONDO_601 , true, 16, color);
						mensaje601 = true;
					}
				}
				catch(Exception ex) {
					getCuestionarioContext().mostrarMensaje(ex.getMessage());
				}
			} 
			else 
				tabla.setCellColor(i, -1, COLOR_FONDO , true, 16, color);
			i++;
			
		}
		
		if (mensaje601) {
			ToastMessage.msgBox(getActivity(), "Revise en los productos marcados su autoconsumo en el cap 601",
			ToastMessage.MESSAGE_INFO,
			ToastMessage.DURATION_SHORT);//ToastMessage.DURATION_LONG);
		}
		
		lblTotalProductos.setText(""+total_productos);
		
	}
	
	public Integer findProductos601(Hogar hogar, BigDecimal p21002e, String p2100b) throws SQLException {
		Integer resultado = 0;
		ProductoE02_601 prod = enaho02Service.findProducto02Entity(p2100b);
		if (prod != null) {
			if ( p21002e.compareTo(BigDecimal.ZERO) != 0 ) {
				if (p2100b.equals("1127") || p2100b.equals("1152") || p2100b.equals("1424") || p2100b.equals("1432") || p2100b.equals("1610")) {
					if (enaho02Service.findProductos02in601(hogar, enaho02Service.findProducto02Entity(p2100b).p601a.substring(0, 2)) == 0) resultado = 2;				
				}
				else if (enaho02Service.findProduct02in601(hogar, p2100b) == 0) resultado = 1;
			}
		}
		return resultado;
	}
	
	public void onSelectedArbolPanel(String codigo, String descripcion) throws Exception {
		inP2003B.setValor(codigo);
		//inProducto.setValor(descripcion);
		if (codigo.equals("1399") || codigo.equals("1299") || codigo.equals("1199") || codigo.equals("1699")) {
			inProducto.setValor("");
			getCuestionarioContext().mostrarMensaje("Escriba el producto Otro");
			txtProducto.readOnly(false);
		} else inProducto.setValor(descripcion);
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view, ContextMenuInfo menuInfo) {
		
		super.onCreateContextMenu(menu, view, menuInfo);
		try {
			if (view.equals(tabla.getListView())) {
				
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				CAMPOENA02_CAP_2100 cap2100 = (CAMPOENA02_CAP_2100) info.targetView.getTag();

				menu.add(0, 1, 1, "Modificar Producto Agrícola "+ cap2100.getProducto());
				menu.add(0, 2, 2, "Eliminar Producto Agrícola "+ cap2100.getProducto());				
//				if(cap2100.p21002m!=null) {
//					Integer temp = findProductos601(hogar, cap2100.p21002e, cap2100.p2100b);
//					if (temp == 1)
//						menu.add(0, 3, 3, "Verificar Autoconsumo Cap 601 "+ cap2100.getProducto());
//					if (temp == 2)
//						menu.add(0, 4, 4, "Verificar Autoconsumo Cap 601 "+ cap2100.getProducto());
//				}				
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
											
				final CAMPOENA02_CAP_2100 e = (CAMPOENA02_CAP_2100) info.targetView.getTag();

				switch (item.getItemId()) {
				case 1:					
					abrirP1BDialog(e.getP2100a(), e.getProducto());
					break;
				case 2:	
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Desea eliminar el renglón: "+e.getProducto());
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
							eliminarCapPersona(hogar,e.getCodperso(),  e.getP2100a());
							return true;
						}
					});
					d.show();
					break;
					/*
				case 3:					
					ProductoE02_601 prod = enaho02Service.findProducto02Entity(e.p2100b);
					// metodo para agregar en caso no exista tendremos 2 casos
					Cap601Entity c601 = enaho02Service.findCap601Entity(hogar, prod.p601a==null?"":prod.p601a, prod.produc61==null?"":prod.produc61);
					if (c601==null) {
						if (prod.p601a!=null) abrirDialog(prod.p601a,e.getProducto(), false, enaho02Service.findProducto61(prod.p601a.substring(0,1), prod.p601a.substring(2,3))); //buscar producto x codigo
						else {
							//ProductoEntity prod601 = enaho02Service.findProducto601(prod.produc61);
							String grupo = enaho02Service.findProductoinAnexo(prod.produc61);
							Integer otros = enaho02Service.findProductosOtrosin601(hogar,grupo);							
							if (otros > 0 ) {
								abrirDialog(grupo+NumberUtil.intToString(otros+1, 2),e.getProducto(), true, prod.produc61);
							} else {
								abrirDialog(grupo+NumberUtil.intToString(enaho02Service.findMaxIteminProducto(grupo)+1, 2),e.getProducto(), true, prod.produc61);
							}
							
						}
					} else abrirDialog(c601.p601a,e.getProducto(), false, "");	
					break;					
				case 4:					
					ProductoE02_601 prod2 = enaho02Service.findProducto02Entity(e.p2100b);
					//Cap601Entity c6012 = enaho02Service.findCap601Entity(hogar, prod2.p601a, prod2.produc61);
					abrirDialog02(prod2.p601a.substring(0,2) ,e.getProducto());
					break;
					*/	
				}
				
			}
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}
	/*
	protected void abrirDialog(String codigo, String descripcion, Boolean otro, String codProducto) {		
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentItem dialogo = crearDialog(codigo, descripcion, otro, codProducto);		
		dialogo.setParent(this);		
		dialogo.setTitulo(codigo+". "+descripcion);
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentItem crearDialog(String codigo, String descripcion, Boolean otro, String codProducto) {
		P601ADialog d = new P601ADialog(codigo, AbstractCap2100Fragment.this, descripcion, otro, codProducto);
		return d;
	}
	
	protected void abrirDialog02(String codigo, String descripcion) {		
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentItem dialogo = crearDialog02(codigo);
		dialogo.setParent(this);
		dialogo.setTitulo(codigo+". "+descripcion);
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentItem crearDialog02(String codigo) {
		P601Dialog d = new P601Dialog(codigo, AbstractCap2100Fragment.this);
		return d;
	}
*/
	@Override
	public boolean grabarOrThrow() throws Exception {
		
		Integer faltantes = enaho02Service.EstadoIncompletoCap2100PersonaEntity(hogar, miembro.p201);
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

	protected abstract List<T> findCap2100PersonaEntity(Hogar hogar);
	protected abstract DialogFragmentComponentWithoutXML crearP1ADialog(String codigoRenglon);
	protected abstract DialogFragmentComponentWithoutXML crearCap2100ProdDialog(String codigoRenglon);
	protected abstract void eliminarCapPersona(Hogar hogar, String codigoPersona, String codigo)  throws Exception;
}