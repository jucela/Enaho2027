package gob.inei.enaho.fragment.enaho04;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import gob.inei.dnce.components.GridComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho04Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_3;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap50Fragment_003 
extends Enaho04Fragment {

	private static final String FRAGMENTO = "04_50_3";
	private RegistroImpl rlt;
	
	GridComponent gf25;
	LinearLayout ly25;
	public LabelComponent lblTitulo;
	public RadioGroupOtherField rgE10A; 
	Input1 inE10A;
	public LabelComponent[][] lbltot;
	public LabelComponent lblsubtotal;
	public LabelComponent lblTotalA;
	public LabelComponent lblTotalB;
	public LabelComponent lblTotalC;
	public LabelComponent lblComercio;
	public LabelComponent lblProduccion;
	public LabelComponent lblServicio;
	public LabelComponent lblGastoManoObra;
	public LabelComponent lblTotalGastoMensual;
	public LabelComponent lblTotalGananciaNeta;
	public LabelComponent lblTotalGananciaMonetaria;
	public TextView tv25;
	
	public int subtotal;
	public int total;
	public int gastoMensual;
	public int gastoManoObra;
	CAMPOENA04_CAP_1 cap1;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	//public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	public Hogar hogar;
	protected Cap200Entity miembro;
	public Formulario f;
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 50";
	}
	
	
	public void inciarLabel() {
		lbltot = new LabelComponent[3][3];
		for(int i=0; i<lbltot.length; i++) {
			for(int j=0; j<lbltot[0].length; j++) {
			lbltot[i][j] = new LabelComponent(getActivity());
			configuraLabel(lbltot[i][j]);				
			}		
		}
	}
	
	@Override
	protected void buildFields() throws Exception {
		//Validacion: me quede en603_4
		//Cambiar Dialogs desde 604 hasta 611
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				//reg.agregar("ACTIVID", miembro.activ);
				reg.agregar("COMPLETO", "1");
				//getCuestionarioContext().mostrarMensaje(JsonUtil.toJSON(f));				
				enaho04Service.guardarCap10(reg);
				
				getActivityParent().nextFragment(FragmentoEnaho.C04_CARATULA.ordinal());
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("ACTIVID", inE10A.getValor());
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
		
		inciarLabel();
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena04_cap_10e25);
		
		rgE10A=new RadioGroupOtherField(this.getActivity(),R.string.campoena04_cap_10e10ac_1,R.string.campoena04_cap_10e10ac_2).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE10A = new RadioGroupOtherFieldInput(rgE10A)
		//.setRequeridoInicial(false)
		;
		f.agregar("ACTIVID",inE10A);
		
		tv25 = new TextView(getActivity());
		tv25.setTextSize(18);
		tv25.setPadding(5, 8, 5, 8);
		tv25.setGravity(Gravity.CENTER);
		tv25.setTypeface(null, Typeface.BOLD);

		gf25 = new GridComponent(getActivity(), 5);	
		gf25.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.light_plono).size(altoComponente+10, 125).centrar() );
		gf25.addComponent(new LabelComponent(getActivity()).text("Producción S/.").colorFondo(R.color.light_plono).size(altoComponente+10, 152).centrar() );
		gf25.addComponent(new LabelComponent(getActivity()).text("Comercio S/.").colorFondo(R.color.light_plono).size(altoComponente+10, 135).centrar() );
		gf25.addComponent(new LabelComponent(getActivity()).text("Servicio S/.").colorFondo(R.color.light_plono).size(altoComponente+10, 125).centrar() );
		gf25.addComponent(new LabelComponent(getActivity()).text("Total S/.").colorFondo(R.color.light_plono).size(altoComponente+10, 125).centrar() );
		
		
		lblTotalA = new LabelComponent(getActivity());
		configuraLabelTotal(lblTotalA);
		
		gf25.addComponent(new LabelComponent(getActivity()).text("Total A(+)").colorFondo(R.color.light_plono).size(altoComponente, 125) );
		gf25.addComponent(lbltot[0][0]);
		gf25.addComponent(lbltot[0][1]);
		gf25.addComponent(lbltot[0][2]);
		gf25.addComponent(lblTotalA);
		
		
		lblTotalB = new LabelComponent(getActivity());
		configuraLabelTotal(lblTotalB);
		
		gf25.addComponent(new LabelComponent(getActivity()).text("Total B(+)").colorFondo(R.color.light_plono).size(altoComponente, 125) );
		gf25.addComponent(lbltot[1][0]);
		gf25.addComponent(lbltot[1][1]);
		gf25.addComponent(lbltot[1][2]);
		gf25.addComponent(lblTotalB);

		
		lblTotalC = new LabelComponent(getActivity());
		configuraLabelTotal(lblTotalC);
		
		gf25.addComponent(new LabelComponent(getActivity()).text("Total C(-)").colorFondo(R.color.light_plono) );
		gf25.addComponent(lbltot[2][0]);
		gf25.addComponent(lbltot[2][1]);
		gf25.addComponent(lbltot[2][2]);
		gf25.addComponent(lblTotalC);
		
		lblProduccion = new LabelComponent(getActivity());
		configuraLabelTotal(lblProduccion);
		lblComercio = new LabelComponent(getActivity());
		configuraLabelTotal(lblComercio);
		lblServicio = new LabelComponent(getActivity());
		configuraLabelTotal(lblServicio);
		lblsubtotal = new LabelComponent(getActivity());
		configuraLabelTotal(lblsubtotal);
		
		gf25.addComponent(new LabelComponent(getActivity()).text("Subtotal").colorFondo(R.color.light_plono) );
		gf25.addComponent(lblProduccion);
		gf25.addComponent(lblComercio);
		gf25.addComponent(lblServicio);
		gf25.addComponent(lblsubtotal);
		
		lblGastoManoObra = new LabelComponent(getActivity());
		configuraLabelTotal(lblGastoManoObra);
		gf25.addComponent(new LabelComponent(getActivity()).text("Gastos en Mano de Obra (M.O.) (-)  ").colorFondo(R.color.light_plono).alinearDerecha(),4 );
		gf25.addComponent(lblGastoManoObra);
		
		lblTotalGastoMensual = new LabelComponent(getActivity());
		configuraLabelTotal(lblTotalGastoMensual);
		gf25.addComponent(new LabelComponent(getActivity()).text("Total Gasto Mensual Cap.50 (-)  ").colorFondo(R.color.light_plono).alinearDerecha(),4 );
		gf25.addComponent(lblTotalGastoMensual);
					
		lblTotalGananciaNeta = new LabelComponent(getActivity());
		configuraLabelTotal(lblTotalGananciaNeta);
		gf25.addComponent(new LabelComponent(getActivity()).text("TOTAL GANANCIA NETA   ").colorFondo(R.color.celesteclarito).alinearDerecha(),4 );
		gf25.addComponent(lblTotalGananciaNeta);
		
		lblTotalGananciaMonetaria = new LabelComponent(getActivity());
		configuraLabelTotal(lblTotalGananciaMonetaria);
		gf25.addComponent(new LabelComponent(getActivity()).text("TOTAL GANANCIA MONETARIA (sin autoconsumo/autosuministro)").colorFondo(R.color.light_orange).alinearDerecha().size(altoComponente+10, WRAP_CONTENT),4 );
		gf25.addComponent(lblTotalGananciaMonetaria);
		
	}	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(lblTitulo)); 
		//contenedor.addView(EnahoUtil.getTituloCapitulo(getActivity(), R.string.c_otros));
		//contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.c603_tit));
		
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT);
		params.gravity = Gravity.CENTER;
		LinearLayout ly = new LinearLayout(getActivity());
		ly.setBackgroundColor(getResources().getColor(R.color.amarillo));
		ly.addView(tv25);
		ly.setLayoutParams(params);
		tv25.setLayoutParams(params);
		tv25.setText("VERIFICAR QUE EL RESULTADO SEA POSITIVO");
		contenedor.addView(ly);
		
		contenedor.addView(createQuestionSection(0, gf25.component()));
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		cap1 = enaho04Service.findCap1Entity(miembro,miembro.activ);
		
		gastoMensual = enaho04Service.findMontoTotalProductosCap50_23(cap1);
		gastoManoObra = enaho04Service.findMontoTotalProductosCap50_24(cap1);
		//hogar = this.getActivityParent().getHogar();
		inE10A.setValor(miembro.activ);
		//sumaTotal();
		cargaValores();
	}
	
	public void cargarMontos(String codigo) {
		List<CAMPOENA04_CAP_3> lista = enaho04Service.findCap3Entity(miembro,miembro.activ);
		if(!lista.isEmpty()) {
//			for(CAMPOENA04_CAP_3 cap3:lista) {
				//setLbltot(Integer.parseInt(cap3.e23n)-1,cap3.e23gg );	
//			}
		}
	}

	@Override
	public boolean grabarOrThrow() throws Exception {	
							
		return f.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		f.guardarSinValidar();
		return true;
	}
/*	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho04(miembro, "50", "1", this);
	}
	*/
	public int sumaTotalesFila(int nfila) {
		int suma = 0;
		for(int j = 0; j<lbltot[0].length; j++) {
			String val = lbltot[nfila][j].getText().toString();
			if(val != null && !val.isEmpty()) {
				suma += Integer.parseInt(val);
			}
		}
		return suma;
	} 
	
	public int sumaTotalesColumna(int ncolumna) {
		int suma = 0;
		for(int i = 0; i<lbltot[0].length; i++) {
			String val = lbltot[i][ncolumna].getText().toString();
			if(val != null && !val.isEmpty()) {
				if(i==lbltot[0].length-1) 
					suma -= Integer.parseInt(val);			
				else
					suma += Integer.parseInt(val);
				
			}
		}
		return suma;
	} 
	
	public void sumaSubtotal() {
		int sumaa=0,sumab=0,restac=0;
		String stotala="", stotalb="", stotalc="";
		stotala=lblTotalA.getText().toString();
		stotalb=lblTotalB.getText().toString();
		stotalc=lblTotalC.getText().toString();
		
		if(stotala!=null && !stotala.isEmpty()) {
			sumaa=Integer.parseInt(stotala);
		}
		if(stotalb!=null && !stotalb.isEmpty()) {
			sumab=Integer.parseInt(stotalb);
		}
		if(stotalc!=null && !stotalc.isEmpty()) {
			restac=Integer.parseInt(stotalc);
		}
		
		subtotal = sumaa + sumab - restac;
		lblsubtotal.setText(""+subtotal);
	}
	
	public void configuraLabel(LabelComponent lblc) {
		lblc.textSize(16)	
		.size(54, 110)		
		.alinearDerecha().negrita().colorFondo(R.color.blanco);			
	}	
	
	public void configuraLabelTotal(LabelComponent lblc) {
		lblc.textSize(16)	
		.size(54, 110)		
		.alinearDerecha().negrita().colorFondo(R.color.amarillo);			
	}	

	public String getLbltot(int i, int j) {
		return lbltot[i][j].getText().toString();
	}

	public void setLbltot(int i,int j,String value) {
		this.lbltot[i][j].setText(value) ;
	}
	
	public void cargaValores() {
		
		String s13a = cap1.e13a == null ? "" : cap1.e13a;
		String s13b = cap1.e13b == null ? "" : cap1.e13b;
		String s13c = cap1.e13c == null ? "" : cap1.e13c;
		
		if(s13a.equals("1")) {
			setLbltot(0, 0, cap1.e14ggt);
			setLbltot(1, 0, cap1.e15gg);
			setLbltot(2, 0, cap1.e16ggt);
		}
		
		if(s13b.equals("2")) {
			setLbltot(0, 1, cap1.e17ggt);
			setLbltot(1, 1, cap1.e18gg);
			setLbltot(2, 1, cap1.e19ggt);		
		}

		if(s13c.equals("3")) {
			setLbltot(0, 2, cap1.e20ggt);
			setLbltot(1, 2, cap1.e21gg);
			setLbltot(2, 2, cap1.e22ggt);	
		}
		
		int totala = 0,totalb = 0,totalc = 0,sumaproduccion = 0,sumacomercio = 0,sumaservicio = 0;
		
		totala = sumaTotalesFila(0);
		totalb = sumaTotalesFila(1);
		totalc = sumaTotalesFila(2);
		
		lblTotalA.setText(""+totala);
		lblTotalB.setText(""+totalb);
		lblTotalC.setText(""+totalc);
		
		
		sumaproduccion = sumaTotalesColumna(0);
		sumacomercio = sumaTotalesColumna(1);
		sumaservicio = sumaTotalesColumna(2);
		
		lblProduccion.setText(""+sumaproduccion);
		lblComercio.setText(""+sumacomercio);
		lblServicio.setText(""+sumaservicio);
		
		sumaSubtotal();

		lblGastoManoObra.setText(""+gastoManoObra);
		lblTotalGastoMensual.setText(""+gastoMensual);
		
		
		int total = 0;
		total = subtotal - gastoManoObra - gastoMensual;
		
		lblTotalGananciaNeta.setText(""+total);
		lblTotalGananciaMonetaria.setText(""+(total-totalb));
	}
	
	
	@Override
	public Cap200Entity getMiembro() {
		// TODO Auto-generated method stub
		return null;
	}
}
