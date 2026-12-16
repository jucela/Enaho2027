package gob.inei.enaho.fragment.enaho04.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho04.Cap50Fragment_001;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_3;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Otros23A;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.util.List;

import util.StringUtil;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;

public class P50_001Dialog
extends DialogFragmentComponentItem
{	
	Formulario f;
	protected Cap200Entity miembro;
	private Hogar hogar;
	CAMPOENA04_CAP_1 cap1; 	
	String codigo;	
	
	private final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	
	
	protected GrupoInputImpl g23A;
	protected GridComponentEnaho grid23A;
	
	@FieldAnnotation(orderIndex=1)
	public SpinnerField spE23C; 
	protected SpinnerFieldInput inE23C;
	
	@FieldAnnotation(orderIndex=2)
	public IntegerField txtE23G;
	protected IntegerFieldInput inE23G;
	
	
	@FieldAnnotation(orderIndex=3)
	public IntegerField txtE23GG;
	protected IntegerFieldInput inE23GG;
	
	@FieldAnnotation(orderIndex=4)
	public ButtonComponent btnAceptar;
	
	public ButtonComponent boton;
	
	public int ancho_label = 180;
	Cap50Fragment_001 fragmCap50;		

	public boolean ventana;
	
	private TableComponentEnaho1 tcOtros;
	public ButtonComponent btnAgregar;
	public String cod;
	public String producto;
	public IntegerField txtP23A_1;
	//Input1 inP23A_1;
	public Integer opcion1;
	public Integer indexOtros;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {	
		btnAceptar = getBtnAceptar();
		this.codigo = codigo;
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("ACTIVID", cap1.activid);
				reg.agregar("E23N", codigo);
				reg.agregar("E23N1", getSubCodigo());
				reg.agregar("E23A", "1");
				reg.agregar("COMPLETO", "1");			
				enaho04Service.guardarCap30(reg);
				enaho04Service.guardarOtrosIngresos(cap1, "E23A", codigo+getSubCodigo(), producto);				
				fragmCap50.setLbltot(Integer.parseInt(codigo)-1, inE23GG.getValor());
				fragmCap50.sumaTotal();
				if (codigo.equals("15")) fragmCap50.actualizarEspecifique();
			}
		});
		/*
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
		
		f.agregar(in603a);
		
		spn603a1 = EnahoUtil.getSpinnerField(getActivity(), altoComponente);//.callback("onchange603a1");
		in603a1 = new SpinnerFieldInput(spn603a1, true)
		.agregar("","")
		.agregar("01","Ambulante")
		.agregar("02","Bodega (x menor)")
		.agregar("03","Bodega (x mayor)")
		.agregar("04","Ferreteria")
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
		
		gridC = EnahoUtil.validarCap600((CheckGroupOtherFieldInput)in603a, in603a1, in603b,	f, "P603C");
		*/
		
		tcOtros = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(420, 1200)
				.dataColumHeight(65).headerHeight(65).headerTextSize(15));
		
		tcOtros.addHeader(R.string.p23A_otros_1, 2f);
		tcOtros.addHeader(R.string.p23A_otros_2, 1f);

		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setSize(180, altoComponente+10);
		btnAgregar.setText("Agregar Otro");
		btnAgregar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
					P23AOtroDialog d = new P23AOtroDialog(P50_001Dialog.this);
					d.setTitulo("Seleccione los datos de Otros");
					d.setCod(codigo);
					d.setEditar(false);
					d.setMiembro(miembro);
					d.setCap1(cap1);
					d.setIndexOtros(indexOtros);
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
			}	
		});
		
		g23A = new GrupoInputImpl(null);
				
		OnCambioValor1Listener listener = new OnCambioValor1Listener() {			
			
			@Override
			public void onCambioValor(String valor) throws Exception {

					if(inE23G.getValor()!=null && !inE23G.isVacio() && inE23C.getValor() != null && !inE23C.isVacio()) {								
					
					double total = 0;	
				    int monto = Integer.parseInt(inE23G.getValor());				    
				    int ofre = Integer.parseInt(inE23C.getValor());				    
				  
				    total = Math.floor(monto * obtenerFactorFrecuencia(ofre)); 				    	
				   			    				   				    				    
				    String val = String.valueOf((int)total);
				    inE23GG.setValor(val);
				   
				    //inE14GG.requestFocus();
				    }
					if(inE23GG.getValor()!=null && !inE23GG.isVacio()) {
						// inE23GG.setValor(inE23GG.getValor());
					}
					else {
					    inE23GG.setValor("0");						
					}
			}
		};		
		
		txtE23G = EnahoUtil.getIntegerField(getActivity(), altoComponente+10);
		inE23G = (IntegerFieldInput) new IntegerFieldInput(txtE23G).setLongitudMaxima(6)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(!valor.isEmpty()) {
				int monto = StringUtil.StringtoInt(valor);
				inE23G.setValor(""+monto);
					if(monto<=0) {
						return "El monto debe ser mayor a 0";
					}
				}								
				return null;
			}
		})
		.setOnCambioTextoListener(listener)
		//.setOnCambioValorListener(listener)
		;
		
		f.agregar("E23G", inE23G);
		g23A.agregar(inE23G);
		
		spE23C= EnahoUtil.getSpinnerField(getActivity(), altoComponente,300);
		inE23C = new SpinnerFieldInput(spE23C);
		inE23C
		.agregar("1", "Mensual S/.")
		.agregar("2", "Bimestral S/.")
		.agregar("3", "Trimestral S/.")
		.agregar("4", "Semestral S/.")
		.agregar("5", "Anual S/.")
		.setOnCambioValorListener(listener);		
		f.agregar("E23C",inE23C);
		g23A.agregar(inE23C);

		txtE23GG = EnahoUtil.getIntegerField(getActivity(),altoComponente);
		
		if(this.codigo.equals("15")) 
			txtE23GG.setSize(altoComponente, 250);
	
		inE23GG = (IntegerFieldInput) new IntegerFieldInput(txtE23GG).setLongitudMaxima(6);
		
		inE23GG.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
								
				if(!valor.isEmpty()) {
				int monto = StringUtil.StringtoInt(valor);
				inE23GG.setValor(""+monto);
					if(monto<=0) {
						return "El monto debe ser mayor a 0";
					}
				}								
				return null;
			}
		});
		f.agregar("E23GG", inE23GG);
		g23A.agregar(inE23GG);
		
		
		boton = new ButtonComponent(getActivity());
		
		LayoutParams lp = new LayoutParams(Util.getTamañoEscalado(getActivity(), 60), Util.getTamañoEscalado(getActivity(), altoComponente, 0.3f));
		lp.leftMargin = 0;		
		lp.rightMargin = 0;
		lp.topMargin = 10;
		lp.bottomMargin = 10;
		lp.gravity = Gravity.CENTER;
		
		boton.setLayoutParams(lp);
		
		boton.setText("+");
		//boton.setSize(60, altoComponente);
		boton.setOnClickListener(new OnClickListener() {
		
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				
				abrirDialog();
									
			//	P20_001BDialog dia = new P20_001BDialog(AbstractP20Aialog.this);
			//	dia.show(manager, tag)
			}
		});
		
		
		
		grid23A = new GridComponentEnaho(this.getActivity(),2);
		grid23A.agregarLabelComponent(R.string.campoena04_cap_10e23A_frecuencia, altoComponente, ancho_label);
		grid23A.addComponent(spE23C);
		grid23A.agregarLabelComponent(R.string.campoena04_cap_10e23A_monto, altoComponente, ancho_label);
		grid23A.addComponent(txtE23G);
		grid23A.agregarLabelComponent(R.string.campoena04_cap_10e23A_mensual, altoComponente, ancho_label+20);
		if(this.codigo.equals("15")) {
			//LayoutParams params = new LayoutParams(300,altoComponente);
			LinearLayout ly = createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, txtE23GG,boton);
			//ly.setLayoutParams(params);
			/*grid23A.addComponent(txtE23GG);
			grid23A.addComponent(boton);*/
			grid23A.addComponent(ly);}
		else 
			grid23A.addComponent(txtE23GG);
		
		f.setRequeridoInicial(true);
		
		
		
	}
	
	/*
	public void onchange603a1(FieldComponent f) {
		try {
			in603a1.onCambioValor();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	*/
	
	public void abrirDialog() {
		if(!ventana) {
			estadoVentana();
		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDialog();
		//dialogo.setParent(AbstractCap700800Fragment.this);
		dialogo.setParent(this);		
		dialogo.setTitulo("Detalle");		
		dialogo.show(fm, "dialogTag");
		}
	}
	

	protected DialogFragmentComponentWithoutXML crearDialog() {		
		P50_001BDialog d = new P50_001BDialog(inE23GG);
		d.setParent(this);
	    return d;
	}
	
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		cod = codigo;
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro = ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();	
		cap1 = enaho04Service.findCap1Entity(miembro,miembro.activ);
		fragmCap50 = (Cap50Fragment_001)getParent();
		
		if(codigo.matches("[1-7]") || codigo.equals("15") || codigo.equals("16")){
		grid23A.getFila(0).setVisibility(View.GONE);
		inE23G.setRequerido(false);
		grid23A.getFila(1).setVisibility(View.GONE);
		inE23C.setRequerido(false);
		}
		else {
		grid23A.getFila(0).setVisibility(View.VISIBLE);
		inE23G.setRequerido(true);
		grid23A.getFila(1).setVisibility(View.VISIBLE);
		inE23C.setRequerido(true);
		}
		
		CAMPOENA04_CAP_3 e = enaho04Service.findCap3Entities(miembro,miembro.activ, codigo);
		UtilDNCE.entityToFormulario(e, f);
		
		if (codigo.equals("15")) { 
			cargarTabla(cod);
			registerForContextMenu(tcOtros.getListView());
			inE23GG.setSoloLectura(true);
			boton.setEnabled(false);
		}		
		fragmCap50 = (Cap50Fragment_001) this.getParent();
	
	/*	replaceText(ly603a, Util.getListHashMap("$", getItem().replace("¿","").replace("?","") ));
		cb603a_1.requestFocus();
		*/
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,ContextMenuInfo menuInfo) {
		
		fragmCap50 = (Cap50Fragment_001) this.getParent();		
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {		
			if (view.equals(tcOtros.getListView())) {
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				final Otros23A c = (Otros23A) info.targetView.getTag();
				MenuItem modify = menu.add("Modificar");
		        MenuItem delete = menu.add("Eliminar");
		        delete.setOnMenuItemClickListener(new OnMenuItemClickListener() {
	                  public boolean onMenuItemClick(MenuItem item) {	               	                      
		  					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), fragmCap50.getCuestionarioContext());
		  					d.setTitle("Desea eliminar el gasto: "+c.descripcion);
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
	  							enaho04Service.eliminar23AOtros(hogar, c.e23n, c.e23n1,"E23A-"+cod, miembro.p201, cap1.activid);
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
	                	  P23AOtroDialog d = new P23AOtroDialog(P50_001Dialog.this);
	  						d.setTitulo("Seleccione los datos de Otros");
	  						d.setCod(cod);
	  						d.setSubcod(c.e23n1);
	  						d.setEditar(true);
	  						d.setProducto(c.descripcion);
	  						d.setMiembro(miembro);
	  						d.setCap1(cap1);
	  						FragmentManager fm = getFragmentManager();
	  						d.show(fm, "dialog");                      
                            return true;
	                  }
		        });		
		        
			}
		} catch(Exception e) {
			fragmCap50.getCuestionarioContext().manejarExcepcion(e);			
		}
	}
	
	public final void cargarTabla(String codigo) throws Exception {
		List<Otros23A> lista =  enaho04Service.findCap3ListOtros(hogar, "E23A-"+codigo, codigo,"00", miembro.p201, cap1.activid);		
		opcion1=0;
		producto = "";
		int i=1;
		for (Otros23A item:lista) {
			if (!(item.e23gg == null)) opcion1 = opcion1 + Integer.valueOf(item.e23gg);
			if (i==1) producto = item.descripcion; else producto = producto+" ,"+item.descripcion;i++;
		}		 			 
		inE23GG.setValor(String.valueOf(opcion1));		 
		tcOtros.setData(lista, "descripcion","e23gg");
	}


	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}
	

	@Override
	protected void addComponents(LinearLayout contenedor, String codigo)
			throws Exception {
		// TODO Auto-generated	method stub
		if (codigo.equals("15")) { 
			contenedor.addView(createQuestionSection(0,btnAgregar,tcOtros.getTableView()));
		}
		contenedor.addView(createQuestionSection(0, grid23A.component()));
		
	}
	
	public double obtenerFactorFrecuencia(int frecuencia) {
		double val=0;
		switch(frecuencia) {
		case 1:
			val = 1;
			break;
		case 2:
			val = 0.5;
			break;
		case 3:
			val = 0.3333334;
			break;
		case 4:
			val = 0.1666667;
			break;	
		case 5:
			val = 0.0833334;
			break;	
		}		
		return val;	
	}
	
	public void estadoVentana() {
		ventana = !ventana;		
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
