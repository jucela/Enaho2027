package gob.inei.enaho.fragment.enaho02;

import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho02Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.HojaControl2000;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class Cap2800AFragment 
extends Enaho02Fragment {

	private static final String FRAGMENTO = "02_2800A";
	private RegistroImpl rlt;
	
	public LabelComponent lblTitulo;
	
	GridComponentEnaho gf2800;
	
	IntegerField txt2100;
	IntegerField txt2200;
	IntegerField txt2300;
	IntegerField txt2400;
	TextField txt2500;
	IntegerField txt2600;
	IntegerField txt2700;
	
	IntegerField txtsubtotal1;
	IntegerField txtsubtotal2;
	IntegerField txttotal;
	
	HojaControl2000 hc;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	//public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	public Hogar hogar;
	protected Cap200Entity miembro;
	public Formulario f;
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 2800";
	}
	
	@Override
	protected void buildFields() throws Exception {
		//Validacion: me quede en603_4
		//Cambiar Dialogs desde 604 hasta 611
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				/*
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				//reg.agregar("ACTIVID", miembro.activ);
				reg.agregar("COMPLETO", "1");
				//getCuestionarioContext().mostrarMensaje(JsonUtil.toJSON(f));				
				enaho02Service.guardarCap2000(reg);
				
//				getActivityParent().nextFragment(FragmentoEnaho.C02_CARATULA.ordinal());
 	
 */
				
			}
		});
		
	
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena02_cap_control);
		
		gf2800 = new GridComponentEnaho(getActivity(), 2);	
		//gf2800.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.light_plono).size(altoComponente, 125).centrar() );
		 
		gf2800.agregarLabelComponent("A. Total (2100)", altoComponente-10, 300 );
		txt2100 = new IntegerField(getActivity());
		txt2100.setSize(altoComponente-10, 120);
		txt2100.readOnly();
		gf2800.addComponent(txt2100);
	
		gf2800.agregarLabelComponent("B. Total (2200)", altoComponente-10, 300 );
		txt2200 = new IntegerField(getActivity());
		txt2200.setSize(altoComponente-10, 120);
		txt2200.readOnly();
		gf2800.addComponent(txt2200);
		
		gf2800.agregarLabelComponent("C. Total (2300)", altoComponente-10, 300 );
		txt2300 = new IntegerField(getActivity());
		txt2300.setSize(altoComponente-10, 120);
		txt2300.readOnly();
		gf2800.addComponent(txt2300);
		
		gf2800.agregarLabelComponent("D. Total (2400)", altoComponente-10, 300 );
		txt2400 = new IntegerField(getActivity());
		txt2400.setSize(altoComponente-10, 120);
		txt2400.readOnly();
		gf2800.addComponent(txt2400);
		
		LabelComponent a = gf2800.agregarLabelComponent("E. Subtotal (A+B+C-D)", altoComponente-10, 300 );
		a.setTextBold();
		txtsubtotal1 = new IntegerField(getActivity());
		txtsubtotal1.setSize(altoComponente-10, 120);
		txtsubtotal1.readOnly();
		gf2800.addComponent(txtsubtotal1);
		
		gf2800.agregarLabelComponent("F. Total (2500)", altoComponente-10, 300 );
		txt2500 = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly().alinearDerecha();
		txt2500.setSize(altoComponente-10, 120);
		txt2500.readOnly();
		gf2800.addComponent(txt2500);
		
		gf2800.agregarLabelComponent("G. Total (2600)", altoComponente-10, 300 );
		txt2600 = new IntegerField(getActivity());
		txt2600.setSize(altoComponente-10, 120);
		txt2600.readOnly();
		gf2800.addComponent(txt2600);
		
		gf2800.agregarLabelComponent("H. Total (2700)", altoComponente-10, 300 );
		txt2700 = new IntegerField(getActivity());
		txt2700.setSize(altoComponente-10, 120);
		txt2700.readOnly();
		gf2800.addComponent(txt2700);
		
		
		LabelComponent b = gf2800.agregarLabelComponent("I. Sub-Total (F+G-H)", altoComponente-10, 300 );
		b.setTextBold();
		txtsubtotal2 = new IntegerField(getActivity());
		txtsubtotal2.setSize(altoComponente-10, 120);
		txtsubtotal2.readOnly();
		gf2800.addComponent(txtsubtotal2);
		
		gf2800.agregarLabelComponent("J. Total (E+I)", altoComponente-10, 300 );
		txttotal = new IntegerField(getActivity());
		txttotal.setSize(altoComponente-10, 120);
		txttotal.readOnly();
		gf2800.addComponent(txttotal);
		
		
	}	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(lblTitulo)); 
		//contenedor.addView(EnahoUtil.getTituloCapitulo(getActivity(), R.string.c_otros));
		//contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.c603_tit));		
		contenedor.addView(createQuestionSection(gf2800.component())); 

	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		hc = enaho02Service.generaHojaControl2000(miembro.conglome,miembro.vivienda,miembro.hogar,miembro.p201 );
		
		txt2100.setText(""+hc.tot2100);
		txt2200.setText(""+hc.tot2200);
		txt2300.setText(""+hc.tot2300);
		txt2400.setText(""+hc.tot2400);
		txt2500.setText(""+hc.tot2500);
		txt2600.setText(""+hc.tot2600);
		txt2700.setText(""+hc.tot2700);
		
		
		String s2100 = txt2100.getText() == null ? "" :  txt2100.getText().toString();
		String s2200 = txt2200.getText() == null ? "" :  txt2200.getText().toString();
		String s2300 = txt2300.getText() == null ? "" :  txt2300.getText().toString();
		String s2400 = txt2400.getText() == null ? "" :  txt2400.getText().toString();
		String s2500 = txt2500.getText() == null ? "" :  txt2500.getText().toString();
		String s2600 = txt2600.getText() == null ? "" :  txt2600.getText().toString();
		String s2700 = txt2700.getText() == null ? "" :  txt2700.getText().toString();
		
		int i2100=0,i2200=0,i2300=0,i2400=0,subtotal1=0,i2500=0,i2600=0,i2700=0,subtotal2=0,total=0;
		
		if(!s2100.isEmpty())
			i2100 = Integer.parseInt(s2100);
		
		if(!s2200.isEmpty())
			i2200 = Integer.parseInt(s2200);
		
		if(!s2300.isEmpty())
			i2300 = Integer.parseInt(s2300);
		
		if(!s2400.isEmpty())
			i2400 = Integer.parseInt(s2400);
		
		if(!s2500.isEmpty())
			i2500 = Integer.parseInt(s2500);
		
		if(!s2600.isEmpty())
			i2600 = Integer.parseInt(s2600);
		
		if(!s2700.isEmpty())
			i2700 = Integer.parseInt(s2700);
		
		subtotal1 = i2100+i2200+i2300-i2400;
		
		subtotal2 = i2500+i2600-i2700;
		
		txtsubtotal1.setText(""+subtotal1);
		
		txtsubtotal2.setText(""+subtotal2);
		
		total = subtotal1 + subtotal2;
		
		txttotal.setText(""+total);
		
		
		//hogar = this.getActivityParent().getHogar();
	
		//sumaTotal();
	
	}
	
	/*public void cargarMontos(String codigo) {
		List<CAMPOENA04_CAP_3> lista = enaho04Service.findCap3Entity(miembro,miembro.activ);
		if(!lista.isEmpty()) {
			for(CAMPOENA04_CAP_3 cap3:lista) {
				//setLbltot(Integer.parseInt(cap3.e23n)-1,cap3.e23gg );	
			}	
		}
	}*/

	@Override
	public boolean grabarOrThrow() throws Exception {	
		//return f.guardar();
		hogarService.guadarLogTiempo(rlt);
		return true;
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		hogarService.guadarLogTiempo(rlt);
		return true;
	}
/*	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho04(miembro, "50", "1", this);
	}
	*/

}
