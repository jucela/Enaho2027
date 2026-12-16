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

public class P2400BDialog
extends DialogFragmentComponentWithoutXML
{
	GridComponentEnaho grid2400;
	
	public IntegerField txtP2400B;
	Input1 inP2400B;
	
	public IntegerField txtP2400B1;
	Input1 inP2400B1;
	
	@FieldAnnotation(orderIndex = 1)
	public IntegerField txtP2400B2;
	Input1 inP2400B2;
	
	Formulario f;
	private Hogar hogar;
	protected Cap200Entity miembro;
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();	
	
	private final Cap2400Fragment_001 fragmento;
	
	public P2400BDialog(Cap2400Fragment_001 fragmento) {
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
		
		OnCambioValor1Listener listenerb = new OnCambioValor1Listener() {			
			@Override			
			public void onCambioValor(String valor) throws Exception {							
				if (   inP2400B1.getValor() !=null && !inP2400B1.isVacio() 
						&& inP2400B2.getValor() != null && !inP2400B2.isVacio()) {								
				    int n2400B1 = Integer.parseInt(inP2400B1.getValor());
				    int n2400B2 = Integer.parseInt(inP2400B2.getValor());
				    String val = String.valueOf((int)(n2400B1+n2400B2));
				    inP2400B.setValor(val);				    
				    }
					else {
						inP2400B.setValor("0");
					}
			}
		};
		
		grid2400 = new GridComponentEnaho(this.getActivity(),2);
		Integer widthComp1 = 300;
		Integer widthComp3 = 180;		
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400b1, altoComponente, widthComp1);
		txtP2400B1 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7).readOnly();
		inP2400B1 =  new EditTextInput(txtP2400B1)
		.setMinimo(0);
		grid2400.addComponent(txtP2400B1);		
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400b2, altoComponente, widthComp1);
		txtP2400B2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);  
		txtP2400B2.setHint("S/.");
		inP2400B2 =  new EditTextInput(txtP2400B2)
		.setOnCambioTextoListener(listenerb)
		.setMinimo(0);		
		grid2400.addComponent(txtP2400B2);
		
		grid2400.agregarLabelComponent(R.string.campoena02_cap_2400t, altoComponente, widthComp1);
		txtP2400B = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7).readOnly();  
		txtP2400B.setHint("S/.");
		inP2400B =  new EditTextInput(txtP2400B)		
		.setMinimo(0);
		f.agregar("P2400B", inP2400B);
		grid2400.addComponent(1,txtP2400B);
		//f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2400p1,grid2400.component()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro = ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();
		inP2400B1.setValor(enaho02Service.sumaSemillaCap2100(hogar, miembro.p201));
		
		List<CAMPOENA02_DETALLECALCULO> lista = enaho02Service.findDetalleCalculo(miembro, "2400", "1", 2);
		if (lista.size()!=0) {
			inP2400B2.setValor(lista.get(0).getiCantidad().toString());
		}
		
		
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		fragmento.onSelectedP200B(inP2400B.getValor());
		
		enaho02Service.deleteCalculos(miembro, "2400", "1", 2);
		
		Double dCantidad = inP2400B2.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2400B2.getValor());
		if (inP2400B2.getValor().equals("")) {
			fragmento.getCuestionarioContext().mostrarMensaje("Ingrese los campos requeridos");
			return false;
		}
		else {
			if (dCantidad>=0) {
				enaho02Service.insertarCalculos( miembro, "2400", "1", 2, 1, Double.valueOf(inP2400B2.getValor()), Double.valueOf("0.0"));
			}
			return f.guardar();
		}
		
	}
	
	@Override
	protected void onCerrar() throws Exception {
		super.onCerrar();
	}	
	
}
