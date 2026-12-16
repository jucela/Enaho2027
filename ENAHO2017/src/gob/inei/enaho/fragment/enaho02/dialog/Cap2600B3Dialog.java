package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.model.entity.CAMPOENA02_DETALLECALCULO;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.util.List;

import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.util.Log;
import android.widget.LinearLayout;

public class Cap2600B3Dialog
extends DialogFragmentComponentWithoutXML
{	

	@FieldAnnotation(orderIndex=1)
	public DecimalField txtLechemes;
	public DecimalFieldInput inLechemes;
	
	@FieldAnnotation(orderIndex=2)
	public DecimalField txtProductomes;
	public DecimalFieldInput inProductomes;
		
	public IntegerField txtTotal;
	public IntegerFieldInput inTotal;
						
	public Formulario f;
	
	public LabelComponent lbltotal;
	
	public ButtonComponent boton;
	
	public ProductoEntity productoqueso;
	public ProductoEntity productomanteq;
	//public List<Integer> totales;
	
	public Input1 inExterno;
	
	protected Cap200Entity miembro;
			
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();	
	//protected final AbstractP20Aialog fragmento;
	protected final Cap2600ADialog fragmento;
	
	public Cap2600B3Dialog(Cap2600ADialog fragmento,Input1 inex) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
		this.inExterno = inex;
	}
	
	@Override
	protected void buildFields() throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
			
			}
		});	
		
		
		OnCambioValor1Listener listener = new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				String slechemes= inLechemes.getValor() == null ? "" : inLechemes.getValor();
			    String sproductomes = inProductomes.getValor() == null ? "" : inProductomes.getValor();
			    double dlechemes=0, dproductomes=0;
			    int total = 0;
			    double da= 0;
			    if(!slechemes.isEmpty() && !sproductomes.isEmpty()) {
			    	dlechemes = Double.parseDouble(slechemes);
			    	dproductomes = Double.parseDouble(sproductomes);
			    	if(dproductomes!=0 &&  dlechemes!=0) {
			    	da = dlechemes/dproductomes;
			    	da = Math.round(da);
			    	total = (int)da;
			    	total = (int)Math.round(dlechemes/dproductomes);
			    	inTotal.setValor(""+total);
			    	}
			    	else {
			    		inTotal.setValor("0");
			    	}
			    }
			    else {
			    	inTotal.setValor("0");
			    }
			    
			}
		};
		
		txtLechemes = iniciaCampo(txtLechemes);
		configuraDecimalField(txtLechemes);
		inLechemes = iniciaInput(txtLechemes,inLechemes);
		inLechemes.setOnCambioTextoListener(listener);
		inLechemes.setRequerido(true);
		
		txtProductomes = iniciaCampo(txtProductomes);
		configuraDecimalField(txtProductomes);
		inProductomes = iniciaInput(txtProductomes,inProductomes);
		inProductomes.setOnCambioTextoListener(listener);
		inProductomes.setRequerido(true);
		
		txtTotal = new IntegerField(getActivity()).size(altoComponente, 120);
		txtTotal.readOnly();
		inTotal = new IntegerFieldInput(txtTotal);
		

	}
	
	
	@Override
	protected boolean onAceptar() throws Exception {
			//((Cap20Fragment_001)getParent()).limpiarGrupoProgramas();
		//String vtotal=intotal.getValor()== null ? "0" : intotal.getValor();
		/*if(vtotal.isEmpty())
			vtotal = "0";*/
		
	/*	String cant = inProductomes.getValor();
		double dcant = Double.parseDouble(cant);
		double prod=0;
		int total = 0;*/
		/*if(productoqueso!=null)
			prod = Double.parseDouble(productoqueso.cantidad);
		if(productomanteq!=null)
			prod = Double.parseDouble(productomanteq.cantidad);
		*/
		//prod = Double.parseDouble(inLechemes.getValor());
		
		//total = (int)Math.round(prod/dcant);
		enaho02Service.deleteCalculos(miembro, "2600", "99", 1);
		
		Double dCantidad = inProductomes.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inProductomes.getValor());
		if (inProductomes.getValor().equals("")) {
			
			Cap2600ADialog d = (Cap2600ADialog) getParent();
			d.fragmento.getCuestionarioContext().mostrarMensaje("Debe de ingresar los valores requeridos");
			return false;
		}
		else {
			if (dCantidad>=0) {
				enaho02Service.insertarCalculos( miembro, "2600", "99", 1, 1, Double.valueOf(inProductomes.getValor()), Double.valueOf("0.0"));
			}
			inExterno.setValor(""+inTotal.getValor());
			return true;
		}

	}
	
	
	@Override
	protected void onCerrar() throws Exception {
		
		//((AbstractP20Aialog)getParent()).cargarValor(""+calcularTotal());
		fragmento.estadoVentana();
		super.onCerrar();
	}
	

	
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		
		miembro = ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();
		Log.d("miembro", "miembro: "+miembro.p201);
		List<CAMPOENA02_DETALLECALCULO> lista = enaho02Service.findDetalleCalculo(miembro, "2600", "99", 1);
		Log.d("lista", "lista: "+lista.size());
		if (lista.size()!=0) {
			inProductomes.setValor(lista.get(0).getiCantidad().toString());
		}
		if(productoqueso!=null)
			inLechemes.setValor(productoqueso.cantidad);
		if(productomanteq!=null)
			inLechemes.setValor(productomanteq.cantidad);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2600sub3b, txtLechemes));
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2600sub3a, txtProductomes));////////
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2600p2_total, txtTotal));
		//contenedor.addView(createQuestionSection(0, ));		
		//contenedor.addView(createQuestionSection(0, gridResultado.component()));		
		//lyprincipal = contenedor;
	}
	
	public DecimalField iniciaCampo(DecimalField ifield) {
		ifield = new DecimalField(getActivity()).decimales(2);
		configuraDecimalField(ifield);
	return ifield;
}


	public DecimalFieldInput iniciaInput(DecimalField ifield,DecimalFieldInput ifieldinput) {
	ifieldinput = new DecimalFieldInput(ifield);
	return ifieldinput;
	}

	public void configuraDecimalField(DecimalField campo) {
		campo.setTextSize(16);
		//campo.setDecimales(2);
		campo.size(altoComponente, 110);		
		campo.negrita();			
	}	

	
	public ProductoEntity getProductoqueso() {
		return productoqueso;
	}

	public void setProductoqueso(ProductoEntity productoqueso) {
		this.productoqueso = productoqueso;
	}

	public ProductoEntity getProductomanteq() {
		return productomanteq;
	}

	public void setProductomanteq(ProductoEntity productomanteq) {
		this.productomanteq = productomanteq;
	}	
	
}
