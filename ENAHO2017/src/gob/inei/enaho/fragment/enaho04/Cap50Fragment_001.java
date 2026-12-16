package gob.inei.enaho.fragment.enaho04;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.GridFormComponent.Valor;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.GridFormComponentListener;
import gob.inei.dnce.listeners.GridFormComponentRestriccion;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValueEspecifique;
import gob.inei.dnce.util.OnItemSetValue;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho04Fragment;
import gob.inei.enaho.fragment.enaho04.dialog.P50_001Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_3;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import util.form.respuesta.RegistroImpl;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TableRow;

public class Cap50Fragment_001 
extends Enaho04Fragment {

	private static final String FRAGMENTO = "04_50_1";
	private RegistroImpl rlt;
	
	GridFormComponent gf23a;
	LinearLayout ly23a;
	public LabelComponent lblTitulo;
	
	public LabelComponent[] lbltot;
	public LabelComponent lbldescsubtot;
	public LabelComponent lblsubtot;
	public LabelComponent lbldesctot;
	public LabelComponent lbltotal;
	public int subtotal;
	public int total;
	CAMPOENA04_CAP_1 cap1;
	
	@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rg1; 
	@FieldAnnotation(orderIndex=2) 
	public RadioGroupOtherField rg2; 
	@FieldAnnotation(orderIndex=3) 
	public RadioGroupOtherField rg3; 
	@FieldAnnotation(orderIndex=4) 
	public RadioGroupOtherField rg4; 
	@FieldAnnotation(orderIndex=5) 
	public RadioGroupOtherField rg5; 
	@FieldAnnotation(orderIndex=6) 
	public RadioGroupOtherField rg6; 
	@FieldAnnotation(orderIndex=7) 
	public RadioGroupOtherField rg7; 
	@FieldAnnotation(orderIndex=8) 
	public RadioGroupOtherField rg8; 
	@FieldAnnotation(orderIndex=9) 
	public RadioGroupOtherField rg9; 
	@FieldAnnotation(orderIndex=10) 
	public RadioGroupOtherField rg10; 
	@FieldAnnotation(orderIndex=11) 
	public RadioGroupOtherField rg11; 
	@FieldAnnotation(orderIndex=12) 
	public RadioGroupOtherField rg12; 
	@FieldAnnotation(orderIndex=13) 
	public RadioGroupOtherField rg13; 
	@FieldAnnotation(orderIndex=14) 
	public RadioGroupOtherField rg14; 
	@FieldAnnotation(orderIndex=15) 
	public RadioGroupOtherField rg15; 
	@FieldAnnotation(orderIndex=16) 
	public RadioGroupOtherField rg16; 
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	//public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	public Hogar hogar;
	protected Cap200Entity miembro;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 50";
	}
	
	
	public void inciarLabel() {
		lbltot = new LabelComponent[16];
		for(int i=0; i<lbltot.length; i++) {
			lbltot[i] = new LabelComponent(getActivity());
			configuraLabel(lbltot[i]);				
		}		
	}
		
	
	@Override
	protected void buildFields() throws Exception {
		//Validacion: me quede en603_4
		//Cambiar Dialogs desde 604 hasta 611
		hogar = this.getActivityParent().getHogar();
		inciarLabel();
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena04_cap_50);
		
		//gf602.addComponent(crearLabelComponent("A. ¿Vaso de leche preparado?",ancho,2*altoComponente));

		gf23a = new GridFormComponent(this, altoComponente, 900, P50_001Dialog.class,false, 1);
		gf23a.setMostrarValorSiNo(true);
		gf23a.setMostrarSoloEtiqueta();
		gf23a.setAnchoRadioGroup(250);
		
		gf23a.addComponent(new LabelComponent(getActivity()).text("Descripción").colorFondo(R.color.gris) );
		gf23a.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.gris));
		gf23a.addComponent(new LabelComponent(getActivity()).text("Monto Mensual (S/.)").colorFondo(R.color.gris).size(altoComponente+15,150) );
		
		
		//gf23a.agregarTitulo("OTROS GASTOS");
		rg1=gf23a.agregar("1","01", "A) Envases y embalajes",new OpcionesGridForm().setBoton(crearBotonSondeo("23A", "A", "01")));
		gf23a.addComponent(lbltot[0]);
		rg2=gf23a.agregar("2","01", "B) Combustible (kerosene, gasolina, gas, carbón)",new OpcionesGridForm().setBoton(crearBotonSondeo("23A", "B", "01")));
		gf23a.addComponent(lbltot[1]);
		rg3=gf23a.agregar("3","01", "C) Electricidad");
		gf23a.addComponent(lbltot[2]);
		rg4=gf23a.agregar("4","01", "D) Agua");
		gf23a.addComponent(lbltot[3]);
		rg5=gf23a.agregar("5","01", "E) Teléfono");
		gf23a.addComponent(lbltot[4]);
		rg6=gf23a.agregar("6","01", "F) Internet");
		gf23a.addComponent(lbltot[5]);
		rg7=gf23a.agregar("7","01", "G) Gastos en alquiler del local");
		gf23a.addComponent(lbltot[6]);
		rg8=gf23a.agregar("8","01", "H) Mantenimiento",new OpcionesGridForm().setBoton(crearBotonSondeo("23A", "H", "01")));
		gf23a.addComponent(lbltot[7]);
		rg9=gf23a.agregar("9","01", "I) Reparaciones",new OpcionesGridForm().setBoton(crearBotonSondeo("23A", "I", "01")));
		gf23a.addComponent(lbltot[8]);
		rg10=gf23a.agregar("10","01", "J) Alquiler de maquinaria");
		gf23a.addComponent(lbltot[9]);
		rg11=gf23a.agregar("11","01", "K) Alquiler de almacén");	
		gf23a.addComponent(lbltot[10]);
		rg12=gf23a.agregar("12","01", "L) Transporte (pasajes y fletes)");
		gf23a.addComponent(lbltot[11]);
		rg13=gf23a.agregar("13","01", "M) Servicios profesionales");
		gf23a.addComponent(lbltot[12]);
		rg14=gf23a.agregar("14","01", "N) Gastos financieros, mantenimiento de cuenta (interés y moras)");
		gf23a.addComponent(lbltot[13]);
		gf23a.agregarEspecifiqueSoloLectura("15","00","O) Otros gastos (guardianía, limpieza, publicidad, capacitación de trabajadores, aportes a la seguridad social, etc.)");
		gf23a.addComponent(lbltot[14]);
/*rg1 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(1)).getChildAt(1)).getChildAt(0);
		
		rg2 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(2)).getChildAt(1)).getChildAt(0);
		rg3 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(3)).getChildAt(1)).getChildAt(0);
		rg4 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(4)).getChildAt(1)).getChildAt(0);
		rg5 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(5)).getChildAt(1)).getChildAt(0);
		rg6 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(6)).getChildAt(1)).getChildAt(0);
		rg7 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(7)).getChildAt(1)).getChildAt(0);
		rg8 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(8)).getChildAt(1)).getChildAt(0);
		rg9 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(9)).getChildAt(1)).getChildAt(0);
		rg10 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(10)).getChildAt(1)).getChildAt(0);
		rg11 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(11)).getChildAt(1)).getChildAt(0);
		rg12 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(12)).getChildAt(1)).getChildAt(0);
		rg13 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(13)).getChildAt(1)).getChildAt(0);
		rg14 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(14)).getChildAt(1)).getChildAt(0);*/
		
		lbldescsubtot = new LabelComponent(getActivity()).size(altoComponente,682);
		lbldescsubtot.alinearDerecha().negrita();
		lbldescsubtot.setBackgroundColor(getResources().getColor(R.color.celesteclarito));
		lbldescsubtot.setText("SUBTOTAL GASTO MENSUAL:          ");	
		
				
		lblsubtot = new LabelComponent(getActivity()).size(altoComponente, 108);
		lblsubtot.setBackgroundColor(getResources().getColor(R.color.amarillo));
		lblsubtot.alinearDerecha().negrita();

		gf23a.addComponent(3,1,createLy(LinearLayout.HORIZONTAL, Gravity.CENTER,lbldescsubtot,lblsubtot));
				
		gf23a.agregar("16","01","P) Impuestos (licencia municipal, Sisa y otros,etc., excluya IGV e ISC)");
		gf23a.addComponent(lbltot[15]);
		
		
		lbldesctot = new LabelComponent(getActivity()).size(altoComponente,682);
		lbldesctot.alinearDerecha().negrita();
		lbldesctot.setBackgroundColor(getResources().getColor(R.color.celesteclarito));
		lbldesctot.setText("TOTAL GASTO MENSUAL:          ");
		
		lbltotal = new LabelComponent(getActivity()).size(altoComponente, 108);	
		lbltotal.setBackgroundColor(getResources().getColor(R.color.amarillo));
		lbltotal.alinearDerecha().negrita();
		
		gf23a.addComponent(3,1,createLy(LinearLayout.HORIZONTAL, Gravity.CENTER,lbldesctot,lbltotal));
		
		gf23a.setRequerido(true);
		gf23a.setOmitible(true);
		gf23a.setRestriccionInmediata(new GridFormComponentRestriccion() {
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				// TODO Auto-generated method stub
				//Object s="";
				if(codigo.equals("1")) {
					if(valor.ordinal()==3)
						return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("2")) {
						if(valor.ordinal()==3)
							return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("3")) {
						if(valor.ordinal()==3)
							return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("4")) {
					if(valor.ordinal()==3)
						return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("5")) {
					if(valor.ordinal()==3)
						return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("6")) {
					if(valor.ordinal()==3)
						return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("7")) {
					if(valor.ordinal()==3)
						return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("8")) {
					if(valor.ordinal()==3)
						return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("9")) {
					if(valor.ordinal()==3)
						return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("10")) {
					if(valor.ordinal()==3)
						return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("11")) {
					if(valor.ordinal()==3)
						return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("12")) {
					if(valor.ordinal()==3)
						return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("13")) {
					if(valor.ordinal()==3)
						return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("14")) {
					if(valor.ordinal()==3)
						return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("15")) {
					if(valor.ordinal()==3)
						return "Debe de responder todas las preguntas"; }
				else if(codigo.equals("16")) {
					if(valor.ordinal()==3)
						return "Debe de responder todas las preguntas"; }
			
				return null;
			}
		});
		gf23a.setListener(new GridFormComponentListener() {
			
			@Override
			public void onTodosNo() throws Exception {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void onCambioValor(String codigo, String subcodigo, boolean si) throws Exception {
				// TODO Auto-generated method stub
				if(!si) {
				setLbltot(Integer.parseInt(codigo)-1, "");
				}
			}
		});
		
		gf23a.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public List<CAMPOENA04_CAP_3> onAntesGuardar() throws Exception {
				return enaho04Service.findCap3Entity(miembro,miembro.activ);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				Map<String, String> map = new HashMap<String, String>();
				map.put("ACTIVID", cap1.activid);
				hogarService.guardarLogTiempo(rlt,map);
			}
			
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {				
				if(item.isEspecifique()) {
					//enaho04Service.guardarOtrosIngresos(cap1, "E23A", item.getCodigo(), item.getEspecifique());
				}
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {	
				
					
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("ACTIVID", cap1.activid);
				reg.agregar("E23N", item.getCodigo());
				reg.agregar("E23N1",item.getSubCodigo() );
				reg.agregar("E23A", item.isRelevante() ? item.getRespuesta().getValor() : "2");
				reg.agregar("E23C", null);
				reg.agregar("E23G", null);
				reg.agregar("E23GG", null);
				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				if("00".equals(item.getSubCodigo()))
					enaho04Service.eliminar23AOtrosAll(hogar, item.getCodigo(), item.getSubCodigo(), "E23A-"+item.getCodigo(),"E23A",item.getCodigo()+item.getSubCodigo(),miembro.p201, cap1.activid);
			    enaho04Service.guardarCap30(reg);

			}
			
		});
		
		
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(lblTitulo)); 
		//contenedor.addView(EnahoUtil.getTituloCapitulo(getActivity(), R.string.c_otros));
		//contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.c603_tit));
		contenedor.addView(ly23a = createQuestionSection(R.string.campoena04_cap_10e23A, gf23a.component()));
		rg15 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(15)).getChildAt(1)).getChildAt(0);
		rg16 = (RadioGroupOtherField) ((LinearLayout)((TableRow)gf23a.getFila(17)).getChildAt(1)).getChildAt(0);
	
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		cap1 =  enaho04Service.findCap1Entity(miembro,miembro.activ);
		//hogar = this.getActivityParent().getHogar();
		 		
		gf23a.setValue(new OnItemSetValue(enaho04Service.findCap3Entity(miembro,miembro.activ)) {	
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				String codigo = it.getCodigo();
				cargarMontos(codigo);				
				return enaho04Service.findDescripcionOtrosIngresosById(cap1, "E23A", codigo+it.getSubCodigo());
			}
		});		
		rg1.requestFocus();
		sumaTotal();
	}
	
	public void cargarMontos(String codigo) {
		List<CAMPOENA04_CAP_3> lista = enaho04Service.findCap3Entity(miembro,miembro.activ);
		if(!lista.isEmpty()) {
			for(CAMPOENA04_CAP_3 cap3:lista) {
				if (cap3.e23n.equals("15")) {
					if (cap3.e23n1.equals("00")) setLbltot(Integer.parseInt(cap3.e23n)-1,cap3.e23gg );
				} else setLbltot(Integer.parseInt(cap3.e23n)-1,cap3.e23gg );	
			}	
		}
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return gf23a.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf23a.guardarSinValidar();
	}
	
	/*
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho04(miembro, "50", "1", this);
	}*/
	
	public void sumaSubtotal() {
		subtotal = 0;
		for(int i = 0; i<lbltot.length-1; i++) {
			String val = lbltot[i].getText().toString();
			if(val != null && !val.isEmpty()) {
				subtotal += Integer.parseInt(val);
			}
		}
		lblsubtot.text(""+subtotal);
	} 
	
	public void sumaTotal() {
		total = 0;
		sumaSubtotal();
		
		String val15 = lbltot[15].getText().toString();
					
			if(val15 != null && !val15.isEmpty()) {
				total = Integer.parseInt(val15) + subtotal;
			}
			else {
				total = subtotal;				
			}
		
		lbltotal.setText(""+total);
	}
	
	public void configuraLabel(LabelComponent lblc) {
		lblc.textSize(16)	
		.size(54, 110)		
		.alinearDerecha().negrita().colorFondo(R.color.griscabece);	
		
	}	

	public String getLbltot(int i) {
		return lbltot[i].getText().toString();
	}

	public void setLbltot(int i,String value) {
		this.lbltot[i].setText(value) ;
	}


	@Override
	public Cap200Entity getMiembro() {
		// TODO Auto-generated method stub
		return null;
	}
	
	public void actualizarEspecifique() throws Exception {		
		gf23a.setValueEspecifiqueSoloLectura(new OnSetValueEspecifique() {	
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				String codigo = it.getCodigo();
				cargarMontos(codigo);				
				return enaho04Service.findDescripcionOtrosIngresosById(cap1, "E23A", codigo+it.getSubCodigo());
			}
		});
	}
}
