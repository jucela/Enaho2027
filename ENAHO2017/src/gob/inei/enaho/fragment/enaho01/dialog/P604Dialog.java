package gob.inei.enaho.fragment.enaho01.dialog;

import java.math.BigDecimal;
import java.util.List;

import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.GridComponent2;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho01.Cap600ABC;
import gob.inei.enaho.fragment.enaho01.Cap604Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap604Entity;
import gob.inei.enaho.model.entity.Otros604;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class P604Dialog
extends DialogFragmentComponentItem
{	
	Formulario f;
	Formulario f2;
	private Hogar hogar;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	LinearLayout ly604a;
	public CheckGroupOtherField cg604a;
	private TableComponentEnaho1 tcOtros;
	public ButtonComponent btnAgregar;
	public CheckBoxField cb604a_1;
	public CheckBoxField cb604a_2;
	public CheckBoxField cb604a_3;
	public CheckBoxField cb604a_4;
	public CheckBoxField cb604a_5;
	public CheckBoxField cb604a_6;
	public CheckBoxField cb604a_7;
	public CheckBoxField cb604a_8;
	Input1 in604a;
	
	@FieldAnnotation(orderIndex=1)
	public SpinnerField spn604a1;
	SpinnerFieldInput in604a1;
		
	@FieldAnnotation(orderIndex=2)
	public DecimalField txt604b;
	Input1 in604b;
	Input1 in604c;	
	private GridComponent2 gridC;
	private GridComponent2 gridC2;
	
	@FieldAnnotation(orderIndex=3)
	public ButtonComponent btnAceptar;
	
	public Double opcion1;
	public Double opcion2;
	public Double opcion3;
	public Double opcion4;
	public Double opcion5;
	public Double opcion6;
	public Double opcion7;
	
	public DecimalField txt604_1;
	Input1 inP604_1; 
	
	public DecimalField txt604_2;
	Input1 inP604_2;
	
	public DecimalField txt604_3;
	Input1 inP604_3;
	
	public DecimalField txt604_4;
	Input1 inP604_4;
	
	public DecimalField txt604_5;
	Input1 inP604_5;
	
	public DecimalField txt604_6;
	Input1 inP604_6;
	
	public DecimalField txt604_7;
	Input1 inP604_7;
	
	Cap604Fragment fragmCap604;
	public String cod;
	public String producto;
	public Integer indexOtros;
			
	@Override
	protected void buildFields(final String codigo) throws Exception {		
		btnAceptar = getBtnAceptar();
		CuestionarioContext cc = (CuestionarioContext) getActivity();
			
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P604N", codigo);
				reg.agregar("P604N1", getSubCodigo());
				reg.agregar("P604", "1");				
				reg.agregar("COMPLETO", "1");				
				enaho01Service.guardarCap604(reg);
				enaho01Service.guardarOtrosHogar(hogar,"P604", codigo+getSubCodigo(), producto);
				if (codigo.equals("09") || codigo.equals("13")) fragmCap604.actualizarEspecifique();
			}
		});
		
		tcOtros = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(420, 900)
				.dataColumHeight(65).headerHeight(65).headerTextSize(15));
		
		tcOtros.addHeader(R.string.p600_otros_1, 1.4f);
		tcOtros.addHeader(R.string.p600_otros_2, 1f);
		tcOtros.addHeader(R.string.p600_otros_3, 0.8f);
		tcOtros.addHeader(R.string.p600_otros_4, 0.8f);
		tcOtros.addHeader(R.string.p600_otros_5, 0.8f);
		tcOtros.addHeader(R.string.p600_otros_6, 1f);
		tcOtros.addHeader(R.string.p600_otros_7, 0.8f);
		tcOtros.addHeader(R.string.p600_otros_8, 0.8f);
		
		cg604a = new CheckGroupOtherField(getActivity(), "0", altoComponente, 760);		 
		in604a = new CheckGroupOtherFieldInput(cg604a)
		.agregar("1", "Comprado?","P604A1")
		.agregar("2", "Autoconsumo?","P604A2")
		.agregar("3", "Autosuministro?","P604A3")
		.agregar("4", "Como parte de pago a un miembro del hogar?","P604A4")
		.agregar("5", "Regalado o pagado por algún miembro de otro hogar?","P604A5")
		.agregar("6", "Donado por alguna institución o programa social?","P604A6")
		.agregarOtro("7", "Otro?","P604A7", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P604A", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P604A", codigo, valor);				
			}
		})	
		//PREGUNTA: P604-A  ¿COMO OBTUVIERON EL(LA) :
		.agregarExclusivo("8", "NO SABE / NO RESPONDE?","P604A8")
		;
		
		f.agregar(in604a);
		
		cb604a_1 = cg604a.getCheckBoxField("1");
		cb604a_2 = cg604a.getCheckBoxField("2");
		cb604a_3 = cg604a.getCheckBoxField("3");
		cb604a_4 = cg604a.getCheckBoxField("4");
		cb604a_5 = cg604a.getCheckBoxField("5");
		cb604a_6 = cg604a.getCheckBoxField("6");
		cb604a_7 = cg604a.getCheckBoxField("7");
		cb604a_8 = cg604a.getCheckBoxField("8");
		
		if (codigo.equals("09") || codigo.equals("13")) {			
			cb604a_1.setEnabled(false);
			cb604a_2.setEnabled(false);
			cb604a_3.setEnabled(false);
			cb604a_4.setEnabled(false);
			cb604a_5.setEnabled(false);
			cb604a_6.setEnabled(false);
			cb604a_7.setEnabled(false);
			cb604a_8.setEnabled(false);
		}		 
		
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setSize(180, altoComponente+10);
		btnAgregar.setText("Agregar Otro");
		btnAgregar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
					P604OtroDialog d = new P604OtroDialog(P604Dialog.this);
					d.setTitulo("Seleccione los datos de Otros");
					d.setCod(codigo);
					d.setEditar(false);
					d.setIndexOtros(indexOtros);
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
			}	
		});
		
		spn604a1 = EnahoUtil.getSpinnerField(getActivity(), altoComponente);//.callback("onchange604a1");
		in604a1 = new SpinnerFieldInput(spn604a1,true)
		.agregar("","")
		.agregar("1","Grifos de empresas")
		.agregar("2","Grifos informales")
		.agregar("3","Talleres formales")
		.agregar("4","Talleres informales")
		.agregar("5","Empresas de Transporte formales")
		.agregar("6","Empresas de Transporte informales")
		.agregar("7","Teléfono público")
		.agregarOtro("8","Otro", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P604A1", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P604A1", codigo, valor);
			}
		})
		;
		f.agregar("P604_A1",in604a1);
		
		txt604b = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);
		in604b = new DecimalFieldInput(txt604b).setOmitible(true,Input.MISSING_7_1);;
		f.agregar("P604B",in604b);
		
		//txt604c = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);
		//in604c = new DecimalFieldInput(txt604c)
		
		if (!(codigo.equals("09") || codigo.equals("13"))) { 
			Cap600ABC c = EnahoUtil.validarCap600((CheckGroupOtherFieldInput)in604a, in604a1, in604b, f, "P604C");
			gridC = c.gridC;		 
			in604c= c.in600C;
		} else {
		in604b.setSoloLectura(true);
		int alto =  ((CheckGroupOtherFieldInput)in604a).getView().getAltoCheckBox();		
		int ancho = 630;		
		gridC2 = new GridComponent2(getActivity(),2);
		
		LabelComponent lbl = new LabelComponent(getActivity()).text("Autoconsumo?");
		lbl.negrita();
		lbl.setSize(alto, ancho);
		gridC2.addComponent(lbl);		
		txt604_1 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
		inP604_1 = new DecimalFieldInput(txt604_1);
		f.agregar("P604C2", inP604_1);
		gridC2.addComponent(txt604_1);
		
		lbl = new LabelComponent(getActivity()).text("Autosuministro?");
		lbl.negrita();
		lbl.setSize(alto, ancho);
		gridC2.addComponent(lbl);		
		txt604_2 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
		inP604_2 = new DecimalFieldInput(txt604_2);
		f.agregar("P604C3", inP604_2);
		gridC2.addComponent(txt604_2);
		
		lbl = new LabelComponent(getActivity()).text("Como parte de pago a un miembro del hogar?");
		lbl.negrita();
		lbl.setSize(alto, ancho);
		gridC2.addComponent(lbl);		
		txt604_3 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
		inP604_3 = new DecimalFieldInput(txt604_3);
		f.agregar("P604C4", inP604_3);
		gridC2.addComponent(txt604_3);
		
		lbl = new LabelComponent(getActivity()).text("Regalado o pagado por algún miembro de otro hogar?");
		lbl.negrita();
		lbl.setSize(alto, ancho);
		gridC2.addComponent(lbl);		
		txt604_4 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
		inP604_4 = new DecimalFieldInput(txt604_4);
		f.agregar("P604C5", inP604_4);
		gridC2.addComponent(txt604_4);
		
		lbl = new LabelComponent(getActivity()).text("Donado por alguna institución o programa social?");
		lbl.negrita();
		lbl.setSize(alto, ancho);
		gridC2.addComponent(lbl);		
		txt604_5 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
		inP604_5 = new DecimalFieldInput(txt604_5);
		f.agregar("P604C6", inP604_5);
		gridC2.addComponent(txt604_5);
		
		lbl = new LabelComponent(getActivity()).text("Otro?");
		lbl.negrita();
		lbl.setSize(alto, ancho);
		gridC2.addComponent(lbl);		
		txt604_6 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
		inP604_6 = new DecimalFieldInput(txt604_6);
		f.agregar("P604C7", inP604_6);
		gridC2.addComponent(txt604_6);
		
		lbl = new LabelComponent(getActivity()).text("TOTAL");
		lbl.negrita();
		lbl.setSize(alto, ancho);
		gridC2.addComponent(lbl);		
		txt604_7 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
		inP604_7 = new DecimalFieldInput(txt604_7)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if((StringUtil.StringtoBigDecimal(valor).compareTo(BigDecimal.ZERO)==0 && StringUtil.StringtoBigDecimal(in604b.getValor()).compareTo(BigDecimal.ZERO)==0 )) {
						return "Al menos debe ingresar un artículo con valor  mayor que cero";
					}
				return null;
			}
		});
		f.agregar("P604C", inP604_7);
		gridC2.addComponent(txt604_7);
		}
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		LinearLayout ly;
		if (codigo.equals("09") || codigo.equals("13") ) { 
			contenedor.addView(createQuestionSection(0,btnAgregar,tcOtros.getTableView()));
		}
		contenedor.addView(ly604a = createQuestionSection(R.string.p604a,cg604a));		
		//if (!(codigo.equals("09") || codigo.equals("13"))) {
			contenedor.addView(ly=createQuestionSection(R.string.p604a1,R.string.acepte_alternativas,in604a1.getComponente()));
			in604a1.setContenedor(new ContenedorGoneView(ly));
		//}
		contenedor.addView(ly=createQuestionSection(R.string.p604b,txt604b));
		in604b.setContenedor(new ContenedorGoneView(ly));		
		if (codigo.equals("09") || codigo.equals("13")) {
			contenedor.addView(createQuestionSection(R.string.p604c,gridC2.component()));
		} else {		
			contenedor.addView(ly=createQuestionSection(R.string.p604c,gridC));
			in604c.setContenedor(new ContenedorGoneView(ly));
		}
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		cod = codigo;
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		if (codigo.equals("09") || codigo.equals("13")) {
			cargarTabla(cod);
			registerForContextMenu(tcOtros.getListView());
		}										
		Cap604Entity e = enaho01Service.findCap604Entity(hogar, codigo, getSubCodigo());		
		UtilDNCE.entityToFormulario(e, f);		
		replaceText(ly604a, Util.getListHashMap("$", getNombreItem().replace("¿","").replace("?","") ));		
		fragmCap604 = (Cap604Fragment) this.getParent();
		cb604a_1.requestFocus();
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.getParentActivity(),hogar)) {
			in604a1.setRelevanciaFija(false);
		}
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,ContextMenuInfo menuInfo) {
		
		fragmCap604 = (Cap604Fragment)this.getParent();		
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {		
			if (view.equals(tcOtros.getListView())) {
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				final Otros604 c = (Otros604) info.targetView.getTag();
				MenuItem modify = menu.add("Modificar");
		        MenuItem delete = menu.add("Eliminar");
		        delete.setOnMenuItemClickListener(new OnMenuItemClickListener() {
	                  public boolean onMenuItemClick(MenuItem item) {	               	                      
		  					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), fragmCap604.getCuestionarioContext());
		  					d.setTitle("Desea eliminar el articulo: "+c.descripcion);
		  					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {						
	  						@Override
	  						public void onCerrar() throws Exception {
	  							cargarTabla(cod);
	  						}
	  						
	  						@Override
	  						public void onCancelar() throws Exception {
	  							// TODO Auto-generated method stub
	  						}
	  						
	  						@Override
	  						public boolean onAceptar() throws Exception {
	  							enaho01Service.eliminar604Otros(hogar, c.p604n, c.p604n1, "P604-"+cod);
	  							cargarTabla(cod);
	  							f.guardarSinValidar();
	  							return true;
	  						}
	  					});
	  					d.show();						
	                          return true;
	                  }
		        });		
		        
		        modify.setOnMenuItemClickListener(new OnMenuItemClickListener() {
	                  public boolean onMenuItemClick(MenuItem item) {
	                	  P604OtroDialog d = new P604OtroDialog(P604Dialog.this);
	  						d.setTitulo("Seleccione los datos de Otros");
	  						d.setCod(cod);
	  						d.setSubcod(c.p604n1);
	  						d.setEditar(true);
	  						d.setProducto(c.descripcion);
	  						FragmentManager fm = getFragmentManager();
	  						d.show(fm, "dialog");                      
                            return true;
	                  }
		        });		
		        
			}
		} catch(Exception e) {
			fragmCap604.getCuestionarioContext().manejarExcepcion(e);			
		}
	}
	
	public final void cargarTabla(String codigo) throws Exception {
		List<Otros604> lista =  enaho01Service.findCap604ListOtros(hogar, "P604-"+codigo,codigo, "00");
		opcion1=0.0;opcion2=0.0;opcion3=0.0;opcion4=0.0;opcion5=0.0;opcion6=0.0;opcion7=0.0;
		producto = "";
		int i=1;
		for (Otros604 item:lista) {
			if (!(item.p604b == null)) opcion1 = opcion1 + item.p604b.doubleValue();
			if (!(item.p604c2 == null)) opcion2 = opcion2 + Double.parseDouble(item.p604c2);
			if (!(item.p604c3 == null)) opcion3 = opcion3 + Double.parseDouble(item.p604c3);
			if (!(item.p604c4 == null)) opcion4 = opcion4 + Double.parseDouble(item.p604c4);
			if (!(item.p604c5 == null)) opcion5 = opcion5 + Double.parseDouble(item.p604c5);
			if (!(item.p604c6 == null)) opcion6 = opcion6 + Double.parseDouble(item.p604c6);
			if (!(item.p604c7 == null)) opcion7 = opcion7 + Double.parseDouble(item.p604c7);
			if (i==1) 
				producto = item.descripcion; 
			else 
				producto = producto+" ,"+item.descripcion;i++;			 
		}
		 
		 if (opcion1 > 0) { cb604a_1.setChecked(true); in604a1.setRelevancia(true); }			 
		 	else { cb604a_1.setChecked(false); in604a1.setRelevancia(false); }		 
		 
		 in604b.setValor(String.valueOf(opcion1));
		 
		 if (opcion2 > 0) cb604a_2.setChecked(true);
			 else  cb604a_2.setChecked(false);			 
		 inP604_1.setValor(String.valueOf(opcion2));
		 
		 if (opcion3 > 0) cb604a_3.setChecked(true);
		 	else cb604a_3.setChecked(false);
		 inP604_2.setValor(String.valueOf(opcion3));
		 
		 if (opcion4 > 0) cb604a_4.setChecked(true);
			 else cb604a_4.setChecked(false);
		 inP604_3.setValor(String.valueOf(opcion4));
		 
		 if (opcion5 > 0) cb604a_5.setChecked(true);
		 	else cb604a_5.setChecked(false);
		 inP604_4.setValor(String.valueOf(opcion5));
		 
		 if (opcion6 > 0) cb604a_6.setChecked(true);
		 	else cb604a_6.setChecked(false);
		 inP604_5.setValor(String.valueOf(opcion6));
		 
		 if (opcion7 > 0) cb604a_7.setChecked(true); 
		 	else cb604a_7.setChecked(false);
		 inP604_6.setValor(String.valueOf(opcion7));
		 inP604_7.setValor(String.valueOf(opcion2 + opcion3 + opcion4 + opcion5 + opcion6 + opcion7));		 
				
		tcOtros.setData(lista, "descripcion","getP604b","getP604c2","getP604c3","getP604c4","getP604c5","getP604c6","getP604c7");
	}


	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
	
	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public Integer getIndexOtros() {
		return indexOtros;
	}

	public void setIndexOtros(Integer indexOtros) {
		this.indexOtros = indexOtros;
	}	
	
}
