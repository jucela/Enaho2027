package gob.inei.enaho.fragment.verificar;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.dnce.components.TextBoxField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.model.entity.CAMPOENA01A_OBSERVACIONES_PERSONA;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class EnfermedadDialog 
	extends DialogFragmentComponentWithoutXML
	{
		
		GrupoInputImpl grid01;
		GridComponentEnaho gridRuta;
				
		public IntegerField txtConglome;
		Input1 inConglome;

		public IntegerField txtVivienda;
		Input1 inVivienda;
		
		public IntegerField txtResultado;
		Input1 inResultado;
		
		public TextAreaField txtObservacion;
		Input1 inObservacion;
		
		public CAMPOENA01A_OBSERVACIONES_PERSONA obs;
				
		Formulario f;
		
		private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
		
		
		public final EnfermedadesVerificacionFragment fragmento;
		
		public EnfermedadDialog(EnfermedadesVerificacionFragment fragmento) {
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
					CAMPOENA01A_OBSERVACIONES_PERSONA e = new CAMPOENA01A_OBSERVACIONES_PERSONA();				
					e.conglome = obs.conglome;
					e.vivienda = obs.vivienda;
					e.hogar = obs.hogar;
					e.persona = obs.persona;
					e.modulo = "400";
					e.ocurrencia = "2";
					e.descripcion = inObservacion.getValor();
					enaho01AService.guardarObservaciones(e);
				}
			});
			
			txtConglome = EnahoUtil.getIntegerField(getActivity(), altoComponente).completarCaracteres(6, "0", TextBoxField.DIRECCION_COMPLETAR.IZQUIERDA);
			inConglome = new IntegerFieldInput(txtConglome)
			.setSoloLectura(true)
			.setEtiquetaCorta("Conglomerado")
			;			
			
			txtVivienda = EnahoUtil.getIntegerField(getActivity(), altoComponente).completarCaracteres(3, "0", TextBoxField.DIRECCION_COMPLETAR.IZQUIERDA);
			inVivienda = new IntegerFieldInput(txtVivienda)
			.setSoloLectura(true)
			.setEtiquetaCorta("Selección")
			;			

			gridRuta = new GridComponentEnaho(this.getActivity(),2);			
			gridRuta.agregarLabelComponent(R.string.pt_conglome, altoComponente, 250);
			gridRuta.addComponent(txtConglome);
			gridRuta.agregarLabelComponent(R.string.pt_vivienda, altoComponente, 250);
			gridRuta.addComponent(txtVivienda);			
			
				
			gridRuta.agregarLabelComponent(R.string.pt_obs, altoComponente, 250);
			txtObservacion = new TextAreaField(getActivity())
					.maxLength(4000).size(4*altoComponente, 500).soloTextoNumeroPunto();	
			txtObservacion.setVerticalScrollBarEnabled(true);
			inObservacion = new TextAreaFieldInput(txtObservacion)
			.setEtiquetaCorta("Enfermedad");			
			inObservacion.setRequerido(true);
			f.agregar("descripcion", inObservacion);
			gridRuta.addComponent(txtObservacion);			
			
		}
		
		@Override
		protected void addComponents(LinearLayout contenedor) {
			
			contenedor.addView(createQuestionSection(0, gridRuta.component()));			
		}
		
		@Override
		protected void cargarDatosOrThrow() throws Exception {
			inObservacion.setValor(obs.descripcion);
			inConglome.setValor(obs.conglome);
			inVivienda.setValor(obs.vivienda);
		}
		
		@Override
		protected boolean onAceptar() throws Exception {		
			return f.guardar();
		}
		
		@Override
		protected void onCerrar() throws Exception {
			fragmento.llenarListado();
			super.onCerrar();
		}

		public CAMPOENA01A_OBSERVACIONES_PERSONA getObs() {
			return obs;
		}

		public void setObs(CAMPOENA01A_OBSERVACIONES_PERSONA obs) {
			this.obs = obs;
		}
		
				
		
}
