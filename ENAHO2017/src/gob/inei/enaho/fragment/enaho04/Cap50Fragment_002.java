package gob.inei.enaho.fragment.enaho04;


import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho04Fragment;
import gob.inei.enaho.fragment.enaho04.dialog.P50_002Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_4;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import util.android.window.OnAceptarCancelarListener;
import util.form.pregunta.Restriccion0;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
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
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;

public class Cap50Fragment_002 
extends Enaho04Fragment {
	
	private static final String FRAGMENTO = "04_50_2";
	private RegistroImpl rlt;
		
	public LabelComponent lblTitulo; 
	public LabelComponent lblCostoTotalDesc;
	public LabelComponent lblCostoTotal;
	public LinearLayout ly14;
	//arreglar el orden en que se ejecutan onCambioValor(). Debug a 301B0 

	public ButtonComponent btnAgregarPersona;
	public TableComponentEnaho1 tabla;
	public TextView tv1b;
	
	public final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	HogarService hogarService = AppContext.getServices().getHogarService();
	
	
	public Formulario f;
	public Cap200Entity miembro;
	Hogar hogar;
	CAMPOENA04_CAP_1 cap1; 
	//P301A r301;
	
	boolean flagTotal;
	boolean ventana;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 50";
	}
	
	protected String getSubtitulo(String subtituloAnterior) {
		return subtituloAnterior+" Persona="+miembro.p201;
	}
	
	@Override
	protected void buildFields() throws Exception {
		
		hogar = getActivityParent().getHogar();
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				/*reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
								
				enaho04Service.guardarCap40(reg);*/
			}
		});
			
		// TODO INICIALIZAR COMPONENTES AQUI
		//lblTitulo=new LabelComponent(this.getActivity()).size(MATCH_PARENT, MATCH_PARENT).text(R.string.campoena01a_cap_300).textSize(21).centrar().negrita().colorFondo(R.color.griscabece);
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena04_cap_50);
		
			
		btnAgregarPersona= new ButtonComponent(getActivity());
		btnAgregarPersona.setSize(WRAP_CONTENT, altoComponente+20);
		btnAgregarPersona.setText("Agregar Detalles de Mano de Obra");
		btnAgregarPersona.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v)  {
				try {
	
				int npersonas = findCantidadPersonasCap50_24a(cap1);
				
				int ntrabajadores =  Integer.parseInt(cap1.e8a) - 1;
				
				if(npersonas<ntrabajadores) {
					f.guardarSinValidar();
					String norden = findSiguienteNumeroPersonaCap50_24a(cap1);
					abrirDialog(norden);										
					}
				else {
					getCuestionarioContext().mostrarMensaje("Ya se ingreso la cantidad requerida de personas. Edite o elimine uno de los registros de la lista");		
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
		
		.addHeaderProperty(R.string.campoena04_cap_10e24A_B2, 1, "getNomDescSexo")
		.addHeaderProperty(R.string.campoena04_cap_10e24A_C2, 1, "getE24c")
		.addHeaderProperty(R.string.campoena04_cap_10e24A_G2, 1, "getE24g")
		;
		
		tabla.size(765,700);
		
		
		lblCostoTotalDesc = new LabelComponent(getActivity()).size(altoComponente, 500).negrita().centrar();
		lblCostoTotalDesc.setBackgroundColor(getResources().getColor(R.color.celesteclarito));
		lblCostoTotalDesc.setText(R.string.campoena04_cap_10e24A_costo_total);
		
		
		lblCostoTotal = new LabelComponent(getActivity()).size(altoComponente, 200).negrita().centrar();
		lblCostoTotal.setBackgroundColor(getResources().getColor(R.color.amarillo));
		lblCostoTotal.setText("");
		//////////////////////////////////////
					f.addAdvertencia(new Restriccion0() {
						
						@Override
						public String validar() throws Exception {
							// TODO Auto-generated method stub
							return null;
						}
					});
					
		tv1b = new TextView(getActivity());
		tv1b.setTextSize(18);
		tv1b.setPadding(5, 8, 5, 8);
		tv1b.setGravity(Gravity.CENTER);
		tv1b.setTypeface(null, Typeface.BOLD);					
					
		//f.setRequeridoInicial(true);
	}
	


	
	protected void abrirDialog(String norden) {
		
		if(!ventana) {
		estadoVentana();
		FragmentManager fm = getFragmentManager();
				
		DialogFragmentComponentWithoutXML dialogo = crearDialog(norden);
		//dialogo.setParent(AbstractCap700800Fragment.this);
		dialogo.setParent(this);		
		dialogo.setTitulo("Datos de mano de obra");		
		dialogo.show(fm, "dialogTag");
		}
	}
	
	//
	protected DialogFragmentComponentWithoutXML crearDialog(String norden) {
		
		P50_002Dialog d = new P50_002Dialog(Cap50Fragment_002.this);
		d.setCap1(cap1);
		d.setActivid(cap1.activid);
		d.setCodperso(cap1.codperso);
		d.setE24a(norden);
			
		return d;
	}
	
	
	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
	//	r301.correctoP301 = false;
	//  
	    flagTotal = false;
	    ventana = false;
		cap1 =  enaho04Service.findCap1Entity(miembro,miembro.activ);
	    cargarTabla();
	    int total = findMontoTotalProductosCap50_24a(cap1);
	    lblCostoTotal.setText(""+total);
	    		
		entityToFormulario(cap1, f);
		
		tv1b.setText("Total remunerados " + cap1.e8b + " \nTotal no remunerados" + cap1.e8c);
		
		registerForContextMenu(tabla.getListView());
		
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
											
				final CAMPOENA04_CAP_4 e = (CAMPOENA04_CAP_4) info.targetView.getTag();
				
				switch (item.getItemId()) {
				case 1:					
					abrirDialog(e.getE24a());
					break;	
				case 2:	
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Desea eliminar el renglón Nº"+e.getE24a());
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
							eliminarCap50Persona((CAMPOENA04_CAP_4)e);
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
	
	protected void eliminarCap50Persona(CAMPOENA04_CAP_4 cap) throws Exception {
		enaho04Service.eliminarCap50Persona(cap);
	}
	
	public final void cargarTabla() {
		List<CAMPOENA04_CAP_4> personas = findCap50PersonasEntity(cap1);
		
		for(CAMPOENA04_CAP_4 e : personas) {
			e.setNomDescSexo(getDescSexo(e.getE24b()));
		}		   
		//Collections.sort(personas, decending(getComparator(NAME_SORT, ID_SORT)));		
		tabla.setData(personas);
		actualizaTotal();
	}
	
	public void actualizaTotal() {
		int total=0;
		try {
			total = findMontoTotalProductosCap50_24a(cap1);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    lblCostoTotal.setText(""+total);		
	}
	
	public String getDescSexo(String sexo) {				
		String nf;
		int opc = Integer.parseInt(sexo);
		switch(opc) {
			case 1: 
				nf = "Hombre";
			break;
			case 2: 
				nf = "Mujer";
			break;	default:
				nf= "";
		}				
		return nf;
	}
	
	protected List<CAMPOENA04_CAP_4> findCap50PersonasEntity(CAMPOENA04_CAP_1 cap) {
		return enaho04Service.findCap50PersonasEntity(cap);
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		int nproducto = findCantidadPersonasCap50_24a(cap1);
		if(nproducto< 1 ) {	
			getCuestionarioContext().mostrarMensaje("Debe de ingresar al menos 1 detalle de persona");
			btnAgregarPersona.requestFocus();
			return false;
		} 
		/*else {			 
			 monto_total = findMontoTotalProductosCap20(cap1);
			 			
			}*/
		
	//return f.guardar() ;
		Map<String, String> map = new HashMap<String, String>();
		map.put("ACTIVID", cap1.activid);
		hogarService.guardarLogTiempo(rlt,map);
		return true;
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		boolean b = f.guardarSinValidar();
		if(b) {
			Map<String, String> map = new HashMap<String, String>();
			map.put("ACTIVID", cap1.activid);
			hogarService.guardarLogTiempo(rlt,map);
		}
		return b;
	}
	/*
	public String mensajeDialogo(String total, String totalDetalle) {
		String mensaje = "No concuerda la VENTA TOTAL MENSUAL = ";
		mensaje = mensaje + total ; 
		mensaje = mensaje + "  \ncon la suma de los productos = ";
		mensaje = mensaje + totalDetalle;
		mensaje = mensaje + "\n Desea actualizar la VENTA TOTAL MENSUAL a este nuevo valor?";
		return mensaje;		
	}*/
	/*
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho04(miembro, "50", "1", this);
	}
	*/
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
	
	public void estadoVentana() {
		ventana = !ventana;		
	}
	
	public String findSiguienteNumeroPersonaCap50_24a(CAMPOENA04_CAP_1 cap4_1) throws SQLException {
		return enaho04Service.findSiguienteNumeroPersonaCap50_24a(cap4_1);
	}
	
	public int findCantidadPersonasCap50_24a(CAMPOENA04_CAP_1 cap4_1) throws SQLException {
		return enaho04Service.findCantidadPersonasCap50_24a(cap4_1);
	}
	
	public int findMontoTotalProductosCap50_24a(CAMPOENA04_CAP_1 cap4_1) throws SQLException {
		return enaho04Service.findMontoTotalProductosCap50_24a(cap4_1);
	}

	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		
		contenedor.addView(createQuestionSection(lblTitulo));
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT);
		params.gravity = Gravity.CENTER;
		LinearLayout ly = new LinearLayout(getActivity());
		ly.setBackgroundColor(getResources().getColor(R.color.amarillo));
		ly.addView(tv1b);
		ly.setLayoutParams(params);
		tv1b.setLayoutParams(params);
		contenedor.addView(ly);		
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e24A, btnAgregarPersona,tabla.getTableView(),createLy(LinearLayout.HORIZONTAL, Gravity.CENTER,lblCostoTotalDesc,lblCostoTotal)));
		
	}
	
}
