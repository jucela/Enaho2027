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
import gob.inei.enaho.fragment.enaho01.Cap611Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap611Entity;
import gob.inei.enaho.model.entity.Otros611;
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

public class P611Dialog
extends DialogFragmentComponentItem
{	
	Formulario f;
	Formulario f2;
	private Hogar hogar;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	LinearLayout ly611a;
	public CheckGroupOtherField cg611a;
	private TableComponentEnaho1 tcOtros;
	public ButtonComponent btnAgregar;	
	public CheckBoxField cb611a_1;
	public CheckBoxField cb611a_2;
	public CheckBoxField cb611a_3;
	public CheckBoxField cb611a_4;
	public CheckBoxField cb611a_5;
	public CheckBoxField cb611a_6;
	public CheckBoxField cb611a_7;
	
	Input1 in611a;
	
	@FieldAnnotation(orderIndex=1)
	public SpinnerField spn611a1;
	SpinnerFieldInput in611a1;
	
	@FieldAnnotation(orderIndex=2)
	public DecimalField txt611b;
	Input1 in611b;
	
	//@FieldAnnotation(orderIndex=2)
	//public DecimalField txt611c;
	Input1 in611c;
	
	private GridComponent2 gridC;
	private GridComponent2 gridC2;
	
	public Double opcion1;
	public Double opcion2;
	public Double opcion3;
	public Double opcion4;
	public Double opcion5;
	public Double opcion6;
	
	public DecimalField txt611_1;
	Input1 inP611_1; 
	
	public DecimalField txt611_2;
	Input1 inP611_2;
	
	public DecimalField txt611_3;
	Input1 inP611_3;
	
	public DecimalField txt611_4;
	Input1 inP611_4;
	
	public DecimalField txt611_5;
	Input1 inP611_5;
	
	public DecimalField txt611_6;
	Input1 inP611_6;
	
	Cap611Fragment fragmCap611;
	public String cod;
	public String producto;
	public Integer indexOtros;
			
	@Override
	protected void buildFields(final String codigo) throws Exception {		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
			
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P611N", codigo);
				reg.agregar("P611N1", getSubCodigo());
				reg.agregar("P611", "1");				
				reg.agregar("COMPLETO", "1");				
				enaho01Service.guardarCap611(reg);
				enaho01Service.guardarOtrosHogar(hogar,"P611", codigo+getSubCodigo(), producto);
				if (codigo.equals("09") ) fragmCap611.actualizarEspecifique();
			}
		});
		
		tcOtros = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(420, 900)
				.dataColumHeight(65).headerHeight(65).headerTextSize(15));
		
		tcOtros.addHeader(R.string.p611_otros_1, 1.4f);
		tcOtros.addHeader(R.string.p611_otros_2, 1f);
		tcOtros.addHeader(R.string.p611_otros_3, 0.8f);
		tcOtros.addHeader(R.string.p611_otros_4, 0.8f);
		tcOtros.addHeader(R.string.p611_otros_5, 0.8f);
		tcOtros.addHeader(R.string.p611_otros_6, 1f);
		tcOtros.addHeader(R.string.p611_otros_7, 0.8f);
		
		
		cg611a = new CheckGroupOtherField(getActivity(), "0", altoComponente, -1);
		
		if (codigo.equals("09") ) {
			in611a = new CheckGroupOtherFieldInput(cg611a)
			.agregar("1", "Pagado por algún miembro de este hogar?","P611A1")
			.agregar("2", "Autoconsumo?","P611A2")
			.agregar("3", "Autosuministro?","P611A3")
			.agregar("4", "Regalado o pagado por algún miembro de otro hogar?","P611A4")
			.agregar("5", "No gastó?","P611A5")
			.agregarOtro("6", "Otro?","P611A6", new Input1Listener() {		
				@Override
				public String onSetValor() throws Exception {
					return enaho01Service.findDescripcionOtrosHogarById(hogar, "P611A", codigo);
				}
				
				@Override
				public void onGuardar(String valor) throws Exception {
					enaho01Service.guardarOtrosHogar(hogar, "P611A", codigo, valor);				
				}
			})
			.agregar("7", "NO SABE / NO RESPONDE?","P611A7");		
			
		} else {
			in611a = new CheckGroupOtherFieldInput(cg611a)
			.agregar("1", "Pagado por algún miembro de este hogar?","P611A1")
			.agregar("2", "Autoconsumo?","P611A2")
			.agregar("3", "Autosuministro?","P611A3")
			.agregar("4", "Regalado o pagado por algún miembro de otro hogar?","P611A4")
			//PREGUNTA: P611-A  ¿CÓMO OBTUVIERON EL :
			.agregarExclusivo("5", "No gastó?","P611A5")
			.agregarOtro("6", "Otro?","P611A6", new Input1Listener() {		
				@Override
				public String onSetValor() throws Exception {
					return enaho01Service.findDescripcionOtrosHogarById(hogar, "P611A", codigo);
				}
				
				@Override
				public void onGuardar(String valor) throws Exception {
					enaho01Service.guardarOtrosHogar(hogar, "P611A", codigo, valor);				
				}
			})	
			//PREGUNTA: P611-A  ¿COMO OBTUVIERON EL … :
			.agregarExclusivo("7", "NO SABE / NO RESPONDE?","P611A7")		
			;
		}
		 		
		f.agregar(in611a);
		
		cb611a_1 = cg611a.getCheckBoxField("1");
		cb611a_2 = cg611a.getCheckBoxField("2");
		cb611a_3 = cg611a.getCheckBoxField("3");
		cb611a_4 = cg611a.getCheckBoxField("4");
		cb611a_5 = cg611a.getCheckBoxField("5");
		cb611a_6 = cg611a.getCheckBoxField("6");
		cb611a_7 = cg611a.getCheckBoxField("7");
		
		if (codigo.equals("09") ) {			
			cb611a_1.setEnabled(false);
			cb611a_2.setEnabled(false);
			cb611a_3.setEnabled(false);
			cb611a_4.setEnabled(false);
			cb611a_5.setEnabled(false);
			cb611a_6.setEnabled(false);
			cb611a_7.setEnabled(false);
		}
		
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setSize(180, altoComponente+10);
		btnAgregar.setText("Agregar Otro");
		btnAgregar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
					P611OtroDialog d = new P611OtroDialog(P611Dialog.this);
					d.setTitulo("Seleccione los datos de Otros");
					d.setCod(codigo);
					d.setEditar(false);
					d.setIndexOtros(indexOtros);
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
			}	
		});

		
		spn611a1 = EnahoUtil.getSpinnerField(getActivity(), altoComponente);//.callback("onchange611a1");
		in611a1 = new SpinnerFieldInput(spn611a1,true)
		.agregar("","")
		.agregar("01","Ambulante")
		.agregar("02","Bodega (x menor)")
		.agregar("03","Bodega (x mayor)")
		.agregar("04","Tienda especializada al por mayor")
		.agregar("05","Tienda especializada al por menor")
		.agregar("06","Mercado (x menor)")
		.agregar("07","Mercado (x mayor)")
		.agregar("08","Supermercado")
		.agregar("09","Banco de la Nación")
		.agregar("10","Feria")	
		.agregar("11","Municipalidad")	
		.agregarOtro("12","Otro", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P611A1", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P611A1", codigo, valor);
			}
		})
		;
		f.agregar("P611_A1",in611a1);
		
		txt611b = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);
		in611b = new DecimalFieldInput(txt611b).setOmitible(true,Input.MISSING_7_1);
		f.agregar("P611B",in611b);
		
		//txt611c = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);
		//in611c = new DecimalFieldInput(txt611c);
		//f.agregar("P611C",in611c);
		
		if (!(codigo.equals("09"))) {
		Cap600ABC c = EnahoUtil.validarCap611((CheckGroupOtherFieldInput)in611a, in611a1, in611b, f, "P611C",cb611a_1,cb611a_2,cb611a_3,cb611a_4,cb611a_6);
		gridC = c.gridC;		 
		in611c = c.in600C;		
		} else {
			in611b.setSoloLectura(true);
			int alto =  ((CheckGroupOtherFieldInput)in611a).getView().getAltoCheckBox();		
			int ancho = 630;		
			gridC2 = new GridComponent2(getActivity(),2);
			
			LabelComponent lbl = new LabelComponent(getActivity()).text("Autoconsumo?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt611_1 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP611_1 = new DecimalFieldInput(txt611_1);
			f.agregar("P611C2", inP611_1);
			gridC2.addComponent(txt611_1);
			
			lbl = new LabelComponent(getActivity()).text("Autosuministro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt611_2 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP611_2 = new DecimalFieldInput(txt611_2);
			f.agregar("P611C3", inP611_2);
			gridC2.addComponent(txt611_2);			
						
			lbl = new LabelComponent(getActivity()).text("Regalado o pagado por algún miembro de otro hogar?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt611_3 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP611_3 = new DecimalFieldInput(txt611_3);
			f.agregar("P611C4", inP611_3);
			gridC2.addComponent(txt611_3);
			
			lbl = new LabelComponent(getActivity()).text("No gastó?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt611_4 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP611_4 = new DecimalFieldInput(txt611_4);
			f.agregar("P611C5", inP611_4);
			gridC2.addComponent(txt611_4);
			
			lbl = new LabelComponent(getActivity()).text("Otro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt611_5 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP611_5 = new DecimalFieldInput(txt611_5);
			f.agregar("P611C6", inP611_5);
			gridC2.addComponent(txt611_5);
			
			lbl = new LabelComponent(getActivity()).text("TOTAL");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt611_6 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP611_6 = new DecimalFieldInput(txt611_6)
			.addRestriccion(new Restriccion1() {
				@Override
				public String validar(String valor) throws Exception {
					if((StringUtil.StringtoBigDecimal(valor).compareTo(BigDecimal.ZERO)==0 && StringUtil.StringtoBigDecimal(in611b.getValor()).compareTo(BigDecimal.ZERO)==0 )) {
							return "Al menos debe ingresar un artículo con valor  mayor que cero";
						}
					return null;
				}
			});
			f.agregar("P611C", inP611_6);
			gridC2.addComponent(txt611_6);
		}
		f.setRequeridoInicial(true);
	}
	
	//public void onchange611a1(FieldComponent f) throws Exception {
	//	in611a1.onCambioValor();
	//}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		LinearLayout ly;
		if (codigo.equals("09")) { 
			contenedor.addView(createQuestionSection(0,btnAgregar,tcOtros.getTableView()));
		}	
		contenedor.addView(ly611a = createQuestionSection(R.string.p611a,cg611a));
		//if (!(codigo.equals("09"))) {
			contenedor.addView(ly=createQuestionSection(R.string.p611a1,in611a1.getComponente() ));
			in611a1.setContenedor(new ContenedorGoneView(ly));
		//}
		contenedor.addView(ly=createQuestionSection(R.string.p611b,txt611b));
		in611b.setContenedor(new ContenedorGoneView(ly));
		if (codigo.equals("09") ) { 
			contenedor.addView(createQuestionSection(R.string.p611c,gridC2.component()));
		} else {
			contenedor.addView(ly=createQuestionSection(R.string.p611c,gridC));
			in611c.setContenedor(new ContenedorGoneView(ly));
		}
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		cod = codigo;
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		if (codigo.equals("09") ) { 
			cargarTabla(cod);
			registerForContextMenu(tcOtros.getListView());
		}
		Cap611Entity e = enaho01Service.findCap611Entity(hogar, codigo, getSubCodigo());
		UtilDNCE.entityToFormulario(e, f);
		fragmCap611 = (Cap611Fragment) this.getParent();
		replaceText(ly611a, Util.getListHashMap("$", getNombreItem().replace("¿","").replace("?","") ));		
		cb611a_1.requestFocus();
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.getParentActivity(),hogar)) {
			in611a1.setRelevanciaFija(false);
		}
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,ContextMenuInfo menuInfo) {
		
		fragmCap611 = (Cap611Fragment)this.getParent();		
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {		
			if (view.equals(tcOtros.getListView())) {
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				final Otros611 c = (Otros611) info.targetView.getTag();
				MenuItem modify = menu.add("Modificar");
		        MenuItem delete = menu.add("Eliminar");
		        delete.setOnMenuItemClickListener(new OnMenuItemClickListener() {
	                  public boolean onMenuItemClick(MenuItem item) {	               	                      
		  					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), fragmCap611.getCuestionarioContext());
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
	  							enaho01Service.eliminar611Otros(hogar, c.p611n, c.p611n1, "P611-"+cod);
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
	                	  P611OtroDialog d = new P611OtroDialog(P611Dialog.this);
	  						d.setTitulo("Seleccione los datos de Otros");
	  						d.setCod(cod);
	  						d.setSubcod(c.p611n1);
	  						d.setEditar(true);
	  						d.setProducto(c.descripcion);
	  						FragmentManager fm = getFragmentManager();
	  						d.show(fm, "dialog");                      
                            return true;
	                  }
		        });		
		        
			}
		} catch(Exception e) {
			fragmCap611.getCuestionarioContext().manejarExcepcion(e);			
		}
	}
	
	public final void cargarTabla(String codigo) throws Exception {
		List<Otros611> lista =  enaho01Service.findCap611ListOtros(hogar, "P611-"+codigo,codigo, "00");
		opcion1=0.0;opcion2=0.0;opcion3=0.0;opcion4=0.0;opcion5=0.0;opcion6=0.0;
		producto = "";
		int i=1;
		for (Otros611 item:lista) {
			if (!(item.p611b == null)) opcion1 = opcion1 + item.p611b.doubleValue();
			if (!(item.p611c2 == null)) opcion2 = opcion2 + Double.parseDouble(item.p611c2);
			if (!(item.p611c3 == null)) opcion3 = opcion3 + Double.parseDouble(item.p611c3);
			if (!(item.p611c4 == null)) opcion4 = opcion4 + Double.parseDouble(item.p611c4);
			if (!(item.p611c5 == null)) opcion5 = opcion5 + Double.parseDouble(item.p611c5);
			if (!(item.p611c6 == null)) opcion6 = opcion6 + Double.parseDouble(item.p611c6);
			if (i==1) producto = item.descripcion; else producto = producto+" ,"+item.descripcion;i++;
		}		 
		 if (opcion1 > 0) { cb611a_1.setChecked(true); in611a1.setRelevancia(true); }			 
		 	else { cb611a_1.setChecked(false); in611a1.setRelevancia(false); }
		 
		 in611b.setValor(String.valueOf(opcion1));
		 
		 if (opcion2 > 0) cb611a_2.setChecked(true);
			 else  cb611a_2.setChecked(false);			 
		 inP611_1.setValor(String.valueOf(opcion2));
		 
		 if (opcion3 > 0) cb611a_3.setChecked(true);
		 	else cb611a_3.setChecked(false);
		 inP611_2.setValor(String.valueOf(opcion3));
		 
		 if (opcion4 > 0) cb611a_4.setChecked(true);
			 else cb611a_4.setChecked(false);
		 inP611_3.setValor(String.valueOf(opcion4));
		 
		 if (opcion5 > 0) cb611a_5.setChecked(true);
		 	else cb611a_5.setChecked(false);
		 inP611_4.setValor(String.valueOf(opcion5));		 
		 
		 if (opcion6 > 0) cb611a_6.setChecked(true); 
		 	else cb611a_6.setChecked(false);
		 inP611_5.setValor(String.valueOf(opcion6));
		 inP611_6.setValor(String.valueOf(opcion2 + opcion3 + opcion4 + opcion5 + opcion6));		 
				
		tcOtros.setData(lista, "descripcion","getP611b","getP611c2","getP611c3","getP611c4","getP611c5","getP611c6");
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
