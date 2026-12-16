package gob.inei.enaho.fragment.enaho02;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho02Fragment;
import gob.inei.enaho.fragment.enaho02.dialog.P23002ADialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2300;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;
import util.android.form.respuesta.EditTextInput;
import util.android.window.OnAceptarCancelarListener;
import util.form.pregunta.Restriccion1;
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
import android.view.View.OnClickListener;
import android.widget.LinearLayout;

public class Cap2300Fragment_002 
extends Enaho02Fragment {
	
	private static final String FRAGMENTO = "02_2300_2";
	private RegistroImpl rlt;
	
	public Hogar hogar;
	
	GridComponentEnaho grid2003B;
	
	GridComponentEnaho grid2300;
	
	ButtonComponent btnP2300B;
	
	public TextField txtP2300A;
	public TextField txtP2300A1;
	Input1 inP2003A;
	Input1 inP2003A1;
	
	public TextField txtP2300B;
	Input1 inP2003B;
	
	@FieldAnnotation(orderIndex = 1)
	public TextField txtProducto;
	Input1 inProducto;
	
	@FieldAnnotation(orderIndex = 2)
	public IntegerField txtP23001;
	Input1 inP23001;
	
	@FieldAnnotation(orderIndex = 3)
	public IntegerField txtP23002A;
	Input1 inP23002A;	
	
	@FieldAnnotation(orderIndex = 4)
	public IntegerField txtP23002B;
	Input1 inP23002B;
	
	@FieldAnnotation(orderIndex = 5)
	public IntegerField txtP23002C;
	Input1 inP23002C;
	
	protected Cap200Entity miembro;
	protected CAMPOENA02_CAP_2300 c2300;
	Formulario f;
	
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	public ButtonComponent btnAgregar;
		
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
				reg.agregar("COMPLETO", "1");
//				reg.agregar("P2300A", getActivityParent().getP2300A());				
				enaho02Service.guardarCap2300(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		OnCambioValor1Listener listener = new OnCambioValor1Listener() {			
			@Override			
			public void onCambioValor(String valor) throws Exception {							
				if (inP23002A.getValor()!=null && !inP23002A.isVacio() && inP23002B.getValor() != null && !inP23002B.isVacio()) {								
				    int venta = Integer.parseInt(inP23002A.getValor());
				    int consumo = Integer.parseInt(inP23002B.getValor());
				    String val = String.valueOf((int)(venta+consumo));
				    inP23002C.setValor(val);				    
				    }
					else {
						inP23002C.setValor("0");
					}
			}
		};
		
		txtP2300A = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly().centrar();	
		txtP2300A1 = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly().centrar();
		inP2003A1 = new TextFieldInput(txtP2300A1);
		inP2003A = new TextFieldInput(txtP2300A)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				return null;
			}
		})
		;
		f.agregar("P2300A", inP2003A1);

		grid2003B = new GridComponentEnaho(this.getActivity(),2);
		
		grid2003B.agregarLabelComponent(R.string.campoena02_cap_2300b_nombre_arbol, altoComponente, 280);
		txtProducto = grid2003B.agregarTextField(altoComponente, 300).readOnly();
		inProducto = new EditTextInput(txtProducto);
		f.agregar("PRODUCTO", inProducto);		
		
		txtP2300B = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();  
		inP2003B = new EditTextInput(txtP2300B)	;
		f.agregar("P2300B", inP2003B);

		txtP23001 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 260);  
		txtP23001.setHint("S/.");
		inP23001 = new EditTextInput(txtP23001);
		f.agregar("P23001", inP23001);
		
		grid2300 = new GridComponentEnaho(this.getActivity(),3);
		grid2300.addComponent(new LabelComponent(getActivity()).text("DESTINO").colorFondo(R.color.gris).size(altoComponente+20, 300).centrar() );
		grid2300.addComponent(2,new LabelComponent(getActivity()).text("VALOR S/. (Enteros)").colorFondo(R.color.gris).size(altoComponente+20, 260).centrar() );
		
		grid2300.agregarLabelComponent(R.string.campoena02_cap_23002a_venta, altoComponente, 300);
		txtP23002A = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(7);		
		inP23002A = new IntegerFieldInput(txtP23002A)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);
		grid2300.addComponent(1,txtP23002A);
		
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				String sP2003A1 = "";
				try {
					sP2003A1 = inP2003A1== null ? "": inP2003A1.getValor();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				abrirDialog(sP2003A1);
			}
		});

		grid2300.addComponent(btnAgregar);
		f.agregar("P23002A", inP23002A);
		
		grid2300.agregarLabelComponent(R.string.campoena02_cap_23002b_consumo, altoComponente, 300);
		txtP23002B = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(7);
		inP23002B = new IntegerFieldInput(txtP23002B)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);
		grid2300.addComponent(1,txtP23002B);
		f.agregar("P23002B", inP23002B);
		
		grid2300.addComponent(1,new LabelComponent(getActivity()).text("").colorFondo(R.color.gris).size(altoComponente, 60));
		
		grid2300.agregarLabelComponent(R.string.campoena02_cap_23002c_total, altoComponente, 300).alinearDerecha();
		txtP23002C = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).readOnly();
		
		inP23002C = new IntegerFieldInput(txtP23002C).setMinimo(0);
		inP23002C.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int monto = StringUtil.StringtoInt(valor);
				
				if(!valor.isEmpty()) {										
					if(monto<=0) {
						return "El monto debe ser mayor a 0";
					}
				}
				
				if(!valor.equals(inP23001.getValor())) {					
					final String val = valor;
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Actualizar valor total?");
					d.setMensaje("El valor total de la producción = "+inP23001.getValor()+", no coincide con lo destinado a Venta + Consumo del hogar = "+val+ " ,desea cambiarlo?");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {						
						@Override
						public void onCerrar() throws Exception {
						}						
						@Override
						public void onCancelar() throws Exception {
						}						
						@Override
						public boolean onAceptar() throws Exception {
							inP23001.setValor(val);
							return true;
						}						
						});
					d.show();
					return "";
				} 
				
				return null;
			}
		});
		
		grid2300.addComponent(1,txtP23002C);
		grid2300.addComponent(1,new LabelComponent(getActivity()).text("").colorFondo(R.color.gris).size(altoComponente, 60));
		f.agregar("P23002C", inP23002C);
		
		inProducto = new EditTextInput(txtProducto);
		f.agregar("PRODUCTO", inProducto);
		f.setRequeridoInicial(true);
	}
	
	public void abrirDialog(String codOp) {
		FragmentManager fm = getFragmentManager();
		DialogFragmentComponentWithoutXML dialogo = crearDialog(codOp);
		dialogo.setParent(this);		
		dialogo.setTitulo("Datos Venta");		
		dialogo.show(fm, "dialogTag");
			
	}
	

	protected DialogFragmentComponentWithoutXML crearDialog(String codOp) {
		P23002ADialog d = new P23002ADialog((Cap2300Fragment_002)this, miembro, codOp, inP23002A);
	    return d;
	}
	
	protected void abrirMenu(CuestionarioFragmentActivity a) {
		a.irMenuEnaho01B();
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
	}
	

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		return super.onContextItemSelected(item);
	}

	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		LabelComponent lblSubTitulo = EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena02_cap_2300);
		contenedor.addView(lblSubTitulo);
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2300_orden,txtP2300A,grid2003B.component()));
		//contenedor.addView(createQuestionSection(R.string.campoena02_cap_2300_subtit,grid2003B.component()));
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2300p1,txtP23001));
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2300p2,grid2300.component()));
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return f.guardar();
	}
	
	public void onSelectedArbolPanel(String codigo, String descripcion) throws Exception {		
		inP2003B.setValor(codigo);
		inProducto.setValor(descripcion);
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return true;
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		hogar = a.getHogar();
		String p2300A = getActivityParent().getP2300A();
		c2300 = enaho02Service.findCap2300PersonaEntityById(hogar, miembro.p201, p2300A);
		f.limpiar();
		entityToFormulario(c2300, f);
		inP2003A1.setValor(getActivityParent().getP2300A());
		inP2003A.setValor(getActivityParent().getId2300());				
	}
	
	@Override
	public Integer getPaginaSiguiente() throws Exception {
		return FragmentoEnaho.CAP2300_1.ordinal();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho02(miembro, "2300", "01", this);
	}
	
}
