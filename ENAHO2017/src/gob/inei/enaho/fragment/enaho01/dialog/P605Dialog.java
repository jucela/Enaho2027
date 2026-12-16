package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.GridComponent2;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho01.Cap600ABC;
import gob.inei.enaho.fragment.enaho01.Cap605Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap605Entity;
import gob.inei.enaho.model.entity.Otros605;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.math.BigDecimal;
import java.util.List;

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
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class P605Dialog
extends DialogFragmentComponentItem
{	
	Formulario f;
	Formulario f2;
	private Hogar hogar;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	LinearLayout ly605a;
	public CheckGroupOtherField cg605a;
	private TableComponentEnaho1 tcOtros;
	public ButtonComponent btnAgregar;	
	public CheckBoxField cb605a_1;
	public CheckBoxField cb605a_2;
	public CheckBoxField cb605a_3;
	public CheckBoxField cb605a_4;
	public CheckBoxField cb605a_5;
	public CheckBoxField cb605a_6;
	Input1 in605a;
	
	@FieldAnnotation(orderIndex=1)
	public DecimalField txt605b;
	Input1 in605b;
	
	//@FieldAnnotation(orderIndex=1)
	//public DecimalField txt605c;
	Input1 in605c;
			
	private GridComponent2 gridC;
	private GridComponent2 gridC2;
	
	public Double opcion1;
	public Double opcion2;
	public Double opcion3;
	public Double opcion4;
	public Double opcion5;
	
	public DecimalField txt605_1;
	Input1 inP605_1; 
	
	public DecimalField txt605_2;
	Input1 inP605_2;
	
	public DecimalField txt605_3;
	Input1 inP605_3;
	
	public DecimalField txt605_4;
	Input1 inP605_4;
	
	public DecimalField txt605_5;
	Input1 inP605_5;
	
	Cap605Fragment fragmCap605;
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
				reg.agregar("P605N", codigo);	
				reg.agregar("P605N1",getSubCodigo() );
				reg.agregar("P605", "1");				
				reg.agregar("COMPLETO", "1");				
				enaho01Service.guardarCap605(reg);
				enaho01Service.guardarOtrosHogar(hogar,"P605", codigo+getSubCodigo(), producto);
				if (codigo.equals("08")) fragmCap605.actualizarEspecifique();
			}
		});
		
		tcOtros = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(420, 900)
				.dataColumHeight(65).headerHeight(65).headerTextSize(15));
		
		tcOtros.addHeader(R.string.p605_otros_1, 1.6f);
		tcOtros.addHeader(R.string.p605_otros_2, 1f);
		tcOtros.addHeader(R.string.p605_otros_3, 1f);
		tcOtros.addHeader(R.string.p605_otros_4, 1f);
		tcOtros.addHeader(R.string.p605_otros_5, 1f);
		tcOtros.addHeader(R.string.p605_otros_6, 1f);
		
		
				
		cg605a = new CheckGroupOtherField(getActivity(), "0", altoComponente, 740);		 
		if (codigo.equals("08")) {
			in605a = new CheckGroupOtherFieldInput(cg605a)
			.agregar("1", "Pagado por algún miembro de este hogar?","P605A1")
			.agregar("2", "Regalado o pagado por algún miembro de otro hogar?","P605A2")
			.agregar("3", "No gastó?","P605A3")
			.agregar("4", "Incluido en el alquiler?","P605A4")
			.agregarOtro("5", "Otro?","P605A5", new Input1Listener() {			
				@Override
				public String onSetValor() throws Exception {
					return enaho01Service.findDescripcionOtrosHogarById(hogar, "P605A", codigo);
				}
				
				@Override
				public void onGuardar(String valor) throws Exception {
					enaho01Service.guardarOtrosHogar(hogar, "P605A", codigo, valor);				
				}
			})
			.agregarExclusivo("6", "NO SABE / NO RESPONDE?","P605A6")
			;
		} else {		
			in605a = new CheckGroupOtherFieldInput(cg605a)
			.agregar("1", "Pagado por algún miembro de este hogar?","P605A1")
			.agregar("2", "Regalado o pagado por algún miembro de otro hogar?","P605A2")
			//PREGUNTA: P605-A  ¿EL GASTO REALIZADO POR ESTE SERVICIO … FUE:) :
			.agregarExclusivo("3", "No gastó?","P605A3")
			.agregar("4", "Incluido en el alquiler?","P605A4")
			.agregarOtro("5", "Otro?","P605A5", new Input1Listener() {			
				@Override
				public String onSetValor() throws Exception {
					return enaho01Service.findDescripcionOtrosHogarById(hogar, "P605A", codigo);
				}
				
				@Override
				public void onGuardar(String valor) throws Exception {
					enaho01Service.guardarOtrosHogar(hogar, "P605A", codigo, valor);				
				}
			})	
			//PREGUNTA: P605-A  ¿EL GASTO REALIZADO POR ESTE SERVICIO … FUE:) :
			.agregarExclusivo("6", "NO SABE / NO RESPONDE?","P605A6")
			;
		}
		
		cb605a_1 = cg605a.getCheckBoxField("1");
		cb605a_2 = cg605a.getCheckBoxField("2");
		cb605a_3 = cg605a.getCheckBoxField("3");
		cb605a_4 = cg605a.getCheckBoxField("4");
		cb605a_5 = cg605a.getCheckBoxField("5");
		cb605a_6 = cg605a.getCheckBoxField("6");
		
		
		if (codigo.equals("08")) {
			cb605a_1.setEnabled(false);
			cb605a_2.setEnabled(false);
			cb605a_3.setEnabled(false);
			cb605a_4.setEnabled(false);
			cb605a_5.setEnabled(false);
			cb605a_6.setEnabled(false);			
		}		 
		
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setSize(180, altoComponente+10);
		btnAgregar.setText("Agregar Otro");
		btnAgregar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
					P605OtroDialog d = new P605OtroDialog(P605Dialog.this);
					d.setTitulo("Seleccione los datos de Otros");
					d.setCod(codigo);
					d.setEditar(false);
					d.setIndexOtros(indexOtros);
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
			}	
		});
		f.agregar(in605a);
				
		
		txt605b = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);
		in605b = new DecimalFieldInput(txt605b).setOmitible(true,Input.MISSING_7_1);
		f.agregar("P605B",in605b);
		
		//txt605c = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);
		//in605c = new DecimalFieldInput(txt605c);
		//f.agregar("P605C",in605c);
		
		
		
		
		if (!(codigo.equals("08"))) {
			Cap600ABC c = EnahoUtil.validarCap605((CheckGroupOtherFieldInput)in605a, null, in605b, f, "P605C",cb605a_1,cb605a_2,cb605a_4,cb605a_5);
			gridC = c.gridC;		 
			in605c= c.in600C;
			f.setRequeridoInicial(true);
		} else {
			in605b.setSoloLectura(true);
			int alto =  ((CheckGroupOtherFieldInput)in605a).getView().getAltoCheckBox();		
			int ancho = 630;		
			gridC2 = new GridComponent2(getActivity(),2);
			
			LabelComponent lbl = new LabelComponent(getActivity()).text("Regalado o pagado por algún miembro de otro hogar?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt605_1 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP605_1 = new DecimalFieldInput(txt605_1);
			f.agregar("P605C2", inP605_1);
			gridC2.addComponent(txt605_1);
			
			lbl = new LabelComponent(getActivity()).text("No gasto?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt605_2 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP605_2 = new DecimalFieldInput(txt605_2);
			f.agregar("P605C3", inP605_2);
			gridC2.addComponent(txt605_2);
			
			lbl = new LabelComponent(getActivity()).text("Incluido en el alquiler?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt605_3 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP605_3 = new DecimalFieldInput(txt605_3);
			f.agregar("P605C4", inP605_3);
			gridC2.addComponent(txt605_3);
			
			lbl = new LabelComponent(getActivity()).text("Otro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt605_4 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP605_4 = new DecimalFieldInput(txt605_4);
			f.agregar("P605C5", inP605_4);
			gridC2.addComponent(txt605_4);			
			
			lbl = new LabelComponent(getActivity()).text("TOTAL");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt605_5 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly();
			inP605_5 = new DecimalFieldInput(txt605_5)
			.addRestriccion(new Restriccion1() {
				@Override
				public String validar(String valor) throws Exception {
					if((StringUtil.StringtoBigDecimal(valor).compareTo(BigDecimal.ZERO)==0 && StringUtil.StringtoBigDecimal(in605b.getValor()).compareTo(BigDecimal.ZERO)==0 )) {
							return "Al menos debe ingresar un gasto con valor  mayor que cero";
						}
					return null;
				}
			});
			f.agregar("P605C", inP605_5);
			gridC2.addComponent(txt605_5);
		}
	
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {		
		LinearLayout ly;
		if (codigo.equals("08")) { 
			contenedor.addView(createQuestionSection(0,btnAgregar,tcOtros.getTableView()));
		}
		contenedor.addView(ly605a = createQuestionSection(R.string.p605a,cg605a));		
		contenedor.addView(ly=createQuestionSection(R.string.p605b,txt605b));
		in605b.setContenedor(new ContenedorGoneView(ly));
		
		if (codigo.equals("08")) {
			contenedor.addView(createQuestionSection(R.string.p605c,gridC2.component()));			
		} else {
			contenedor.addView(ly=createQuestionSection(R.string.p605c,gridC));
			in605c.setContenedor(new ContenedorGoneView(ly));
		}
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		cod = codigo;
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		if (codigo.equals("08")) {
			cargarTabla(cod);
			registerForContextMenu(tcOtros.getListView());
		}
		Cap605Entity e = enaho01Service.findCap605Entity(hogar, codigo, getSubCodigo());
		UtilDNCE.entityToFormulario(e, f);
		
		replaceText(ly605a, Util.getListHashMap("$", getNombreItem().replace("¿","").replace("?","") ));
		fragmCap605 = (Cap605Fragment) this.getParent();
		cb605a_1.requestFocus();
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,ContextMenuInfo menuInfo) {
		
		fragmCap605 = (Cap605Fragment)this.getParent();		
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {		
			if (view.equals(tcOtros.getListView())) {
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				final Otros605 c = (Otros605) info.targetView.getTag();
				MenuItem modify = menu.add("Modificar");
		        MenuItem delete = menu.add("Eliminar");
		        delete.setOnMenuItemClickListener(new OnMenuItemClickListener() {
	                  public boolean onMenuItemClick(MenuItem item) {	               	                      
		  					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), fragmCap605.getCuestionarioContext());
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
	  							enaho01Service.eliminar605Otros(hogar, c.p605n, c.p605n1, "P605-"+cod);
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
	                	  P605OtroDialog d = new P605OtroDialog(P605Dialog.this);
	  						d.setTitulo("Seleccione los datos de Otros");
	  						d.setCod(cod);
	  						d.setSubcod(c.p605n1);
	  						d.setEditar(true);
	  						d.setProducto(c.descripcion);	  						
	  						FragmentManager fm = getFragmentManager();
	  						d.show(fm, "dialog");                      
                            return true;
	                  }
		        });		
		        
			}
		} catch(Exception e) {
			fragmCap605.getCuestionarioContext().manejarExcepcion(e);			
		}
	}
	
	public final void cargarTabla(String codigo) throws Exception {
		List<Otros605> lista =  enaho01Service.findCap605ListOtros(hogar, "P605-"+codigo,codigo, "00");
		opcion1=0.0;opcion2=0.0;opcion3=0.0;opcion4=0.0;opcion5=0.0;
		producto = "";
		int i=1;
		for (Otros605 item:lista) {
			if (!(item.p605b == null)) opcion1 = opcion1 + item.p605b.doubleValue();
			if (!(item.p605c2 == null)) opcion2 = opcion2 + Double.parseDouble(item.p605c2);
			if (!(item.p605c3 == null)) opcion3 = opcion3 + Double.parseDouble(item.p605c3);
			if (!(item.p605c4 == null)) opcion4 = opcion4 + Double.parseDouble(item.p605c4);
			if (!(item.p605c5 == null)) opcion5 = opcion5 + Double.parseDouble(item.p605c5);
			if (i==1) producto = item.descripcion; else producto = producto+" ,"+item.descripcion;i++;			 
		}
		 if (opcion1 > 0)  cb605a_1.setChecked(true);			 
		 	else cb605a_1.setChecked(false);			 
		 in605b.setValor(String.valueOf(opcion1));
		 
		 if (opcion2 > 0) cb605a_2.setChecked(true);
			 else  cb605a_2.setChecked(false);			 
		 inP605_1.setValor(String.valueOf(opcion2));
		 
		 if (opcion3 > 0) cb605a_3.setChecked(true);
		 	else cb605a_3.setChecked(false);
		 inP605_2.setValor(String.valueOf(opcion3));
		 
		 if (opcion4 > 0) cb605a_4.setChecked(true);
			 else cb605a_4.setChecked(false);
		 inP605_3.setValor(String.valueOf(opcion4));
		 
		 if (opcion5 > 0) cb605a_5.setChecked(true);
		 	else cb605a_5.setChecked(false);
		 inP605_4.setValor(String.valueOf(opcion5));
		 inP605_5.setValor(String.valueOf(opcion2 + opcion3 + opcion4 + opcion5));		 
				
		tcOtros.setData(lista, "descripcion","getP605b","getP605c2","getP605c3","getP605c4","getP605c5");
	}


	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
		
	public Integer getIndexOtros() {
		return indexOtros;
	}

	public void setIndexOtros(Integer indexOtros) {
		this.indexOtros = indexOtros;
	}
}
