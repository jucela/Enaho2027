package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho02Fragment;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public abstract class AbstractP2700BDialog<T extends Enaho02Fragment>
extends DialogFragmentComponentWithoutXML
{
	LinearLayout lyprincipal;
	LinearLayout lydetalle;
	LinearLayout lytotal;
	
	
	
	@FieldAnnotation(orderIndex=1)
	public IntegerField valor;
	protected IntegerFieldInput invalor;
	
	public IntegerField valor2100;
	protected IntegerFieldInput invalor2100;
	
	public IntegerField total;
	protected IntegerFieldInput intotal;
	
	
	protected Formulario f;
	
	public LabelComponent lbltotal;
	
	//public ButtonComponent boton;
	
	GridComponentEnaho grid2700;
	

	
	public Input1 inExterno;
	
	public String total_semillas;
	protected Cap200Entity miembro;
	public final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	//private final HogarService hogarService = AppContext.getServices().getHogarService();
		
	//protected final AbstractP20Aialog fragmento;
	protected final T fragmento;
	
	public AbstractP2700BDialog(T fragmento,Input1 inex,String total_semillas) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
		this.inExterno = inex;
		this.total_semillas = total_semillas;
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

					if(invalor.getValor()!=null && !invalor.isVacio() && invalor2100.getValor() != null && !invalor2100.isVacio()) {								
					
					int total = 0;	
				    int ivalor = Integer.parseInt(invalor.getValor());				    
				    int ivalor2100 = Integer.parseInt(invalor2100.getValor());
				    				  
				    total = ivalor + ivalor2100; 				   
				    				    
				    String val = String.valueOf(total);
				    intotal.setValor(val);
				   
				    //inE14GG.requestFocus();
				    }
					else {
						intotal.setValor("0");						
					}
			}
		};		
		
		valor = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 150);
		valor.setHint("valor S/.");
		invalor = (IntegerFieldInput) new IntegerFieldInput(valor);
		invalor.setLongitudMaxima(6);
		invalor	
		.setOnCambioTextoListener(listener)
		//.setOnCambioValorListener(listener)
		;		
		
		
		valor2100 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 150);
		valor2100.setHint("valor S/.");
		invalor2100 = (IntegerFieldInput) new IntegerFieldInput(valor2100);		
		invalor2100.setSoloLectura(true);
		invalor2100	
		.setOnCambioTextoListener(listener)
		//.setOnCambioValorListener(listener)
		;		
		
		total = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 150);
		intotal = (IntegerFieldInput)new IntegerFieldInput(total);
		intotal.setSoloLectura(true);
		
		
		grid2700 = new GridComponentEnaho(this.getActivity(),2);		
		grid2700.agregarLabelComponent(R.string.campoena02_cap_2700p0_comprado, altoComponente, 300);
		grid2700.addComponent(valor);
		grid2700.agregarLabelComponent(R.string.campoena02_cap_2700p0_total_2100, altoComponente+15, 300);
		grid2700.addComponent(valor2100);
		grid2700.agregarLabelComponent(R.string.campoena02_cap_2700p0_total_semilla, altoComponente, 300);
		grid2700.addComponent(total);
				
		
	 f.setRequeridoInicial(true);
	}
	
	
	public LinearLayout linearLayout() {
		return new LinearLayout(this.getActivity());
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
			//((Cap20Fragment_001)getParent()).limpiarGrupoProgramas();
		enaho02Service.deleteCalculos(miembro, "2700", "1", 1);
		Double dCantidad = invalor.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(invalor.getValor());
		
		if (dCantidad>=0) {
			enaho02Service.insertarCalculos(miembro, "2700", "1", 1, 1, dCantidad, Double.valueOf("0.0"));
		}
		
		inExterno.setValor(""+calcularTotal());
		return true;
	}
		
	
	@Override
	protected void onCerrar() throws Exception {
		
		//((AbstractP20Aialog)getParent()).cargarValor(""+calcularTotal());
		super.onCerrar();
	}
	
	public int calcularTotal() throws Exception {
		int suma=0;
		
		String svalor = invalor.getValor();
		String svalor2100 = invalor2100.getValor();
		int ivalor= 0;
		int ivalor2100= 0;
		
		if(!svalor.isEmpty())
			ivalor=Integer.parseInt(svalor);
		if(!svalor2100.isEmpty())
			ivalor2100=Integer.parseInt(svalor2100);
		
		suma = ivalor+ivalor2100;
		
		intotal.setValor(""+suma);
		return suma;
	}
	

	
}
