package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho02.Cap2400Fragment_001;
import gob.inei.enaho.model.entity.CAMPOENA02_DETALLECALCULO;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.util.List;

import util.android.form.respuesta.EditTextInput;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class P2400CDialog
extends DialogFragmentComponentWithoutXML
{
	GridComponentEnaho grid2400;
	
	

	@FieldAnnotation(orderIndex = 1)
	public IntegerField txtP2400C1;
	Input1 inP2400C1;
	
	@FieldAnnotation(orderIndex = 2)
	public IntegerField txtP2400C2;
	Input1 inP2400C2;
	
	public IntegerField txtP2400C;
	Input1 inP2400C;
	
	Formulario f;
	
	private final Cap2400Fragment_001 fragmento;
	protected Cap200Entity miembro;
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();	
	
	public P2400CDialog(Cap2400Fragment_001 fragmento) {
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
			}
		});
		
		OnCambioValor1Listener listenerc = new OnCambioValor1Listener() {			
			@Override			
			public void onCambioValor(String valor) throws Exception {							
				if (   inP2400C1.getValor() !=null && !inP2400C1.isVacio() 
						&& inP2400C2.getValor() != null && !inP2400C2.isVacio()) {								
				    int n2400C1 = Integer.parseInt(inP2400C1.getValor());
				    int n2400C2 = Integer.parseInt(inP2400C2.getValor());
				    String val = String.valueOf((int)(n2400C1+n2400C2));
				    inP2400C.setValor(val);				    
				    }
					else {
						inP2400C.setValor("0");
					}
			}
		};
		
		grid2400 = new GridComponentEnaho(this.getActivity(),2);
		Integer widthComp1 = 400;
		Integer widthComp3 = 180;
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400c1, altoComponente, widthComp1);
		txtP2400C1 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);
		txtP2400C1.setHint("S/.");
		inP2400C1 =  new EditTextInput(txtP2400C1)
		.setOnCambioTextoListener(listenerc)
		.setMinimo(0);
		grid2400.addComponent(txtP2400C1);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400c2, altoComponente, widthComp1);
		txtP2400C2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);  
		txtP2400C2.setHint("S/.");
		inP2400C2 =  new EditTextInput(txtP2400C2)
		.setOnCambioTextoListener(listenerc)
		.setMinimo(0);		
		grid2400.addComponent(txtP2400C2);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400t, altoComponente, widthComp1);
		txtP2400C = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7).readOnly();  
		txtP2400C.setHint("S/.");
		inP2400C =  new EditTextInput(txtP2400C)
		.setMinimo(0);
		grid2400.addComponent(1,txtP2400C);
		f.agregar("P2400C", inP2400C);
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2400p1,grid2400.component()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		
		miembro = ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();
		List<CAMPOENA02_DETALLECALCULO> lista = enaho02Service.findDetalleCalculo(miembro, "2400", "1", 3);
		if (lista.size()!=0) {
			inP2400C1.setValor(lista.get(0).getiCantidad().toString());
			inP2400C2.setValor(lista.get(1).getiCantidad().toString());
		}
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		
		enaho02Service.deleteCalculos(miembro, "2400", "1", 3);
		
		Double dCantidad1 = inP2400C1.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2400C1.getValor());
		Double dCantidad2 = inP2400C2.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2400C2.getValor());
		
		if (inP2400C1.getValor().equals("")||inP2400C2.getValor().equals("")) {
			fragmento.getCuestionarioContext().mostrarMensaje("Ingrese los campos requeridos");
			return false;
		}
		else {
			if (dCantidad1>=0 && dCantidad2 >= 0) {
				enaho02Service.insertarCalculos(miembro, "2400", "1", 3, 1, Double.valueOf(inP2400C1.getValor()), Double.valueOf("0.0"));
				enaho02Service.insertarCalculos(miembro, "2400", "1", 3, 2, Double.valueOf(inP2400C2.getValor()), Double.valueOf("0.0"));
			}
			fragmento.onSelectedP200C(inP2400C.getValor());
			return f.guardar();
		}
		

		
		
	}
	
	@Override
	protected void onCerrar() throws Exception {
		super.onCerrar();
	}	

	
}
