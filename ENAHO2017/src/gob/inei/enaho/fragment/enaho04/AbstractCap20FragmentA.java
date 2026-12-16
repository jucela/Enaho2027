package gob.inei.enaho.fragment.enaho04;


import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho04Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_2;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.List;

import util.StringUtil;
import util.android.window.OnAceptarCancelarListener;
import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.graphics.Typeface;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.TextView;

public abstract class AbstractCap20FragmentA 
extends Enaho04Fragment {
	public LabelComponent lblTitulo; 
	public LinearLayout ly14;
	public TextView tvact;
	//arreglar el orden en que se ejecutan onCambioValor(). Debug a 301B0 
	
	public RadioGroupOtherField rgE10A; 
	public Input1 inE10A;
	
	public GrupoInputImpl g14;
	public GridComponentEnaho grid14;
	
	@FieldAnnotation(orderIndex=1)
	public IntegerField txtE14GT;
	public Input1 inE14GT;
	
	@FieldAnnotation(orderIndex=2)
	public SpinnerField spE14CT; 
	public SpinnerFieldInput inE14CT;
	
	@FieldAnnotation(orderIndex=3)
	public IntegerField txtE14GGT;
	public Input1 inE14GGT;
	
	@FieldAnnotation(orderIndex=4)
	public ButtonComponent btnAgregarProducto;
	public TableComponentEnaho1 tabla;
	
	public String modulo = "14";
		
	public final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	HogarService hogarService = AppContext.getServices().getHogarService();
	
	public int monto_total_producto;
	
	public Formulario f;
	public Cap200Entity miembro;
	Hogar hogar;
	CAMPOENA04_CAP_1 cap1; 
	public CAMPOENA01A_CAP_500 cap500;
	//P301A r301;
	
	boolean flagTotal;
	boolean ventana;
	
	@Override
	public String getTitulo() {
		return super.getTitulo();
	}
	
	protected String getSubtitulo(String subtituloAnterior) {
		return subtituloAnterior+" Persona="+miembro.p201;
	}
	
	protected abstract void onDespuesGuardar() throws Exception;
	
	@Override
	protected void buildFields() throws Exception {
		
		hogar = getActivityParent().getHogar();
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
					
				//getCuestionarioContext().mostrarMensaje(JsonUtil.toJSON(f));				
				enaho04Service.guardarCap10(reg);
				onDespuesGuardar();
			}
		});
			
		// TODO INICIALIZAR COMPONENTES AQUI
		//lblTitulo=new LabelComponent(this.getActivity()).size(MATCH_PARENT, MATCH_PARENT).text(R.string.campoena01a_cap_300).textSize(21).centrar().negrita().colorFondo(R.color.griscabece);
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena04_cap_10);
		
		tvact = new TextView(getActivity());
		tvact.setTextSize(18);
		tvact.setPadding(5, 8, 5, 8);
		tvact.setGravity(Gravity.CENTER);
		tvact.setTypeface(null, Typeface.BOLD);
		
		g14 = new GrupoInputImpl(null);
		
		
		rgE10A=new RadioGroupOtherField(this.getActivity(),R.string.campoena04_cap_10e10ac_1,R.string.campoena04_cap_10e10ac_2).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE10A = new RadioGroupOtherFieldInput(rgE10A)
		//.setRequeridoInicial(false)
		;
		f.agregar("ACTIVID",inE10A);
		//g14.agregar(inE10A);
		
	
		
		txtE14GT = EnahoUtil
				.getIntegerField(getActivity(), altoComponente)
				.maxLength(6)
				;
		
		OnCambioValor1Listener listener = new OnCambioValor1Listener() {			
			@Override
			
			public void onCambioValor(String valor) throws Exception {
							
					if(inE14GT.getValor()!=null && !inE14GT.isVacio() && inE14CT.getValor() != null && !inE14CT.isVacio()) {								
					
					double total = 0;	
				    int monto = Integer.parseInt(inE14GT.getValor());
				    int ofre = Integer.parseInt(inE14CT.getValor());
				    
				    if(ofre == 2) {
				    	total = Math.round(monto * obtenerFactorFrecuencia(ofre)); 				    	
				    }				    
				    else if(ofre == 1 || ofre == 3 || ofre == 4) {
				    	total = monto * obtenerFactorFrecuencia(ofre); 
				    }				    
				    
				    String val = String.valueOf((int)total);
				    inE14GGT.setValor(val);
				    //inE14GGT.requestFocus();
				    }
					else {
						inE14GGT.setValor("0");
					}
			}
		};			
		
		inE14GT = new IntegerFieldInput(txtE14GT)
		.addRestriccion(restriccion14gt())
		.setOnCambioTextoListener(listener)
		.setLongitudMaxima(7)
		;
		f.agregar("E14GT", inE14GT);		
		g14.agregar(inE14GT);	
		
		
		spE14CT = EnahoUtil.getSpinnerField(getActivity(), altoComponente,300);
		inE14CT = new SpinnerFieldInput(spE14CT);
		inE14CT
		.agregar("1", "Diario S/.")
		.agregar("2", "Semanal S/.")
		.agregar("3", "Quincenal S/.")
		.agregar("4", "Mensual S/.")
		.setOnCambioValorListener(listener)
		.setRequerido(true);
		
		f.agregar("E14CT",inE14CT);
		g14.agregar(inE14CT);
		
		txtE14GGT = EnahoUtil
				.getIntegerField(getActivity(), altoComponente)
				.maxLength(7)
				;
		inE14GGT = new IntegerFieldInput(txtE14GGT);
		inE14GGT.setSoloLectura(true);
		inE14GGT.setOmitible(true,"9999999");
		/*inE14GGT.addRestriccionInmediata(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				String val = inE14GGT.getValor();
				if(!val.isEmpty()) {
					int nval = Integer.parseInt(val);
					if(!(nval>=0 && nval < 9999999)) {
						inE14GT.setValor("");
						inE14GGT.setValor("");
						return "El monto esta fuera de rango";
					}
					
				}	
				return null;
			}
		});*/
		
		f.agregar("E14GGT", inE14GGT);
		g14.agregar(inE14GGT);		
		
		grid14 = new GridComponentEnaho(this.getActivity(),2);
		grid14.agregarLabelComponent(R.string.campoena04_cap_10e14A_valor, altoComponente, 200);
		grid14.addComponent(txtE14GT);
		grid14.agregarLabelComponent(R.string.campoena04_cap_10e14A_frecuencia, altoComponente, 200);
		grid14.addComponent(spE14CT);
		grid14.agregarLabelComponent(R.string.campoena04_cap_10e14A_mensual, altoComponente, 200);
		grid14.addComponent(txtE14GGT);	
		
		btnAgregarProducto= new ButtonComponent(getActivity());
		btnAgregarProducto.setSize(280, altoComponente+10);
		btnAgregarProducto.setText("Agregar Productos");
		btnAgregarProducto.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v)  {
				try {
	
				int nproducto = findCantidadProductosCap20(cap1,modulo);
				
				if(nproducto<=3) {
					f.guardarSinValidar();
					String norden = findSiguienteNumeroProductoCap20(cap1,modulo);
					abrirDialog(norden,modulo);										
					}
				else {
					getCuestionarioContext().mostrarMensaje("Ya se ingresaron los 4 productos. Edite o elimine uno de los productos de la lista");		
				}
				
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} 
				
				}
		});
		
		
		tabla = new TableComponentEnaho1(getActivity(), this, true)		
		//.addHeaderProperty(R.string.NRO, 1, "getCodigo")
		
		.addHeaderProperty(R.string.campoena04_cap_10e14A_producto, 1, "getProducto")
		.addHeaderProperty(R.string.campoena04_cap_10e14A_valor, 1, "getPrecio")
		.addHeaderProperty(R.string.campoena04_cap_10e14A_frecuencia, 1, "getNomfrecuenc")
		.addHeaderProperty(R.string.campoena04_cap_10e14A_venta_total, 1, "getMontotot")
		;
		
		tabla.size(400,750);
		//////////////////////////////////////
					f.addAdvertencia(new Restriccion0() {
						
						@Override
						public String validar() throws Exception {
							// TODO Auto-generated method stub
							return null;
						}
					});
		//f.setRequeridoInicial(true);
					
		f.addRestriccion(restriccion());
	}
	
	public Restriccion0 restriccion() {
		Restriccion0 restric = new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
				
				int nproducto = findCantidadProductosCap20(cap1,modulo);
				if(nproducto< 1 ) {	
					//getCuestionarioContext().mostrarMensaje("Debe de ingresar al menos 1 detalle de ventas");
					btnAgregarProducto.requestFocus();
					return "Debe de ingresar al menos 1 detalle de ventas";
				} 
				else {			 
					 monto_total_producto = findMontoTotalProductosCap20(cap1, modulo);
							 
					 
					if(!inE14GGT.getValor().equals(String.valueOf(monto_total_producto))) {
						AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
						d.setMensaje(mensajeDialogo(inE14GGT.getValor() ,String.valueOf(monto_total_producto)));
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
								inE14CT.setValor("4");
								inE14GGT.setValor(String.valueOf(monto_total_producto));
								int ofre=Integer.parseInt(inE14CT.getValor());
								int monto = Integer.parseInt(inE14GGT.getValor());
								double total = 0;
								
								 if(ofre == 2) {
									 	total = Math.floor(monto / obtenerFactorFrecuencia(ofre));  				    	
								    }				    
								 else if(ofre == 1 || ofre == 3 || ofre == 4) {
								    	total = monto / obtenerFactorFrecuencia(ofre); 
								   }							
							    
							    String val = String.valueOf((int)total);
								inE14GT.setValor(val);						
								
								return true;
							}

							
						});
						d.show();
						return "";						
						}
					}	
				
				return null;
			}
		};
		return restric;
	}
	
	public Restriccion1 restriccion14gt() {
		return new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int monto = StringUtil.StringtoInt(valor);
				
				if(!valor.isEmpty()) {										
					if(monto<=0) {
						return "El monto debe ser mayor a 0";
					}
				}								
				return null;
			}
		};		
	}

	
	protected void abrirDialog(String norden, String modulo) {
		
		if(!ventana) {
		estadoVentana();
		FragmentManager fm = getFragmentManager();
				
		DialogFragmentComponentWithoutXML dialogo = crearDialog(norden,modulo);
		//dialogo.setParent(AbstractCap700800Fragment.this);
		dialogo.setParent(this);		
		dialogo.setTitulo("Datos Producto2");		
		dialogo.show(fm, "dialogTag");
		}
	}
	
	protected abstract DialogFragmentComponentWithoutXML crearDialog(String norden, String modulo); 
	
	@Override	
	public void cargarDatosOrThrow() throws Exception {
		miembro = getActivityParent().getMiembro();
	//	r301.correctoP301 = false;
	//  
	    flagTotal = false;
	    ventana = false;
		cap1 =  enaho04Service.findCap1Entity(miembro,miembro.activ);
		cap500 = enaho01AService.findCap500Entity(miembro);	
	    cargarTabla();
	    entityToFormulario(cap1, f);
		inE14GT.requestFocus();
		registerForContextMenu(tabla.getListView());
		inE10A.setSoloLectura(true);
		//inE10I.requestFocus();
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		
		try {
			//AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
			
			if (view.equals(tabla.getListView())) {
				//Cap700BEntity e = (Cap700BEntity) info.targetView.getTag();				
				menu.add(0, 1, 1, "Modificar");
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
											
				final CAMPOENA04_CAP_2 e = (CAMPOENA04_CAP_2) info.targetView.getTag();
				
				switch (item.getItemId()) {
				case 1:					
					abrirDialog(e.getNorden() , e.getModulo());
					break;	
				case 2:	
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Desea eliminar el renglón Nº"+e.getNorden());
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
							eliminarCap20Producto((CAMPOENA04_CAP_2)e);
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
	
	protected void eliminarCap20Producto(CAMPOENA04_CAP_2 cap) throws Exception {
		enaho04Service.eliminarCap20Producto(cap);
	}
	
	public final void cargarTabla() {
		List<CAMPOENA04_CAP_2> productos = findCap20ProductosEntity(cap1, modulo);
		
		for(CAMPOENA04_CAP_2 e : productos) {
			e.setNomfrecuenc(getNombreFrecuencia(e.getFrecuenc()));
		}
		   
		//Collections.sort(personas, decending(getComparator(NAME_SORT, ID_SORT)));		
		tabla.setData(productos);
	}
	
	public String getNombreFrecuencia(String frec) {				
		String nf;
		int opc = Integer.parseInt(frec);
		switch(opc) {
			case 1: 
				nf = "Diario";
			break;
			case 2: 
				nf = "Semanal";
			break;
			case 3: 
				nf = "Quincenal";
			break;
			case 4: 
				nf = "Mensual";
			break;
			default:
				nf= "";
		}				
		return nf;
	}
	
	protected List<CAMPOENA04_CAP_2> findCap20ProductosEntity(CAMPOENA04_CAP_1 cap, String modulo) {
		return enaho04Service.findCap20ProductosEntity(cap, modulo);
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
	
	public String mensajeDialogo(String total, String totalDetalle) {
		String mensaje = "No concuerda la VENTA TOTAL MENSUAL = ";
		mensaje = mensaje + total ; 
		mensaje = mensaje + "  \ncon la suma de los productos = ";
		mensaje = mensaje + totalDetalle;
		mensaje = mensaje + "\n Desea actualizar la VENTA TOTAL MENSUAL a este nuevo valor?";
		return mensaje;		
	}
	
//	@Override
//	public void abrirObservaciones() {
//		getActivityParent().abrirObservacionesEnaho04(miembro, "1", "1", this);
//	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
	public double obtenerFactorFrecuencia(int frecuencia) {
		double val=0;
		switch(frecuencia) {
		case 1:
			val = 25;
			break;
		case 2:
			val = 4.33;
			break;
		case 3:
			val = 2;
			break;
		case 4:
			val = 1;
			break;	
		}		
		return val;	
	}
	
	public void estadoVentana() {
		ventana = !ventana;		
	}
	
	public String findSiguienteNumeroProductoCap20(CAMPOENA04_CAP_1 cap4_1,String modulo) throws SQLException {
		return enaho04Service.findSiguienteNumeroProductoCap20(cap4_1, modulo);//c702n
	}
	
	public int findCantidadProductosCap20(CAMPOENA04_CAP_1 cap4_1,String modulo) throws SQLException {
		return enaho04Service.findCantidadProductoCap20(cap4_1, modulo);//c702n
	}
	
	public int findMontoTotalProductosCap20(CAMPOENA04_CAP_1 cap4_1,String modulo) throws SQLException {
		return enaho04Service.findMontoTotalProductoCap20(cap4_1, modulo);//c702n
	}
	
}
