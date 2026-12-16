package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.GridComponent2;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01.Cap600ABC;
import gob.inei.enaho.fragment.enaho01a.Cap400Fragment_004_P413B;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Otros414;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.SegmentacionService;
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
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.support.v4.app.FragmentManager;
import android.util.Log;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class P414Dialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private Hogar hogar;
	private CAMPOENA01A_CAP_400A cap;
	private Cap200Entity miembro;
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();

	public CheckGroupOtherField cg415;
	Input1 in415;
	
	@FieldAnnotation(orderIndex=1)
	public DecimalField txt416;
	Input1 in416;
	
	@FieldAnnotation(orderIndex=2)
	public RadioGroupOtherField rg417;
	Input1 in417;
	
	@FieldAnnotation(orderIndex=3)
	public DecimalField txt418;
	Input1 in418_;
	
	Input1 in418;	
	private GridComponent2 gridC;	
	LinearLayout ly417;
	
	private TableComponentEnaho1 tcOtros;
	public ButtonComponent btnAgregar;
	public CheckBoxField cb414_1;
	public CheckBoxField cb414_2;
	public CheckBoxField cb414_3;
	public CheckBoxField cb414_4;
	public CheckBoxField cb414_5;
	public CheckBoxField cb414_6;
	public CheckBoxField cb414_7;
	public CheckBoxField cb414_8;
	public CheckBoxField cb414_9;
	public CheckBoxField cb414_10;
	public CheckBoxField cb414_11;
	
	private GridComponent2 gridC2;
	public Double opcion1;
	public Double opcion2;
	public Double opcion3;
	public Double opcion4;
	public Double opcion5;
	public Double opcion6;
	public Double opcion7;
	public Double opcion8;
	public Double opcion10;
	public Double opcion11;
	
	public DecimalField txt414_1;
	Input1 inP414_1; 
	
	public DecimalField txt414_2;
	Input1 inP414_2;
	
	public DecimalField txt414_3;
	Input1 inP414_3;
	
	public DecimalField txt414_4;
	Input1 inP414_4;
	
	public DecimalField txt414_5;
	Input1 inP414_5;
	
	public DecimalField txt414_6;
	Input1 inP414_6;
	
	public DecimalField txt414_7;
	Input1 inP414_7;
	
	public DecimalField txt414_8;
	Input1 inP414_8;
	
	public DecimalField txt414_10;
	Input1 inP414_10;
	
	public DecimalField txt414_11;
	Input1 inP414_11;

	
	Enaho01AFragment fragmCap414;
	public String cod;
	public String producto;
	public Integer indexOtros;
	
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	@Override
	protected void buildFields(final String codigo) throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		Conglomerado conglome = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo()); 
//		Integer mes = Integer.valueOf(conglome.getMes().getCodigo());
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("P414", "1");	
				reg.agregar("P414N", codigo);
				reg.agregar("P414N1", getSubCodigo());			
				reg.agregar("COMPLETO", "1");				
				enaho01AService.guardarCap414(reg);
				enaho01AService.guardarOtrosPersona(miembro, "P414A", codigo+getSubCodigo(),producto);
				if (codigo.equals("05") || codigo.equals("12")) fragmCap414.actualizarEspecifique();
				//if (codigo.equals("05") || codigo.equals("12")) fragmCap414.actualizarEspecifique(codigo, getSubCodigo());
			}
		});
		
		cg415 = new CheckGroupOtherField(getActivity(), "0", altoComponente+5,WRAP_CONTENT);
		
		//A partir de abril del 2018 debe aparecer así
		in415 = new CheckGroupOtherFieldInput(cg415)
		.setLongitudOpcion(2,"0")
		.agregar("1", R.string.campoena01a_cap_400p415_1,"P4151")
		.agregar("2", R.string.campoena01a_cap_400p415_2,"P4152")
		.agregar("3", R.string.campoena01a_cap_400p415_3,"P4153")
		.agregar("4", R.string.campoena01a_cap_400p415_4,"P4154")
		.agregar("5", R.string.campoena01a_cap_400p415_5,"P4155")
		.agregar("10", R.string.campoena01a_cap_400p415_10,"P41510")
		.agregar("6", R.string.campoena01a_cap_400p415_6,"P4156")
		.agregar("7", R.string.campoena01a_cap_400p415_7,"P4157")
		.agregar("11", R.string.campoena01a_cap_400p415_11,"P41511")
		.agregarOtro("8", R.string.campoena01a_cap_400p415_8,"P4158", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P415", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P415", codigo, valor);				
			}
		})
		.agregarExclusivo("9", R.string.campoena01a_cap_400p415_9,"P4159")
		.setEtiquetaCorta("P415")		
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				Log.d("p414", "p414: "+valor);
				if (!(codigo.equals("05") || codigo.equals("12"))) {
					if(valor.contains("9")) {
						in416.setRelevancia(false);
						in417.setRelevancia(false);
						//in418.setRelevancia(false);
					}
					else {
						String[] valores = StringUtil.splitPorLongitud(valor,2);
						if (StringUtil.contieneOR(valores,"01")) {
							in416.setRelevancia(true);
							in417.setRelevancia(true);
							//in418.setRelevancia(true);
						} else {
							in416.setRelevancia(false);
							in417.setRelevancia(false);
							//in418.setRelevancia(false);
						}
						
						/*
						if (valor.contains("2") || valor.contains("3") || valor.contains("4") || valor.contains("5") || valor.contains("6")
						|| valor.contains("7") || valor.contains("8")) {
							in418_.setRelevancia(true);
						} else in418_.setRelevancia(false);*/															
					}
				}
			}
		})
		;		
		f.agregar(in415);
		
		tcOtros = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(420, 900)
				.dataColumHeight(65).headerHeight(65).headerTextSize(15));
		
		tcOtros.addHeader(R.string.p414_otros_1, 0.8f);
		tcOtros.addHeader(R.string.p414_otros_2, 0.8f);
		tcOtros.addHeader(R.string.p414_otros_3, 0.8f);
		tcOtros.addHeader(R.string.p414_otros_4, 0.8f);
		tcOtros.addHeader(R.string.p414_otros_5, 0.8f);
		tcOtros.addHeader(R.string.p414_otros_6, 0.8f);		
		tcOtros.addHeader(R.string.p414_otros_10, 0.8f);
		tcOtros.addHeader(R.string.p414_otros_7, 0.8f);
		tcOtros.addHeader(R.string.p414_otros_8, 0.8f);
		tcOtros.addHeader(R.string.p414_otros_11, 0.8f);
		tcOtros.addHeader(R.string.p414_otros_9, 0.8f);
		
		cb414_1 = cg415.getCheckBoxField("1");
		cb414_2 = cg415.getCheckBoxField("2");
		cb414_3 = cg415.getCheckBoxField("3");
		cb414_4 = cg415.getCheckBoxField("4");
		cb414_5 = cg415.getCheckBoxField("5");
		cb414_6 = cg415.getCheckBoxField("6");
		cb414_7 = cg415.getCheckBoxField("7");
		cb414_8 = cg415.getCheckBoxField("8");
		cb414_9 = cg415.getCheckBoxField("9");
//		if (mes>3) {
			cb414_10 = cg415.getCheckBoxField("10");
			cb414_11 = cg415.getCheckBoxField("11");
//		}
		if (codigo.equals("05") || codigo.equals("12")) {			
			cb414_1.setEnabled(false);
			cb414_2.setEnabled(false);
			cb414_3.setEnabled(false);
			cb414_4.setEnabled(false);
			cb414_5.setEnabled(false);
			cb414_6.setEnabled(false);
			cb414_7.setEnabled(false);
			cb414_8.setEnabled(false);
			cb414_9.setEnabled(false);
//			if (mes>3) {
				cb414_10.setEnabled(false);
				cb414_11.setEnabled(false);
//			}
		}
		
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setSize(180, altoComponente+10);
		btnAgregar.setText("Agregar Otro");
		btnAgregar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
					P414OtroDialog d = new P414OtroDialog(P414Dialog.this);
					d.setTitulo("Seleccione los datos de Otros");
					d.setCod(codigo);
					d.setEditar(false);
					d.setMiembro(miembro);
					d.setIndexOtros(indexOtros);
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
			}	
		});	
		
		txt416 = new DecimalField(getActivity()).size(altoComponente, 200).numeric(8, 1);
		in416 = new DecimalFieldInput(txt416)
        .setOmitible(true, Input.MISSING_7_1)	
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if (!(codigo.equals("05") || codigo.equals("12"))) {
					if(!valor.equals("")) {
					double v = Double.parseDouble(valor);
					
	//					String a = in415.getValor();
					if(!(v>0))
						return "Debe ingresar una cantidad mayor que cero";
					}
				}
				return null;
				
			}
		})
		;
		f.agregar("P416",in416);
		
		rg417 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_400p417_1, R.string.campoena01a_cap_400p417_2, R.string.campoena01a_cap_400p417_3, R.string.campoena01a_cap_400p417_4, R.string.campoena01a_cap_400p417_5, R.string.campoena01a_cap_400p417_6, R.string.campoena01a_cap_400p417_7, R.string.campoena01a_cap_400p417_8, R.string.campoena01a_cap_400p417_9, R.string.campoena01a_cap_400p417_10, R.string.campoena01a_cap_400p417_11, R.string.campoena01a_cap_400p417_12, R.string.campoena01a_cap_400p417_13, R.string.campoena01a_cap_400p417_14).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		
		in417 = new RadioGroupOtherFieldInput(rg417)
		.agregarOtro("14", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P417", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P417", codigo, valor);				
			}
		})
		;		
		f.agregar("P417",in417);
		
		
/*
		txt418 = new DecimalField(getActivity()).size(altoComponente, 200).numeric(8, 1);
		in418_ = new DecimalFieldInput(txt418)
		.setOmitible(true, Input.MISSING_7_1)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				double v = Double.parseDouble(valor);
				if(!(v>0))
					return "Debe ingresar una cantidad mayor que cero";
				return null;
			}
		})
		;
		f.agregar("P418",in418_);
		f.setRequeridoInicial(true);*/
		
		if (!(codigo.equals("05") || codigo.equals("12"))) {
			Cap600ABC c = EnahoUtil.validarCap418((CheckGroupOtherFieldInput)in415, in416, in417, f, "P418"); //in603a
			gridC = c.gridC;
			in418= c.in600C;
		} else {
			in416.setSoloLectura(true);
			int alto =  ((CheckGroupOtherFieldInput)in415).getView().getAltoCheckBox();		
			int ancho = 630;		
			gridC2 = new GridComponent2(getActivity(),2);
			
			LabelComponent lbl = new LabelComponent(getActivity()).text("Autoconsumo?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt414_1 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly().size(altoComponente, 130);
			inP414_1 = new DecimalFieldInput(txt414_1);
			f.agregar("P4182", inP414_1);
			gridC2.addComponent(txt414_1);
			
			lbl = new LabelComponent(getActivity()).text("Autosuministro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt414_2 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly().size(altoComponente, 130);
			inP414_2 = new DecimalFieldInput(txt414_2);
			f.agregar("P4183", inP414_2);
			gridC2.addComponent(txt414_2);
			
			lbl = new LabelComponent(getActivity()).text("Regalado o pagado por algún miembro de otro hogar?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt414_3 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly().size(altoComponente, 130);
			inP414_3 = new DecimalFieldInput(txt414_3);
			f.agregar("P4184", inP414_3);
			gridC2.addComponent(txt414_3);
			
			lbl = new LabelComponent(getActivity()).text("Donado Programa Social (SIS)?");
//			if (mes <= 3) 
//			lbl.setText("Donado por alguna institución del estado o Programa Social (SIS)?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt414_4 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly().size(altoComponente, 130);
			inP414_4 = new DecimalFieldInput(txt414_4);
			f.agregar("P4185", inP414_4);
			gridC2.addComponent(txt414_4);
			
//			if (mes>3) {
				lbl = new LabelComponent(getActivity()).text("Donado por alguna institución del estado?");
				lbl.negrita();
				lbl.setSize(alto, ancho);
				gridC2.addComponent(lbl);		
				txt414_10 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly().size(altoComponente, 130);
				inP414_10 = new DecimalFieldInput(txt414_10);
				f.agregar("P41810", inP414_10);
				gridC2.addComponent(txt414_10);
//			}
			
			lbl = new LabelComponent(getActivity()).text("Donado por alguna institución privada?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt414_5 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly().size(altoComponente, 130);
			inP414_5 = new DecimalFieldInput(txt414_5);
			f.agregar("P4186", inP414_5);
			gridC2.addComponent(txt414_5);
			
			lbl = new LabelComponent(getActivity()).text("Fue cubierto por ESSALUD/FF.AA.?");
//			if (mes <= 3) 
//				lbl.setText("Fue cubierto por el Seguro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt414_6 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly().size(altoComponente, 130);
			inP414_6 = new DecimalFieldInput(txt414_6);
			f.agregar("P4187", inP414_6);
			gridC2.addComponent(txt414_6);
			
//			if (mes>3) {
				lbl = new LabelComponent(getActivity()).text("Fue cubierto por Seguro Privado?");
				lbl.negrita();
				lbl.setSize(alto, ancho);
				gridC2.addComponent(lbl);		
				txt414_11 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly().size(altoComponente, 130);
				inP414_11 = new DecimalFieldInput(txt414_11);
				f.agregar("P41811", inP414_11);
				gridC2.addComponent(txt414_11);
//			}
			
			lbl = new LabelComponent(getActivity()).text("Otro?");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt414_7 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly().size(altoComponente, 130);
			inP414_7 = new DecimalFieldInput(txt414_7);
			f.agregar("P4188", inP414_7);
			gridC2.addComponent(txt414_7);
			
			lbl = new LabelComponent(getActivity()).text("TOTAL");
			lbl.negrita();
			lbl.setSize(alto, ancho);
			gridC2.addComponent(lbl);		
			txt414_8 = EnahoUtil.getDecimalField(getActivity(), alto).numeric(7, 1).readOnly().size(altoComponente, 130);
			inP414_8 = new DecimalFieldInput(txt414_8)
			.addRestriccion(new Restriccion1() {
				@Override
				public String validar(String valor) throws Exception {
					if((StringUtil.StringtoBigDecimal(valor).compareTo(BigDecimal.ZERO)==0 && StringUtil.StringtoBigDecimal(in416.getValor()).compareTo(BigDecimal.ZERO)==0 )) {
							return "Al menos debe ingresar un gasto con valor  mayor que cero";
						}
					return null;
				}
			});
			f.agregar("P418", inP414_8);
			gridC2.addComponent(txt414_8);			
		}
		f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {		
		if (codigo.equals("05") || codigo.equals("12")) { 
			contenedor.addView(createQuestionSection(0,btnAgregar,tcOtros.getTableView()));
		}
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_400p415,createQuestionLabel(R.string.acepte_alternativas),cg415));
		LinearLayout ly416;
		contenedor.addView(ly416 = createQuestionSection(R.string.campoena01a_cap_400p416,txt416));
		in416.setContenedor(new ContenedorGoneView(ly416));
		//if (!(codigo.equals("05") || codigo.equals("12"))) {
			contenedor.addView(ly417 = createQuestionSection(R.string.campoena01a_cap_400p417,rg417));
			in417.setContenedor(new ContenedorGoneView(ly417));
		//}
		LinearLayout ly418;
		//contenedor.addView(ly418 = createQuestionSection(R.string.campoena01a_cap_400p418,txt418));
		
		if (codigo.equals("05") || codigo.equals("12")) { 
			contenedor.addView(createQuestionSection(R.string.campoena01a_cap_400p418,gridC2.component()));
		} else {
			contenedor.addView(ly418 = createQuestionSection(R.string.campoena01a_cap_400p418,gridC));
			in418.setContenedor(new ContenedorGoneView(ly418));
		}
		
		//in418_.setContenedor(new ContenedorGoneView(ly418));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		cod = codigo;
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro = ((Enaho01AFragment) this.getParent()).getMiembro();
		cap = enaho01AService.findCap414(miembro, codigo,getSubCodigo());
		UtilDNCE.entityToFormulario(cap, f);
		
		if(codigo.equals("01") || codigo.equals("03") || codigo.equals("04") || codigo.equals("05")
				 || codigo.equals("06") || codigo.equals("07") || codigo.equals("17") 
				 || codigo.equals("09") || codigo.equals("10")
				 || codigo.equals("14") || codigo.equals("15")
				) {
			in417.setRelevanciaFija(false);
		} 
		
		if (codigo.equals("05") || codigo.equals("12")) { 
			cargarTabla(cod);
			registerForContextMenu(tcOtros.getListView());
		} 
		replaceText(ly417, Util.getListHashMap("$",getNombreItem().replace("?", ""))); 
		
		fragmCap414 = (Enaho01AFragment) this.getParent();
			
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(),hogar)) {
			in417.setRelevanciaFija(false);
		}
				
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,ContextMenuInfo menuInfo) {
		
		fragmCap414 = (Enaho01AFragment)this.getParent();		
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {		
			if (view.equals(tcOtros.getListView())) {
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				final Otros414 c = (Otros414) info.targetView.getTag();
				MenuItem modify = menu.add("Modificar");
		        MenuItem delete = menu.add("Eliminar");
		        delete.setOnMenuItemClickListener(new OnMenuItemClickListener() {
	                  public boolean onMenuItemClick(MenuItem item) {	               	                      
		  					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), fragmCap414.getCuestionarioContext());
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
	  							enaho01AService.eliminar414Otros(hogar, c.p414n, c.p414n1, "P414A-"+cod,miembro.p201);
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
	                	  P414OtroDialog d = new P414OtroDialog(P414Dialog.this);
	  						d.setTitulo("Seleccione los datos de Otros");
	  						d.setCod(cod);
	  						d.setSubcod(c.p414n1);
	  						d.setEditar(true);
	  						d.setMiembro(miembro);
	  						d.setProducto(c.descripcion);
	  						FragmentManager fm = getFragmentManager();
	  						d.show(fm, "dialog");                      
                            return true;
	                  }
		        });		
		        
			}
		} catch(Exception e) {
			fragmCap414.getCuestionarioContext().manejarExcepcion(e);			
		}
	}
	
	public final void cargarTabla(String codigo) throws Exception {
		
		List<Otros414> lista =  enaho01AService.findCap414ListOtros(hogar, "P414A-"+codigo,codigo, "00",miembro.p201);		
		opcion1=0.0;opcion2=0.0;opcion3=0.0;opcion4=0.0;opcion5=0.0;opcion6=0.0;opcion7=0.0;opcion8=0.0;opcion10=0.0;opcion11=0.0;
		producto = "";
		
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		Conglomerado conglome = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo()); 
//		Integer mes = Integer.valueOf(conglome.getMes().getCodigo());
		
		Boolean omisionP416 = false;
		Boolean omisionP4182 = false;
		Boolean omisionP4183 = false;
		Boolean omisionP4184 = false;
		Boolean omisionP4185 = false;
		Boolean omisionP4186 = false;
		Boolean omisionP4187 = false;
		Boolean omisionP4188 = false;
		Boolean omisionP41810 = false;
		Boolean omisionP41811 = false;
		
		BigDecimal omision = new BigDecimal(999999.5);		
		int i=1;
		for (Otros414 item:lista) {
			if (!(item.p416 == null)) { 
				if (item.p416.compareTo(omision) < 0 ) opcion1 = opcion1 + item.p416.doubleValue();
				else omisionP416 = true;
			}
			if (!(item.p4182_dec == null)) {
				if (item.p4182_dec.compareTo(omision) < 0 ) opcion2 = opcion2 + item.p4182_dec.doubleValue();
				else omisionP4182 = true;
			}
			if (!(item.p4183_dec == null)) {
				if (item.p4183_dec.compareTo(omision) < 0 ) opcion3 = opcion3 + item.p4183_dec.doubleValue();
				else omisionP4183 = true;
			}
			if (!(item.p4184_dec == null)) {
				if (item.p4184_dec.compareTo(omision) < 0 ) opcion4 = opcion4 + item.p4184_dec.doubleValue();
				else omisionP4184 = true;
			}
			if (!(item.p4185_dec == null)) {
				if (item.p4185_dec.compareTo(omision) < 0 ) opcion5 = opcion5 + item.p4185_dec.doubleValue();
				else omisionP4185 = true;
			}
			if (!(item.p4186_dec == null)) {
				if (item.p4186_dec.compareTo(omision) < 0 ) opcion6 = opcion6 + item.p4186_dec.doubleValue();
				else omisionP4186 = true;
			}
			if (!(item.p4187_dec == null)) {
				if (item.p4187_dec.compareTo(omision) < 0 ) opcion7 = opcion7 + item.p4187_dec.doubleValue();
				else omisionP4187 = true;
			}			
			if (!(item.p4188_dec == null)) {
				if (item.p4188_dec.compareTo(omision) < 0 ) opcion8 = opcion8 + item.p4188_dec.doubleValue();
				else omisionP4188 = true;
			}
			
//			if (mes>3) {
				if (!(item.p41810_dec == null)) {
					if (item.p41810_dec.compareTo(omision) < 0 ) opcion10 = opcion10 + item.p41810_dec.doubleValue();
					else omisionP41810 = true;
				}
				if (!(item.p41811_dec == null)) {
					if (item.p41811_dec.compareTo(omision) < 0 ) opcion11 = opcion11 + item.p41811_dec.doubleValue();
					else omisionP41811 = true;
				}
//			}
			
			//if (!(item.p4182 == null)) opcion2 = opcion2 + Double.parseDouble(item.p4182);
			//if (!(item.p4183 == null)) opcion3 = opcion3 + Double.parseDouble(item.p4183);
			//if (!(item.p4184 == null)) opcion4 = opcion4 + Double.parseDouble(item.p4184);
			//if (!(item.p4185 == null)) opcion5 = opcion5 + Double.parseDouble(item.p4185);
			//if (!(item.p4186 == null)) opcion6 = opcion6 + Double.parseDouble(item.p4186);
			//if (!(item.p4187 == null)) opcion7 = opcion7 + Double.parseDouble(item.p4187);
			//if (!(item.p4188 == null)) opcion8 = opcion8 + Double.parseDouble(item.p4188);
			
			if (i==1) producto = item.descripcion; else producto = producto+" ,"+item.descripcion;i++;
		}
		
//		if (mes <= 3) {
//			if ((opcion2 + opcion3 + opcion4 + opcion5 + opcion6 + opcion7+ opcion8)<=0 
//					 && (omisionP416 || omisionP4182 || omisionP4183 || omisionP4184 || omisionP4185 || omisionP4186 || omisionP4187 || omisionP4188))
//					 inP414_8.setValor("999999.9");
//				 else inP414_8.setValor(String.valueOf(opcion2 + opcion3 + opcion4 + opcion5 + opcion6 + opcion7+ opcion8));
//		} else {
			if ((opcion2 + opcion3 + opcion4 + opcion5 + opcion6 + opcion7+ opcion8 + opcion10 + opcion11)<=0 
					 && (omisionP416 || omisionP4182 || omisionP4183 || omisionP4184 || omisionP4185 || omisionP4186 || omisionP4187 || omisionP4188 || omisionP41810 || omisionP41811))
					 inP414_8.setValor("999999.9");
				 else inP414_8.setValor(String.valueOf(opcion2 + opcion3 + opcion4 + opcion5 + opcion6 + opcion7+ opcion8+ opcion10+ opcion11));
//		}
		 if (opcion1 > 0) {	cb414_1.setChecked(true); in417.setRelevancia(true); in416.setRelevancia(true); }			 
		 	else { if (omisionP416)  {	
		 			cb414_1.setChecked(true); in417.setRelevancia(true); in416.setRelevancia(true);
		 			opcion1 = 999999.9;
		 			}
		 			else { cb414_1.setChecked(false);  in417.setRelevancia(false); in416.setRelevancia(false);} 
		 	} // @Observacion (obs3 Yamile 26-01-2016(G).docx)
		 in416.setValor(String.valueOf(opcion1));
		 
		 if (opcion2 > 0) cb414_2.setChecked(true);
			 else if (omisionP4182) { cb414_2.setChecked(true); opcion2 = 999999.9;}
			 else cb414_2.setChecked(false);
		 inP414_1.setValor(String.valueOf(opcion2));
		 
		 if (opcion3 > 0) cb414_3.setChecked(true);
			 else if (omisionP4183) { cb414_3.setChecked(true); opcion3 = 999999.9;}
			 else cb414_3.setChecked(false);
		 inP414_2.setValor(String.valueOf(opcion3));
		 
		 if (opcion4 > 0) cb414_4.setChecked(true);
		 	else if (omisionP4184) { cb414_4.setChecked(true); opcion4 = 999999.9;}
		 	else cb414_4.setChecked(false);
		 inP414_3.setValor(String.valueOf(opcion4));
		 
		 if (opcion5 > 0) cb414_5.setChecked(true);
			 else if (omisionP4185) { cb414_5.setChecked(true); opcion5 = 999999.9;}
			 else cb414_5.setChecked(false);
		 inP414_4.setValor(String.valueOf(opcion5));
		 
		 if (opcion6 > 0) cb414_6.setChecked(true);
			 else if (omisionP4186) { cb414_6.setChecked(true); opcion6 = 999999.9;}
			 else cb414_6.setChecked(false);
		 inP414_5.setValor(String.valueOf(opcion6));
		 
		 if (opcion7 > 0) cb414_7.setChecked(true);
			 else if (omisionP4187) { cb414_7.setChecked(true); opcion7 = 999999.9;}
			 else cb414_7.setChecked(false);
		 inP414_6.setValor(String.valueOf(opcion7));
		 
		 if (opcion8 > 0) cb414_8.setChecked(true); 
			 else if (omisionP4188) { cb414_8.setChecked(true); opcion8 = 999999.9;}
			 else cb414_8.setChecked(false);
		 inP414_7.setValor(String.valueOf(opcion8));
		 
//		 if (mes>3) {
			 if (opcion10 > 0) cb414_10.setChecked(true); 
				 else if (omisionP41810) { cb414_10.setChecked(true); opcion10 = 999999.9;}
				 else cb414_10.setChecked(false);
			 inP414_10.setValor(String.valueOf(opcion10));
			 
			 if (opcion11 > 0) cb414_11.setChecked(true); 
			 else if (omisionP41811) { cb414_11.setChecked(true); opcion11 = 999999.9;}
			 else cb414_11.setChecked(false);
			 inP414_11.setValor(String.valueOf(opcion11));
//		 }
		  		
		//tcOtros.setData(lista, "descripcion","getP416","getP4182","getP4183","getP4184","getP4185","getP4186","getP4187","getP4188");
//		if (mes <= 3) 
//			tcOtros.setData(lista, "descripcion","getP416","getP4182_dec","getP4183_dec","getP4184_dec","getP4185_dec","getP4186_dec","getP4187_dec","getP4188_dec");
//		else 
			tcOtros.setData(lista, "descripcion","getP416","getP4182_dec","getP4183_dec","getP4184_dec","getP4185_dec","getP41810_dec","getP4186_dec","getP4187_dec","getP41811_dec","getP4188_dec");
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
