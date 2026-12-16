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
import gob.inei.enaho.fragment.enaho01.Cap607Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap607Entity;
import gob.inei.enaho.model.entity.Otros607;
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

public class P607Dialog
extends DialogFragmentComponentItem
{	
	Formulario f;
	Formulario f2;
	private Hogar hogar;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	LinearLayout ly607a;
	public CheckGroupOtherField cg607a;
	private TableComponentEnaho1 tcOtros;
	public ButtonComponent btnAgregar;	
	public CheckBoxField cb607a_1;
	public CheckBoxField cb607a_2;
	public CheckBoxField cb607a_3;
	public CheckBoxField cb607a_4;
	public CheckBoxField cb607a_5;
	public CheckBoxField cb607a_6;
	public CheckBoxField cb607a_7;
	public CheckBoxField cb607a_8;
	Input1 in607a;
	
	@FieldAnnotation(orderIndex=1)
	public SpinnerField spn607a1;
	SpinnerFieldInput in607a1;
	
	@FieldAnnotation(orderIndex=2)
	public DecimalField txt607b;
	Input1 in607b;
	
	//@FieldAnnotation(orderIndex=2)
	//public DecimalField txt607c;
	Input1 in607c;
	
	private GridComponent2 gridC;
	private GridComponent2 gridC2;
	
	public Double opcion1;
	public Double opcion2;
	public Double opcion3;
	public Double opcion4;
	public Double opcion5;
	public Double opcion6;
	public Double opcion7;
	
	public DecimalField txt607_1;
	Input1 inP607_1; 
	
	public DecimalField txt607_2;
	Input1 inP607_2;
	
	public DecimalField txt607_3;
	Input1 inP607_3;
	
	public DecimalField txt607_4;
	Input1 inP607_4;
	
	public DecimalField txt607_5;
	Input1 inP607_5;
	
	public DecimalField txt607_6;
	Input1 inP607_6;
	
	public DecimalField txt607_7;
	Input1 inP607_7;
	
	Cap607Fragment fragmCap607;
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
				reg.agregar("P607N", codigo);
				reg.agregar("P607N1", getSubCodigo());
				reg.agregar("P607", "1");				
				reg.agregar("COMPLETO", "1");				
				enaho01Service.guardarCap607(reg);
				enaho01Service.guardarOtrosHogar(hogar,"P607", codigo+getSubCodigo(), producto);
				if (codigo.equals("07")) fragmCap607.actualizarEspecifique();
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
		
		cg607a = new CheckGroupOtherField(getActivity(), "0", altoComponente, 760);		 
		in607a = new CheckGroupOtherFieldInput(cg607a)
		.agregar("1", "Comprado?","P607A1")
		.agregar("2", "Autoconsumo?","P607A2")
		.agregar("3", "Autosuministro?","P607A3")
		.agregar("4", "Como parte de pago a un miembro del hogar?","P607A4")
		.agregar("5", "Regalado o pagado por algún miembro de otro hogar?","P607A5")
		.agregar("6", "Donado por alguna institución o programa social?","P607A6")
		.agregarOtro("7", "Otro?","P607A7", new Input1Listener() {		
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P607A", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P607A", codigo, valor);				
			}
		})		
		.agregarExclusivo("8", "NO SABE / NO RESPONDE?","P607A8")		
		;
 		
		f.agregar(in607a);
		
		cb607a_1 = cg607a.getCheckBoxField("1");
		cb607a_2 = cg607a.getCheckBoxField("2");
		cb607a_3 = cg607a.getCheckBoxField("3");
		cb607a_4 = cg607a.getCheckBoxField("4");
		cb607a_5 = cg607a.getCheckBoxField("5");
		cb607a_6 = cg607a.getCheckBoxField("6");
		cb607a_7 = cg607a.getCheckBoxField("7");
		cb607a_8 = cg607a.getCheckBoxField("8");
		
		if (codigo.equals("07")) {			
			cb607a_1.setEnabled(false);
			cb607a_2.setEnabled(false);
			cb607a_3.setEnabled(false);
			cb607a_4.setEnabled(false);
			cb607a_5.setEnabled(false);
			cb607a_6.setEnabled(false);
			cb607a_7.setEnabled(false);
			cb607a_8.setEnabled(false);
		}		 
		
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setSize(180, altoComponente+10);
		btnAgregar.setText("Agregar Otro");
		btnAgregar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
					P607OtroDialog d = new P607OtroDialog(P607Dialog.this);
					d.setTitulo("Seleccione los datos de Otros");
					d.setCod(codigo);
					d.setEditar(false);
					d.setIndexOtros(indexOtros);
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
			}	
		});
		
		spn607a1 = EnahoUtil.getSpinnerField(getActivity(), altoComponente);//.callback("onchange607a1");
		in607a1 = new SpinnerFieldInput(spn607a1,true)
		.agregar("","")
		.agregar("01","Ambulante")
		.agregar("02","Bodega (x menor)")
		.agregar("03","Bodega (x mayor)")
		.agregar("04","Tienda especializada al por mayor")
		.agregar("05","Tienda especializada al por menor")
		.agregar("06","Bazar")
		.agregar("07","Mercado (x menor)")
		.agregar("08","Mercado (x mayor)")
		.agregar("09","Supermercado")
		.agregar("10","Camioneta, camión")
		.agregar("11","Feria")
		.agregarOtro("12","Otro", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P607A1", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P607A1", codigo, valor);
			}
		})
		;
		f.agregar("P607_A1",in607a1);
		
		txt607b = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);
		in607b = new DecimalFieldInput(txt607b).setOmitible(true,Input.MISSING_7_1);
		f.agregar("P607B",in607b);
		
		//txt607c = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);
		//in607c = new DecimalFieldInput(txt607c);
		//f.agregar("P607C",in607c);
		
		if (!(codigo.equals("07") )) {
		Cap600ABC c = EnahoUtil.validarCap600((CheckGroupOtherFieldInput)in607a, in607a1, in607b, f, "P607C");
		gridC = c.gridC;		 
		in607c = c.in600C;		
		} else {
			in607b.setSoloLectura(true);
			int alto =  ((CheckGroupOtherFieldInput)in607a).getView().getAltoCheckBox();		
			int ancho = 630;		
			gridC2 = new GridComponent2(getActivity(),2);
			
			LabelComponent lbl = new LabelComponent(getActivity()).text("Autoconsumo?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt607_1 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP607_1 = new DecimalFieldInput(txt607_1);
			f.agregar("P607C2", inP607_1);
			gridC2.addComponent(txt607_1);
			
			lbl = new LabelComponent(getActivity()).text("Autosuministro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt607_2 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP607_2 = new DecimalFieldInput(txt607_2);
			f.agregar("P607C3", inP607_2);
			gridC2.addComponent(txt607_2);
			
			lbl = new LabelComponent(getActivity()).text("Como parte de pago a un miembro del hogar?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt607_3 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP607_3 = new DecimalFieldInput(txt607_3);
			f.agregar("P607C4", inP607_3);
			gridC2.addComponent(txt607_3);
			
			lbl = new LabelComponent(getActivity()).text("Regalado o pagado por algún miembro de otro hogar?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt607_4 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP607_4 = new DecimalFieldInput(txt607_4);
			f.agregar("P607C5", inP607_4);
			gridC2.addComponent(txt607_4);
			
			lbl = new LabelComponent(getActivity()).text("Donado por alguna institución o programa social?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt607_5 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP607_5 = new DecimalFieldInput(txt607_5);
			f.agregar("P607C6", inP607_5);
			gridC2.addComponent(txt607_5);
			
			lbl = new LabelComponent(getActivity()).text("Otro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt607_6 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP607_6 = new DecimalFieldInput(txt607_6);
			f.agregar("P607C7", inP607_6);
			gridC2.addComponent(txt607_6);
			
			lbl = new LabelComponent(getActivity()).text("TOTAL");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt607_7 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP607_7 = new DecimalFieldInput(txt607_7)
			.addRestriccion(new Restriccion1() {
				@Override
				public String validar(String valor) throws Exception {
					if((StringUtil.StringtoBigDecimal(valor).compareTo(BigDecimal.ZERO)==0 && StringUtil.StringtoBigDecimal(in607b.getValor()).compareTo(BigDecimal.ZERO)==0 )) {
							return "Al menos debe ingresar un artículo con valor  mayor que cero";
						}
					return null;
				}
			});
			f.agregar("P607C", inP607_7);
			gridC2.addComponent(txt607_7);
			}
		f.setRequeridoInicial(true);
	}
	
	//public void onchange607a1(FieldComponent f) throws Exception {
	//	in607a1.onCambioValor();
	//}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		LinearLayout ly;
		if (codigo.equals("07") ) { 
			contenedor.addView(createQuestionSection(0,btnAgregar,tcOtros.getTableView()));
		}
		contenedor.addView(ly607a = createQuestionSection(R.string.p607a,cg607a));
		//if (!(codigo.equals("07"))) {
			contenedor.addView(ly=createQuestionSection(R.string.p607a1,in607a1.getComponente() ));
			in607a1.setContenedor(new ContenedorGoneView(ly));
		//}	
		contenedor.addView(ly=createQuestionSection(R.string.p607b,txt607b));
		in607b.setContenedor(new ContenedorGoneView(ly));
		if (codigo.equals("07")) {
			contenedor.addView(createQuestionSection(R.string.p607c,gridC2.component()));
		} else {		
			contenedor.addView(ly=createQuestionSection(R.string.p607c,gridC));
			in607c.setContenedor(new ContenedorGoneView(ly));
		}
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		cod = codigo;
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		if (codigo.equals("07")) {
			cargarTabla(cod);
			registerForContextMenu(tcOtros.getListView());
		}
		Cap607Entity e = enaho01Service.findCap607Entity(hogar, codigo, getSubCodigo());
		UtilDNCE.entityToFormulario(e, f);
		
		replaceText(ly607a, Util.getListHashMap("$", getNombreItem().replace("¿","").replace("?","") ));
		fragmCap607 = (Cap607Fragment) this.getParent();
		cb607a_1.requestFocus();
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.getParentActivity(),hogar)) {
			in607a1.setRelevanciaFija(false);
		}
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,ContextMenuInfo menuInfo) {
		
		fragmCap607 = (Cap607Fragment)this.getParent();		
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {		
			if (view.equals(tcOtros.getListView())) {
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				final Otros607 c = (Otros607) info.targetView.getTag();
				MenuItem modify = menu.add("Modificar");
		        MenuItem delete = menu.add("Eliminar");
		        delete.setOnMenuItemClickListener(new OnMenuItemClickListener() {
	                  public boolean onMenuItemClick(MenuItem item) {	               	                      
		  					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), fragmCap607.getCuestionarioContext());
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
	  							enaho01Service.eliminar607Otros(hogar, c.p607n, c.p607n1, "P607-"+cod);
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
	                	  P607OtroDialog d = new P607OtroDialog(P607Dialog.this);
	  						d.setTitulo("Seleccione los datos de Otros");
	  						d.setCod(cod);
	  						d.setSubcod(c.p607n1);
	  						d.setEditar(true);
	  						d.setProducto(c.descripcion);	  						
	  						FragmentManager fm = getFragmentManager();
	  						d.show(fm, "dialog");                      
                            return true;
	                  }
		        });		
		        
			}
		} catch(Exception e) {
			fragmCap607.getCuestionarioContext().manejarExcepcion(e);			
		}
	}
	
	public final void cargarTabla(String codigo) throws Exception {
		List<Otros607> lista =  enaho01Service.findCap607ListOtros(hogar, "P607-"+codigo,codigo, "00");
		opcion1=0.0;opcion2=0.0;opcion3=0.0;opcion4=0.0;opcion5=0.0;opcion6=0.0;opcion7=0.0;
		producto = "";
		int i=1;
		for (Otros607 item:lista) {
			if (!(item.p607b == null)) opcion1 = opcion1 + item.p607b.doubleValue();
			if (!(item.p607c2 == null)) opcion2 = opcion2 + Double.parseDouble(item.p607c2);
			if (!(item.p607c3 == null)) opcion3 = opcion3 + Double.parseDouble(item.p607c3);
			if (!(item.p607c4 == null)) opcion4 = opcion4 + Double.parseDouble(item.p607c4);
			if (!(item.p607c5 == null)) opcion5 = opcion5 + Double.parseDouble(item.p607c5);
			if (!(item.p607c6 == null)) opcion6 = opcion6 + Double.parseDouble(item.p607c6);
			if (!(item.p607c7 == null)) opcion7 = opcion7 + Double.parseDouble(item.p607c7);			 
			if (i==1) producto = item.descripcion; else producto = producto+" ,"+item.descripcion;i++;
		}		 		 
		 if (opcion1 > 0) { cb607a_1.setChecked(true); in607a1.setRelevancia(true); }			 
		 	else { cb607a_1.setChecked(false); in607a1.setRelevancia(false); }
		 
		 in607b.setValor(String.valueOf(opcion1));
		 
		 if (opcion2 > 0) cb607a_2.setChecked(true);
			 else  cb607a_2.setChecked(false);			 
		 inP607_1.setValor(String.valueOf(opcion2));
		 
		 if (opcion3 > 0) cb607a_3.setChecked(true);
		 	else cb607a_3.setChecked(false);
		 inP607_2.setValor(String.valueOf(opcion3));
		 
		 if (opcion4 > 0) cb607a_4.setChecked(true);
			 else cb607a_4.setChecked(false);
		 inP607_3.setValor(String.valueOf(opcion4));
		 
		 if (opcion5 > 0) cb607a_5.setChecked(true);
		 	else cb607a_5.setChecked(false);
		 inP607_4.setValor(String.valueOf(opcion5));
		 
		 if (opcion6 > 0) cb607a_6.setChecked(true);
		 	else cb607a_6.setChecked(false);
		 inP607_5.setValor(String.valueOf(opcion6));
		 
		 if (opcion7 > 0) cb607a_7.setChecked(true); 
		 	else cb607a_7.setChecked(false);
		 inP607_6.setValor(String.valueOf(opcion7));
		 inP607_7.setValor(String.valueOf(opcion2 + opcion3 + opcion4 + opcion5 + opcion6 + opcion7));
		tcOtros.setData(lista, "descripcion","getP607b","getP607c2","getP607c3","getP607c4","getP607c5","getP607c6","getP607c7");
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
