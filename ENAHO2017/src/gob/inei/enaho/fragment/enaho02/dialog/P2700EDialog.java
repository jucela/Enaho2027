package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho02.Cap2700Fragment_001;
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

public class P2700EDialog
extends DialogFragmentComponentWithoutXML
{
	GridComponentEnaho grid2700;
	
	@FieldAnnotation(orderIndex = 1)
	public IntegerField txtP2700E1;
	Input1 inP2700E1;
	
	@FieldAnnotation(orderIndex = 2)
	public IntegerField txtP2700E2;
	Input1 inP2700E2;
	
	public IntegerField txtP2700E;
	Input1 inP2700E;

	
	Formulario f;
	private Hogar hogar;
	protected Cap200Entity miembro;
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	private final Cap2700Fragment_001 fragmento;
	
	public P2700EDialog(Cap2700Fragment_001 fragmento) {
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
				if (   inP2700E1.getValor() !=null && !inP2700E1.isVacio() 
						&& inP2700E2.getValor() != null && !inP2700E2.isVacio()) {								
				    int n2400J1 = Integer.parseInt(inP2700E1.getValor());
				    int n2400J2 = Integer.parseInt(inP2700E2.getValor());
				    String val = String.valueOf((int)(n2400J1+n2400J2));
				    inP2700E.setValor(val);				    
				    }
					else {
						inP2700E.setValor("0");
					}
			}
		};
		
		grid2700 = new GridComponentEnaho(this.getActivity(),2);
		Integer widthComp1 = 400;
		Integer widthComp3 = 180;
		
		
		
		grid2700.agregarLabelComponent(R.string.campoena02_cap_2700p0_e1, altoComponente+15, widthComp1);
		txtP2700E1 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7).readOnly();
		inP2700E1 =  new EditTextInput(txtP2700E1)
		.setMinimo(0);
		grid2700.addComponent(txtP2700E1);
		
		grid2700.agregarLabelComponent(R.string.campoena02_cap_2700p0_e2, altoComponente, widthComp1);
		txtP2700E2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7);  
		txtP2700E2.setHint("S/.");
		inP2700E2 =  new EditTextInput(txtP2700E2)
		.setOnCambioTextoListener(listenerj)
		.setMinimo(0);		
		grid2700.addComponent(txtP2700E2);		
		
		grid2700.agregarLabelComponent(R.string.campoena02_cap_2700t, altoComponente+15, widthComp1);
		txtP2700E = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, widthComp3).maxLength(7).readOnly();  
		txtP2700E.setHint("S/.");
		inP2700E = new EditTextInput(txtP2700E)
		.setMinimo(0);
		f.agregar("P2400J", inP2700E);
		grid2700.addComponent(1,txtP2700E);
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2400p1,grid2700.component()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {

		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro = ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();
		inP2700E1.setValor(enaho02Service.sumaSubProductosCap2500(hogar, miembro.p201));
		
		List<CAMPOENA02_DETALLECALCULO> lista = enaho02Service.findDetalleCalculo(miembro, "2700", "1", 5);
		if (lista.size()!=0) {
			inP2700E2.setValor(lista.get(0).getiCantidad().toString());
		}
	}

	@Override
	protected boolean onAceptar() throws Exception {

		enaho02Service.deleteCalculos(miembro, "2700", "1", 5);
		
		Double dCantidad = inP2700E2.getValor().equals("")? Double.valueOf("0.0") : Double.valueOf(inP2700E2.getValor());
		
		if (dCantidad>=0) {
			enaho02Service.insertarCalculos(miembro, "2700", "1", 5, 1, Double.valueOf(inP2700E2.getValor()), Double.valueOf("0.0"));
		}

		fragmento.onSelectedP200J(inP2700E.getValor());
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		super.onCerrar();
	}	
}