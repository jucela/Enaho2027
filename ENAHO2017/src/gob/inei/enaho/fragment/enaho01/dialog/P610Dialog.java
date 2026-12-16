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
import gob.inei.enaho.fragment.enaho01.Cap610Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap610Entity;
import gob.inei.enaho.model.entity.Otros610;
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

public class P610Dialog
extends DialogFragmentComponentItem
{	
	Formulario f;
	Formulario f2;
	private Hogar hogar;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	LinearLayout ly610a;
	public CheckGroupOtherField cg610a;
	private TableComponentEnaho1 tcOtros;
	public ButtonComponent btnAgregar;	
	public CheckBoxField cb610a_1;
	public CheckBoxField cb610a_2;
	public CheckBoxField cb610a_3;
	public CheckBoxField cb610a_4;
	public CheckBoxField cb610a_5;
	public CheckBoxField cb610a_6;
	public CheckBoxField cb610a_7;
	public CheckBoxField cb610a_8;
	Input1 in610a;
	
	@FieldAnnotation(orderIndex=1)
	public SpinnerField spn610a1;
	SpinnerFieldInput in610a1;
	
	@FieldAnnotation(orderIndex=2)
	public DecimalField txt610b;
	Input1 in610b;
	
	//@FieldAnnotation(orderIndex=2)
	//public DecimalField txt610c;
	Input1 in610c;
	
	private GridComponent2 gridC;
	private GridComponent2 gridC2;
	public Double opcion1;
	public Double opcion2;
	public Double opcion3;
	public Double opcion4;
	public Double opcion5;
	public Double opcion6;
	public Double opcion7;
	
	public DecimalField txt610_1;
	Input1 inP610_1; 
	
	public DecimalField txt610_2;
	Input1 inP610_2;
	
	public DecimalField txt610_3;
	Input1 inP610_3;
	
	public DecimalField txt610_4;
	Input1 inP610_4;
	
	public DecimalField txt610_5;
	Input1 inP610_5;
	
	public DecimalField txt610_6;
	Input1 inP610_6;
	
	public DecimalField txt610_7;
	Input1 inP610_7;

	
	Cap610Fragment fragmCap610;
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
				reg.agregar("P610N", codigo);
				reg.agregar("P610N1", getSubCodigo());
				reg.agregar("P610", "1");				
				reg.agregar("COMPLETO", "1");				
				enaho01Service.guardarCap610(reg);
				enaho01Service.guardarOtrosHogar(hogar,"P610", codigo+getSubCodigo(), producto);
				if (codigo.equals("06")) fragmCap610.actualizarEspecifique();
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
		
		cg610a = new CheckGroupOtherField(getActivity(), "0", altoComponente, -1);		 
		in610a = new CheckGroupOtherFieldInput(cg610a)
		.agregar("1", "Comprado?","P610A1")
		.agregar("2", "Autoconsumo?","P610A2")
		.agregar("3", "Autosuministro?","P610A3")
		.agregar("4", "Como parte de pago a un miembro del hogar?","P610A4")
		.agregar("5", "Regalado o pagado por algún miembro de otro hogar?","P610A5")
		.agregar("6", "Donado por alguna institución o programa social?","P610A6")
		.agregarOtro("7", "Otro?","P610A7", new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P610A", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P610A", codigo, valor);				
			}
		})		
		//PREGUNTA: P610-A  ¿COMO OBTUVIERON EL(LA) :
		.agregarExclusivo("8", "NO SABE / NO RESPONDE?","P610A8")		
		;
		f.agregar(in610a);
		
		cb610a_1 = cg610a.getCheckBoxField("1");
		cb610a_1 = cg610a.getCheckBoxField("1");
		cb610a_2 = cg610a.getCheckBoxField("2");
		cb610a_3 = cg610a.getCheckBoxField("3");
		cb610a_4 = cg610a.getCheckBoxField("4");
		cb610a_5 = cg610a.getCheckBoxField("5");
		cb610a_6 = cg610a.getCheckBoxField("6");
		cb610a_7 = cg610a.getCheckBoxField("7");
		cb610a_8 = cg610a.getCheckBoxField("8");
		
		if (codigo.equals("06")) {			
			cb610a_1.setEnabled(false);
			cb610a_2.setEnabled(false);
			cb610a_3.setEnabled(false);
			cb610a_4.setEnabled(false);
			cb610a_5.setEnabled(false);
			cb610a_6.setEnabled(false);
			cb610a_7.setEnabled(false);
			cb610a_8.setEnabled(false);
		}
		
		f.agregar(in610a);
		
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setSize(180, altoComponente+10);
		btnAgregar.setText("Agregar Otro");
		btnAgregar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
					P610OtroDialog d = new P610OtroDialog(P610Dialog.this);
					d.setTitulo("Seleccione los datos de Otros");
					d.setCod(codigo);
					d.setEditar(false);
					d.setIndexOtros(indexOtros);
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
			}	
		});
		
		spn610a1 = EnahoUtil.getSpinnerField(getActivity(), altoComponente);//.callback("onchange610a1");
		in610a1 = new SpinnerFieldInput(spn610a1,true)
		.agregar("","")
		.agregar("01","Ambulante")
		.agregar("02","Tienda especializada al por mayor")
		.agregar("03","Tienda especializada al por menor")
		.agregar("04","Mercado (x menor)")
		.agregar("05","Mercado (x mayor)")
		.agregar("06","Supermercado")
		.agregar("07","Camioneta, camión")
		.agregar("08","Feria")		
		.agregarOtro("09","Otro", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P610A1", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P610A1", codigo, valor);
			}
		})
		;
		f.agregar("P610_A1",in610a1);
		
		txt610b = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);
		in610b = new DecimalFieldInput(txt610b).setOmitible(true,Input.MISSING_7_1);
		f.agregar("P610B",in610b);
		
		//txt610c = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);
		//in610c = new DecimalFieldInput(txt610c);
		//f.agregar("P610C",in610c);
		
		if (!(codigo.equals("06") )) {
		Cap600ABC c = EnahoUtil.validarCap600((CheckGroupOtherFieldInput)in610a, in610a1, in610b, f, "P610C");
		gridC = c.gridC;		 
		in610c = c.in600C;	
		
		} else {
			in610b.setSoloLectura(true);
			int alto =  ((CheckGroupOtherFieldInput)in610a).getView().getAltoCheckBox();		
			int ancho = 630;		
			gridC2 = new GridComponent2(getActivity(),2);
			
			LabelComponent lbl = new LabelComponent(getActivity()).text("Autoconsumo?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt610_1 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP610_1 = new DecimalFieldInput(txt610_1);
			f.agregar("P610C2", inP610_1);
			gridC2.addComponent(txt610_1);
			
			lbl = new LabelComponent(getActivity()).text("Autosuministro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt610_2 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP610_2 = new DecimalFieldInput(txt610_2);
			f.agregar("P610C3", inP610_2);
			gridC2.addComponent(txt610_2);
			
			lbl = new LabelComponent(getActivity()).text("Como parte de pago a un miembro del hogar?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt610_3 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP610_3 = new DecimalFieldInput(txt610_3);
			f.agregar("P610C4", inP610_3);
			gridC2.addComponent(txt610_3);
			
			lbl = new LabelComponent(getActivity()).text("Regalado o pagado por algún miembro de otro hogar?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt610_4 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP610_4 = new DecimalFieldInput(txt610_4);
			f.agregar("P610C5", inP610_4);
			gridC2.addComponent(txt610_4);
			
			lbl = new LabelComponent(getActivity()).text("Donado por alguna institución o programa social?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt610_5 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP610_5 = new DecimalFieldInput(txt610_5);
			f.agregar("P610C6", inP610_5);
			gridC2.addComponent(txt610_5);
			
			lbl = new LabelComponent(getActivity()).text("Otro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt610_6 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP610_6 = new DecimalFieldInput(txt610_6);
			f.agregar("P610C7", inP610_6);
			gridC2.addComponent(txt610_6);
			
			lbl = new LabelComponent(getActivity()).text("TOTAL");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt610_7 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP610_7 = new DecimalFieldInput(txt610_7)
			.addRestriccion(new Restriccion1() {
				@Override
				public String validar(String valor) throws Exception {
					if((StringUtil.StringtoBigDecimal(valor).compareTo(BigDecimal.ZERO)==0 && StringUtil.StringtoBigDecimal(in610b.getValor()).compareTo(BigDecimal.ZERO)==0 )) {
							return "Al menos debe ingresar un artículo con valor  mayor que cero";
						}
					return null;
				}
			});
			f.agregar("P610C", inP610_7);
			gridC2.addComponent(txt610_7);
		}
		f.setRequeridoInicial(true);
	}
	
	//public void onchange610a1(FieldComponent f) throws Exception {
	//	in610a1.onCambioValor();
	//}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		LinearLayout ly;
		if (codigo.equals("06")) { 
			contenedor.addView(createQuestionSection(0,btnAgregar,tcOtros.getTableView()));
		}
		contenedor.addView(ly610a = createQuestionSection(R.string.p610a,cg610a));
		//if (!(codigo.equals("06"))) {
			contenedor.addView(ly = createQuestionSection(R.string.p610a1,in610a1.getComponente()));
			in610a1.setContenedor(new ContenedorGoneView(ly));
		//}
		contenedor.addView(ly=createQuestionSection(R.string.p610b,txt610b));		
		in610b.setContenedor(new ContenedorGoneView(ly));
		if (codigo.equals("06")) { 
			contenedor.addView(createQuestionSection(R.string.p610c,gridC2.component()));
		} else {
			contenedor.addView(ly=createQuestionSection(R.string.p610c,gridC));
			in610c.setContenedor(new ContenedorGoneView(ly));
		}
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		cod = codigo;
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		if (codigo.equals("06")) { 
			cargarTabla(cod);
			registerForContextMenu(tcOtros.getListView());
		}
		Cap610Entity e = enaho01Service.findCap610Entity(hogar, codigo, getSubCodigo());
		UtilDNCE.entityToFormulario(e, f);
		
		replaceText(ly610a, Util.getListHashMap("$", getNombreItem().replace("¿","").replace("?","") ));
		fragmCap610 = (Cap610Fragment) this.getParent();
		cb610a_1.requestFocus();
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.getParentActivity(),hogar)) {
			in610a1.setRelevanciaFija(false);
		}
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,ContextMenuInfo menuInfo) {
		
		fragmCap610 = (Cap610Fragment)this.getParent();		
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {		
			if (view.equals(tcOtros.getListView())) {
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				final Otros610 c = (Otros610) info.targetView.getTag();
				MenuItem modify = menu.add("Modificar");
		        MenuItem delete = menu.add("Eliminar");
		        delete.setOnMenuItemClickListener(new OnMenuItemClickListener() {
	                  public boolean onMenuItemClick(MenuItem item) {	               	                      
		  					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), fragmCap610.getCuestionarioContext());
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
	  							enaho01Service.eliminar610Otros(hogar, c.p610n, c.p610n1, "P610-"+cod);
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
	                	  P610OtroDialog d = new P610OtroDialog(P610Dialog.this);
	  						d.setTitulo("Seleccione los datos de Otros");
	  						d.setCod(cod);
	  						d.setSubcod(c.p610n1);
	  						d.setEditar(true);
	  						d.setProducto(c.descripcion);
	  						FragmentManager fm = getFragmentManager();
	  						d.show(fm, "dialog");                      
                            return true;
	                  }
		        });		
		        
			}
		} catch(Exception e) {
			fragmCap610.getCuestionarioContext().manejarExcepcion(e);			
		}
	}
	
	public final void cargarTabla(String codigo) throws Exception {
		List<Otros610> lista =  enaho01Service.findCap610ListOtros(hogar, "P610-"+codigo,codigo, "00");
		opcion1=0.0;opcion2=0.0;opcion3=0.0;opcion4=0.0;opcion5=0.0;opcion6=0.0;opcion7=0.0;
		producto = "";
		int i=1;
		for (Otros610 item:lista) {
			if (!(item.p610b == null)) opcion1 = opcion1 + item.p610b.doubleValue();
			if (!(item.p610c2 == null)) opcion2 = opcion2 + Double.parseDouble(item.p610c2);
			if (!(item.p610c3 == null)) opcion3 = opcion3 + Double.parseDouble(item.p610c3);
			if (!(item.p610c4 == null)) opcion4 = opcion4 + Double.parseDouble(item.p610c4);
			if (!(item.p610c5 == null)) opcion5 = opcion5 + Double.parseDouble(item.p610c5);
			if (!(item.p610c6 == null)) opcion6 = opcion6 + Double.parseDouble(item.p610c6);
			if (!(item.p610c7 == null)) opcion7 = opcion7 + Double.parseDouble(item.p610c7);			
			if (i==1) producto = item.descripcion; else producto = producto+" ,"+item.descripcion;i++;
		} 
		 if (opcion1 > 0) { cb610a_1.setChecked(true); in610a1.setRelevancia(true); }			 
		 	else { cb610a_1.setChecked(false); in610a1.setRelevancia(false); }
		 
		 in610b.setValor(String.valueOf(opcion1));
		 
		 if (opcion2 > 0) cb610a_2.setChecked(true);
			 else  cb610a_2.setChecked(false);			 
		 inP610_1.setValor(String.valueOf(opcion2));
		 
		 if (opcion3 > 0) cb610a_3.setChecked(true);
		 	else cb610a_3.setChecked(false);
		 inP610_2.setValor(String.valueOf(opcion3));
		 
		 if (opcion4 > 0) cb610a_4.setChecked(true);
			 else cb610a_4.setChecked(false);
		 inP610_3.setValor(String.valueOf(opcion4));
		 
		 if (opcion5 > 0) cb610a_5.setChecked(true);
		 	else cb610a_5.setChecked(false);
		 inP610_4.setValor(String.valueOf(opcion5));
		 
		 if (opcion6 > 0) cb610a_6.setChecked(true);
		 	else cb610a_6.setChecked(false);
		 inP610_5.setValor(String.valueOf(opcion6));
		 
		 if (opcion7 > 0) cb610a_7.setChecked(true); 
		 	else cb610a_7.setChecked(false);
		 inP610_6.setValor(String.valueOf(opcion7));
		 inP610_7.setValor(String.valueOf(opcion2 + opcion3 + opcion4 + opcion5 + opcion6 + opcion7));	 
				
		tcOtros.setData(lista, "descripcion","getP610b","getP610c2","getP610c3","getP610c4","getP610c5","getP610c6","getP610c7");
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
