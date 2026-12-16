package gob.inei.enaho.fragment.enaho01a;


import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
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

import java.sql.SQLException;

import org.json.JSONException;

import android.view.Gravity;
import android.widget.LinearLayout;

public class Cap500Fragment_007_P537 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_7";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	public CheckGroupOtherField cg537;
	CheckGroupOtherFieldInput in537;
	
	public IntegerField txt538a_1;
	Input1 in538a_1;	
	public IntegerField txt538a_2;
	Input1 in538a_2;
		
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Formulario f1;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500 cap500;
	private CAMPOENA01A_CAP_500A cap;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
	}
	
	@Override
	protected void buildFields() throws Exception {
		
		miembro = getActivityParent().getMiembro();
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				enaho01AService.guardarCap500A(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		f1 = new Formulario(this.getCuestionarioContext());
		f1.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {				
				if(EnahoUtil.aplicarCuestionarioCovidReducido(getParent(),miembro)) {
					reg.iterar(new Command1<ValorObject>() {					
						@Override
						public void execute(ValorObject obj) throws Exception {
							enaho01AService.guardarOtrosPersona(miembro, obj.getColumna(), "0", obj.toString());
						}
					});			
				}
			}
		});
			
		// TODO Inicializar componentes aquí
		cg537 = new CheckGroupOtherField(getActivity(), "0", altoComponente, -1);
		in537 = new CheckGroupOtherFieldInput(cg537);
		in537
		
		.setLongitudOpcion(2,"0")
		.agregar("1", R.string.campoena01a_cap_500p537_1, "P5371")
		.agregar("2", R.string.campoena01a_cap_500p537_2, "P5372")
		.agregar("3", R.string.campoena01a_cap_500p537_3, "P5373")
		.agregar("4", R.string.campoena01a_cap_500p537_4, "P5374")
		.agregar("5", R.string.campoena01a_cap_500p537_5, "P5375")
		.agregar("6", R.string.campoena01a_cap_500p537_6, "P5376")
		.agregar("7", R.string.campoena01a_cap_500p537_7, "P5377")
		.agregar("8", R.string.campoena01a_cap_500p537_8, "P5378")
		.agregar("9", R.string.campoena01a_cap_500p537_9, "P5379")
		.agregar("10", R.string.campoena01a_cap_500p537_10, "P53710")
		.agregarOtro("11", R.string.campoena01a_cap_500p537_11, "P53711", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P537", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P537", "1", valor);
			}
		})
		.agregarExclusivo("12", R.string.campoena01a_cap_500p537_12, "P53712")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
//				String[] valores = StringUtil.splitPorLongitud(valor,2);				
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {		
				
				if(!valor.isEmpty()) {
				String c517 = cap500.p517 == null ? "" : cap500.p517;
				
				String c5371 = in537.getCheckBoxInput("P5371").getValor();
				String c5372 = in537.getCheckBoxInput("P5372").getValor();
				String c5373 = in537.getCheckBoxInput("P5373").getValor();
				String c5374 = in537.getCheckBoxInput("P5374").getValor();
				String c5375 = in537.getCheckBoxInput("P5375").getValor();
				String c5376 = in537.getCheckBoxInput("P5376").getValor();
				String c5377 = in537.getCheckBoxInput("P5377").getValor();
				String c5378 = in537.getCheckBoxInput("P5378").getValor();
				String c5379 = in537.getCheckBoxInput("P5379").getValor();
				String c53710 = in537.getCheckBoxInput("P53710").getValor();
				String c53711 = in537.getCheckBoxInput("P53711").getValor();
				String c53712 = in537.getCheckBoxInput("P53712").getValor();
				
				int n5371;
				if(c5371.isEmpty()){
					n5371 = 0;
				} 
				else {
					n5371 = Integer.parseInt(c5371);
				}
				
				/*if((c517.equals("1") || c517.equals("2")) && !c5376.equals("6") && !c5377.equals("7") && !c5378.equals("8") && n5371>=0)
				//if((c517.equals("1") || c517.equals("2")) && n5371>=0) 
						if((c5371.equals("1") || c5372.equals("2") || c5373.equals("3") || c5374.equals("4") || c5375.equals("5") || 
						c5379.equals("9") || c53710.equals("10") || c53711.equals("11") || c53712.equals("12")) )
					return "Error 537 (1): La pregunta P537 no se relaciona con P517";
				
				if(c517.equals("3")) 
						if(c5372.equals("2") || c5374.equals("4") || c5377.equals("7") || c5378.equals("8") || c5379.equals("9") )
					return "Error 537 (2): La pregunta P537 no se relaciona con P517";
				
				if(c517.equals("4")) 
						if(c5371.equals("1") || c5371.equals("3") || c5371.equals("7") ||c5371.equals("8") ||c5371.equals("9") || c53710.equals("11") )
					return "Error 537 (3): La pregunta P537 no se relaciona con P517";
				
				if(c517.equals("6")) 
						if(!c5371.equals("1") && !c53710.equals("10")) 
					return "Error 537 (4): La pregunta P537 no se relaciona con P517";
				
				if(c517.equals("5") || c517.equals("7"))
					if((c5379.equals("9") || c53712.equals("12")) && (c5371.equals("1") || c5372.equals("2") || c5373.equals("3") || c5374.equals("4") || c5375.equals("5") || c5376.equals("6") || c5377.equals("7") || c5378.equals("8") || c53710.equals("10") || c53711.equals("11")))
					 	return "Error 537 (5): La pregunta P537 no se relaciona con P517";
				return null; */
				
				if((c517.equals("1") || c517.equals("2")) && !c5376.equals("6") && !c5377.equals("7") && !c5378.equals("8") && n5371>=0)
					return "Error 537 (1): La pregunta P537 no se relaciona con P517";
				
				if((c517.equals("3")) && !c5371.equals("1") && !c5373.equals("3") && !c5375.equals("5") && !c5376.equals("6") && !c53710.equals("10") && !c53711.equals("11") && !c53712.equals("12"))
					return "Error 537 (2): La pregunta P537 no se relaciona con P517";
				
				if((c517.equals("4")) && !c5372.equals("2") && !c5374.equals("4") && !c5375.equals("5") && !c5376.equals("6") && !c53710.equals("10") && !c53712.equals("12"))
					return "Error 537 (3): La pregunta P537 no se relaciona con P517";
				
				if((c517.equals("6")) && !c5371.equals("1") && !c53710.equals("10"))
					return "Error 537 (4): La pregunta P537 no se relaciona con P517";
				
				if(c517.equals("5") || c517.equals("7"))
					if((c5379.equals("9") || c53712.equals("12")) && (c5371.equals("1") || c5372.equals("2") || c5373.equals("3") || c5374.equals("4") || c5375.equals("5") || c5376.equals("6") || c5377.equals("7") || c5378.equals("8") || c53710.equals("10") || c53711.equals("11")))
					 	return "Error 537 (5): La pregunta P537 no se relaciona con P517";
				return null;
				}
				return null;
			}
			
		})
		.setEtiquetaCorta("P537")
		;
		f.agregar(in537);
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			txt538a_1 = new IntegerField(getActivity()).size(altoComponente, 200);
			txt538a_1.setHint("Monetario S/.");
			in538a_1 = new IntegerFieldInput(txt538a_1)
			.setOmitible(true, Input.MISSING_6)
			.setLongitudMaxima(6)
//			.addRestriccion(new Restriccion1() {
//				
//				@Override
//				public String validar(String valor) throws Exception {
//					if(StringUtil.StringtoInt(valor)==0) {
//						if(cap500.p517.matches("[12346]")) {
//							return "Debe ser diferente cero debido a que P517="+cap500.p517;
//						}
//					}
//					return null;
//				}
//			})
			;
			f1.agregar("P538A_1",in538a_1);
			
			txt538a_2 = new IntegerField(getActivity()).size(altoComponente, 200);
			txt538a_2.setHint("En especie S/.");
			in538a_2 = new IntegerFieldInput(txt538a_2)
			.setOmitible(true, Input.MISSING_6)
			.setLongitudMaxima(6)
//			.addRestriccion(new Restriccion1() {
//				
//				@Override
//				public String validar(String valor) throws Exception {
//					if(StringUtil.StringtoInt(valor)==0) {
//						if(cap500.p517.matches("[12346]")) {
//							return "Debe ser diferente cero debido a que P517="+cap500.p517;
//						}
//					}
//					return null;
//				}
//			})
			;
			f1.agregar("P538A_2",in538a_2);
			
			f1.addRestriccion(new Restriccion0() {				
				@Override
				public String validar() throws Exception {
					int v1 = StringUtil.StringtoInt(in538a_1.getValor());
					int v2 = StringUtil.StringtoInt(in538a_2.getValor());
					if(v1==0 && v2==0)
						return "Pregunta 538A requerida.";					
					return null;
				}
			});
		}
		
		f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p537_tit));
		
		LinearLayout ly;
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_500p537,Gravity.LEFT,cg537));
		in537.setContenedor(new ContenedorGoneView(ly));
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p538A,txt538a_1, txt538a_2));
		}
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
		
		miembro = getActivityParent().getMiembro();
		cap500 = enaho01AService.findCap500Entity(miembro);
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,miembro)) {
			if("5".equals(cap500.p517)) {
				if(adelantar)
					getActivityParent().avanzar();
				else
					getActivityParent().retroceder();
				return false;	
			}			
		}		
		return super.preCargarDatos(adelantar);
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();		
		cap500 = enaho01AService.findCap500Entity(miembro);
		
		cap = enaho01AService.findCap500AEntity(miembro);		
		entityToFormulario(cap, f);
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			in537.setRelevanciaFija(false);
			
			f1.iterar(new Command1<GrupoInput>() {				
				@Override
				public void execute(GrupoInput obj) throws Exception {
					Input1 in = (Input1) obj;
					String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, in.getPregunta().getNombre(), "0");
					in.setValor(val);
				}
			});
		}
		else {
			f1.setRelevancia(false);
		}
	}


	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar() && f1.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar() && f1.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}


	@Override
	public Integer getPaginaSiguiente() throws Exception {
		
//		String c5371 = in537.getCheckBoxInput("1").getValor();
//		String c5372 = in537.getCheckBoxInput("2").getValor();
//		String c5373 = in537.getCheckBoxInput("3").getValor();
//		String c5374 = in537.getCheckBoxInput("4").getValor();
//		String c5375 = in537.getCheckBoxInput("5").getValor();
//		String c5376 = in537.getCheckBoxInput("6").getValor();
//		String c5377 = in537.getCheckBoxInput("7").getValor();
//		String c5378 = in537.getCheckBoxInput("8").getValor();
//		String c5379 = in537.getCheckBoxInput("9").getValor();
//		String c53710 = in537.getCheckBoxInput("10").getValor();
//		String c53711 = in537.getCheckBoxInput("11").getValor();
//		String c53712 = in537.getCheckBoxInput("12").getValor();
		
		String valores[] = StringUtil.splitPorLongitud(in537.getValor(), 2);
		
		//if(StringUtil.contieneOR(valores, "01","02","03","04","05","11")) {
		//if(StringUtil.contieneOR(valores, "01","02","03","04","05","10","11")) { //@observacion p537_flujos.docx
		if(StringUtil.contieneOR(valores, "01","02","03","04","05","06","10","11")) { //@observacion p537_flujos.docx
			return super.getPaginaSiguiente();
		}
		
//		if(StringUtil.contieneOR(valores, "10") && cap500.p517.matches("[346]")) { //@observacion p537.docx 
//			return super.getPaginaSiguiente();	
//		}
		
//		if(StringUtil.contieneOR(valores, "01","07")) {
//			return super.getPaginaSiguiente();
//		}
		
		if(StringUtil.contieneOR(valores, "07","08")) {
			enaho01AService.limpiar538_540(miembro);
			return FragmentoEnaho.CAP500_9.ordinal();
		}
		
		if(StringUtil.contieneOR(valores, "09","12")) {
			enaho01AService.limpiar538_543(miembro);
			if ( (cap500.p507.matches("[1257]") && Util.esVacio(cap500.p517)) || (cap500.p507.equals("5") && cap500.p517.matches("[1257]")) 
					|| (cap500.p507.matches("[1257]") && cap500.p517.matches("[1257]")) ) 
				{
				if (cap500.p507.equals("5") || cap500.p507.equals("7")) {
					if (Integer.parseInt(cap500.p513t) < 15) {
						enaho01AService.limpiar544(miembro);
						return FragmentoEnaho.CAP500_11.ordinal();
					} else {
						enaho01AService.limpiar544(miembro);
						enaho01AService.limpiar545_555(miembro);
						return FragmentoEnaho.CAP500_13.ordinal();
					}
				} else {
					enaho01AService.limpiar544(miembro);
					enaho01AService.limpiar545_555(miembro);
					return FragmentoEnaho.CAP500_13.ordinal();
				}
				
			}			
			return FragmentoEnaho.CAP500_10.ordinal();
		}
		
		return super.getPaginaSiguiente();
	}
	
}
