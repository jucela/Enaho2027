package gob.inei.enaho.fragment.enaho04.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho04.AbstractCap20FragmentA;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.support.v4.app.FragmentManager;
import android.view.View;
import android.view.View.OnClickListener;

public abstract class AbstractP20Aialog
extends DialogFragmentComponentWithoutXML
{
	protected String codperso;
	protected String activid;
	protected String norden;
	protected String modulo;
	
	public int ancho_label = 180;
	
	protected GrupoInputImpl g14A;
	protected GridComponentEnaho grid14A;
		
	@FieldAnnotation(orderIndex=1)
	public TextField txtE14B;
	protected TextFieldInput inE14B;
	
	@FieldAnnotation(orderIndex=2)
	public IntegerField txtE14G;
	public Input1 inE14G;
	
	@FieldAnnotation(orderIndex=3)
	public SpinnerField spE14C; 
	protected SpinnerFieldInput inE14C;
	
	//@FieldAnnotation(orderIndex=4)
	public IntegerField txtE14GG;
	protected Input1 inE14GG;
			
	protected Formulario f;
	protected Hogar hogar;	
	protected Cap200Entity miembro;	
	protected CAMPOENA04_CAP_1 cap1;
	public ButtonComponent boton;
	public boolean ventana;
	
	//private final HogarService hogarService = AppContext.getServices().getHogarService();
	protected final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	
	
	public AbstractCap20FragmentA fragmento;
	
	public AbstractP20Aialog(AbstractCap20FragmentA fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
	
	@Override
	protected void buildFields() throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());				
				reg.agregar("CODPERSO", codperso);				
				reg.agregar("ACTIVID", activid);
				reg.agregar("MODULO", modulo);
				reg.agregar("NORDEN", norden);
				
				reg.agregar("COMPLETO", "1");
				enaho04Service.guardarCap20(reg);
			}
		});
		
		
		g14A = new GrupoInputImpl(null);
		
		txtE14B = EnahoUtil.getTextField(getActivity(), altoComponente)
				.size(altoComponente, 500);
		inE14B = new TextFieldInput(txtE14B);
		inE14B.setLongitudMaxima(150);
		
		f.agregar("PRODUCTO",inE14B);
		g14A.agregar(inE14B);
		
		OnCambioValor1Listener listener = new OnCambioValor1Listener() {			
			
			@Override
			public void onCambioValor(String valor) throws Exception {

					if(inE14G.getValor()!=null && !inE14G.isVacio() && inE14C.getValor() != null && !inE14C.isVacio()) {								
					
					double total = 0;	
				    int monto = Integer.parseInt(inE14G.getValor());				    
				    int ofre = Integer.parseInt(inE14C.getValor());
				    
				    if(ofre == 2) {
				    	total = Math.round(monto * obtenerFactorFrecuencia(ofre)); 				    	
				    }				    
				    else if(ofre == 1 || ofre == 3 || ofre == 4) {
				    	total = monto * obtenerFactorFrecuencia(ofre); 
				    }	
				    				    
				    String val = String.valueOf((int)total);
				    inE14GG.setValor(val);
				   
				    //inE14GG.requestFocus();
				    }
					else {
					    inE14GG.setValor("0");
						
					}
			}
		};		
		
		txtE14G = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inE14G = new IntegerFieldInput(txtE14G)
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
		//.setOnCambioValorListener(listener)
		;
		
		f.agregar("PRECIO", inE14G);
		g14A.agregar(inE14G);
		
		spE14C= EnahoUtil.getSpinnerField(getActivity(), altoComponente,500);
		inE14C = new SpinnerFieldInput(spE14C);
		inE14C
		.agregar("1", "Diario S/.")
		.agregar("2", "Semanal S/.")
		.agregar("3", "Quincenal S/.")
		.agregar("4", "Mensual S/.")
		.setOnCambioValorListener(listener);		
		f.agregar("FRECUENC",inE14C);
		g14A.agregar(inE14C);
		
		txtE14GG = EnahoUtil.getIntegerField(getActivity(), altoComponente).readOnly();
		inE14GG = new IntegerFieldInput(txtE14GG);
		f.agregar("MONTOTOT", inE14GG);
		g14A.agregar(inE14GG);
		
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
		
		grid14A = new GridComponentEnaho(this.getActivity(),3);		
		grid14A.agregarLabelComponent(R.string.campoena04_cap_10e14A_producto, altoComponente, ancho_label);
		grid14A.addComponent(2,txtE14B);
		grid14A.agregarLabelComponent(R.string.campoena04_cap_10e14A_valor, altoComponente, ancho_label);
		grid14A.addComponent(txtE14G);
		grid14A.addComponent(boton);
		grid14A.agregarLabelComponent(R.string.campoena04_cap_10e14A_frecuencia, altoComponente, ancho_label);
		grid14A.addComponent(2,spE14C);
		grid14A.agregarLabelComponent(R.string.campoena04_cap_10e14A_mensual, altoComponente, ancho_label+20);
		grid14A.addComponent(2,txtE14GG);
		
		f.setRequeridoInicial(true);
	}
	
	
	public void abrirDialog() {
		if(!ventana) {
		estadoVentana();
		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDialog();
		//dialogo.setParent(AbstractCap700800Fragment.this);
		dialogo.setParent(this);		
		dialogo.setTitulo("Datos Producto1");		
		dialogo.show(fm, "dialogTag");
		}
	}
	

	protected DialogFragmentComponentWithoutXML crearDialog() {		
		P20_001BDialog d = new P20_001BDialog((AbstractP20Aialog)this,inE14G,inE14C);
		d.setNorden(norden);
		d.setMiembro(miembro);
		d.setModulo(modulo);
	    return d;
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
	
	
	@Override
	protected boolean onAceptar() throws Exception {
			//((Cap20Fragment_001)getParent()).limpiarGrupoProgramas();
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((AbstractCap20FragmentA)getParent()).estadoVentana();
		((AbstractCap20FragmentA)getParent()).cargarTabla();
		super.onCerrar();
	}
	
/*	public void cargarValor(String valor) throws Exception {
		inE14G.setValor(valor);
	}
*/
	public String getCodperso() {
		return codperso;
	}

	public void setCodperso(String codperso) {
		this.codperso = codperso;
	}

	public String getActivid() {
		return activid;
	}

	public void setActivid(String activid) {
		this.activid = activid;
	}

	public String getNorden() {
		return norden;
	}

	public void setNorden(String norden) {
		this.norden = norden;
	}

	public String getModulo() {
		return modulo;
	}

	public void setModulo(String modulo) {
		this.modulo = modulo;
	}

	public CAMPOENA04_CAP_1 getCap1() {
		return cap1;
	}

	public void setCap1(CAMPOENA04_CAP_1 cap1) {
		this.cap1 = cap1;
	}

	public void estadoVentana() {
		ventana = !ventana;		
	}
	
}
