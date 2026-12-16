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

public class P2400LDialog
extends DialogFragmentComponentWithoutXML
{
	GridComponentEnaho grid2400;
	
	@FieldAnnotation(orderIndex = 1)
	public IntegerField txtP2400L1;
	Input1 inP2400L1;
	
	@FieldAnnotation(orderIndex = 2)
	public IntegerField txtP2400L2;
	Input1 inP2400L2;
	
	@FieldAnnotation(orderIndex = 3)
	public IntegerField txtP2400L3;
	Input1 inP2400L3;
	
	@FieldAnnotation(orderIndex = 4)
	public IntegerField txtP2400L4;
	Input1 inP2400L4;
	
	@FieldAnnotation(orderIndex = 5)
	public IntegerField txtP2400L5;
	Input1 inP2400L5;
	
	@FieldAnnotation(orderIndex = 6)
	public IntegerField txtP2400L6;
	Input1 inP2400L6;
	
	public IntegerField txtP2400L;
	Input1 inP2400L;
	
	Formulario f;
	
	private final Cap2400Fragment_001 fragmento;
	protected Cap200Entity miembro;
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();	
	
	public P2400LDialog(Cap2400Fragment_001 fragmento) {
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
		
		OnCambioValor1Listener listenerl = new OnCambioValor1Listener() {			
			@Override			
			public void onCambioValor(String valor) throws Exception {							
				if ( inP2400L1.getValor() !=null && !inP2400L1.isVacio() && inP2400L2.getValor() != null && !inP2400L2.isVacio() &&
					 inP2400L3.getValor() !=null && !inP2400L3.isVacio() && inP2400L4.getValor() != null && !inP2400L4.isVacio() &&	
					 inP2400L5.getValor() !=null && !inP2400L5.isVacio() && inP2400L6.getValor() != null && !inP2400L6.isVacio()	) {								
				    int n2400L1 = Integer.parseInt(inP2400L1.getValor());
				    int n2400L2 = Integer.parseInt(inP2400L2.getValor());
				    int n2400L3 = Integer.parseInt(inP2400L3.getValor());
				    int n2400L4 = Integer.parseInt(inP2400L4.getValor());
				    int n2400L5 = Integer.parseInt(inP2400L5.getValor());
				    int n2400L6 = Integer.parseInt(inP2400L6.getValor());
				    String val = String.valueOf((int)(n2400L1+n2400L2+n2400L3+n2400L4+n2400L5+n2400L6));
				    inP2400L.setValor(val);				    
				    }
					else {
						inP2400L.setValor("0");
					}
			}
		};
		
		grid2400 = new GridComponentEnaho(this.getActivity(),2);
		Integer widthComp1 = 400;
		Integer widthComp3 = 180;
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400l1, altoComponente, widthComp1);
		txtP2400L1 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);
		txtP2400L1.setHint("S/.");
		inP2400L1 =  new EditTextInput(txtP2400L1)
		.setOnCambioTextoListener(listenerl)
		.setMinimo(0);
		grid2400.addComponent(txtP2400L1);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400l2, altoComponente, widthComp1);
		txtP2400L2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);  
		txtP2400L2.setHint("S/.");
		inP2400L2 =  new EditTextInput(txtP2400L2)
		.setOnCambioTextoListener(listenerl)
		.setMinimo(0);		
		grid2400.addComponent(txtP2400L2);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400l3, altoComponente, widthComp1);
		txtP2400L3 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);
		txtP2400L3.setHint("S/.");
		inP2400L3 =  new EditTextInput(txtP2400L3)
		.setOnCambioTextoListener(listenerl)
		.setMinimo(0);
		grid2400.addComponent(txtP2400L3);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400l4, altoComponente+15, widthComp1);
		txtP2400L4 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);  
		txtP2400L4.setHint("S/.");
		inP2400L4 =  new EditTextInput(txtP2400L4)
		.setOnCambioTextoListener(listenerl)
		.setMinimo(0);		
		grid2400.addComponent(txtP2400L4);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400l5, altoComponente, widthComp1);
		txtP2400L5 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);
		txtP2400L5.setHint("S/.");
		inP2400L5 =  new EditTextInput(txtP2400L5)
		.setOnCambioTextoListener(listenerl)
		.setMinimo(0);
		grid2400.addComponent(txtP2400L5);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400l6, altoComponente, widthComp1);
		txtP2400L6 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);  
		txtP2400L6.setHint("S/.");
		inP2400L6 =  new EditTextInput(txtP2400L6)
		.setOnCambioTextoListener(listenerl)
		.setMinimo(0);		
		grid2400.addComponent(txtP2400L6);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400t, altoComponente+15, widthComp1);
		txtP2400L = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7).readOnly();  
		txtP2400L.setHint("S/.");
		inP2400L =  new EditTextInput(txtP2400L)		
		.setMinimo(0);
		f.agregar("P2400L", inP2400L);
		grid2400.addComponent(1,txtP2400L);
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2400p1,grid2400.component()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		miembro = ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();
		List<CAMPOENA02_DETALLECALCULO> lista = enaho02Service.findDetalleCalculo(miembro, "2400", "1", 5);
		if (lista.size()!=0) {
			inP2400L1.setValor(lista.get(0).getiCantidad().toString());
			inP2400L2.setValor(lista.get(1).getiCantidad().toString());
			inP2400L3.setValor(lista.get(2).getiCantidad().toString());
			inP2400L4.setValor(lista.get(3).getiCantidad().toString());
			inP2400L5.setValor(lista.get(4).getiCantidad().toString());
			inP2400L6.setValor(lista.get(5).getiCantidad().toString());
		}
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		
		enaho02Service.deleteCalculos(miembro, "2400", "1", 5);
		
		Double dCantidad1 = inP2400L1.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2400L1.getValor());
		Double dCantidad2 = inP2400L2.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2400L2.getValor());
		Double dCantidad3 = inP2400L3.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2400L3.getValor());
		Double dCantidad4 = inP2400L4.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2400L4.getValor());
		Double dCantidad5 = inP2400L5.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2400L5.getValor());
		Double dCantidad6 = inP2400L6.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2400L6.getValor());
		
		if (inP2400L1.getValor().equals("")||inP2400L2.getValor().equals("")||inP2400L3.getValor().equals("")||
			inP2400L4.getValor().equals("")||inP2400L5.getValor().equals("")||inP2400L6.getValor().equals("")) {
			fragmento.getCuestionarioContext().mostrarMensaje("Ingrese los campos requeridos");
			return false;
		}
		else {
			if (dCantidad1>=0 && dCantidad2>=0 && dCantidad3>=0 && dCantidad4>=0 && dCantidad5>=0 && dCantidad6>=0) {
				enaho02Service.insertarCalculos(miembro, "2400", "1", 5, 1, Double.valueOf(inP2400L1.getValor()), Double.valueOf("0.0"));
				enaho02Service.insertarCalculos(miembro, "2400", "1", 5, 2, Double.valueOf(inP2400L2.getValor()), Double.valueOf("0.0"));
				enaho02Service.insertarCalculos(miembro, "2400", "1", 5, 3, Double.valueOf(inP2400L3.getValor()), Double.valueOf("0.0"));
				enaho02Service.insertarCalculos(miembro, "2400", "1", 5, 4, Double.valueOf(inP2400L4.getValor()), Double.valueOf("0.0"));
				enaho02Service.insertarCalculos(miembro, "2400", "1", 5, 5, Double.valueOf(inP2400L5.getValor()), Double.valueOf("0.0"));
				enaho02Service.insertarCalculos(miembro, "2400", "1", 5, 6, Double.valueOf(inP2400L6.getValor()), Double.valueOf("0.0"));
			}
			fragmento.onSelectedP200L(inP2400L.getValor());
			return f.guardar();
		}
	}
	
	@Override
	protected void onCerrar() throws Exception {
		super.onCerrar();
	}	

	
}
