package gob.inei.enaho.fragment.enaho04;


import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho04Fragment;
import gob.inei.enaho.fragment.enaho04.dialog.P20_002Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_2;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.graphics.Typeface;
import android.support.v4.app.FragmentManager;
import android.view.Gravity;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.TextView;

public abstract class AbstractCap20FragmentB 
extends Enaho04Fragment {
	public LabelComponent lblTitulo; 
	public LinearLayout ly15;
	public TextView tvact;
	//arreglar el orden en que se ejecutan onCambioValor(). Debug a 301B0 
	
	public RadioGroupOtherField rgE10A; 
	public Input1 inE10A;
	
	public GrupoInputImpl g15;
	public GridComponentEnaho grid15;
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgE15A; 
	public Input1 inE15A;
	
	@FieldAnnotation(orderIndex=2)
	public IntegerField txtE15G;
	public Input1 inE15G;
	
	@FieldAnnotation(orderIndex=3)
	public SpinnerField spE15C; 
	public SpinnerFieldInput inE15C;
	
	@FieldAnnotation(orderIndex=4)
	public IntegerField txtE15GG;
	public Input1 inE15GG;
	
	public ButtonComponent boton;
	public boolean ventana;
	
	public String modulo = "15";
	public String montoTotal = "0";
		
	public final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	public Formulario f;
	public Formulario f2;

	public Cap200Entity miembro;
	public Hogar hogar;
	public CAMPOENA04_CAP_1 cap1;
	public CAMPOENA04_CAP_2 cap2;
	public CAMPOENA01A_CAP_500 cap500;
	public String activid="";
	
	public TextView tv1b;
	//P301A r301;
	
	@Override
	public String getTitulo() {
		return super.getTitulo();
	}
	
	protected String getSubtitulo(String subtituloAnterior) {
		return subtituloAnterior+" Persona="+miembro.p201;
	}
	
	@Override
	protected void buildFields() throws Exception {
		
		hogar = getActivityParent().getHogar();
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("E15GG", montoTotal);
				//getCuestionarioContext().mostrarMensaje(JsonUtil.toJSON(f));				
				enaho04Service.guardarCap10(reg);
			}
		});
		
		f2 = new Formulario(this.getCuestionarioContext());
		f2.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("MODULO", modulo);
				reg.agregar("NORDEN", "1");
				reg.agregar("COMPLETO", "1");
				reg.agregar("ACTIVID", activid);			
				reg.agregar("PRODUCTO", "AUTOCONSUMO TOTAL MENSUAL");
				
				//getCuestionarioContext().mostrarMensaje(JsonUtil.toJSON(f));				
				enaho04Service.guardarCap20(reg);
			}
		});
			
		// TODO INICIALIZAR COMPONENTES AQUI
		//lblTitulo=new LabelComponent(this.getActivity()).size(MATCH_PARENT, MATCH_PARENT).text(R.string.campoena01a_cap_300).textSize(21).centrar().negrita().colorFondo(R.color.griscabece);
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena04_cap_20);
		
		tvact = new TextView(getActivity());
		tvact.setTextSize(18);
		tvact.setPadding(5, 8, 5, 8);
		tvact.setGravity(Gravity.CENTER);
		tvact.setTypeface(null, Typeface.BOLD);
		
		g15 = new GrupoInputImpl(null);
		
		
		rgE10A=new RadioGroupOtherField(this.getActivity(),R.string.campoena04_cap_10e10ac_1,R.string.campoena04_cap_10e10ac_2).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE10A = new RadioGroupOtherFieldInput(rgE10A)
		//.setRequeridoInicial(false)
		;
		f.agregar("ACTIVID",inE10A);
		
		
		tv1b = new TextView(getActivity());
		tv1b.setTextSize(18);
		tv1b.setPadding(5, 8, 5, 8);
		tv1b.setGravity(Gravity.CENTER);
		tv1b.setTypeface(null, Typeface.BOLD);		
		
		g15.agregar(inE10A);
		
		
		rgE15A=new RadioGroupOtherField(this.getActivity(),R.string.campoena04_cap_10e15A_1,R.string.campoena04_cap_10e15A_2).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE15A = new RadioGroupOtherFieldInput(rgE15A)
		.setRequerido(true)
		;
		f.agregar("E15",inE15A);
		g15.agregar(inE15A);
	
		
		txtE15G = EnahoUtil
				.getIntegerField(getActivity(), altoComponente)
				.maxLength(6)
				;
		txtE15G.setSize(altoComponente, 220);
		OnCambioValor1Listener listener = new OnCambioValor1Listener() {			
			@Override
			
			public void onCambioValor(String valor) throws Exception {
							
					if(inE15G.getValor()!=null && !inE15G.isVacio() && inE15C.getValor() != null && !inE15C.isVacio()) {								
					
					double total = 0;	
				    int monto = Integer.parseInt(inE15G.getValor());				    
				    int ofre = Integer.parseInt(inE15C.getValor());
				    
				    if(ofre == 2) {
				    	total = Math.round(monto * obtenerFactorFrecuencia(ofre)); 				    	
				    }				    
				    else if(ofre == 1 || ofre == 3 || ofre == 4) {
				    	total = monto * obtenerFactorFrecuencia(ofre); 
				    }				    
				    				 
				    String val = String.valueOf((int)total);
				    inE15GG.setValor(val);
				    //inE15GG.requestFocus();
				    }
					else {
						inE15GG.setValor("0");
					}
			}
		};			
		
		inE15G = new IntegerFieldInput(txtE15G)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int monto = StringUtil.StringtoInt(valor);
				
				if(!valor.isEmpty()) {										
					if(monto<=0) {
						return "El monto debe ser mayor a 0";
					}
				}								
				return null;
			}
		})
		.setOnCambioTextoListener(listener)
		;
		inE15G.setRequerido(true);
		f2.agregar("PRECIO", inE15G);		
		g15.agregar(inE15G);	
		
		
		spE15C = EnahoUtil.getSpinnerField(getActivity(), altoComponente,400);
		inE15C = new SpinnerFieldInput(spE15C);
		inE15C
		.agregar("1", "Diario S/.")
		.agregar("2", "Semanal S/.")
		.agregar("3", "Quincenal S/.")
		.agregar("4", "Mensual S/.")
		.setOnCambioValorListener(listener)
		;		
		f2.agregar("FRECUENC",inE15C);
		g15.agregar(inE15C);
		
		txtE15GG = EnahoUtil
				.getIntegerField(getActivity(), altoComponente)
				.maxLength(6)
				;
		inE15GG = new IntegerFieldInput(txtE15GG);
		inE15GG.setSoloLectura(true);
		f2.agregar("MONTOTOT", inE15GG);
		g15.agregar(inE15GG);
		
		
		grid15 = new GridComponentEnaho(this.getActivity(),3);		
		grid15.agregarLabelComponent(R.string.campoena04_cap_10e15A_valor, altoComponente, 200);
		grid15.addComponent(txtE15G);
		grid15.addComponent(boton);
		grid15.agregarLabelComponent(R.string.campoena04_cap_10e15A_frecuencia, altoComponente, 200);
		grid15.addComponent(2,spE15C);
		grid15.agregarLabelComponent(R.string.campoena04_cap_10e15A_mensual, altoComponente, 200);
		grid15.addComponent(2,txtE15GG);
		

		boton = new ButtonComponent(getActivity());
		boton.setText("+");
		boton.setSize(60, altoComponente);
		boton.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				
				abrirDialog();
				
							
			//	P20_001BDialog dia = new P20_001BDialog(AbstractP20Aialog.this);
			//	dia.show(manager, tag)
			}
		});
		
		//f.setRequeridoInicial(true);
	}
	

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		miembro = getActivityParent().getMiembro();
	//	r301.correctoP301 = false;
	//  
	    
		cap1 =  enaho04Service.findCap1Entity(miembro,miembro.activ);
	    cap2 = enaho04Service.findCap2Entity(cap1,modulo,"1");
	    
	    CAMPOENA01A_CAP_500A cap1a = enaho01AService.findCap500AEntity(miembro);
	    cap500 = enaho01AService.findCap500Entity(miembro);	
	    activid= cap1.activid;
	   		
		inE15A.requestFocus();		
		entityToFormulario(cap1, f);
		entityToFormulario(cap2, f2);
		
		if(cap1a!=null) {
		String s535 = cap1a.p535 == null ? "" : cap1a.p535;
		String s542 = cap1a.p542 == null ? "" : cap1a.p542;
		
		if(miembro.activ.equals("1")) {
			if(!s535.isEmpty() && s535.equals("1"))
				tv1b.setText("P535. Si");
			else
				tv1b.setVisibility(View.GONE);
		}
		else if(miembro.activ.equals("2")) {
			if(!s542.isEmpty() && s542.equals("1"))
				tv1b.setText("P542. Si");
			else 
				tv1b.setVisibility(View.GONE);
		}
		}
		else {
			tv1b.setVisibility(View.GONE);			
		} 
		inE10A.setSoloLectura(true);
		//inE10I.requestFocus();
	}
	
	
	
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		montoTotal = inE15GG.getValor();
		/*if(montoTotal.isEmpty()) {
			getCuestionarioContext().mostrarMensaje("El monto total no puede estar vacio");
			return false;
		}*/
		return f2.guardar() && f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		f2.guardarSinValidar();
		return f.guardarSinValidar();
	}
	
//	@Override
//	public void abrirObservaciones() {
//		getActivityParent().abrirObservacionesEnaho04(miembro, "1", "1", this);
//	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
	public double obtenerFactorFrecuencia(int frecuencia) {
		double val=0;
		switch(frecuencia) {
		case 1:
			val = 25;
			break;
		case 2:
			val = 4.33;
			break;
		case 3:
			val = 2;
			break;
		case 4:
			val = 1;
			break;	
		}		
		return val;	
	}
	
	public void abrirDialog() {
		if(!ventana) {
		estadoVentana();
		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDialog();
		//dialogo.setParent(AbstractCap700800Fragment.this);
		dialogo.setParent(this);		
		dialogo.setTitulo("Datos Producto "+modulo+"A");		
		dialogo.show(fm, "dialogTag");
		}
	}
	
	public void estadoVentana() {
		ventana = !ventana;		
	}
	

	protected DialogFragmentComponentWithoutXML crearDialog() {		
		P20_002Dialog d = new P20_002Dialog((AbstractCap20FragmentB)this,inE15G);
		d.setModulo(modulo);
		d.setMiembro(miembro);
	    return d;
	}
	
}
