package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500B;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInput;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorObject;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;
import android.widget.LinearLayout;

public class P556Dialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private CAMPOENA01A_CAP_500B cap;
	private Cap200Entity miembro;
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();

	@FieldAnnotation(orderIndex=1)
	public SpinnerField spn556B;
	SpinnerFieldInput in556B;
	
	@FieldAnnotation(orderIndex=2)
	public IntegerField txt556C;
	IntegerFieldInput in556C;

	@FieldAnnotation(orderIndex=3)
	public SpinnerField spn556C1;
	SpinnerFieldInput in556C1;

	@FieldAnnotation(orderIndex=4)
	public SpinnerField spn556D;
	SpinnerFieldInput in556D;

	@FieldAnnotation(orderIndex=5)
	public IntegerField txt556E;
	IntegerFieldInput in556E;
	
	@FieldAnnotation(orderIndex=6)
	public RadioGroupOtherField rgP556F; 
	Input1 inP556F;
	
	@FieldAnnotation(orderIndex=7)
	public RadioGroupOtherField rgP556G; 
	Input1 inP556G;
/*
	@FieldAnnotation(orderIndex=6)
	public SpinnerField spn556F;
	SpinnerFieldInput in556F;

	@FieldAnnotation(orderIndex=7)
	public SpinnerField spn556G;
	SpinnerFieldInput in556G;
*/
	boolean req556c;
	boolean req556e;
	LinearLayout ly556b;
	LinearLayout ly556c;
	LinearLayout ly556e;	
	LinearLayout ly556f;
	LinearLayout ly556g;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
			
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				
				boolean procesado = false;
				if(EnahoUtil.aplicarCuestionarioCovid(getActivity(),miembro)) {
					final int c = StringUtil.StringtoInt(codigo);
					if(c>15) {
						reg.iterar(new Command1<ValorObject>() {					
							@Override
							public void execute(ValorObject obj) throws Exception {
								enaho01AService.guardarOtrosPersona(miembro, obj.getColumna(), "0", obj.toString());
							}
						});
						procesado = true;
					}
				}
				
				if(!procesado) {
					reg.agregar("CONGLOME", miembro.conglome);
					reg.agregar("VIVIENDA", miembro.vivienda);
					reg.agregar("HOGAR", miembro.hogar);
					reg.agregar("CODPERSO", miembro.p201);
					reg.agregar("P556"+codigo+"A", "1");
					enaho01AService.guardarCap500B(reg);
				}
			}
		});
		
		OnCambioValor1Listener listener = new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
 				String c556b = in556B.getValor() == null ? "" : in556B.getValor();
				String c556c = in556C.getValor() == null ? "" : in556C.getValor();
				String c556d = in556D.getValor() == null ? "" : in556D.getValor();
				String c556e = in556E.getValor() == null ? "" : in556E.getValor();				
				
				if(!c556b.isEmpty() && !c556c.isEmpty() && !c556c.equals("0")) {
					
					if(c556d.isEmpty() && !c556e.isEmpty() && !c556e.equals(Input.MISSING_6) && !c556e.equals("0") ) {
						//in556D.setRequerido(true);
						in556E.setRequerido(true);
						in556E.setOmitible(true,Input.MISSING_6);
						req556e = true;
					}
					else if(c556e.isEmpty() && !c556d.isEmpty()) {
						//in556D.setRequerido(true);
						in556E.setRequerido(true);
						in556E.setOmitible(true,Input.MISSING_6);
						req556e = true;
					}
					else if(!c556e.isEmpty() && !c556d.isEmpty() && (c556e.equals("0") || c556e.equals(Input.MISSING_6)) ) {
						//in556D.setRequerido(true);
						in556E.setRequerido(true);
						in556E.setOmitible(true,Input.MISSING_6);
						req556e = true;
					}
					else {
						//in556D.setRequerido(false);
						in556E.setRequerido(false);
						in556E.setOmitible(false);
						req556e = false;
					}
				}
				
				if (c556b.isEmpty()) in556C.setRelevancia(false);
				else {
					in556C.setRelevancia(true);
					in556C.setRequerido(true);
				}
				
				
				if(!c556d.isEmpty() && !c556e.isEmpty() && !c556e.equals("0")) {
					
					if(c556b.isEmpty() && !c556c.isEmpty() && !c556c.equals(Input.MISSING_6) && !c556c.equals("0")) {
						//in556B.setRequerido(true);
						in556C.setRequerido(true);
						in556C.setOmitible(true,Input.MISSING_6);
						req556c = true;
					}
					else if(c556c.isEmpty() && !c556b.isEmpty()) {
						in556C.setRequerido(true);
						//in556B.setRequerido(true);
						in556C.setOmitible(true,Input.MISSING_6);
						req556c = true;
					}
					
					else if(!c556b.isEmpty() && !c556c.isEmpty() && (c556c.equals("0") || c556c.equals(Input.MISSING_6)) ) {
						in556C.setRequerido(true);
						//in556B.setRequerido(true);
						in556C.setOmitible(true,Input.MISSING_6);
						req556c = true;
					}
					else {
					//in556B.setRequerido(false);
					in556C.setRequerido(false);
					in556C.setOmitible(false);
					req556c = false;
					}
				} 
				
				
				if (c556d.isEmpty()) in556E.setRelevancia(false);
				else in556E.setRelevancia(true);
				
				if (codigo.equals("3")) {
					if(c556b.isEmpty()) {
						in556C.setRelevancia(false);
						in556C1.setRelevancia(false);
					} else {
						in556C.setRelevancia(true);
						in556C1.setRelevancia(true);
					}					
					if(c556d.isEmpty()) {
						//in556E.setRelevancia(false);
						inP556F.setRelevancia(false);
						inP556G.setRelevancia(false);
					} else {
						//in556E.setRelevancia(true);
						inP556F.setRelevancia(true);
						inP556G.setRelevancia(true);
					}
				}
				

			}
		};
		
		spn556B = new SpinnerField(getActivity()).size(altoComponente+20, 400);
		in556B = new SpinnerFieldInput(spn556B,true)
		.agregar("", "-- Sin Frecuencia --") // @Observacion (Revision - Observaciones Vers.1.5.7.docx) (3)
		.agregar("1", "Diario")
		.agregar("2", "Semanal")
		.agregar("3", "Quincenal")
		.agregar("4", "Mensual")
		.agregar("5", "Bimestral")
		.agregar("6", "Trimestral")
		.agregar("7", "Semestral")
		.agregar("8", "Anual");
		
		in556B.setOnCambioValorListener(listener);		
		f.agregar("P556" + codigo + "B",in556B);
		
		txt556C = new IntegerField(getActivity()).size(altoComponente, 200);
		in556C = new IntegerFieldInput(txt556C);
		in556C.setLongitudMaxima(6)
		.setOmitible(true,Input.MISSING_6)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {

				if(!valor.isEmpty()) {
				
				if(req556c) {	
				int v = Integer.parseInt(valor);
					if(v==0)
						return "El monto del pais no puede ser 0";
					} 
				}
				return null;
			}
		})
		.setOnCambioTextoListener(listener)
		;
		in556C.setRequerido(true);
		
		f.agregar("P556" + codigo + "C",in556C);
		
		if (codigo.equals("3")) {
			
			spn556C1 = new SpinnerField(getActivity()).size(altoComponente+20, 400);
			in556C1 = new SpinnerFieldInput(spn556C1,true)
			.agregar("01", "Amazonas")
			.agregar("02", "Ancash")
			.agregar("03", "Apurímac")
			.agregar("04", "Arequipa")
			.agregar("05", "Ayacucho")
			.agregar("06", "Cajamarca")
			.agregar("08", "Cusco")
			.agregar("09", "Huancavelica")
	        .agregar("10", "Huánuco")
	        .agregar("11", "Ica")
	        .agregar("12", "Junín")
	        .agregar("13", "La Libertad")
	        .agregar("14", "Lambayeque")
	        .agregar("15", "Lima")
	        .agregar("16", "Loreto")
	        .agregar("17", "Madre de Dios")
	        .agregar("18", "Moquegua")
	        .agregar("19", "Pasco")
	        .agregar("20", "Piura")
	        .agregar("21", "Puno")
	        .agregar("22", "San Martín")
	        .agregar("23", "Tacna")
	        .agregar("24", "Tumbes")
	        .agregar("25", "Ucayali")
	        .agregar("99", "Omisión del dato");
			in556C1.setRequerido(true);
			f.agregar("P556" + codigo + "C1",in556C1);
			
		}
		
		spn556D = new SpinnerField(getActivity()).size(altoComponente+20, 400);
		in556D = new SpinnerFieldInput(spn556D,true);
		in556D
		.agregar("", "-- Sin Frecuencia --") // @Observacion (Revision - Observaciones Vers.1.5.7.docx) (3)
		.agregar("1", "Diario")
		.agregar("2", "Semanal")
		.agregar("3", "Quincenal")
		.agregar("4", "Mensual")
		.agregar("5", "Bimestral")
		.agregar("6", "Trimestral")
		.agregar("7", "Semestral")
		.agregar("8", "Anual")
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String c556b = in556B.getValor();
				String c556d = valor;
				if(c556b.isEmpty() && c556d.isEmpty())
					return "Ambas frecuencias no pueden ser 0 Pase";
				return null;
			}
		})
		;
		in556D.setOnCambioValorListener(listener);
		
		f.agregar("P556" + codigo + "D",in556D);
		
		//07/10/2015 ME QUEDE
				
		txt556E = new IntegerField(getActivity()).size(altoComponente, 200);
		in556E = new IntegerFieldInput(txt556E);
		in556E.setLongitudMaxima(6)
		.setOmitible(true,Input.MISSING_6)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				if(!valor.isEmpty()) {
					if(req556e) {
					int v = Integer.parseInt(valor);

					if(v==0)
						return "El monto del extranjero no puede ser 0";
					}
				}				
				
				return null;
			}
		})
		.setOnCambioTextoListener(listener)
		;
		;
		in556E.setRequerido(true);
		f.agregar("P556" + codigo + "E",in556E);
		
		if (codigo.equals("3")) {
			
			rgP556F = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);				
			inP556F = new RadioGroupOtherFieldInput(rgP556F)
			.agregar("1", "Empresa de Transf. de Fondo (ETF)")
			.agregar("2", "Bancos")
			.agregar("3", "Asoc. y Coop. de Japón")
			.agregar("4", "Servicio postal, agencia de viajes")
			.agregar("5", "Familiares, amigos o personas que viajan")
			.agregarOtro("6","Otro (Especifique)", new Input1Listener() {			
				@Override
				public String onSetValor() throws Exception {
					return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P556F", "3");
				}
				
				@Override
				public void onGuardar(String valor) throws Exception {
					enaho01AService.guardarOtrosPersona(miembro, "P556F", "3", valor);	
				}
			})			
			;
			f.agregar("P556" + codigo + "F",inP556F);
			
			rgP556G = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);				
			inP556G = new RadioGroupOtherFieldInput(rgP556G)
			.agregar("1", "Vivienda")
			.agregar("2", "Ahorros")
			.agregar("3", "Gastos del hogar (alimento, vestido,etc.)")
			.agregar("4", "Educación")			
			.agregarOtro("5","Otro (Especifique)", new Input1Listener() {			
				@Override
				public String onSetValor() throws Exception {
					return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P556G", "3");
				}
				
				@Override
				public void onGuardar(String valor) throws Exception {
					enaho01AService.guardarOtrosPersona(miembro, "P556G", "3", valor);	
				}
			})			
			;
			f.agregar("P556" + codigo + "G",inP556G);
			
			/*
			spn556F = new SpinnerField(getActivity()).size(altoComponente+20, 400);
			in556F = new SpinnerFieldInput(spn556F,true)
			.agregar("1", "Empresa de Transf. de Fondo (ETF)")
			.agregar("2", "Bancos")
			.agregar("3", "Asoc. y Coop. de Japón")
			.agregar("4", "Servicio postal, agencia de viajes")
			.agregar("5", "Familiares, amigos o personas que viajan")
			.agregar("6", "Otro (Especifique)");
			in556F.setRequerido(true);
			f.agregar("P556" + codigo + "F",in556F);
			
			spn556G = new SpinnerField(getActivity()).size(altoComponente+20, 400);
			in556G = new SpinnerFieldInput(spn556G,true)
			.agregar("1", "Vivienda")
			.agregar("2", "Ahorros")
			.agregar("3", "Gastos del hogar (alimento, vestido,etc.)")
			.agregar("4", "Educación")
			.agregar("5", "Otro (Especifique)");
			in556G.setRequerido(true);
			f.agregar("P556" + codigo + "G",in556G);
			*/
		}
		
		f.addRestriccion(new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
				// TODO Auto-generated method stub
				return null;
			}
		});
         
		
		//f.setRequeridoInicial(false);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {	
		contenedor.addView( EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p556a) );
		contenedor.addView( EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p556a0) );
		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p556a1,in556B.getComponente()));
		contenedor.addView(ly556b = createQuestionSection(R.string.campoena01a_cap_500p556a2,txt556C));
		in556B.setContenedor(new ContenedorGoneView(ly556b));
		
		if (codigo.equals("3")) {
			contenedor.addView(ly556c = createQuestionSection(R.string.campoena01a_cap_500p556a3,in556C1.getComponente()));
			//in556C.setContenedor(new ContenedorGoneView(ly556c));
		}
		in556B.setContenedor(new ContenedorGoneView(ly556b,ly556b));
		contenedor.addView( EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p556b) );
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p556a4,in556D.getComponente()));
		contenedor.addView(ly556e = createQuestionSection(R.string.campoena01a_cap_500p556a5,txt556E));		
		
		if (codigo.equals("3")) {						
			contenedor.addView(ly556f = createQuestionSection(R.string.campoena01a_cap_500p556b1,rgP556F));
			//in556F.setContenedor(new ContenedorGoneView(ly556f));
			contenedor.addView(ly556g = createQuestionSection(R.string.campoena01a_cap_500p556b2,rgP556G));
			//in556G.setContenedor(new ContenedorGoneView(ly556g));
		}
		//in556E.setContenedor(new ContenedorGoneView(ly556e,ly556f,ly556g));
		//in556F.setContenedor(new ContenedorGoneView(ly556f,ly556g));
	}
	
	
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		miembro = ((Enaho01AFragment) this.getParent()).getMiembro();
		//ver porque no se cargan los datos al formulario
		cap = enaho01AService.findCap500BEntity(miembro);
		
		
		boolean procesado = false;
		if(EnahoUtil.aplicarCuestionarioCovid(this.getActivity(),miembro)) {
			final int c = StringUtil.StringtoInt(codigo);
			if(c>15) {
				f.iterar(new Command1<GrupoInput>() {				
					@Override
					public void execute(GrupoInput obj) throws Exception {
						Input1 in = (Input1) obj;
						in.setValor(enaho01AService.findDescripcionOtrosPersonaById(miembro, in.getPregunta().getNombre(), "0"));
					}
				});
				procesado = true;
			}
		}		
		if(!procesado) {
			UtilDNCE.entityToFormulario(cap, f);
		}
		
		String c556b = in556B.getValor() == null ? "" : in556B.getValor();
		if (c556b.isEmpty()) in556C.setRelevancia(false);
		else {
			in556C.setRelevancia(true);
			in556C.setRequerido(true);
		}
		String c556d = in556D.getValor() == null ? "" : in556D.getValor();
		if (c556d.isEmpty()) in556E.setRelevancia(false);
		else in556E.setRelevancia(true);	

		/*
		replaceText(ly311a, Util.getListHashMap("$", getItem().replace("¿","").replace("?","") ));
		replaceText(ly311b, Util.getListHashMap("$", getItem().replace("¿","").replace("?","") ));
		replaceText(ly311c, Util.getListHashMap("$", getItem().replace("¿","").replace("?","") ));
		*/
		
		/////////////////////////////
				
		/*
		if(!codigo.equals("3")) {
			in556C1.setRelevanciaFija(false);
			in556F.setRelevanciaFija(false);
			in556G.setRelevanciaFija(false);
			
		}
		*/
		
		/*
		if(codigo.equals("8")) {
			in311a.iterarButtons(new Command1<CheckBoxInput>() {				
				@Override
				public void execute(CheckBoxInput obj) throws Exception {
					String c = obj.getValorTag();
					if(!c.equals("6"))
						obj.setRelevanciaFija(false);
				}
			});
			in311B.setRelevanciaFija(false);
			in311C.setRelevanciaFija(false);
			in311D.setRelevanciaFija(false);
			in311E.setRelevanciaFija(false);
		}
		*/
		
		
	}
	
	
	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}

		
	
}
