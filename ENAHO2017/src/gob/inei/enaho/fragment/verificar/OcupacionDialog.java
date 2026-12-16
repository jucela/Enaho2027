package gob.inei.enaho.fragment.verificar;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.dnce.components.TextBoxField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.model.entity.OcupacionVerificacionEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;
import util.android.form.respuesta.EditTextInput;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class OcupacionDialog 
	extends DialogFragmentComponentWithoutXML
	{
		
		GrupoInputImpl grid01;
		GridComponentEnaho gridRuta;
				
		public IntegerField txtConglome;
		Input1 inConglome;

		public IntegerField txtVivienda;
		Input1 inVivienda;
		
		public IntegerField txtHogar;
		Input1 inHogar;
		
		
		public TextField txtPersona;
		Input1 inPersona;
		
		public TextField txtPregunta;
		Input1 inPregunta;
		
		public TextAreaField txtOcupacion;
		Input1 inOcupacion;
		
		public OcupacionVerificacionEntity ocupacion;
				
		Formulario f;
		
		private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
		
		
		public final OcupacionVerificacionFragment fragmento;
		
		public OcupacionDialog(OcupacionVerificacionFragment fragmento) {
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
					//reg1.agregar("CONGLOME", ocupacion.conglome);
					reg.agregar("VIVIENDA", ocupacion.vivienda);
					reg.agregar("HOGAR", ocupacion.hogar);
					reg.agregar("CODPERSO", ocupacion.codperso);
					if (ocupacion.pregunta.equals("P554")) {
						reg.agregar("P554", inOcupacion.getValor());
						enaho01AService.guardarCap500B(reg);
					} else
					{
						if (ocupacion.pregunta.equals("P505")) reg.agregar("P505", inOcupacion.getValor());
						if (ocupacion.pregunta.equals("P505B")) reg.agregar("P505B", inOcupacion.getValor());
						if (ocupacion.pregunta.equals("P506")) reg.agregar("P506", inOcupacion.getValor());
						if (ocupacion.pregunta.equals("P516")) reg.agregar("P516", inOcupacion.getValor());
						enaho01AService.guardarCap500(reg,true);
					}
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

			txtHogar = EnahoUtil.getIntegerField(getActivity(), altoComponente).completarCaracteres(2, "0", TextBoxField.DIRECCION_COMPLETAR.IZQUIERDA);
			inHogar = new IntegerFieldInput(txtHogar)
			.setSoloLectura(true)
			;

			gridRuta = new GridComponentEnaho(this.getActivity(),2);			
			gridRuta.agregarLabelComponent(R.string.pt_conglome, altoComponente, 210);
			gridRuta.addComponent(txtConglome);
			gridRuta.agregarLabelComponent(R.string.pt_vivienda, altoComponente, 210);
			gridRuta.addComponent(txtVivienda);			
			gridRuta.agregarLabelComponent(R.string.ott_hogar, altoComponente, 210);
			gridRuta.addComponent(txtHogar);
			
			gridRuta.agregarLabelComponent(R.string.ott_persona, altoComponente, 210);
			txtPersona = gridRuta.agregarTextField(altoComponente, 250).alinearDerecha();
			txtPersona.setBackgroundColor(getResources().getColor(R.color.blanco));
			inPersona = new EditTextInput(txtPersona)
			.setSoloLectura(true);
			
			gridRuta.agregarLabelComponent(R.string.ott_pregunta, altoComponente, 210);
			txtPregunta = gridRuta.agregarTextField(altoComponente, 250).alinearDerecha();
			txtPregunta.setBackgroundColor(getResources().getColor(R.color.blanco));
			inPregunta = new EditTextInput(txtPregunta)
			.setSoloLectura(true);			
				
			gridRuta.agregarLabelComponent(R.string.ott_ocupacion, altoComponente, 210);
			txtOcupacion = new TextAreaField(getActivity()).size(altoComponente*3, 450).maxLength(200);
			inOcupacion = new TextAreaFieldInput(txtOcupacion)
			.setRequerido(true);
			gridRuta.addComponent(txtOcupacion);
			
			f.agregar("CONGLOME", inConglome);
			
		}
		
		@Override
		protected void addComponents(LinearLayout contenedor) {
			
			contenedor.addView(createQuestionSection(0, gridRuta.component()));			
		}
		
		@Override
		protected void cargarDatosOrThrow() throws Exception {
			inConglome.setValor(ocupacion.conglome);
			inVivienda.setValor(ocupacion.vivienda);
			inHogar.setValor(ocupacion.hogar);
			inPregunta.setValor(ocupacion.pregunta);
			inPersona.setValor(ocupacion.codperso);
			inOcupacion.setValor(ocupacion.descripcion);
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

		public OcupacionVerificacionEntity getOcupacion() {
			return ocupacion;
		}

		public void setOcupacion(OcupacionVerificacionEntity ocupacion) {
			this.ocupacion = ocupacion;
		}		
						
		
}
