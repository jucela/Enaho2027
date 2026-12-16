package gob.inei.enaho.dnce.components.input;

import android.widget.LinearLayout;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.enaho.dnce.components.FragmentFormDNCE;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class CheckGroupOtherFieldInputDialog
extends DialogFragmentComponentWithoutXML
{
	
	private final SubItems subitems;
	private Formulario f;
	public CheckGroupOtherField cg;
	Input1 in;
	private FragmentFormDNCE ff;
		
	public CheckGroupOtherFieldInputDialog(SubItems subitems) {
		this.subitems = subitems;
		this.setParent(subitems.getFragmento());
		
		if(this.getParent() instanceof FragmentFormDNCE )
			ff = (FragmentFormDNCE) subitems.getFragmento();		
	}
			
	@Override
	protected void buildFields() throws Exception {
		f = new Formulario(ff.getCuestionarioContext()); 
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				subitems.onGuardar(reg);
			}
		});
		
		cg = new CheckGroupOtherField(this.getActivity(),"0",altoComponente,WRAP_CONTENT);
		CheckGroupOtherFieldInput cgi = new CheckGroupOtherFieldInput(cg);
		in = cgi;
		subitems.definirCheckGroup(cgi);		
		//getBtnAceptar().setVisibility(View.GONE);
		f.agregar(in);	
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		String texto = subitems.getEtiquetaCheckGroupOtherField();
		if(texto==null)
			contenedor.addView(createQuestionSection(cg));
		else
			contenedor.addView(createQuestionSection(createQuestionLabel(texto),cg));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		 subitems.cargarDatos(f);
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}

}
