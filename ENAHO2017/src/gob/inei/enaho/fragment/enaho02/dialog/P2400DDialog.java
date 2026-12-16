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

public class P2400DDialog
extends DialogFragmentComponentWithoutXML
{
	GridComponentEnaho grid2400;

	@FieldAnnotation(orderIndex = 1)
	public IntegerField txtP2400D1;
	Input1 inP2400D1;
	
	@FieldAnnotation(orderIndex = 2)
	public IntegerField txtP2400D2;
	Input1 inP2400D2;
	
	@FieldAnnotation(orderIndex = 3)
	public IntegerField txtP2400D3;
	Input1 inP2400D3;
	
	@FieldAnnotation(orderIndex = 4)
	public IntegerField txtP2400D4;
	Input1 inP2400D4;	
	
	public IntegerField txtP2400D;
	Input1 inP2400D;
	
	Formulario f;
	
	private final Cap2400Fragment_001 fragmento;
	protected Cap200Entity miembro;
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();	
	
	public P2400DDialog(Cap2400Fragment_001 fragmento) {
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
		
		OnCambioValor1Listener listenerd = new OnCambioValor1Listener() {			
			@Override			
			public void onCambioValor(String valor) throws Exception {							
				if ( inP2400D1.getValor() !=null && !inP2400D1.isVacio() && inP2400D2.getValor() != null && !inP2400D2.isVacio() &&
					 inP2400D3.getValor() !=null && !inP2400D3.isVacio() && inP2400D4.getValor() != null && !inP2400D4.isVacio()	) {								
				    int n2400D1 = Integer.parseInt(inP2400D1.getValor());
				    int n2400D2 = Integer.parseInt(inP2400D2.getValor());
				    int n2400D3 = Integer.parseInt(inP2400D3.getValor());
				    int n2400D4 = Integer.parseInt(inP2400D4.getValor());
				    String val = String.valueOf((int)(n2400D1+n2400D2+n2400D3+n2400D4));
				    inP2400D.setValor(val);				    
				    }
					else {
						inP2400D.setValor("0");
					}
			}
		};
		
		grid2400 = new GridComponentEnaho(this.getActivity(),2);
		Integer widthComp1 = 400;
		Integer widthComp3 = 180;
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400d1, altoComponente, widthComp1);
		txtP2400D1 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);
		txtP2400D1.setHint("S/.");
		inP2400D1 =  new EditTextInput(txtP2400D1)
		.setOnCambioTextoListener(listenerd)
		.setMinimo(0);
		grid2400.addComponent(txtP2400D1);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400d2, altoComponente, widthComp1);
		txtP2400D2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);  
		txtP2400D2.setHint("S/.");
		inP2400D2 =  new EditTextInput(txtP2400D2)
		.setOnCambioTextoListener(listenerd)
		.setMinimo(0);		
		grid2400.addComponent(txtP2400D2);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400d3, altoComponente, widthComp1);
		txtP2400D3 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);
		txtP2400D3.setHint("S/.");
		inP2400D3 =  new EditTextInput(txtP2400D3)
		.setOnCambioTextoListener(listenerd)
		.setMinimo(0);
		grid2400.addComponent(txtP2400D3);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400d4, altoComponente, widthComp1);
		txtP2400D4 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);  
		txtP2400D4.setHint("S/.");
		inP2400D4 =  new EditTextInput(txtP2400D4)
		.setOnCambioTextoListener(listenerd)
		.setMinimo(0);		
		grid2400.addComponent(txtP2400D4);

		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400t, altoComponente+15, widthComp1);
		txtP2400D = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7).readOnly();  
		txtP2400D.setHint("S/.");
		inP2400D =  new EditTextInput(txtP2400D)
		.setMinimo(0);
		f.agregar("P2400D", inP2400D);
		grid2400.addComponent(1,txtP2400D);
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2400p1,grid2400.component()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		
		miembro = ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();
		List<CAMPOENA02_DETALLECALCULO> lista = enaho02Service.findDetalleCalculo(miembro, "2400", "1", 7);
		if (lista.size()!=0) {
			inP2400D1.setValor(lista.get(0).getiCantidad().toString());
			inP2400D2.setValor(lista.get(1).getiCantidad().toString());
			inP2400D3.setValor(lista.get(2).getiCantidad().toString());
			inP2400D4.setValor(lista.get(3).getiCantidad().toString());
		}
		
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		enaho02Service.deleteCalculos(miembro, "2400", "1", 7);
		
		Double dCantidad1 = inP2400D1.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2400D1.getValor());
		Double dCantidad2 = inP2400D2.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2400D2.getValor());
		Double dCantidad3 = inP2400D3.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2400D3.getValor());
		Double dCantidad4 = inP2400D4.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2400D4.getValor());
		
		if (inP2400D1.getValor().equals("")||inP2400D2.getValor().equals("")||inP2400D3.getValor().equals("")||inP2400D4.getValor().equals("")) {
			fragmento.getCuestionarioContext().mostrarMensaje("Ingrese los campos requeridos");
			return false;
		}
		else {
			if (dCantidad1>=0 && dCantidad2>=0 && dCantidad3>=0 && dCantidad4>=0) {
				enaho02Service.insertarCalculos(miembro, "2400", "1", 7, 1, Double.valueOf(inP2400D1.getValor()), Double.valueOf("0.0"));
				enaho02Service.insertarCalculos(miembro, "2400", "1", 7, 2, Double.valueOf(inP2400D2.getValor()), Double.valueOf("0.0"));
				enaho02Service.insertarCalculos(miembro, "2400", "1", 7, 3, Double.valueOf(inP2400D3.getValor()), Double.valueOf("0.0"));
				enaho02Service.insertarCalculos(miembro, "2400", "1", 7, 4, Double.valueOf(inP2400D4.getValor()), Double.valueOf("0.0"));
			}
			fragmento.onSelectedP200D(inP2400D.getValor());
			return f.guardar();
		}
	}
	
	@Override
	protected void onCerrar() throws Exception {
		super.onCerrar();
	}	

	
}
