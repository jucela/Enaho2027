package gob.inei.enaho.fragment.enaho02;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho02Fragment;
import gob.inei.enaho.fragment.enaho02.dialog.P2400BDialog;
import gob.inei.enaho.fragment.enaho02.dialog.P2400CDialog;
import gob.inei.enaho.fragment.enaho02.dialog.P2400DDialog;
import gob.inei.enaho.fragment.enaho02.dialog.P2400EDialog;
import gob.inei.enaho.fragment.enaho02.dialog.P2400JDialog;
import gob.inei.enaho.fragment.enaho02.dialog.P2400LDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2100;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2400;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;
import util.android.form.respuesta.EditTextInput;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;

public class Cap2400Fragment_001
extends Enaho02Fragment {
	
	private static final String FRAGMENTO = "02_2400_1";
	private RegistroImpl rlt;

	public Hogar hogar;
	protected Cap2000Entity cap2000;
	private String p20001a;
	private String p20001b;
	private String p20001c;
	
	GridComponentEnaho grid2400;
	
	ButtonComponent btnP2400a;
		
	@FieldAnnotation(orderIndex = 1)
	public IntegerField txtP2400A;
	Input1 inP2400A;
	
	@FieldAnnotation(orderIndex = 2)
	public IntegerField txtP2400B;
	Input1 inP2400B;
		
	@FieldAnnotation(orderIndex = 3)
	public IntegerField txtP2400C;
	Input1 inP2400C;
	
	@FieldAnnotation(orderIndex = 4)
	public IntegerField txtP2400D;
	Input1 inP2400D;
	
	@FieldAnnotation(orderIndex = 5)
	public IntegerField txtP2400E;
	Input1 inP2400E;
	
	@FieldAnnotation(orderIndex = 6)
	public IntegerField txtP2400F;
	Input1 inP2400F;
	
	@FieldAnnotation(orderIndex = 7)
	public IntegerField txtP2400G;
	Input1 inP2400G;
	
	@FieldAnnotation(orderIndex = 8)
	public IntegerField txtP2400H;
	Input1 inP2400H;
	
	@FieldAnnotation(orderIndex = 9)
	public IntegerField txtP2400I;
	Input1 inP2400I;
	
	@FieldAnnotation(orderIndex = 10)
	public IntegerField txtP2400J;
	Input1 inP2400J;	
	
	@FieldAnnotation(orderIndex = 11)
	public IntegerField txtP2400K;
	Input1 inP2400K;
	
	@FieldAnnotation(orderIndex = 12)
	public IntegerField txtP2400L;
	Input1 inP2400L;
	
	@FieldAnnotation(orderIndex = 13)
	public IntegerField txtP2400N;
	Input1 inP2400N;
	
	public IntegerField txtP2400M;
	Input1 inP2400M;
	
	protected Cap200Entity miembro;
	protected CAMPOENA02_CAP_2400 c2400;
	protected CAMPOENA02_CAP_2100 c2100;
	Formulario f;
	
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	public ButtonComponent btnAgregar;
		
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 2400";
	}
	
	@Override
	protected void buildFields() throws Exception {
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				String c = hogar.getVivienda().getConglomerado().getCodigo();
				String v = hogar.getVivienda().getCodigo();
				String h = hogar.getCodigoString();				
				reg.agregar("CONGLOME", c);
				reg.agregar("VIVIENDA", v);
				reg.agregar("HOGAR", h);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("COMPLETO", "1");
				
				if (inP2400A.getValor() == null || inP2400A.isVacio()) reg.agregar("P2400A", "0");;
				if ( inP2400B.getValor() == null || inP2400B.isVacio()) reg.agregar("P2400B", "0");;
				if ( inP2400C.getValor() == null || inP2400C.isVacio()) reg.agregar("P2400C", "0");;
				if ( inP2400D.getValor() == null || inP2400D.isVacio()) reg.agregar("P2400D", "0");;
				if ( inP2400E.getValor() == null || inP2400E.isVacio()) reg.agregar("P2400E", "0");;
				if ( inP2400F.getValor() == null || inP2400F.isVacio()) reg.agregar("P2400F", "0");;
				if ( inP2400G.getValor() == null || inP2400G.isVacio()) reg.agregar("P2400G", "0");;
				if ( inP2400H.getValor() == null || inP2400H.isVacio()) reg.agregar("P2400H", "0");;
				if ( inP2400I.getValor() == null || inP2400I.isVacio()) reg.agregar("P2400I", "0");;						
				if ( inP2400J.getValor() == null || inP2400J.isVacio()) reg.agregar("P2400J", "0");;
				if ( inP2400K.getValor() == null || inP2400K.isVacio()) reg.agregar("P2400K", "0");;
				if ( inP2400L.getValor() == null || inP2400L.isVacio()) reg.agregar("P2400L", "0");;
				if ( inP2400N.getValor() == null || inP2400N.isVacio()) reg.agregar("P2400N", "0");;
				//restablecerValores();
				enaho02Service.guardarCap2400(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		OnCambioValor1Listener listener = new OnCambioValor1Listener() {			
			@Override			
			public void onCambioValor(String valor) throws Exception {							
				int n2400A=0,n2400B=0,n2400C=0,n2400D=0,n2400E=0,n2400F=0,n2400G=0,n2400H=0,n2400I=0,n2400J=0,n2400K=0,n2400L=0,n2400N=0;
				if ( inP2400A.getValor() != null && !inP2400A.isVacio()) n2400A = Integer.parseInt(inP2400A.getValor());
				if ( inP2400B.getValor() != null && !inP2400B.isVacio()) n2400B = Integer.parseInt(inP2400B.getValor());
				if ( inP2400C.getValor() != null && !inP2400C.isVacio()) n2400C = Integer.parseInt(inP2400C.getValor());
				if ( inP2400D.getValor() != null && !inP2400D.isVacio()) n2400D = Integer.parseInt(inP2400D.getValor());
				if ( inP2400E.getValor() != null && !inP2400E.isVacio()) n2400E = Integer.parseInt(inP2400E.getValor());
				if ( inP2400F.getValor() != null && !inP2400F.isVacio()) n2400F = Integer.parseInt(inP2400F.getValor());
				if ( inP2400G.getValor() != null && !inP2400G.isVacio()) n2400G = Integer.parseInt(inP2400G.getValor());
				if ( inP2400H.getValor() != null && !inP2400H.isVacio()) n2400H = Integer.parseInt(inP2400H.getValor());
				if ( inP2400I.getValor() != null && !inP2400I.isVacio()) n2400I = Integer.parseInt(inP2400I.getValor());						
				if ( inP2400J.getValor() != null && !inP2400J.isVacio()) n2400J = Integer.parseInt(inP2400J.getValor());
				if ( inP2400K.getValor() != null && !inP2400K.isVacio()) n2400K = Integer.parseInt(inP2400K.getValor());
				if ( inP2400L.getValor() != null && !inP2400L.isVacio()) n2400L = Integer.parseInt(inP2400L.getValor()); 								
				if ( inP2400N.getValor() != null && !inP2400N.isVacio()) n2400N = Integer.parseInt(inP2400N.getValor());
			    String val = String.valueOf((int)(n2400A+n2400B+n2400C+n2400D+n2400E+n2400F+n2400G+n2400H+n2400I+n2400J+n2400K+n2400L+n2400N));
			    inP2400M.setValor(val);				    
			}
		};


		grid2400 = new GridComponentEnaho(this.getActivity(),3);
		Integer widthComp1 = 480;
		Integer widthComp2 = 240;
		Integer widthComp3 = 180;
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400a, altoComponente, widthComp1);
		txtP2400A = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp2).maxLength(7);  
		txtP2400A.setHint("S/.");
		inP2400A = new EditTextInput(txtP2400A)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);
		f.agregar("P2400A", inP2400A);
		grid2400.addComponent(1,txtP2400A);
		grid2400.addComponent(1,new LabelComponent(getActivity()).text("").colorFondo(R.color.negro).size(altoComponente, 60));
		
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400b, altoComponente, widthComp1);
		txtP2400B = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp2).maxLength(7);  
		txtP2400B.setHint("S/.");
		inP2400B =  new EditTextInput(txtP2400B)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);
		f.agregar("P2400B", inP2400B);
		grid2400.addComponent(1,txtP2400B);		
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialogB();
			}
		});
		grid2400.addComponent(btnAgregar);
		
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400c, altoComponente, widthComp1);
		txtP2400C = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp2).maxLength(7);  
		txtP2400C.setHint("S/.");
		inP2400C =  new EditTextInput(txtP2400C)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);
		f.agregar("P2400C", inP2400C);
		grid2400.addComponent(1,txtP2400C);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialogC();
			}
		});
		grid2400.addComponent(btnAgregar);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400d, altoComponente+25, widthComp1);
		txtP2400D = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp2).maxLength(7);  
		txtP2400D.setHint("S/.");
		inP2400D =  new EditTextInput(txtP2400D)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);
		f.agregar("P2400D", inP2400D);
		grid2400.addComponent(1,txtP2400D);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialogD();
			}
		});
		grid2400.addComponent(btnAgregar);
		

		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400e, altoComponente+25, widthComp1);
		txtP2400E = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);  
		txtP2400E.setHint("S/.");
		inP2400E =  new EditTextInput(txtP2400E)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);
		f.agregar("P2400E", inP2400E);
		grid2400.addComponent(txtP2400E);		
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialogE();
			}
		});
		grid2400.addComponent(btnAgregar);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400f, altoComponente+25, widthComp1);
		txtP2400F = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp2).maxLength(7);  
		txtP2400F.setHint("S/.");
		inP2400F = new EditTextInput(txtP2400F)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);		
		f.agregar("P2400F", inP2400F);
		grid2400.addComponent(1,txtP2400F);
		grid2400.addComponent(1,new LabelComponent(getActivity()).text("").colorFondo(R.color.negro).size(altoComponente, 60));
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400g, altoComponente+25, widthComp1);
		txtP2400G = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp2).maxLength(7);  
		txtP2400G.setHint("S/.");
		inP2400G = new EditTextInput(txtP2400G)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);
		f.agregar("P2400G", inP2400G);
		grid2400.addComponent(1,txtP2400G);
		grid2400.addComponent(1,new LabelComponent(getActivity()).text("").colorFondo(R.color.negro).size(altoComponente, 60));
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400h, altoComponente+25, widthComp1);
		txtP2400H = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp2).maxLength(7);  
		txtP2400H.setHint("S/.");
		inP2400H = new EditTextInput(txtP2400H)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);
		f.agregar("P2400H", inP2400H);
		grid2400.addComponent(1,txtP2400H);
		grid2400.addComponent(1,new LabelComponent(getActivity()).text("").colorFondo(R.color.negro).size(altoComponente, 60));
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400i, altoComponente, widthComp1);
		txtP2400I = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp2).maxLength(7);  
		txtP2400I.setHint("S/.");
		inP2400I = new EditTextInput(txtP2400I)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);
		f.agregar("P2400I", inP2400I);
		grid2400.addComponent(1,txtP2400I);
		grid2400.addComponent(1,new LabelComponent(getActivity()).text("").colorFondo(R.color.negro).size(altoComponente, 60));
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400j, altoComponente+25, widthComp1);
		txtP2400J = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente+15, widthComp2).maxLength(7);  
		txtP2400J.setHint("S/.");
		inP2400J = new EditTextInput(txtP2400J)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);
		f.agregar("P2400J", inP2400J);
		grid2400.addComponent(1,txtP2400J);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialogJ();
			}
		});
		grid2400.addComponent(btnAgregar);		
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400k, altoComponente, widthComp1);
		txtP2400K = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp2).maxLength(7);  
		txtP2400K.setHint("S/.");
		inP2400K = new EditTextInput(txtP2400K)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);
		f.agregar("P2400K", inP2400K);
		grid2400.addComponent(1,txtP2400K);
		grid2400.addComponent(1,new LabelComponent(getActivity()).text("").colorFondo(R.color.negro).size(altoComponente, 60));
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400l, altoComponente+60, widthComp1);
		txtP2400L = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente+45, widthComp2).maxLength(7);  
		txtP2400L.setHint("S/.");
		inP2400L =  new EditTextInput(txtP2400L)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);
		f.agregar("P2400L", inP2400L);
		grid2400.addComponent(1,txtP2400L);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialogL();
			}
		});
		grid2400.addComponent(btnAgregar);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400n, altoComponente+45, widthComp1);
		txtP2400N = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp2).maxLength(7);  
		txtP2400N.setHint("S/.");
		inP2400N = new EditTextInput(txtP2400N)
		.setOnCambioTextoListener(listener)
		.setMinimo(0);
		f.agregar("P2400N", inP2400N);
		grid2400.addComponent(1,txtP2400N);
		grid2400.addComponent(1,new LabelComponent(getActivity()).text("").colorFondo(R.color.negro).size(altoComponente, 60));
		
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400total, altoComponente+25, widthComp1).alinearDerecha();
		txtP2400M = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).readOnly();		
		inP2400M = new IntegerFieldInput(txtP2400M).setMinimo(0);
		inP2400M.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int monto = StringUtil.StringtoInt(valor);				
				if(!valor.isEmpty()) {										
					if(monto<=0) {
						return "Debe ingresar por lo menos un Valor S/. diferente de cero";
					}
				}
				return null;
			}
		});
		grid2400.addComponent(1,txtP2400M);
		grid2400.addComponent(1,new LabelComponent(getActivity()).text("").colorFondo(R.color.negro).size(altoComponente, 60));
		
		f.agregar("P2400M", inP2400M);	
		//f.setRequeridoInicial(true);
	}
	
	protected void abrirDialogB() {
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentWithoutXML dialogo = crearDialogB();
		dialogo.setParent(this);
		dialogo.setTitulo("Semillas?");
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentWithoutXML crearDialogB() {
		P2400BDialog d = new P2400BDialog(Cap2400Fragment_001.this);
		return d;
	}
	
	public void onSelectedP200B(String valor) throws Exception {		
		inP2400B.setValor(valor);
	}
	
	protected void abrirDialogC() {
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentWithoutXML dialogo = crearDialogC();
		dialogo.setParent(this);
		dialogo.setTitulo("Abonos y Fertilizantes?");
		dialogo.show(fm, "dialogTag");
	}
	
	public void onSelectedP200C(String valor) throws Exception {		
		inP2400C.setValor(valor);
	}
	
	protected DialogFragmentComponentWithoutXML crearDialogC() {
		P2400CDialog d = new P2400CDialog(Cap2400Fragment_001.this);
		return d;
	}
	
	protected void abrirDialogD() {		
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentWithoutXML dialogo = crearDialogD();
		dialogo.setParent(this);
		dialogo.setTitulo("Pesticidas, insecticidas, fungicidas?");
		dialogo.show(fm, "dialogTag");
	}
	
	public void onSelectedP200D(String valor) throws Exception {		
		inP2400D.setValor(valor);
	}
	
	protected DialogFragmentComponentWithoutXML crearDialogD() {
		P2400DDialog d = new P2400DDialog(Cap2400Fragment_001.this);
		return d;
	}
	
	protected void abrirDialogJ() {		
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentWithoutXML dialogo = crearDialogJ();
		dialogo.setParent(this);
		dialogo.setTitulo("Elaboración de Subproductos?");
		dialogo.show(fm, "dialogTag");
	}
	
	public void onSelectedP200J(String valor) throws Exception {
		inP2400J.setValor(valor);
	}
	
	protected DialogFragmentComponentWithoutXML crearDialogJ() {
		P2400JDialog d = new P2400JDialog(Cap2400Fragment_001.this);
		return d;
	}
	
	protected void abrirDialogL() {
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentWithoutXML dialogo = crearDialogL();
		dialogo.setParent(this);
		dialogo.setTitulo("Otros gastos?");
		dialogo.show(fm, "dialogTag");
	}
	
	public void onSelectedP200L(String valor) throws Exception {
		inP2400L.setValor(valor);
	}
	
	protected DialogFragmentComponentWithoutXML crearDialogL() {
		P2400LDialog d = new P2400LDialog(Cap2400Fragment_001.this);
		return d;
	}
	
	public void abrirDialogE() {
		FragmentManager fm = getFragmentManager();
		DialogFragmentComponentWithoutXML dialogo = crearDialogE();
		dialogo.setParent(this);		
		dialogo.setTitulo("Mano de Obra");		
		dialogo.show(fm, "dialogTag");			
	}
	

	protected DialogFragmentComponentWithoutXML crearDialogE() {		
		P2400EDialog d = new P2400EDialog((Cap2400Fragment_001)this,miembro,inP2400E);
	    return d;
	}
	
	public void restablecerValores() throws Exception{
		if (inP2400A.getValor() == null || inP2400A.isVacio()) inP2400A.setValor("0");
		if ( inP2400B.getValor() == null || inP2400B.isVacio()) inP2400B.setValor("0");
		if ( inP2400C.getValor() == null || inP2400C.isVacio()) inP2400C.setValor("0");
		if ( inP2400D.getValor() == null || inP2400D.isVacio()) inP2400D.setValor("0");
		if ( inP2400E.getValor() == null || inP2400E.isVacio()) inP2400E.setValor("0");
		if ( inP2400F.getValor() == null || inP2400F.isVacio()) inP2400F.setValor("0");
		if ( inP2400G.getValor() == null || inP2400G.isVacio()) inP2400G.setValor("0");
		if ( inP2400H.getValor() == null || inP2400H.isVacio()) inP2400H.setValor("0");
		if ( inP2400I.getValor() == null || inP2400I.isVacio()) inP2400I.setValor("0");						
		if ( inP2400J.getValor() == null || inP2400J.isVacio()) inP2400J.setValor("0");
		if ( inP2400K.getValor() == null || inP2400K.isVacio()) inP2400K.setValor("0");
		if ( inP2400L.getValor() == null || inP2400L.isVacio()) inP2400L.setValor("0");
		if ( inP2400N.getValor() == null || inP2400N.isVacio()) inP2400N.setValor("0");
	}
	
	
	protected void abrirMenu(CuestionarioFragmentActivity a) {
		a.irMenuEnaho01B();
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
	}
	

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		return super.onContextItemSelected(item);
	}

	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		LabelComponent lblSubTitulo = EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena02_cap_2400);
		contenedor.addView(lblSubTitulo);
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2400p1,grid2400.component()));
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		
		return f.guardar();
	}
	
	
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return false;
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {		
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		hogar = a.getHogar();
		c2400 = enaho02Service.findCap2400ByPersona(hogar, miembro.p201);
		//inP2400B1.setValor(enaho02Service.sumaSemillaCap2100(hogar, miembro.p201));
		//inP2400J1.setValor(enaho02Service.sumaSubProductosCap2100(hogar, miembro.p201));
		entityToFormulario(c2400, f);
		if (c2400==null) inP2400M.setValor("0");
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		miembro = getActivityParent().getMiembro();
		cap2000 = enaho02Service.findCap2000Entity(miembro);
		p20001a  = cap2000.p20001a;  if (p20001a==null) p20001a="";
		p20001b  = cap2000.p20001b;  if (p20001b==null) p20001b="";
		p20001c  = cap2000.p20001c;  if (p20001c==null) p20001c="";	
		
		if(adelantar) {
			if(p20001a.equals("1") || p20001c.equals("3")) {
				return true;
			}
			if( !p20001a.equals("1") && !p20001c.equals("3") && p20001b.equals("2") ) {
				enaho02Service.limpiar2400(miembro);
				getActivityParent().continuar();
			}
		}
		else {
			if(!p20001a.equals("1") && !p20001c.equals("3")) {
				enaho02Service.limpiar2100(miembro);
				enaho02Service.limpiar2200(miembro);
				enaho02Service.limpiar2300(miembro);
				enaho02Service.limpiar2400(miembro);
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2100");
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2200");
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2300");
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2400");
				getActivityParent().nextFragment(FragmentoEnaho.CAP2000_2.ordinal());
				return true;
			}
		}
		return true;//para que continue con cargarDatosOrThrow()
	}


//	@Override
//	public Integer getPaginaSiguiente() throws Exception {
//		return FragmentoEnaho.CAP2500_1.ordinal();
//	}
	
	@Override
	public Integer getPaginaAnterior() throws Exception {
		return FragmentoEnaho.CAP2300_1.ordinal();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho02(miembro, "2400", "01", this);
	}
	
}
