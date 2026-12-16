package gob.inei.enaho.fragment.enaho02;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho02Fragment;
import gob.inei.enaho.fragment.enaho02.dialog.P2200BDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2200;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.List;

import util.android.form.respuesta.EditTextInput;
import util.android.window.OnAceptarCancelarListener;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.annotation.SuppressLint;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public abstract class AbstractCap2200Fragment<T extends CAMPOENA02_CAP_2200>
extends Enaho02Fragment {
	
	public LabelComponent lblTitulo;
	
	ButtonComponent btnP2300B;
	GridComponentEnaho grid2003B;
	
	ButtonComponent btnAgregar;
	
	public TextField txtP2300A;
	Input1 inP2003A;
	
	public TextField txtP2300B;
	Input1 inP2003B;
	
	public LinearLayout ly2200_tabla;
	
	@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rgP0;
	Input1 inP0;
	
	@FieldAnnotation(orderIndex = 2)
	public TextField txtProducto;
	Input1 inProducto;
	
	//borrar
	public ButtonComponent btnAgregarProducto;
	//
	public TableComponentEnaho1 tabla;
	
	public Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();

	public Hogar hogar;
	public LabelComponent lblTotalProductos;
	
	Formulario f;
	Formulario f2200;
	protected Cap200Entity miembro;
	private CAMPOENA02_CAP_2200 cap;
	private Cap2000Entity cap2000;
	
	private static final int COLOR_COMPLETO = R.color.green_enapres;
	private static final int COLOR_INCOMPLETO = R.color.red;
	private static final int COLOR_FONDO = R.color.blanco;
	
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
				enaho02Service.guardarCap2200(reg);
				onDespuesGuardar();
			}
		});
		
		f2200 = new Formulario(this.getCuestionarioContext());
		f2200.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				enaho02Service.guardarCap2000(reg);
			}
		});
		
		// TODO INICIALIZAR COMPONENTES AQUI
		txtP2300A = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly().centrar();	
		inP2003A = new TextFieldInput(txtP2300A);
		
		f.agregar("P2200A", inP2003A);
		
		grid2003B = new GridComponentEnaho(this.getActivity(),2);		
		grid2003B.agregarLabelComponent(R.string.campoena02_cap_2100p0ax, altoComponente, 200);
		txtProducto = grid2003B.agregarTextField(altoComponente, 300).readOnly();
		inProducto = new EditTextInput(txtProducto);

		f.agregar("PRODUCTO", inProducto);
		
		
		txtP2300B = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();  
		inP2003B = new EditTextInput(txtP2300B)	;
		f.agregar("P2200B", inP2003B);
		
		btnP2300B = new ButtonComponent(getActivity());
		btnP2300B.setSize(300, altoComponente);
		btnP2300B.setText("Buscar");
		btnP2300B.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
					P2200BDialog d = new P2200BDialog(AbstractCap2200Fragment.this);
					d.setTitulo("Seleccione un SubProducto");
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
			}
		});	
		
		grid2003B.agregarLabelComponent(0, altoComponente, 200);
		grid2003B.addComponent(btnP2300B);
		
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setSize(WRAP_CONTENT, altoComponente+10);
		btnAgregar.setText("Agregar SubProducto");
		btnAgregar.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				try {
					//getActivityParent().setP2300A("");
					if (inProducto.getValor()==null || inProducto.getValor().equals("")) {
						getCuestionarioContext().mostrarMensaje("Ingrese los campos requeridos");
					}
						 else {
							 inP2003A.setValor(enaho02Service.findSiguienteNumeroCap2200(hogar, miembro.p201));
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
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena02_cap_2200);
		//0
		rgP0 = new RadioGroupOtherField(getActivity(),
				R.string.campoena01a_cap_300p302a_1,
				R.string.campoena01a_cap_300p302a_2);		
		inP0 = new RadioGroupOtherFieldInput(rgP0)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				Integer registrosEnaho02 = enaho02Service.countCap2200(miembro);
				if(valor.contains("2") && registrosEnaho02>0) {

					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Eliminar Cap. 2200");
					d.setMensaje("Seleccionó la opción No, desea elminar la información ingresada?");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}
						@Override
						public void onCancelar() throws Exception {
						}
						@Override
						public boolean onAceptar() throws Exception {
							
							enaho02Service.limpiar2200(miembro);
							enaho02Service.limpiarDetalleCalculoxCap(miembro, "2200");
							return true;
						}
						});
					d.show();
					return "";
				}
				return null;
			}
		})
		
		
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(!valor.isEmpty()) {
					boolean val = valor.equals("2");
					if(val) {
						ly2200_tabla.setVisibility(View.GONE);
					}
					else {
						ly2200_tabla.setVisibility(View.VISIBLE);
					}					
				}
			}
		})
		;
		inP0.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				//Completos
				int incompletos =enaho02Service.EstadoIncompletoCap2200PersonaEntity(hogar, miembro.p201);
				
				if (incompletos!=0) {
					return "Falta terminar el diligenciamiento de los registros de color rojo";
				}
				return null;
			}
		});
		f2200.agregar("P2200",inP0);
		
		
		btnAgregarProducto= new ButtonComponent(getActivity());
		btnAgregarProducto.setSize(WRAP_CONTENT, altoComponente+10);
		btnAgregarProducto.setText("Agregar SubProducto");
		btnAgregarProducto.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
				try {	
					String cRenglon = findSiguienteNumeroPersonaCap2200(hogar, miembro.p201);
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
		.addHeaderProperty(R.string.campoena02_cap_2200p0b, 4, "producto")
		;
		tabla.size(400, 750);
		//total
		lblTotalProductos = new LabelComponent(getActivity()).size(altoComponente, 220).centrar().colorFondo(R.color.amarillo);
		
		f2200.setRequeridoInicial(true);
	}
	
	protected void onCambioCgGrupo(String valor) throws Exception {
		grabarOrThrow();
	}
	
	protected abstract String findSiguienteNumeroPersonaCap2200(Hogar hogar, String codperso) throws SQLException;

	
	protected void abrirP1ADialog(String codigo) {
		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearP1ADialog(codigo);
		dialogo.setParent(AbstractCap2200Fragment.this);

		dialogo.setTitulo("SubProducción N° "+codigo);

		dialogo.show(fm, "dialogTag");
	}

	protected void abrirP1BDialog(String codigo, String subproducto) {
		FragmentManager fm = getFragmentManager();

		DialogFragmentComponentWithoutXML dialogo = crearCap2200ProdDialog(codigo);
		dialogo.setParent(AbstractCap2200Fragment.this);

		dialogo.setTitulo(subproducto);

		dialogo.show(fm, "dialogTag");
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		
		hogar = this.getActivityParent().getHogar();
		miembro = getActivityParent().getMiembro();
		cap = enaho02Service.findCap2200Entity(miembro);
		entityToFormulario(cap, f);
		
		cap2000 = enaho02Service.findCap2000Entity(miembro);
		entityToFormulario(cap2000, f2200);
		
		inProducto.setValor("");
		cargarTabla();
		registerForContextMenu(tabla.getListView());	
	}

	public final void cargarTabla() {
		List<T> personas = findCap2200PersonaEntity(hogar);
		tabla.setData(personas);
		//Pintar
		int total_productos = 0;
		int i=0;
		for(T cap2200 : personas) {
			int color =0;
			if(cap2200.p22002g!=null) {
				color = COLOR_COMPLETO;
			}
			else {
				color = COLOR_INCOMPLETO;
			}
			String c22002h = cap2200.p22002h == null ? "": cap2200.p22002h;
			if(!c22002h.isEmpty()) {
				total_productos += Integer.parseInt(c22002h);
			}
			tabla.setCellColor(i++, -1, COLOR_FONDO , true, 16, color);		
		}
		lblTotalProductos.setText(""+total_productos);
	}
	
	public void onSelectedArbolPanel(String codigo, String descripcion) throws Exception {		
		inP2003B.setValor(codigo);
		//inProducto.setValor(descripcion);
		if (codigo.equals("4199") || codigo.equals("4299")) {
			inProducto.setValor("");
			getCuestionarioContext().mostrarMensaje("Escriba el producto Otro");
			txtProducto.readOnly(false);
		} else inProducto.setValor(descripcion);
	}	
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view, ContextMenuInfo menuInfo) {
		
		super.onCreateContextMenu(menu, view, menuInfo);
		try {
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
			if (view.equals(tabla.getListView())) {								
				CAMPOENA02_CAP_2200 cap2200 = (CAMPOENA02_CAP_2200) info.targetView.getTag();
				menu.add(0, 1, 1, "Modificar SubProducto Agrícola "+ cap2200.getProducto());
				menu.add(0, 2, 2, "Eliminar SubProducto Agrícola "+ cap2200.getProducto());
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
											
				final CAMPOENA02_CAP_2200 e = (CAMPOENA02_CAP_2200) info.targetView.getTag();

				switch (item.getItemId()) {
				case 1:
					abrirP1BDialog(e.getP2200a(), e.getProducto());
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
							eliminarCapPersona(hogar,e.getCodperso(),  e.getP2200a());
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
		////return f.guardar();
		return f2200.guardar();
		//return true;
	}

	@Override
	public boolean grabarSinValidar() throws Exception {
		return true;
	}

	protected abstract List<T> findCap2200PersonaEntity(Hogar hogar);
	protected abstract DialogFragmentComponentWithoutXML crearP1ADialog(String codigoRenglon);
	protected abstract DialogFragmentComponentWithoutXML crearCap2200ProdDialog(String codigoRenglon);
	protected abstract void eliminarCapPersona(Hogar hogar, String codigoPersona, String codigo)  throws Exception;
}