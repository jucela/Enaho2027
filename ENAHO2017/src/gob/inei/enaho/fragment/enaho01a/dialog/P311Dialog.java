package gob.inei.enaho.fragment.enaho01a.dialog;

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
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.GridComponent2;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01.Cap600ABC;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Otros311;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.CheckBoxInput;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInput;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;

public class P311Dialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private CAMPOENA01A_CAP_300A cap;
	private Cap200Entity miembro;
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	

	LinearLayout ly311a;
	private Hogar hogar;
	public CheckGroupOtherField cg311a;
	CheckGroupOtherFieldInput in311a;
	
	private TableComponentEnaho1 tcOtros;
	public ButtonComponent btnAgregar;
	public CheckBoxField cb311a_1;
	public CheckBoxField cb311a_2;
	public CheckBoxField cb311a_3;
	public CheckBoxField cb311a_4;
	public CheckBoxField cb311a_5;
	public CheckBoxField cb311a_6;
	public CheckBoxField cb311a_7;
	public CheckBoxField cb311a_8;
	
	LinearLayout ly311b;
	@FieldAnnotation(orderIndex=1)
	public IntegerField txt311B;
	Input1 in311B;

	LinearLayout ly311c;
	@FieldAnnotation(orderIndex=2)
	public SpinnerField spn311C;
	SpinnerFieldInput in311C;
	
	LinearLayout ly311d;
	@FieldAnnotation(orderIndex=3)
	public IntegerField txt311D;
	Input1 in311D_;
	
	Input1 in311D;	
	private GridComponent2 gridC;
	GrupoInput g311d;
	
	LinearLayout ly311e;
	@FieldAnnotation(orderIndex=4)
	public IntegerField txt311E;
	Input1 in311E;
	
	private GridComponent2 gridC2;
	public Integer opcion1;
	public Integer opcion2;
	public Integer opcion3;
	public Integer opcion4;
	public Integer opcion5;
	public Integer opcion6;
	public Integer opcion7;
	
	public IntegerField txt311_1;
	Input1 inP311_1; 
	
	public IntegerField txt311_2;
	Input1 inP311_2;
	
	public IntegerField txt311_3;
	Input1 inP311_3;
	
	public IntegerField txt311_4;
	Input1 inP311_4;
	
	public IntegerField txt311_5;
	Input1 inP311_5;
	
	public IntegerField txt311_6;
	Input1 inP311_6;
	
	public IntegerField txt311_7;
	Input1 inP311_7;

	
	Enaho01AFragment fragmCap311;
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
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);			
				reg.agregar("P311N", codigo);
				reg.agregar("P311N1", getSubCodigo());
				reg.agregar("P311", "1");			
				reg.agregar("COMPLETO", "1");				
				enaho01AService.guardarCap311(reg);
				//enaho01Service.guardarOtrosHogar(hogar,"P311", codigo+getSubCodigo()+miembro.p201, producto);
				enaho01AService.guardarOtrosPersona(miembro, "P311A", codigo+getSubCodigo(),producto);
				if (codigo.equals("7")) fragmCap311.actualizarEspecifique();
			}
		});
		
		cg311a = new CheckGroupOtherField(getActivity(), "0", altoComponente, 600);		 
		in311a = new CheckGroupOtherFieldInput(cg311a);
		in311a
		.agregar("1", "Comprado?","P311A1")
		.agregar("2", "Autoconsumo?","P311A2")
		.agregar("3", "Autosuministro?","P311A3")
		.agregar("4", "Pago en especie?","P311A4")
		.agregar("5", "Otros hogares?","P311A5")
		.agregar("6", "Programa social?","P311A6")
		.agregarOtro("7", "Otro?","P311A7", new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P311A7", codigo);//antes P311A, cambiado desde 1.5
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P311A7", codigo, valor);//antes P311A, cambiado desde 1.5	
			}
		})
		.agregarExclusivo("8", "NO SABE / NO RESPONDE?",null)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if (!(codigo.equals("7"))) {
				//String c311a = valor;
				//boolean r = c311a.contains("1");
				if(!valor.isEmpty()) {
				
				if (valor.contains("1")) {
					in311B.setRelevancia(true);
					in311C.setRelevancia(true);				
				} else {
					in311B.setRelevancia(false);
					in311C.setRelevancia(false);
				}
				
				/*if ((valor.contains("2")) || (valor.contains("3")) || (valor.contains("4")) || (valor.contains("5")) 
						|| (valor.contains("6")) || (valor.contains("7"))) 
				{
					//in311D_.setRelevancia(true);
				}*/ //else in311D_.setRelevancia(false);
				
				}
				//in311D_.setRelevancia(!r);
				}
			}
		})
		.setEtiquetaCorta("P311A")
		;
		
		tcOtros = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(420, 1000)
				.dataColumHeight(65).headerHeight(75).headerTextSize(14));
		
		tcOtros.addHeader(R.string.p414_otros_1, 1.9f);
		tcOtros.addHeader(R.string.p300_otros_2, 1f);
		tcOtros.addHeader(R.string.p300_otros_3, 0.8f);
		tcOtros.addHeader(R.string.p300_otros_4, 0.8f);
		tcOtros.addHeader(R.string.p300_otros_5, 0.8f);
		tcOtros.addHeader(R.string.p300_otros_6, 1f);
		tcOtros.addHeader(R.string.p300_otros_7, 0.8f);
		tcOtros.addHeader(R.string.p300_otros_8, 0.8f);
		
		cb311a_1 = cg311a.getCheckBoxField("1");
		cb311a_2 = cg311a.getCheckBoxField("2");
		cb311a_3 = cg311a.getCheckBoxField("3");
		cb311a_4 = cg311a.getCheckBoxField("4");
		cb311a_5 = cg311a.getCheckBoxField("5");
		cb311a_6 = cg311a.getCheckBoxField("6");
		cb311a_7 = cg311a.getCheckBoxField("7");
		cb311a_8 = cg311a.getCheckBoxField("8");
		
		if (codigo.equals("7")) {			
			cb311a_1.setEnabled(false);
			cb311a_2.setEnabled(false);
			cb311a_3.setEnabled(false);
			cb311a_4.setEnabled(false);
			cb311a_5.setEnabled(false);
			cb311a_6.setEnabled(false);
			cb311a_7.setEnabled(false);
			cb311a_8.setEnabled(false);
		}
		
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setSize(180, altoComponente+10);
		btnAgregar.setText("Agregar Otro");
		btnAgregar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
					P311OtroDialog d = new P311OtroDialog(P311Dialog.this);
					d.setTitulo("Seleccione los datos de Otros");
					d.setCod(codigo);
					d.setEditar(false);
					d.setMiembro(miembro);
					d.setIndexOtros(indexOtros);
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
			}	
		});
		
		in311a.getUltimoCheckBoxInput().getView().setVisibility(View.GONE);
		
		
		f.agregar(in311a);	
				
		txt311B = new IntegerField(getActivity()).size(altoComponente, 200);
		in311B = new IntegerFieldInput(txt311B)
		.setLongitudMaxima(6)
		.setOmitible(true,Input.MISSING_6)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (!(codigo.equals("7"))) {
				int v = Integer.parseInt(valor);
				if(!(v>0))
					return "Debe ingresar una cantidad mayor que cero";
				if(valor.length()>5)
					return "Sólo se permiten números de 5 cifras";
				}
				return null;
			}
		})
		;
		f.agregar("P311B",in311B);
		
		spn311C = new SpinnerField(getActivity()).size(altoComponente+20, 600);
		in311C = new SpinnerFieldInput(spn311C,true)
		.agregar("01", "Ambulante")
		.agregar("02", "Librería")
		.agregar("03", "Centro de estudios")
		.agregar("04", "Feria")
		.agregar("05", "Puesto de mercado")
		.agregar("06", "Bazar")
		.agregar("07", "Bodega, tienda, etc.")
		.agregar("08", "Tienda especializada al por mayor")
		.agregar("09", "Tienda especializada al por menor")
		.agregarOtro("10", "Otro", new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P311C", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P311C", codigo, valor);				
			}
		})
		;
		f.agregar("P311C",in311C);
		
		/*txt311D = new IntegerField(getActivity()).size(altoComponente, 200);
		in311D_ = new IntegerFieldInput(txt311D)
		.setLongitudMaxima(6)
		.setOmitible(true,Input.MISSING_6)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int v = Integer.parseInt(valor);
				if(!(v>0))
					return "Debe ingresar una cantidad mayor que cero";
				if(valor.length()>5)
					return "Sólo se permiten números de 5 cifras";
				return null;
			}
		})
		;*/
		////f.agregar("P311D",in311D_);
		
				
		txt311E = new IntegerField(getActivity()).size(altoComponente, 200);
		in311E = new IntegerFieldInput(txt311E)
		.setOmitible(true,Input.MISSING_4)
		.setLongitudMaxima(4)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int v = Integer.parseInt(valor);
				if(!(v>0))
					return "Debe ingresar una cantidad mayor que cero";
				if(codigo.matches("[1234]") && valor.length()>2)
					return "Sólo puede ingresar un número de 2 cifras";
				if(codigo.matches("[56]") && valor.length()>1)
					return "Sólo puede ingresar un número de 1 cifra";
				if(codigo.equals("7") && valor.length()>3)
					return "Sólo puede ingresar un número de 3 cifras";
				return null;
			}
		})
		;
		f.agregar("P311E",in311E);
		
		if (!(codigo.equals("7") )) {
//			if (codigo.equals("8") ) {
//				gridC = new GridComponent2(getActivity(), 2);
//			} else {
				Cap600ABC c = EnahoUtil.validarCap311((CheckGroupOtherFieldInput)in311a, in311C, in311B, f, "P311D"); //in603a
				gridC = c.gridC;
				in311D= c.in600C;
//			}
		} else {
			
			in311B.setSoloLectura(true);
			int alto =  ((CheckGroupOtherFieldInput)in311a).getView().getAltoCheckBox();		
			int ancho = 630;		
			gridC2 = new GridComponent2(getActivity(),2);
			
			
			
			LabelComponent lbl = new LabelComponent(getActivity()).text("Autoconsumo?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);
			txt311_1 = EnahoUtil.getIntegerField(getActivity(), alto).maxLength(7).readOnly();			
			inP311_1 = new IntegerFieldInput(txt311_1);
			f.agregar("P311D2", inP311_1);
			gridC2.addComponent(txt311_1);
			
			lbl = new LabelComponent(getActivity()).text("Autosuministro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt311_2 = EnahoUtil.getIntegerField(getActivity(), alto).maxLength(7).readOnly();
			inP311_2 = new IntegerFieldInput(txt311_2);
			f.agregar("P311D3", inP311_2);
			gridC2.addComponent(txt311_2);
			
			lbl = new LabelComponent(getActivity()).text("Pago en especie?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt311_3 = EnahoUtil.getIntegerField(getActivity(), alto).maxLength(7).readOnly();
			inP311_3 = new IntegerFieldInput(txt311_3);
			f.agregar("P311D4", inP311_3);
			gridC2.addComponent(txt311_3);
			
			lbl = new LabelComponent(getActivity()).text("Otros hogares?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt311_4 = EnahoUtil.getIntegerField(getActivity(), alto).maxLength(7).readOnly();
			inP311_4 = new IntegerFieldInput(txt311_4);
			f.agregar("P311D5", inP311_4);
			gridC2.addComponent(txt311_4);
			
			lbl = new LabelComponent(getActivity()).text("Programa social?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt311_5 = EnahoUtil.getIntegerField(getActivity(), alto).maxLength(7).readOnly();
			inP311_5 = new IntegerFieldInput(txt311_5);
			f.agregar("P311D6", inP311_5);
			gridC2.addComponent(txt311_5);
			
			lbl = new LabelComponent(getActivity()).text("Otro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt311_6 = EnahoUtil.getIntegerField(getActivity(), alto).maxLength(7).readOnly();
			inP311_6 = new IntegerFieldInput(txt311_6);
			f.agregar("P311D7", inP311_6);
			gridC2.addComponent(txt311_6);
			
			lbl = new LabelComponent(getActivity()).text("TOTAL");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt311_7 = EnahoUtil.getIntegerField(getActivity(), alto).maxLength(7).readOnly();
			inP311_7 = new IntegerFieldInput(txt311_7)
			.addRestriccion(new Restriccion1() {
				@Override
				public String validar(String valor) throws Exception {
					 
					if(Integer.valueOf(valor)==0 && Integer.valueOf(in311B.getValor())==0 ) {
							return "Al menos debe ingresar un gasto con valor mayor que cero";
						}
					return null;
				}
			});
			f.agregar("P311D", inP311_7);
			gridC2.addComponent(txt311_7);
		}
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		if (codigo.equals("7")) { 
			contenedor.addView(createQuestionSection(0,btnAgregar,tcOtros.getTableView()));
		}
		contenedor.addView(ly311a = createQuestionSection(R.string.campoena01a_cap_300p311a,cg311a));
		in311a.setContenedor(new ContenedorGoneView(ly311a));
		contenedor.addView(ly311b = createQuestionSection(R.string.campoena01a_cap_300p311b,txt311B));
		in311B.setContenedor(new ContenedorGoneView(ly311b));
		//if (!(codigo.equals("7"))) {
			contenedor.addView(ly311c = createQuestionSection(R.string.campoena01a_cap_300p311c,in311C.getComponente()));
			in311C.setContenedor(new ContenedorGoneView(ly311c));
		//}
		//contenedor.addView(ly311d = createQuestionSection(R.string.campoena01a_cap_300p311d,txt311D));
		if (codigo.equals("7")) { 
			contenedor.addView(createQuestionSection(R.string.campoena01a_cap_300p311d,gridC2.component()));
		} else {
//			if (codigo.equals("8")) {
//				
//			} else {
				contenedor.addView(ly311d = createQuestionSection(R.string.campoena01a_cap_300p311d,gridC));
				in311D.setContenedor(new ContenedorGoneView(ly311d));
//			}
		}		
		//in311D_.setContenedor(new ContenedorGoneView(ly311d));
		contenedor.addView(ly311e = createQuestionSection(R.string.campoena01a_cap_300p311e,txt311E));
		in311E.setContenedor(new ContenedorGoneView(ly311e));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		cod = codigo;
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro = ((Enaho01AFragment) this.getParent()).getMiembro();
		//ver porque no se cargan los datos al formulario
		
		cap = enaho01AService.findCap311(miembro,codigo,getSubCodigo());
		
		UtilDNCE.entityToFormulario(cap, f);

		replaceText(ly311a, Util.getListHashMap("$", getNombreItem().replace("¿","").replace("?","") ));
		replaceText(ly311b, Util.getListHashMap("$", getNombreItem().replace("¿","").replace("?","") ));
		replaceText(ly311c, Util.getListHashMap("$", getNombreItem().replace("¿","").replace("?","") ));
				
		if(codigo.equals("5") || codigo.equals("6")) {
			in311C.setRelevanciaFija(false);
		}
		
		if(codigo.equals("8") || codigo.equals("9")) {
			in311a.iterarButtons(new Command1<CheckBoxInput>() {				
				@Override
				public void execute(CheckBoxInput obj) throws Exception {
					String c = obj.getValorTag();
					if(!c.equals("6"))
						obj.setRelevanciaFija(false);
				}
			});
			in311B.setRelevanciaFija(false);
			in311C.setRelevanciaFija(false);
			in311E.setRelevanciaFija(false);
			//g311d.setRelevanciaFija(false);
			
		}
		
		if (codigo.equals("7")) { 
			cargarTabla(cod);
			registerForContextMenu(tcOtros.getListView());
		}
		
		fragmCap311 = (Enaho01AFragment) this.getParent();
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			in311C.setRelevanciaFija(false);
		}
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,ContextMenuInfo menuInfo) {
		
		fragmCap311 = (Enaho01AFragment)this.getParent();		
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {		
			if (view.equals(tcOtros.getListView())) {
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				final Otros311 c = (Otros311) info.targetView.getTag();
				MenuItem modify = menu.add("Modificar");
		        MenuItem delete = menu.add("Eliminar");
		        delete.setOnMenuItemClickListener(new OnMenuItemClickListener() {
	                  public boolean onMenuItemClick(MenuItem item) {	               	                      
		  					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), fragmCap311.getCuestionarioContext());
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
	  							enaho01AService.eliminar311Otros(hogar, c.p311n, c.p311n1, "P311A-"+cod,miembro.p201);						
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
	                	  P311OtroDialog d = new P311OtroDialog(P311Dialog.this);
	  						d.setTitulo("Seleccione los datos de Otros");
	  						d.setCod(cod);
	  						d.setSubcod(c.p311n1);
	  						d.setEditar(true);
	  						d.setProducto(c.descripcion);
	  						d.setMiembro(miembro);
	  						FragmentManager fm = getFragmentManager();
	  						d.show(fm, "dialog");                      
                            return true;
	                  }
		        });		
		        
			}
		} catch(Exception e) {
			fragmCap311.getCuestionarioContext().manejarExcepcion(e);			
		}
	}
	
	public final void cargarTabla(String codigo) throws Exception {
		List<Otros311> lista = enaho01AService.findCap311ListOtros(hogar, "P311A-"+codigo,codigo, "00",miembro.p201);
		opcion1=0;opcion2=0;opcion3=0;opcion4=0;opcion5=0;opcion6=0;opcion7=0;
		producto = "";
		int i=1;
		for (Otros311 item:lista) {
			if (!(item.p311b == null)) opcion1 = opcion1 + item.p311b.intValue();
			if (!(item.p311d2 == null)) opcion2 = opcion2 + Integer.valueOf(item.p311d2);
			if (!(item.p311d3 == null)) opcion3 = opcion3 + Integer.valueOf(item.p311d3);
			if (!(item.p311d4 == null)) opcion4 = opcion4 + Integer.valueOf(item.p311d4);
			if (!(item.p311d5 == null)) opcion5 = opcion5 + Integer.valueOf(item.p311d5);
			if (!(item.p311d6 == null)) opcion6 = opcion6 + Integer.valueOf(item.p311d6);
			if (!(item.p311d7 == null)) opcion7 = opcion7 + Integer.valueOf(item.p311d7);			
			if (i==1) producto = item.descripcion; else producto = producto+" ,"+item.descripcion;i++;
		}
		
		if (opcion1 > 0) {	cb311a_1.setChecked(true); in311C.setRelevancia(true); in311B.setRelevancia(true); }			 
	 	else { cb311a_1.setChecked(false);  in311C.setRelevancia(false); in311B.setRelevancia(false); } 	 // @Observacion (obs3 Yamile 26-01-2016(G).docx) 
		 in311B.setValor(String.valueOf(opcion1)); 
		 
		 if (opcion2 > 0) cb311a_2.setChecked(true);
			 else  cb311a_2.setChecked(false);			 
		 inP311_1.setValor(String.valueOf(opcion2));
		 
		 if (opcion3 > 0) cb311a_3.setChecked(true);
		 	else cb311a_3.setChecked(false);
		 inP311_2.setValor(String.valueOf(opcion3));
		 
		 if (opcion4 > 0) cb311a_4.setChecked(true);
			 else cb311a_4.setChecked(false);
		 inP311_3.setValor(String.valueOf(opcion4));
		 
		 if (opcion5 > 0) cb311a_5.setChecked(true);
		 	else cb311a_5.setChecked(false);
		 inP311_4.setValor(String.valueOf(opcion5));
		 
		 if (opcion6 > 0) cb311a_6.setChecked(true);
		 	else cb311a_6.setChecked(false);
		 inP311_5.setValor(String.valueOf(opcion6));
		 
		 if (opcion7 > 0) cb311a_7.setChecked(true); 
		 	else cb311a_7.setChecked(false);		 
		 inP311_6.setValor(String.valueOf(opcion7));
		 
		 inP311_7.setValor(String.valueOf(opcion2 + opcion3 + opcion4 + opcion5 + opcion6 + opcion7));
		 tcOtros.setData(lista, "descripcion","p311b","p311d2","p311d3","p311d4","p311d5","p311d6","p311d7");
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
