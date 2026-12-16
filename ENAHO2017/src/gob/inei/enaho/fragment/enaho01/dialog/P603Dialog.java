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
import gob.inei.enaho.fragment.enaho01.Cap603Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap603Entity;
import gob.inei.enaho.model.entity.Otros603;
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

public class P603Dialog
extends DialogFragmentComponentItem
{	
	Formulario f;
	Formulario f2;
	private Hogar hogar;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	LinearLayout ly603a;
	public CheckGroupOtherField cg603a;
	private TableComponentEnaho1 tcOtros;
	public ButtonComponent btnAgregar;
	public CheckBoxField cb603a_1;
	public CheckBoxField cb603a_2;
	public CheckBoxField cb603a_3;
	public CheckBoxField cb603a_4;
	public CheckBoxField cb603a_5;
	public CheckBoxField cb603a_6;
	public CheckBoxField cb603a_7;
	public CheckBoxField cb603a_8;
	Input1 in603a;
	
	//@FieldAnnotation(orderIndex=1)
	public SpinnerField spn603a1;
	SpinnerFieldInput in603a1;
		
	//@FieldAnnotation(orderIndex=2)
	public DecimalField txt603b;
	Input1 in603b;
	Input1 in603c;	
	private GridComponent2 gridC;
	private GridComponent2 gridC2;
	
	//@FieldAnnotation(orderIndex=3)
	public ButtonComponent btnAceptar;
	
	public Double opcion1;
	public Double opcion2;
	public Double opcion3;
	public Double opcion4;
	public Double opcion5;
	public Double opcion6;
	public Double opcion7;
	
	public DecimalField txt603_1;
	Input1 inP603_1; 
	
	public DecimalField txt603_2;
	Input1 inP603_2;
	
	public DecimalField txt603_3;
	Input1 inP603_3;
	
	public DecimalField txt603_4;
	Input1 inP603_4;
	
	public DecimalField txt603_5;
	Input1 inP603_5;
	
	public DecimalField txt603_6;
	Input1 inP603_6;
	
	public DecimalField txt603_7;
	Input1 inP603_7;

	
	Cap603Fragment fragmCap603;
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
				reg.agregar("P603N", codigo);
				reg.agregar("P603N1", getSubCodigo());
				reg.agregar("P603", "1");				
				reg.agregar("COMPLETO", "1");				
				enaho01Service.guardarCap603(reg);
				enaho01Service.guardarOtrosHogar(hogar,"P603", codigo+getSubCodigo(), producto);
				if (codigo.equals("05") || codigo.equals("12") || codigo.equals("15")) fragmCap603.actualizarEspecifique();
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
		
		cg603a = new CheckGroupOtherField(getActivity(), "0", altoComponente, 760);		 
		in603a = new CheckGroupOtherFieldInput(cg603a)
		.agregar("1", "Comprado?","P603A1")
		.agregar("2", "Autoconsumo?","P603A2")
		.agregar("3", "Autosuministro?","P603A3")
		.agregar("4", "Como parte de pago a un miembro del hogar?","P603A4")
		.agregar("5", "Regalado o pagado por algún miembro de otro hogar?","P603A5")
		.agregar("6", "Donado por alguna institución o programa social?","P603A6")
		.agregarOtro("7", "Otro?","P603A7", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P603A", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P603A", codigo, valor);				
			}
		})
		//PREGUNTA: P603-A	¿COMO OBTUVIERON EL(LA) :
		.agregarExclusivo("8", "NO SABE / NO RESPONDE?","P603A8")
		;
		
		cb603a_1 = cg603a.getCheckBoxField("1");
		cb603a_2 = cg603a.getCheckBoxField("2");
		cb603a_3 = cg603a.getCheckBoxField("3");
		cb603a_4 = cg603a.getCheckBoxField("4");
		cb603a_5 = cg603a.getCheckBoxField("5");
		cb603a_6 = cg603a.getCheckBoxField("6");
		cb603a_7 = cg603a.getCheckBoxField("7");
		cb603a_8 = cg603a.getCheckBoxField("8");
		
		if (codigo.equals("05") || codigo.equals("12") || codigo.equals("15") ) {			
			cb603a_1.setEnabled(false);
			cb603a_2.setEnabled(false);
			cb603a_3.setEnabled(false);
			cb603a_4.setEnabled(false);
			cb603a_5.setEnabled(false);
			cb603a_6.setEnabled(false);
			cb603a_7.setEnabled(false);
			cb603a_8.setEnabled(false);
		}
		
		f.agregar(in603a);
		
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setSize(180, altoComponente+10);
		btnAgregar.setText("Agregar Otro");
		btnAgregar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
					P603OtroDialog d = new P603OtroDialog(P603Dialog.this);
					d.setTitulo("Seleccione los datos de Otros");
					d.setCod(codigo);
					d.setEditar(false);
					d.setIndexOtros(indexOtros);					
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
			}	
		});
		
		spn603a1 = EnahoUtil.getSpinnerField(getActivity(), altoComponente);//.callback("onchange603a1");
		in603a1 = new SpinnerFieldInput(spn603a1, true)
		.agregar("","")
		.agregar("01","Ambulante")
		.agregar("02","Bodega (x menor)")
		.agregar("03","Bodega (x mayor)")
		.agregar("04","Ferretería")
		.agregar("05","Mercado (x menor)")
		.agregar("06","Mercado (x mayor)")
		.agregar("07","Supermercado")
		.agregar("08","Camioneta, camión")
		.agregar("09","Feria")
		.agregar("10","Bazar")
		.agregarOtro("11","Otro", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P603A1", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P603A1", codigo, valor);
			}
		})
		;
		f.agregar("P603_A1",in603a1);
		
		txt603b = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);		
		in603b = new DecimalFieldInput(txt603b).setOmitible(true,Input.MISSING_7_1);
		f.agregar("P603B",in603b);
		
		//txt603c = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);
		//in603c = new DecimalFieldInput(txt603c);		
		
		if (!(codigo.equals("05") || codigo.equals("12") || codigo.equals("15"))) { 
			Cap600ABC c = EnahoUtil.validarCap600((CheckGroupOtherFieldInput)in603a, in603a1, in603b,	f, "P603C");
			gridC = c.gridC;		 
			in603c= c.in600C;
		} else {
			in603b.setSoloLectura(true);	
			int alto =  ((CheckGroupOtherFieldInput)in603a).getView().getAltoCheckBox();		
			int ancho = 630;		
			gridC2 = new GridComponent2(getActivity(),2);
			
			LabelComponent lbl = new LabelComponent(getActivity()).text("Autoconsumo?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt603_1 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP603_1 = new DecimalFieldInput(txt603_1);
			f.agregar("P603C2", inP603_1);
			gridC2.addComponent(txt603_1);
			
			lbl = new LabelComponent(getActivity()).text("Autosuministro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt603_2 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP603_2 = new DecimalFieldInput(txt603_2);
			f.agregar("P603C3", inP603_2);
			gridC2.addComponent(txt603_2);
			
			lbl = new LabelComponent(getActivity()).text("Como parte de pago a un miembro del hogar?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt603_3 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP603_3 = new DecimalFieldInput(txt603_3);
			f.agregar("P603C4", inP603_3);
			gridC2.addComponent(txt603_3);
			
			lbl = new LabelComponent(getActivity()).text("Regalado o pagado por algún miembro de otro hogar?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt603_4 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP603_4 = new DecimalFieldInput(txt603_4);
			f.agregar("P603C5", inP603_4);
			gridC2.addComponent(txt603_4);
			
			lbl = new LabelComponent(getActivity()).text("Donado por alguna institución o programa social?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt603_5 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP603_5 = new DecimalFieldInput(txt603_5);
			f.agregar("P603C6", inP603_5);
			gridC2.addComponent(txt603_5);
			
			lbl = new LabelComponent(getActivity()).text("Otro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt603_6 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP603_6 = new DecimalFieldInput(txt603_6);
			f.agregar("P603C7", inP603_6);
			gridC2.addComponent(txt603_6);
			
			lbl = new LabelComponent(getActivity()).text("TOTAL");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt603_7 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP603_7 = new DecimalFieldInput(txt603_7)
			.addRestriccion(new Restriccion1() {
				@Override
				public String validar(String valor) throws Exception {
					if((StringUtil.StringtoBigDecimal(valor).compareTo(BigDecimal.ZERO)==0 && StringUtil.StringtoBigDecimal(in603b.getValor()).compareTo(BigDecimal.ZERO)==0 )) {
							return "Al menos debe ingresar un artículo con valor  mayor que cero";
						}
					return null;
				}
			});
			f.agregar("P603C", inP603_7);
			gridC2.addComponent(txt603_7);
		}
		//if (!(codigo.equals("05") || codigo.equals("12") || codigo.equals("15"))) 
		f.setRequeridoInicial(true); 		
	}
		
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo)  {		
		LinearLayout ly;		
		if (codigo.equals("05") || codigo.equals("12") || codigo.equals("15") ) { 
			contenedor.addView(createQuestionSection(0,btnAgregar,tcOtros.getTableView()));
		}		
		contenedor.addView(ly603a = createQuestionSection(R.string.p603a,cg603a));		
		//if (!(codigo.equals("05") || codigo.equals("12") || codigo.equals("15"))) {
			contenedor.addView(ly=createQuestionSection(R.string.p603a1,R.string.acepte_alternativas,in603a1.getComponente()));		
			in603a1.setContenedor(new ContenedorGoneView(ly));
		//}
		contenedor.addView(ly=createQuestionSection(R.string.p603b,txt603b));
		in603b.setContenedor(new ContenedorGoneView(ly));				
		if (codigo.equals("05") || codigo.equals("12") || codigo.equals("15") ) { 
			contenedor.addView(createQuestionSection(R.string.p603c,gridC2.component()));
		} else {
			contenedor.addView(ly = createQuestionSection(R.string.p603c,gridC));		
			in603c.setContenedor(new ContenedorGoneView(ly));
		}
		
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		cod = codigo;
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		if (codigo.equals("05") || codigo.equals("12") || codigo.equals("15") ) { 
			cargarTabla(cod);
			registerForContextMenu(tcOtros.getListView());
		}
		Cap603Entity e = enaho01Service.findCap603Entity(hogar, codigo, getSubCodigo());
		UtilDNCE.entityToFormulario(e, f);
		replaceText(ly603a, Util.getListHashMap("$", getNombreItem().replace("¿","").replace("?","") ));		
		fragmCap603 = (Cap603Fragment) this.getParent();
		cb603a_1.requestFocus();
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.getParentActivity(),hogar)) {
			in603a1.setRelevanciaFija(false);
		}
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,ContextMenuInfo menuInfo) {
		
		fragmCap603 = (Cap603Fragment)this.getParent();		
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {		
			if (view.equals(tcOtros.getListView())) {
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				final Otros603 c = (Otros603) info.targetView.getTag();
				MenuItem modify = menu.add("Modificar");
		        MenuItem delete = menu.add("Eliminar");
		        delete.setOnMenuItemClickListener(new OnMenuItemClickListener() {
	                  public boolean onMenuItemClick(MenuItem item) {	               	                      
		  					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), fragmCap603.getCuestionarioContext());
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
	  							enaho01Service.eliminar603Otros(hogar, c.p603n, c.p603n1, "P603-"+cod);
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
	                	  P603OtroDialog d = new P603OtroDialog(P603Dialog.this);
	  						d.setTitulo("Seleccione los datos de Otros");
	  						d.setCod(cod);
	  						d.setSubcod(c.p603n1);
	  						d.setEditar(true);
	  						d.setProducto(c.descripcion);
	  						FragmentManager fm = getFragmentManager();
	  						d.show(fm, "dialog");                      
                            return true;
	                  }
		        });		
		        
			}
		} catch(Exception e) {
			fragmCap603.getCuestionarioContext().manejarExcepcion(e);			
		}
	}
	
	public final void cargarTabla(String codigo) throws Exception {
		List<Otros603> lista =  enaho01Service.findCap603ListOtros(hogar, "P603-"+codigo,codigo, "00");
		opcion1=0.0;opcion2=0.0;opcion3=0.0;opcion4=0.0;opcion5=0.0;opcion6=0.0;opcion7=0.0;
		producto = "";
		int i=1;
		for (Otros603 item:lista) {
			if (!(item.p603b == null)) opcion1 = opcion1 + item.p603b.doubleValue();
			if (!(item.p603c2 == null)) opcion2 = opcion2 + Double.parseDouble(item.p603c2);
			if (!(item.p603c3 == null)) opcion3 = opcion3 + Double.parseDouble(item.p603c3);
			if (!(item.p603c4 == null)) opcion4 = opcion4 + Double.parseDouble(item.p603c4);
			if (!(item.p603c5 == null)) opcion5 = opcion5 + Double.parseDouble(item.p603c5);
			if (!(item.p603c6 == null)) opcion6 = opcion6 + Double.parseDouble(item.p603c6);
			if (!(item.p603c7 == null)) opcion7 = opcion7 + Double.parseDouble(item.p603c7);
			if (i==1) producto = item.descripcion; else producto = producto+" ,"+item.descripcion;i++;
		}
		 if (opcion1 > 0) { cb603a_1.setChecked(true); in603a1.setRelevancia(true); }			 
		 	else { cb603a_1.setChecked(false);  in603a1.setRelevancia(false); }			 
		 in603b.setValor(String.valueOf(opcion1));
		 
		 if (opcion2 > 0) cb603a_2.setChecked(true);
			 else  cb603a_2.setChecked(false);			 
		 inP603_1.setValor(String.valueOf(opcion2));
		 
		 if (opcion3 > 0) cb603a_3.setChecked(true);
		 	else cb603a_3.setChecked(false);
		 inP603_2.setValor(String.valueOf(opcion3));
		 
		 if (opcion4 > 0) cb603a_4.setChecked(true);
			 else cb603a_4.setChecked(false);
		 inP603_3.setValor(String.valueOf(opcion4));
		 
		 if (opcion5 > 0) cb603a_5.setChecked(true);
		 	else cb603a_5.setChecked(false);
		 inP603_4.setValor(String.valueOf(opcion5));
		 
		 if (opcion6 > 0) cb603a_6.setChecked(true);
		 	else cb603a_6.setChecked(false);
		 inP603_5.setValor(String.valueOf(opcion6));
		 
		 if (opcion7 > 0) cb603a_7.setChecked(true); 
		 	else cb603a_7.setChecked(false);
		 inP603_6.setValor(String.valueOf(opcion7));
		 inP603_7.setValor(String.valueOf(opcion2 + opcion3 + opcion4 + opcion5 + opcion6 + opcion7));		 
				
		tcOtros.setData(lista, "descripcion","getP603b","getP603c2","getP603c3","getP603c4","getP603c5","getP603c6","getP603c7");
	}

	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();	}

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
