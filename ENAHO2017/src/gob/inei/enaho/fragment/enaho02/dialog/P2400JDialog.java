package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho02.Cap2400Fragment_001;
import gob.inei.enaho.model.domain.persona.Hogar;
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

public class P2400JDialog
extends DialogFragmentComponentWithoutXML
{
	GridComponentEnaho grid2400;
	
	@FieldAnnotation(orderIndex = 1)
	public IntegerField txtP2400J1;
	Input1 inP2400J1;
	
	@FieldAnnotation(orderIndex = 2)
	public IntegerField txtP2400J2;
	Input1 inP2400J2;
	
	public IntegerField txtP2400J;
	Input1 inP2400J;

	
	Formulario f;
	private Hogar hogar;
	protected Cap200Entity miembro;
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();	
	
	private final Cap2400Fragment_001 fragmento;
	
	public P2400JDialog(Cap2400Fragment_001 fragmento) {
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
		
		OnCambioValor1Listener listenerj = new OnCambioValor1Listener() {			
			@Override			
			public void onCambioValor(String valor) throws Exception {							
				if (   inP2400J1.getValor() !=null && !inP2400J1.isVacio() 
						&& inP2400J2.getValor() != null && !inP2400J2.isVacio()) {								
				    int n2400J1 = Integer.parseInt(inP2400J1.getValor());
				    int n2400J2 = Integer.parseInt(inP2400J2.getValor());
				    String val = String.valueOf((int)(n2400J1+n2400J2));
				    inP2400J.setValor(val);				    
				    }
					else {
						inP2400J.setValor("0");
					}
			}
		};
		
		grid2400 = new GridComponentEnaho(this.getActivity(),2);
		Integer widthComp1 = 400;
		Integer widthComp3 = 180;
		
		
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400j1, altoComponente+25, widthComp1);
		txtP2400J1 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7).readOnly();
		inP2400J1 =  new EditTextInput(txtP2400J1)
		.setMinimo(0);
		grid2400.addComponent(txtP2400J1);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400j2, altoComponente, widthComp1);
		txtP2400J2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);  
		txtP2400J2.setHint("S/.");
		inP2400J2 =  new EditTextInput(txtP2400J2)
		.setOnCambioTextoListener(listenerj)
		.setMinimo(0);		
		grid2400.addComponent(txtP2400J2);		
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400t, altoComponente+15, widthComp1);
		txtP2400J = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7).readOnly();  
		txtP2400J.setHint("S/.");
		inP2400J = new EditTextInput(txtP2400J)
		.setMinimo(0);
		f.agregar("P2400J", inP2400J);
		grid2400.addComponent(1,txtP2400J);
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2400p1,grid2400.component()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {

		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro = ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();
		inP2400J1.setValor(enaho02Service.sumaSubProductosCap2100(hogar, miembro.p201));
		
		List<CAMPOENA02_DETALLECALCULO> lista = enaho02Service.findDetalleCalculo(miembro, "2400", "1", 10);
		if (lista.size()!=0) {
			inP2400J2.setValor(lista.get(0).getiCantidad().toString());
		}
	}

	@Override
	protected boolean onAceptar() throws Exception {

		enaho02Service.deleteCalculos(miembro, "2400", "1", 10);
		
		Double dCantidad = inP2400J2.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2400J2.getValor());
		
		if (inP2400J2.getValor().equals("")) {
			fragmento.getCuestionarioContext().mostrarMensaje("Ingrese los campos requeridos");
			return false;
		}
		else {
			if (dCantidad>=0) {
				enaho02Service.insertarCalculos(miembro, "2400", "1", 10, 1, Double.valueOf(inP2400J2.getValor()), Double.valueOf("0.0"));
			}
			fragmento.onSelectedP200J(inP2400J.getValor());
			return f.guardar();
		}
	}
	
	@Override
	protected void onCerrar() throws Exception {
		super.onCerrar();
	}	
}