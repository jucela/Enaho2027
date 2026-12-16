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
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.domain.ubicacion.Vivienda;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.OtrosVerificacionEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.respuesta.EditTextInput;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class OtrosDialog 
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
		
		public TextField txtCuestionario;
		Input1 inCuestionario;
		
		public TextField txtPregunta;
		Input1 inPregunta;		
		
		public TextAreaField txtOtros;
		Input1 inOtros;
				
		public OtrosVerificacionEntity otros;		
	
		Formulario f;
		
		private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
		private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
		private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
		private final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
		
		
		public final OtrosVerificacionFragment fragmento;
		
		public OtrosDialog(OtrosVerificacionFragment fragmento) {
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
					Hogar hogarOtro = getHogar(otros.conglome, otros.vivienda, otros.hogar);
					Cap200Entity miembro = new Cap200Entity();
					miembro.conglome = otros.conglome;
					miembro.vivienda = otros.vivienda;
					miembro.hogar = otros.hogar;
					miembro.p201 = otros.codperso;
					RegistroImpl reg1 = new RegistroImpl(); 
					reg1.agregar("CONGLOME", miembro.conglome);
					reg1.agregar("VIVIENDA", miembro.vivienda);
					reg1.agregar("HOGAR", miembro.hogar);
					reg1.agregar("CODPERSO", miembro.p201);
					
					if (otros.cuestionario.equals("01") || otros.cuestionario.equals("01B")) {
						String descripcion = inOtros.getValor();
						
						//CORRIGIENDO SUBITEMS
						if(otros.ocurrencia.endsWith("00") && otros.ocurrencia.length()==4) {
							String codigo = otros.ocurrencia.substring(0, 2);
							String pregunta = otros.pregunta+"-"+codigo;
//							List<Enaho01OtrosHogarEntity> productos = enaho01Service.findOtrosHogarEntity(hogarOtro, otros.pregunta+"-"+codigo);
//							for(Enaho01OtrosHogarEntity c : productos) {
//								
//							}
							String descripciones[] = descripcion.split(",") ;
							int n = 1;
							for(String d :descripciones) {
								String ocurrencia = n+"";
								ocurrencia = StringUtil.repetir("0", 2-ocurrencia.length())+ocurrencia;
								enaho01Service.guardarOtrosHogar(hogarOtro,pregunta,ocurrencia,d);
								n++;
							}
						}
						
						//CORRIGIENDO ITEM GENERAL
						enaho01Service.guardarOtrosHogar(hogarOtro,otros.pregunta,otros.ocurrencia,descripcion);
					}
					
					if (otros.cuestionario.equals("01A")) {
						if (otros.pregunta.equals("558D")) {
							reg1.agregar("P558D1", inOtros.getValor());
							enaho01AService.guardarCap500D(reg1);
						} 
						else if (otros.pregunta.equals("301")) {
							reg1.agregar("P301A1", inOtros.getValor());
							enaho01AService.guardarCap300(reg1,true);
						} 
						else if (otros.pregunta.equals("3011")) {
							reg1.agregar("P301B1", inOtros.getValor());
							enaho01AService.guardarCap300(reg1,true);
						} 
						else {
							String descripcion = inOtros.getValor();
							
							//CORRIGIENDO SUBITEMS
							if(otros.ocurrencia.endsWith("00") && otros.ocurrencia.length()==4) {
								String codigo = otros.ocurrencia.substring(0, 2);
								String pregunta = otros.pregunta+"-"+codigo;
								String descripciones[] = descripcion.split(",") ;
								int n = 1;
								for(String d :descripciones) {
									String ocurrencia = n+"";
									ocurrencia = StringUtil.repetir("0", 2-ocurrencia.length())+ocurrencia;
									enaho01AService.guardarOtrosPersona(miembro,pregunta,ocurrencia,d);
									n++;
								}
							}
							
							//CORRIGIENDO ITEM GENERAL
							enaho01AService.guardarOtrosPersona(miembro,otros.pregunta,otros.ocurrencia,descripcion);
						}
					}
					
					if (otros.cuestionario.equals("02")) {
						enaho02Service.guardarOtrosProducto(miembro,otros.pregunta,otros.ocurrencia,inOtros.getValor());
					}
					
					if (otros.cuestionario.equals("04")) {
						CAMPOENA04_CAP_1 cap1 = new CAMPOENA04_CAP_1();
						cap1.conglome = otros.conglome;
						cap1.vivienda = otros.vivienda;
						cap1.hogar = otros.hogar;
						cap1.codperso = otros.codperso;
						cap1.activid = otros.actividad;
						enaho04Service.guardarOtrosIngresos(cap1,otros.pregunta,otros.ocurrencia,inOtros.getValor());
					}
				}
			});
			
			txtConglome = EnahoUtil.getIntegerField(getActivity(), altoComponente).completarCaracteres(6, "0", TextBoxField.DIRECCION_COMPLETAR.IZQUIERDA);
			inConglome = new IntegerFieldInput(txtConglome)
			.setSoloLectura(true)
			;			
			
			txtVivienda = EnahoUtil.getIntegerField(getActivity(), altoComponente).completarCaracteres(3, "0", TextBoxField.DIRECCION_COMPLETAR.IZQUIERDA);
			inVivienda = new IntegerFieldInput(txtVivienda)
			.setSoloLectura(true)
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
			
			gridRuta.agregarLabelComponent(R.string.ott_cuestionario, altoComponente, 210);
			txtCuestionario = gridRuta.agregarTextField(altoComponente, 250).alinearDerecha();
			txtCuestionario.setBackgroundColor(getResources().getColor(R.color.blanco));
			inCuestionario = new EditTextInput(txtCuestionario)
			.setSoloLectura(true);
			
			gridRuta.agregarLabelComponent(R.string.ott_pregunta, altoComponente, 210);
			txtPregunta = gridRuta.agregarTextField(altoComponente, 250).alinearDerecha();
			txtPregunta.setBackgroundColor(getResources().getColor(R.color.blanco));
			inPregunta = new EditTextInput(txtPregunta)
			.setSoloLectura(true);
			
			gridRuta.agregarLabelComponent(R.string.ott_otros, altoComponente, 210);
			txtOtros = new TextAreaField(getActivity()).size(altoComponente*3, 450).maxLength(200);
			inOtros = new TextAreaFieldInput(txtOtros)
			.setRequerido(true);
			gridRuta.addComponent(txtOtros);

			/*
			gridRuta.agregarLabelComponent(R.string.ott_otros, altoComponente, 250);
			txtOtros = gridRuta.agregarTextField(altoComponente, 650);
			inOtros = new EditTextInput(txtOtros)
			.setRequerido(true);
			*/
			f.agregar("otros", inOtros);
						
			
		}
		
		@Override
		protected void addComponents(LinearLayout contenedor) {
			
			contenedor.addView(createQuestionSection(0, gridRuta.component()));			
		}
		
		@Override
		protected void cargarDatosOrThrow() throws Exception {
			inOtros.setValor(otros.descripcion);
			inConglome.setValor(otros.conglome);
			inVivienda.setValor(otros.vivienda);
			inHogar.setValor(otros.hogar);
			inPregunta.setValor(otros.pregunta);
			inCuestionario.setValor(otros.cuestionario);
		}
		
		public Hogar getHogar(String conglome, String vivienda, String hog) {
			Hogar hogarTemp = new Hogar();
			Vivienda vivTemp = new Vivienda();
			Conglomerado congTemp = new Conglomerado();
			congTemp.setCodigo(conglome);
			vivTemp.setCodigo(vivienda);
			hogarTemp.setCodigo(hog);
			vivTemp.setConglomerado(congTemp);
			hogarTemp.setVivienda(vivTemp);
			return hogarTemp;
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

		public OtrosVerificacionEntity getOtros() {
			return otros;
		}

		public void setOtros(OtrosVerificacionEntity otros) {
			this.otros = otros;
		}

				
				
		
}
