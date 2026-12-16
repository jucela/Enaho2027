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
import gob.inei.enaho.fragment.enaho01.Cap606DFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap606DEntity;
import gob.inei.enaho.model.entity.Otros606d;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class P606DDialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private Hogar hogar;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	LinearLayout ly606e;
	public CheckGroupOtherField cg606e;
	private TableComponentEnaho1 tcOtros;
	public ButtonComponent btnAgregar;	
	public CheckBoxField cb606e_1;
	public CheckBoxField cb606e_2;
	public CheckBoxField cb606e_3;
	public CheckBoxField cb606e_4;
	public CheckBoxField cb606e_5;
	public CheckBoxField cb606e_6;
	public CheckBoxField cb606e_7;
	public CheckBoxField cb606e_8;
	Input1 in606e;
	
	@FieldAnnotation(orderIndex=1)
	public SpinnerField spn606e1;
	SpinnerFieldInput in606e1;
	
	@FieldAnnotation(orderIndex=2)
	public DecimalField txt606f;
	Input1 in606f;
	
	//@FieldAnnotation(orderIndex=2)
	//public DecimalField txt606g;
	Input1 in606g;
	
	private GridComponent2 gridG;
	private GridComponent2 gridC2;
	
	public Double opcion1;
	public Double opcion2;
	public Double opcion3;
	public Double opcion4;
	public Double opcion5;
	public Double opcion6;
	public Double opcion7;
	
	public DecimalField txt606_1;
	Input1 inP606_1; 
	
	public DecimalField txt606_2;
	Input1 inP606_2;
	
	public DecimalField txt606_3;
	Input1 inP606_3;
	
	public DecimalField txt606_4;
	Input1 inP606_4;
	
	public DecimalField txt606_5;
	Input1 inP606_5;
	
	public DecimalField txt606_6;
	Input1 inP606_6;
	
	public DecimalField txt606_7;
	Input1 inP606_7;
	
	Cap606DFragment fragmCap606;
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
				reg.agregar("P606DN", codigo);
				reg.agregar("P606DN1", getSubCodigo());
				reg.agregar("P606D", "1");				
				reg.agregar("COMPLETO", "1");				
				enaho01Service.guardarCap606D(reg);
				enaho01Service.guardarOtrosHogar(hogar,"P606D", codigo+getSubCodigo(), producto);
				if (codigo.equals("09") || codigo.equals("11")) fragmCap606.actualizarEspecifique();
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
		
		cg606e = new CheckGroupOtherField(getActivity(), "0", altoComponente, 760);		 
		in606e = new CheckGroupOtherFieldInput(cg606e)
		.agregar("1", "Comprado?","P606E1")
		.agregar("2", "Autoconsumo?","P606E2")
		.agregar("3", "Autosuministro?","P606E3")
		.agregar("4", "Como parte de pago a un miembro del hogar?","P606E4")
		.agregar("5", "Regalado o pagado por algún miembro de otro hogar?","P606E5")
		.agregar("6", "Donado por alguna institución o programa social?","P606E6")
		.agregarOtro("7", "Otro?","P606E7", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P606E", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P606E", codigo, valor);				
			}
		})	
		//PREGUNTA: P606-E  ¿COMO OBTUVIERON EL(LA):
		.agregarExclusivo("8", "NO SABE / NO RESPONDE?","P606E8")		
		;
		
		 		
		f.agregar(in606e);
		
		cb606e_1 = cg606e.getCheckBoxField("1");
		cb606e_2 = cg606e.getCheckBoxField("2");
		cb606e_3 = cg606e.getCheckBoxField("3");
		cb606e_4 = cg606e.getCheckBoxField("4");
		cb606e_5 = cg606e.getCheckBoxField("5");
		cb606e_6 = cg606e.getCheckBoxField("6");
		cb606e_7 = cg606e.getCheckBoxField("7");
		cb606e_8 = cg606e.getCheckBoxField("8");
		
		if (codigo.equals("09") || codigo.equals("11")) {			
			cb606e_1.setEnabled(false);
			cb606e_2.setEnabled(false);
			cb606e_3.setEnabled(false);
			cb606e_4.setEnabled(false);
			cb606e_5.setEnabled(false);
			cb606e_6.setEnabled(false);
			cb606e_7.setEnabled(false);
			cb606e_8.setEnabled(false);
		}
		
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setSize(180, altoComponente+10);
		btnAgregar.setText("Agregar Otro");
		btnAgregar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
					P606DOtroDialog d = new P606DOtroDialog(P606DDialog.this);
					d.setTitulo("Seleccione los datos de Otros");
					d.setCod(codigo);
					d.setEditar(false);
					d.setIndexOtros(indexOtros);
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
			}	
		});
		
		
		spn606e1 = EnahoUtil.getSpinnerField(getActivity(), altoComponente);//.callback("onchange606e1");
		in606e1 = new SpinnerFieldInput(spn606e1,true)
		.agregar("","")
		.agregar("01","Ambulante")
		.agregar("02","Bodega (x menor)")
		.agregar("03","Bodega (x mayor)")
		.agregar("04","Mercado (x menor)")
		.agregar("05","Mercado (x mayor)")
		.agregar("06","Supermercado")
		.agregar("07","Camioneta, Camión")
		.agregar("08","Feria")
		.agregar("09","Farmacia")
		.agregar("10","Peluquería")
		.agregarOtro("11","Otro", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P606E1", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P606E1", codigo, valor);
			}
		})
		;
		f.agregar("P606_E1",in606e1);
		
		txt606f = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);
		in606f = new DecimalFieldInput(txt606f);
		f.agregar("P606F",in606f);
		
		//txt606g = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);
		//in606g = new DecimalFieldInput(txt606g);
		//f.agregar("P606G",in606g);
		
		if (!(codigo.equals("09") || codigo.equals("11"))) {
		Cap600ABC c = EnahoUtil.validarCap600((CheckGroupOtherFieldInput)in606e, in606e1, in606f, f, "P606G");
		gridG = c.gridC;		 
		in606g= c.in600C;		
		} else {
			in606f.setSoloLectura(true);
			int alto =  ((CheckGroupOtherFieldInput)in606e).getView().getAltoCheckBox();		
			int ancho = 630;		
			gridC2 = new GridComponent2(getActivity(),2);
			
			LabelComponent lbl = new LabelComponent(getActivity()).text("Autoconsumo?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt606_1 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP606_1 = new DecimalFieldInput(txt606_1);
			f.agregar("P606G2", inP606_1);
			gridC2.addComponent(txt606_1);
			
			lbl = new LabelComponent(getActivity()).text("Autosuministro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt606_2 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP606_2 = new DecimalFieldInput(txt606_2);
			f.agregar("P606G3", inP606_2);
			gridC2.addComponent(txt606_2);
			
			lbl = new LabelComponent(getActivity()).text("Como parte de pago a un miembro del hogar?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt606_3 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP606_3 = new DecimalFieldInput(txt606_3);
			f.agregar("P606G4", inP606_3);
			gridC2.addComponent(txt606_3);
			
			lbl = new LabelComponent(getActivity()).text("Regalado o pagado por algún miembro de otro hogar?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt606_4 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP606_4 = new DecimalFieldInput(txt606_4);
			f.agregar("P606G5", inP606_4);
			gridC2.addComponent(txt606_4);
			
			lbl = new LabelComponent(getActivity()).text("Donado por alguna institución o programa social?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt606_5 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP606_5 = new DecimalFieldInput(txt606_5);
			f.agregar("P606G6", inP606_5);
			gridC2.addComponent(txt606_5);
			
			lbl = new LabelComponent(getActivity()).text("Otro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt606_6 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP606_6 = new DecimalFieldInput(txt606_6);
			f.agregar("P606G7", inP606_6);
			gridC2.addComponent(txt606_6);
			
			lbl = new LabelComponent(getActivity()).text("TOTAL");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt606_7 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP606_7 = new DecimalFieldInput(txt606_7)
			.addRestriccion(new Restriccion1() {
				@Override
				public String validar(String valor) throws Exception {
					if((StringUtil.StringtoBigDecimal(valor).compareTo(BigDecimal.ZERO)==0 && StringUtil.StringtoBigDecimal(in606f.getValor()).compareTo(BigDecimal.ZERO)==0 )) {
							return "Al menos debe ingresar un artículo con valor  mayor que cero";
						}
					return null;
				}
			});
			f.agregar("P606G", inP606_7);
			gridC2.addComponent(txt606_7);
			}
		f.setRequeridoInicial(true);
	}
	
	//public void onchange606e1(FieldComponent f) throws Exception {
	//	in606e1.onCambioValor();
	//}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		LinearLayout ly;
		if (codigo.equals("09") || codigo.equals("11") ) { 
			contenedor.addView(createQuestionSection(0,btnAgregar,tcOtros.getTableView()));
		}
		contenedor.addView(ly606e = createQuestionSection(R.string.p606e,cg606e));
		//if (!(codigo.equals("09") || codigo.equals("11"))) {
			contenedor.addView(ly=createQuestionSection(R.string.p606e1,in606e1.getComponente()));
			in606e1.setContenedor(new ContenedorGoneView(ly));
		//}
		contenedor.addView(ly=createQuestionSection(R.string.p606f,txt606f));
		in606f.setContenedor(new ContenedorGoneView(ly));
		if (codigo.equals("09") || codigo.equals("11")) {
			contenedor.addView(createQuestionSection(R.string.p606g,gridC2.component()));
		} else {		
			contenedor.addView(ly=createQuestionSection(R.string.p606g,gridG));
			in606g.setContenedor(new ContenedorGoneView(ly));
		}	
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		cod = codigo;
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		if (codigo.equals("09") || codigo.equals("11")) {
			cargarTabla(cod);
			registerForContextMenu(tcOtros.getListView());
		}
		Cap606DEntity e = enaho01Service.findCap606DEntity(hogar, codigo, getSubCodigo());
		UtilDNCE.entityToFormulario(e, f);
		
		replaceText(ly606e, Util.getListHashMap("$", getNombreItem().replace("¿","").replace("?","") ));
		fragmCap606 = (Cap606DFragment) this.getParent();
		cb606e_1.requestFocus();
//		if(in606e.isVacio()) {
//			in606e1.setRelevancia(false);
//			in606f.setRelevancia(false);
//		}
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.getParentActivity(),hogar)) {
			in606e1.setRelevanciaFija(false);
		}
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,ContextMenuInfo menuInfo) {
		
		fragmCap606 = (Cap606DFragment)this.getParent();		
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {		
			if (view.equals(tcOtros.getListView())) {
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				final Otros606d c = (Otros606d) info.targetView.getTag();
				MenuItem modify = menu.add("Modificar");
		        MenuItem delete = menu.add("Eliminar");
		        delete.setOnMenuItemClickListener(new OnMenuItemClickListener() {
	                  public boolean onMenuItemClick(MenuItem item) {	               	                      
		  					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), fragmCap606.getCuestionarioContext());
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
	  							enaho01Service.eliminar606DOtros(hogar, c.p606dn, c.p606dn1, "P606D-"+cod);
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
	                	  P606DOtroDialog d = new P606DOtroDialog(P606DDialog.this);
	  						d.setTitulo("Seleccione los datos de Otros");
	  						d.setCod(cod);
	  						d.setSubcod(c.p606dn1);
	  						d.setEditar(true);
	  						d.setProducto(c.descripcion);	  						
	  						FragmentManager fm = getFragmentManager();
	  						d.show(fm, "dialog");                      
                            return true;
	                  }
		        });		
		        
			}
		} catch(Exception e) {
			fragmCap606.getCuestionarioContext().manejarExcepcion(e);			
		}
	}
	
	public final void cargarTabla(String codigo) throws Exception {
		List<Otros606d> lista =  enaho01Service.findCap606DListOtros(hogar, "P606D-"+codigo,codigo, "00");
		opcion1=0.0;opcion2=0.0;opcion3=0.0;opcion4=0.0;opcion5=0.0;opcion6=0.0;opcion7=0.0;
		producto = "";
		int i=1;
		for (Otros606d item:lista) {
			if (!(item.p606f == null)) opcion1 = opcion1 + item.p606f.doubleValue();
			if (!(item.p606g2 == null)) opcion2 = opcion2 + Double.parseDouble(item.p606g2);
			if (!(item.p606g3 == null)) opcion3 = opcion3 + Double.parseDouble(item.p606g3);
			if (!(item.p606g4 == null)) opcion4 = opcion4 + Double.parseDouble(item.p606g4);
			if (!(item.p606g5 == null)) opcion5 = opcion5 + Double.parseDouble(item.p606g5);
			if (!(item.p606g6 == null)) opcion6 = opcion6 + Double.parseDouble(item.p606g6);
			if (!(item.p606g7 == null)) opcion7 = opcion7 + Double.parseDouble(item.p606g7);
			if (i==1) producto = item.descripcion; else producto = producto+" ,"+item.descripcion;i++; 
		}		 		 
		 if (opcion1 > 0) { cb606e_1.setChecked(true); in606e1.setRelevancia(true); }			 
		 	else { cb606e_1.setChecked(false); in606e1.setRelevancia(false); }
		 
		 in606f.setValor(String.valueOf(opcion1));
		 
		 if (opcion2 > 0) cb606e_2.setChecked(true);
			 else  cb606e_2.setChecked(false);			 
		 inP606_1.setValor(String.valueOf(opcion2));
		 
		 if (opcion3 > 0) cb606e_3.setChecked(true);
		 	else cb606e_3.setChecked(false);
		 inP606_2.setValor(String.valueOf(opcion3));
		 
		 if (opcion4 > 0) cb606e_4.setChecked(true);
			 else cb606e_4.setChecked(false);
		 inP606_3.setValor(String.valueOf(opcion4));
		 
		 if (opcion5 > 0) cb606e_5.setChecked(true);
		 	else cb606e_5.setChecked(false);
		 inP606_4.setValor(String.valueOf(opcion5));
		 
		 if (opcion6 > 0) cb606e_6.setChecked(true);
		 	else cb606e_6.setChecked(false);
		 inP606_5.setValor(String.valueOf(opcion6));
		 
		 if (opcion7 > 0) cb606e_7.setChecked(true); 
		 	else cb606e_7.setChecked(false);
		 inP606_6.setValor(String.valueOf(opcion7));
		 inP606_7.setValor(String.valueOf(opcion2 + opcion3 + opcion4 + opcion5 + opcion6 + opcion7));
		tcOtros.setData(lista, "descripcion","getP606f","getP606g2","getP606g3","getP606g4","getP606g5","getP606g6","getP606g7");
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
