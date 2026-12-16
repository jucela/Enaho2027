package gob.inei.enaho.fragment;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.ParametrosPreguntaAleatoria;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.GridFormComponentInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap130Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.ControlRespuestaInseguridad;
import gob.inei.enaho.model.entity.LOG_TIEMPOS;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.date.DateUtil;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

//basado en P558
public abstract class SeguridadAlimentariaFragment 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "130";
	private RegistroImpl rlt;
	
	LinearLayout ly130;
	GridFormComponent grid130;
	GridFormComponentInput in130;
	
	
	@FieldAnnotation(orderIndex=1) 
	public SpinnerField spnP130I; 
	SpinnerFieldInput inP130I;
	
	@FieldAnnotation(orderIndex=2)
	public RadioGroupOtherField rg1301;
	
	@FieldAnnotation(orderIndex=3) 
	public RadioGroupOtherField rg1302;
	
	@FieldAnnotation(orderIndex=4) 
	public RadioGroupOtherField rg1303;
	
	@FieldAnnotation(orderIndex=5) 
	public RadioGroupOtherField rg1304;

	@FieldAnnotation(orderIndex=6)
	public RadioGroupOtherField rg1305;
	
	@FieldAnnotation(orderIndex=7) 
	public RadioGroupOtherField rg1306;
	
	@FieldAnnotation(orderIndex=8) 
	public RadioGroupOtherField rg1306a;
	
	@FieldAnnotation(orderIndex=9) 
	public RadioGroupOtherField rg1307;
	
	@FieldAnnotation(orderIndex=10) 
	public RadioGroupOtherField rg1307a;
	
	@FieldAnnotation(orderIndex=11) 
	public RadioGroupOtherField rg1308;
	
	@FieldAnnotation(orderIndex=12) 
	public RadioGroupOtherField rg1308a;
	
	LinearLayout lyIA_subtit;
	
    Input1 in130_1;
    Input1 in130_2;
    Input1 in130_3;
    Input1 in130_4;
    Input1 in130_5;
    Input1 in130_6;
    Input1 in130_7;
    Input1 in130_8;
    Input1 in130_6a;
    Input1 in130_7a;
    Input1 in130_8a;
		
	public SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	ConglomeradoEntity conglomerado;
	private String vivienda;
	protected Hogar hogar;
	private static int mes;
	
	private Formulario f;
	private Cap130Entity cap;
	
	private ParametrosPreguntaAleatoria param130;
	
	protected abstract int getUbicacionActual();
	protected abstract Date getFechaReferencia() throws Exception;
	
	LinearLayout ly1;
	LinearLayout ly2;
	LinearLayout ly3;
	LinearLayout ly4;
	LinearLayout ly5;
	LinearLayout ly6;
	LinearLayout ly6a;
	LinearLayout ly7;
	LinearLayout ly7a;
	LinearLayout ly8;
	LinearLayout ly8a;
	LinearLayout lyObs;
	
	public TextAreaField txtObs;
	public Input1 inObs;
	
	/**INSEGURIDAD ALIMENTARIA*/
	Map<String, ControlRespuestaInseguridad> preguntas = new HashMap<String, ControlRespuestaInseguridad>();
	
	@Override
	protected void buildFields() throws Exception {		
		//miembro = getActivityParent().getMiembro();
		hogar = getActivityParent().getHogar();				
		conglomerado = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
		vivienda = hogar.getVivienda().getCodigo();
		mes = StringUtil.StringtoInt(conglomerado.mes);
		
		//param130 = new ParametrosPreguntaAleatoria();
		//param130.ubicacion = 4;
		//param130.periodo = 2;
		param130 = EnahoUtil.generarParametrosP130(conglomerado.conglome, vivienda, hogar.getCodigoString());
		
		/**INICIALIZACION INSEGURIDAD ALIMENTARIA*/
//		preguntas.put("130-1", new ControlRespuestaInseguridad());
//		preguntas.put("130-2", new ControlRespuestaInseguridad());
//		preguntas.put("130-3", new ControlRespuestaInseguridad());
//		preguntas.put("130-4", new ControlRespuestaInseguridad());
//		preguntas.put("130-5", new ControlRespuestaInseguridad());
//		preguntas.put("130-6", new ControlRespuestaInseguridad());
//		preguntas.put("130-7", new ControlRespuestaInseguridad());
//		preguntas.put("130-8", new ControlRespuestaInseguridad());
		loadQuestionsInitial();
		preguntas.get("130-I").actualizarInicio();
		/**FIN INSEGURIDAD ALIMENTARIA*/

		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				
				reg.agregar("CONGLOME", conglomerado.conglome);
				reg.agregar("VIVIENDA", vivienda);
				reg.agregar("HOGAR", hogar.getCodigoString());				
				reg.agregar("COMPLETO", "1");
				
				reg.agregar("UBICACION", param130.ubicacion+"");
				reg.agregar("PERIODO", param130.periodo+"");
				
				enaho01Service.guardarCap130(reg);
				
				Map<String, String> map = new HashMap<String, String>();			
				map.put("CODINFOR", inP130I.getValor());
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
		
		spnP130I=EnahoUtil.getSpinnerField(getActivity(), altoComponente,800);
		inP130I = (SpinnerFieldInput) new SpinnerFieldInput(spnP130I)
				.setOnCambioValorListener(new OnCambioValor1Listener() {					
					@Override
					public void onCambioValor(String valor) throws Exception {
						// TODO Auto-generated method stub
						String temp ="", tempPreg ="";
						TextView view = (TextView)lyIA_subtit.getChildAt(0);
						temp = view.getText().toString();				
						tempPreg = getResources().getString(R.string.campoena01_cap_100p130_sub);
						replaceText(lyIA_subtit, Util.getListHashMap(temp, tempPreg));
						replaceText(lyIA_subtit, Util.getListHashMap("#",inP130I.getItemSeleccionado().toString()+""));
					}
				});

		f.agregar("CODINFOR",inP130I);
		
		rg1301  = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in130_1 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg1301)
		.agregar("1", ".SI")
		.agregar("2", ".NO")
		.agregar("3", ".No sabe")
		.agregar("4", ".No responde")
		.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
					System.out.println("RORO1:"+valor);					
					preguntas.get("130-1").actualizar(valor);
			}
		});
		
		rg1302  = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in130_2 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg1302)
		.agregar("1", ".SI")
		.agregar("2", ".NO")
		.agregar("3", ".No sabe")
		.agregar("4", ".No responde")
		.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				System.out.println("RORO2:"+valor);
				preguntas.get("130-2").actualizar(valor);
			}
		});
		
		rg1303  = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in130_3 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg1303)
		.agregar("1", ".SI")
		.agregar("2", ".NO")
		.agregar("3", ".No sabe")
		.agregar("4", ".No responde")
		.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				System.out.println("RORO3:"+valor);
				preguntas.get("130-3").actualizar(valor);
			}
		});
		
		
		rg1304  = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in130_4 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg1304)
		.agregar("1", ".SI")
		.agregar("2", ".NO")
		.agregar("3", ".No sabe")
		.agregar("4", ".No responde")
		.setOnCambioValorListener(new OnCambioValor1Listener() {	
			@Override
			public void onCambioValor(String valor) throws Exception {
				System.out.println("RORO4:"+valor);
				preguntas.get("130-4").actualizar(valor);
			}
		});
		
		
		rg1305  = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in130_5 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg1305)
		.agregar("1", ".SI")
		.agregar("2", ".NO")
		.agregar("3", ".No sabe")
		.agregar("4", ".No responde")
		.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				System.out.println("RORO5:"+valor);
				preguntas.get("130-5").actualizar(valor);
			}
		});
		
		rg1306  = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in130_6 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg1306)
		.agregar("1", ".SI")
		.agregar("2", ".NO")
		.agregar("3", ".No sabe")
		.agregar("4", ".No responde")
		.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				System.out.println("RORO6:"+valor);
				preguntas.get("130-6").actualizar(valor);
//             if(!valor.equals("1")){
//            	  in130_6a.setRelevancia(false);
//              }else{
//            	  in130_6a.setRelevancia(true);
//              }
			}
		});
		
		rg1307  = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in130_7 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg1307)
		.agregar("1", ".SI")
		.agregar("2", ".NO")
		.agregar("3", ".No sabe")
		.agregar("4", ".No responde")
		.setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				System.out.println("RORO7:"+valor);
				preguntas.get("130-7").actualizar(valor);
//              if(!valor.equals("1")){
//            	  in130_7a.setRelevancia(false);
//              }else{
//            	  in130_7a.setRelevancia(true);
//              }
			}
		});
		
		
		rg1308  = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in130_8 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg1308)
		.agregar("1", ".SI")
		.agregar("2", ".NO")
		.agregar("3", ".No sabe")
		.agregar("4", ".No responde").setOnCambioValorListener(new OnCambioValor1Listener() {				
			@Override
			public void onCambioValor(String valor) throws Exception {
				System.out.println("RORO8:"+valor);
				preguntas.get("130-8").actualizar(valor);
//              if(!valor.equals("1")){
//            	  in130_8a.setRelevancia(false);
//              }else{
//            	  in130_8a.setRelevancia(true);
//              }
			}
		});
		
		rg1306a  = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
/*		in130_6a = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg1306a)
		.agregar("1", ".1 a 2 veces")
		.agregar("2", ".3 a 10 veces")
		//.agregar("3", ".Más de 10 veces")
		.agregar("3", ".No sabe")
		.agregar("4", ".No responde");*/
		
		
		rg1307a  = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		in130_7a = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg1307a)
//		.agregar("1", ".1 a 2 veces")
//		.agregar("2", ".3 a 10 veces")
//		//.agregar("3", ".Más de 10 veces")
//		.agregar("3", ".No sabe")
//		.agregar("4", ".No responde");

		rg1308a  = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		in130_8a = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg1308a)
//		.agregar("1", ".1 a 2 veces")
//		.agregar("2", ".3 a 10 veces")
//		//.agregar("3", ".Más de 10 veces")
//		.agregar("3", ".No sabe")
//		.agregar("4", ".No responde");
		
		
/*		grid130 = new GridFormComponent(this,altoComponente+35,800,null,false,0);
		grid130.setAnchoRadioGroup(300);		
		in130 = new GridFormComponentInput(grid130);
		
        in130.setOnAgregarListener(new GridFormComponentInput.OnAgregarListener() {			
			@Override
			public void onAgregar(String key, RadioGroupOtherFieldInput in) throws Exception {
				// TODO Auto-generated method stub
				
				System.out.println("GAELITO_pruebax:"+key);
				System.out.println("GAELITO_pruebax:"+in);
				//in.agregar("P130_"+key+"B",inMonto);
				
				if(key.equals("6")) {
					in.setOnCambioValorListener(new OnCambioValor1Listener() {
						
						@Override
						public void onCambioValor(String valor) throws Exception {						
			                if(!valor.equals("1")){
			                	System.out.println("GAELITO_pruebax:1x");
			                    in130_6a.setRelevancia(false);
			                    in130_6a.setRequerido(false);
			                }else{
			                	System.out.println("GAELITO_pruebax:2x");
			                	in130_6a.setRelevancia(true);
			                	in130_6a.setRequerido(true);
			                }
						}
					});
				}else {
				}
			}
		});*/
        
//        grid130.setRestriccionInmediata(new GridFormComponentRestriccion() {			
//			@Override
//			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
//				System.out.println("GAELITO_NOAH1:"+codigo);
//				System.out.println("GAELITO_NOAH2:"+subcodigo);
//				System.out.println("GAELITO_NOAH3:"+valor);
//				return null;
//			}
//		});
		
//        rg1301  = in130.agregar("1", R.string.campoena01_cap_100p130_1t,"P130_1").agregar("3", "No sabe").agregar("4", "No responde").getView();
//        rg1302  = in130.agregar("2", R.string.campoena01_cap_100p130_2t,"P130_2").agregar("3", "No sabe").agregar("4", "No responde").getView();
//        rg1303  = in130.agregar("3", R.string.campoena01_cap_100p130_3t,"P130_3").agregar("3", "No sabe").agregar("4", "No responde").getView();
//        rg1304  = in130.agregar("4", R.string.campoena01_cap_100p130_4t,"P130_4").agregar("3", "No sabe").agregar("4", "No responde").getView();
//        rg1305  = in130.agregar("5", R.string.campoena01_cap_100p130_5t,"P130_5").agregar("3", "No sabe").agregar("4", "No responde").getView();
//        rg1306  = in130.agregar("6", R.string.campoena01_cap_100p130_6t,"P130_6").agregar("3", "No sabe").agregar("4", "No responde").getView();
//        rg1306a = in130.agregar("6a",R.string.campoena01_cap_100p130_6at,"P130_6A").agregar("3", "Más de 10 veces").agregar("4", "No sabe").agregar("5", "No responde").getView();
//        rg1307  = in130.agregar("7", R.string.campoena01_cap_100p130_7t,"P130_7").agregar("3", "No sabe").agregar("4", "No responde").getView();
//        rg1307a = in130.agregar("7a",R.string.campoena01_cap_100p130_7at,"P130_7A").agregar("3", "Más de 10 veces").agregar("4", "No sabe").agregar("5", "No responde").getView();
//        rg1308  = in130.agregar("8", R.string.campoena01_cap_100p130_8t,"P130_8").agregar("3", "No sabe").agregar("4", "No responde").getView();        
//        rg1308a = in130.agregar("8a",R.string.campoena01_cap_100p130_8at,"P130_8A").agregar("3", "Más de 10 veces").agregar("4", "No sabe").agregar("5", "No responde").getView();
//       
//        rg1306a.getRadioButton(0).setText("1 a 2 veces");
//        rg1306a.getRadioButton(1).setText("3 a 10 veces");
//        rg1307a.getRadioButton(0).setText("1 a 2 veces");
//        rg1307a.getRadioButton(1).setText("3 a 10 veces");
//        rg1308a.getRadioButton(0).setText("1 a 2 veces");
//        rg1308a.getRadioButton(1).setText("3 a 10 veces");
//        
//        
//        in130_6a = new RadioGroupOtherFieldInput(rg1306a);
//        in130_7a = new RadioGroupOtherFieldInput(rg1307a);
//        in130_8a = new RadioGroupOtherFieldInput(rg1308a);
        
        
//        rg1306.getValue().equals(o);
         
        
//        in130_6 = (RadioGroupOtherFieldInput)new RadioGroupOtherFieldInput(rg1306).setOnCambioValorListener(new OnCambioValor1Listener() {
//            @Override
//            public void onCambioValor(String valor) throws Exception {
//                System.out.println("GAELITO_TLV:"+valor);
//                System.out.println("GAELITO_input:"+in130_6.getValor());
//                in130.agregar("1", valor);
//                if(!valor.equals("1")){
//                    in130_6a.setRelevancia(false);
//                }else{
//                	in130_6a.setRelevancia(true);
//                } 
//            }
//        }); 
//        
//        
//        in130_7 = new RadioGroupOtherFieldInput(rg1307).setOnCambioValorListener(new OnCambioValor1Listener() {
//            @Override
//            public void onCambioValor(String valor) throws Exception {
//                System.out.println("GAELITO_TLV:"+valor);
//                if(!valor.equals("1")){
//                    in130_7a.setRelevancia(false);
//                }else{
//                	in130_7a.setRelevancia(true);
//                }               
//            }
//        });
//        
//        in130_8 = new RadioGroupOtherFieldInput(rg1308).setOnCambioValorListener(new OnCambioValor1Listener() {
//            @Override
//            public void onCambioValor(String valor) throws Exception {
//                System.out.println("GAELITO_TLV:"+valor);
//                if(!valor.equals("1")){
//                    in130_8a.setRelevancia(false);
//                }else{
//                	in130_8a.setRelevancia(true);
//                }                 
//            }
//        });
//        
//        grid130.setAlto("1", 200);
//        grid130.setAlto("2", 200);
//        grid130.setAlto("3", 200);
//        grid130.setAlto("4", 200);
//        grid130.setAlto("5", 200);
//        grid130.setAlto("6", 200);
//        grid130.setAlto("6a", 230);
//        grid130.setAlto("7", 200);
//        grid130.setAlto("7a", 230);
//        grid130.setAlto("8", 200);
//        grid130.setAlto("8a", 230);
//		  grid130.setRequerido(true);//NO PIDE VALIDACION AL GUARDAR	
		txtObs = new TextAreaField(getActivity()).size(altoComponente*3, 600).maxLength(250).soloTextoNumero();
		inObs = new TextAreaFieldInput(txtObs);		
		f.agregar("P130_OBS",inObs);
		
		f.agregar("P130_1",in130_1);
		f.agregar("P130_2",in130_2);
		f.agregar("P130_3",in130_3);
		f.agregar("P130_4",in130_4);
		f.agregar("P130_5",in130_5);
		f.agregar("P130_6",in130_6);
		//f.agregar("P130_6a",in130_6a);
		f.agregar("P130_7",in130_7);
		//f.agregar("P130_7a",in130_7a);
		f.agregar("P130_8",in130_8);
		//f.agregar("P130_8a",in130_8a);
		f.setRequeridoInicial(true);//PIDE VALIDACIONES PARA GUARDAR
		inObs.setRequerido(false);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c130));
		contenedor.addView(createQuestionSection(R.string.campoena01_cap_100p130i,spnP130I)); 
				
		lyIA_subtit = new LinearLayout(getActivity()) ;
		lyIA_subtit.addView(EnahoUtil.getSubTituloCapituloIzquierda(getActivity(), R.string.campoena01_cap_100p130_sub));			
		contenedor.addView(lyIA_subtit);
		//contenedor.addView(EnahoUtil.getSubTituloCapituloIzquierda(this.getActivity(),R.string.campoena01_cap_100p130_sub));
		
		contenedor.addView(ly1=createQuestionSection(R.string.campoena01_cap_100p130_1t,LinearLayout.HORIZONTAL,rg1301));
		in130_1.setContenedor(new ContenedorGoneView(ly1));
		contenedor.addView(ly2=createQuestionSection(R.string.campoena01_cap_100p130_2t,LinearLayout.HORIZONTAL,rg1302));
		in130_2.setContenedor(new ContenedorGoneView(ly2));
		contenedor.addView(ly3=createQuestionSection(R.string.campoena01_cap_100p130_3t,LinearLayout.HORIZONTAL,rg1303));
		in130_3.setContenedor(new ContenedorGoneView(ly3));
		contenedor.addView(ly4=createQuestionSection(R.string.campoena01_cap_100p130_4t,LinearLayout.HORIZONTAL,rg1304));
		in130_4.setContenedor(new ContenedorGoneView(ly4));
		contenedor.addView(ly5=createQuestionSection(R.string.campoena01_cap_100p130_5t,LinearLayout.HORIZONTAL,rg1305));
		in130_5.setContenedor(new ContenedorGoneView(ly5));
		contenedor.addView(ly6=createQuestionSection(R.string.campoena01_cap_100p130_6t,LinearLayout.HORIZONTAL,rg1306));
		in130_6.setContenedor(new ContenedorGoneView(ly6));
		//contenedor.addView(ly6a=createQuestionSection(R.string.campoena01_cap_100p130_6at,LinearLayout.HORIZONTAL,rg1306a));
		//in130_6a.setContenedor(new ContenedorGoneView(ly6a));
		contenedor.addView(ly7=createQuestionSection(R.string.campoena01_cap_100p130_7t,LinearLayout.HORIZONTAL,rg1307));
		in130_7.setContenedor(new ContenedorGoneView(ly7));
		//contenedor.addView(ly7a=createQuestionSection(R.string.campoena01_cap_100p130_7at,LinearLayout.HORIZONTAL,rg1307a));
		//in130_7a.setContenedor(new ContenedorGoneView(ly7a));
		contenedor.addView(ly8=createQuestionSection(R.string.campoena01_cap_100p130_8t,LinearLayout.HORIZONTAL,rg1308));
		in130_8.setContenedor(new ContenedorGoneView(ly8));
		//contenedor.addView(ly8a=createQuestionSection(R.string.campoena01_cap_100p130_8at,LinearLayout.HORIZONTAL,rg1308a));
		//in130_8a.setContenedor(new ContenedorGoneView(ly8a));
		contenedor.addView(lyObs=createQuestionSection(R.string.P_sup_obs_tipo_error,txtObs));
		inObs.setContenedor(new ContenedorGoneView(lyObs));
		//contenedor.addView(ly130=createQuestionSection(R.string.campoena01_cap_100p130, Gravity.START, grid130.component() ));
		
		//grid130.setContenedor(ly130);
	}
		
	@SuppressWarnings("unused")
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		System.out.println("GAELITO1:"+Configuracion.FUNCIONALIDAD_INSEGURIDAD_ALIMENTARIA_P130);
		System.out.println("GAELITO2_UBICACION:"+getUbicacionActual());
		System.out.println("GAELITO3_UBICACION_ALEATORIA:"+param130.ubicacion);
		System.out.println("GAELITO4:"+Configuracion.nANHO);
		System.out.println("GAELITO5:"+!EnahoUtil.aplicarSubsistemaReentrevista(getActivity()));
		System.out.println("GAELITO6:"+param130.periodo);
		System.out.println("GAELITO7:"+mes);
		System.out.println("GAELITO8:"+adelantar);
		if(Configuracion.FUNCIONALIDAD_INSEGURIDAD_ALIMENTARIA_P130 
				//&& getUbicacionActual()==param130.ubicacion
				&& getUbicacionActual()==4
				//&& ((Configuracion.nANHO == 2024 && mes>=8) || Configuracion.nANHO>2022)
				//&& (Configuracion.nANHO == 2024 && mes==12)
				&& ((Configuracion.nANHO == 2025 && mes>=1)||(Configuracion.nANHO>=2026))
				    && !EnahoUtil.aplicarSubsistemaReentrevista(getActivity())
				) {
			System.out.println("RORO_ADELANTAR1:"+adelantar);
			return super.preCargarDatos(adelantar);
		}
		else {
			System.out.println("RORO_ADELANTAR2:"+adelantar);
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		
		hogar = getActivityParent().getHogar();
		
		List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaCap130(hogar);
		inP130I.setMostrarSoloEtiqueta();
		inP130I.limpiarItems();
		if(param130.ubicacion==1) {
			inP130I.agregar("00", "00. Omisión de datos");
		}
		for(Cap200Entity c : lista) {
			inP130I.agregar(c.p201, c.getOrdenNombresApellidos());
		}
		
		cap = enaho01Service.findCap130EntityByHogar(hogar);
		entityToFormulario(cap, f);
		
//		Periodo p = null;
//		String texto = null;
//		if(param130.periodo==1) {				
//			p = DateUtil.getUltimasSemanas(4, getFechaReferencia(), DateUtil.CAMBIO_SEMANA.DOMINGO_00HRS);
//			texto = "las últimas 4 semanas";
//		}
//		else if(param130.periodo==2) {
//			p = DateUtil.getUltimosDias(15,getFechaReferencia());
//			texto = "los últimos 15 días";
//		}
//		else if(param130.periodo==3) {
//			p = DateUtil.getUltimosDias(7, getFechaReferencia());
//			texto = "los últimos 7 días";
//		}
//		else if(param130.periodo==4) {
//			p = DateUtil.getUltimosMeses(12,getFechaReferencia());
//			texto = "los últimos 12 meses";
//		}
		
		//Periodo p = DateUtil.getUltimosMeses(2,getFechaReferencia());		
		replaceText(lyIA_subtit, Util.getListHashMap("#","________"));

		String p2 = DateUtil.getMesAnhoAnterior(getFechaReferencia());
		String texto = "el mes anterior";
		
		//Periodo p2 = DateUtil.getUltimosMeses(12,getFechaReferencia());
		//String texto = "los últimos 12 meses";
		if(p2!=null) {
//			replaceText(ly130, Util.getListHashMap("$",texto));
//			
//			for(int i=1;i<=8;i++) {
//				replaceText(grid130.getEtiqueta(i+""), Util.getListHashMap("#",texto));
//				replaceText(grid130.getEtiqueta(i+""), Util.getListHashMap("$",p.getInicioFinString()));
//			}
//            replaceText(grid130.getEtiqueta("6a"), Util.getListHashMap("#",texto));
//            replaceText(grid130.getEtiqueta("7a"), Util.getListHashMap("#",texto));
//            replaceText(grid130.getEtiqueta("8a"), Util.getListHashMap("#",texto));
			
			replaceText(ly1, Util.getListHashMap("#",texto));
			replaceText(ly1, Util.getListHashMap("$",p2));
			replaceText(ly2, Util.getListHashMap("#",texto));
			replaceText(ly2, Util.getListHashMap("$",p2));
			replaceText(ly3, Util.getListHashMap("#",texto));
			replaceText(ly3, Util.getListHashMap("$",p2));
			replaceText(ly4, Util.getListHashMap("#",texto));
			replaceText(ly4, Util.getListHashMap("$",p2));
			replaceText(ly5, Util.getListHashMap("#",texto));
			replaceText(ly5, Util.getListHashMap("$",p2));
			replaceText(ly6, Util.getListHashMap("#",texto));
			replaceText(ly6, Util.getListHashMap("$",p2));
			//replaceText(ly6a,Util.getListHashMap("#",texto));
			//replaceText(ly6a,Util.getListHashMap("$",p2));
			replaceText(ly7, Util.getListHashMap("#",texto));
			replaceText(ly7, Util.getListHashMap("$",p2));
			//replaceText(ly7a,Util.getListHashMap("#",texto));
			//replaceText(ly7a,Util.getListHashMap("$",p2));
			replaceText(ly8, Util.getListHashMap("#",texto));
			replaceText(ly8, Util.getListHashMap("$",p2));
			//replaceText(ly8a,Util.getListHashMap("#",texto));
			//replaceText(ly8a,Util.getListHashMap("$",p2));
		}
	}
	
	@Override
	protected void onFinalizarCargaInicial() {
//		f.setGuardarOnCambioValor(true);
	}

	@Override
	public boolean grabarOrThrow() throws Exception {	
		if(f.guardar()==true) {
			System.out.println("RORO_GRABAR:TRUE->");
			saveListQuestions();			
		}
		return f.guardar();
	}

	@Override
	public boolean grabarSinValidar() throws Exception {
	    if(!validarPreguntas(
	    		inP130I.getValor(),
	    		in130_1.getValor(),
	    		in130_2.getValor(),
	    		in130_3.getValor(),
	    		in130_4.getValor(),
	    		in130_5.getValor(),
	    		in130_6.getValor(),
	    		in130_7.getValor(),
	    		in130_8.getValor())
			 ) {//NINGUNA OPCION MARCADA O SE SELECCIONÓ SOLO INFORMANTE PERO NO LAS OTRAS PREGUNTAS
			System.out.println("RORO_GRABAR_SIN: NO GUARDAR Y MOSTRAR MENSAJE DE COMPLETAR");
			return f.guardar();
		}else {
			System.out.println("RORO_GRABAR_SIN:SE GUARDO SIN VALIDAR");
			saveListQuestions();
			return f.guardarSinValidar();
		}	
		//return f.guardarSinValidar();
	}
		

	/**INICIALIZAR LISTA DE OPCIONES DE TIEMPO*/
	public void loadQuestionsInitial() {
		String[] codigos = {"130-I","130-1","130-2","130-3","130-4","130-5","130-6","130-7","130-8","130-F"};
		for(String codigo : codigos) {
		    ControlRespuestaInseguridad p = new ControlRespuestaInseguridad();
		    List<LOG_TIEMPOS> x = hogarService.findLogTiemposIns(conglomerado.conglome, vivienda, hogar.getCodigoString(), codigo);
		    if(x.size()>0){
		        String respuesta     = x.get(0).codperso;
			    String fechaCreacion = x.get(0).feccre;
			    String fechaCambio   = x.get(0).fecreg;
			    p.setInicial(respuesta, fechaCreacion, fechaCambio);
		    }
		    //preguntas.put("130-1", new ControlRespuestaInseguridad());
		    System.out.println("RORO_LOAD_INICIAL_CODIGO:"+codigo);
		    System.out.println("RORO_LOAD_INICIAL_RES:"+p.getRespuesta());
		    System.out.println("RORO_LOAD_INICIAL_FCRE:"+p.getFechaCreacion());
		    System.out.println("RORO_LOAD_INICIAL_FUPD:"+p.getFechaCambio());
		    preguntas.put(codigo, p);
		}
	}
	
	/**GUARDAR LISTA DE OPCIONES DE TIEMPOS*/
	public void saveListQuestions() {
		preguntas.get("130-F").actualizarFin();		
		if(validarExiste130()) {
			for (Map.Entry<String, ControlRespuestaInseguridad> entry : preguntas.entrySet()) {
			    String codigo = entry.getKey();
			    ControlRespuestaInseguridad p = entry.getValue();
			    if(p.tieneRespuesta()) {
			    	saveTimeOption(codigo,p.getRespuesta(), p.getFechaCreacion(), p.getFechaCambio());
			    }
			    
			}
			System.out.println("RORO_GRABAR:TRUE-NO EXISTE REGISTROS");
		}else {
			System.out.println("RORO_GRABAR:FALSE-EXISTE REGISTROS");
		}

		//saveTimeOption("130-F","",getFechaNow(),getFechaNow());
	}
	
	/**GUARDAR OPCION DE TIEMPO*/
	public void saveTimeOption(String opcion,String respuesta,String date,String dateUpdate) {
		System.out.println("RORO_SAVE:"+opcion);
		System.out.println("RORO_FECHA_SAVE:"+date);
		System.out.println("RORO_FECHA_UPDATE:"+dateUpdate);
		System.out.println("RORO_CONG:"+conglomerado.conglome);
		System.out.println("RORO_HOGAR:"+vivienda);
		System.out.println("RORO_NRO:"+hogar.getCodigoString());
		if(opcion!="0") {
			List<LOG_TIEMPOS> x = hogarService.findLogTiemposIns(conglomerado.conglome, vivienda, hogar.getCodigoString(), opcion);
			System.out.println("RORO_SAVE_SIZE:"+x);
			if(x.size()==0) {//GUARDAR
				System.out.println("RORO_SAVE_IF");
				try {
					System.out.println("RORO_SAVE");
					System.out.println("RORO_HOGAR2:"+getActivityParent().getHogar());
					hogarService.saveOrUpdateInseguridad1(getActivityParent().getHogar(),respuesta,null,opcion,date);
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}else {//ACTUALIZAR
				System.out.println("RORO_SAVE_ELSE");
			       try {
			    	   System.out.println("RORO_UPDATE");
					hogarService.saveOrUpdateInseguridad2(getActivityParent().getHogar(),respuesta,opcion,dateUpdate);
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}			
		}
	}
	
	//VALIDAR SI SE REPSONDIO 130-1...130-8
	public boolean validarExiste130() {

		if(cap!=null) {//EXISTE
			System.out.println("RORO_130_EXISTE");
			if(
					(cap.p130_1!=null || !cap.p130_1.isEmpty()) &&
					(cap.p130_2!=null || !cap.p130_2.isEmpty()) &&
					(cap.p130_3!=null || !cap.p130_3.isEmpty()) &&
					(cap.p130_4!=null || !cap.p130_4.isEmpty()) &&
					(cap.p130_5!=null || !cap.p130_5.isEmpty()) &&
					(cap.p130_6!=null || !cap.p130_6.isEmpty()) &&
					(cap.p130_7!=null || !cap.p130_7.isEmpty()) &&
					(cap.p130_8!=null || !cap.p130_8.isEmpty()) 
					
			) {// SI 130-1...130-8 SE RESPONDIERON TODOS
				System.out.println("RORO_130_IF_1:"+cap.p130_1);
				System.out.println("RORO_130_IF_2:"+cap.p130_2);
				System.out.println("RORO_130_IF_3:"+cap.p130_3);
				System.out.println("RORO_130_IF_4:"+cap.p130_4);
				System.out.println("RORO_130_IF_5:"+cap.p130_5);
				System.out.println("RORO_130_IF_6:"+cap.p130_6);
				System.out.println("RORO_130_IF_7:"+cap.p130_7);
				System.out.println("RORO_130_IF_8:"+cap.p130_8);
				System.out.println("RORO_130_EXISTE_RESPONDIERON_TODOS");
				return false;
			}else {// SI 130-1...130-8 SE RESPONDIO AL MENOS 1
				System.out.println("RORO_130_ELSE_1:"+cap.p130_1);
				System.out.println("RORO_130_ELSE_2:"+cap.p130_2);
				System.out.println("RORO_130_ELSE_3:"+cap.p130_3);
				System.out.println("RORO_130_ELSE_4:"+cap.p130_4);
				System.out.println("RORO_130_ELSE_5:"+cap.p130_5);
				System.out.println("RORO_130_ELSE_6:"+cap.p130_6);
				System.out.println("RORO_130_ELSE_7:"+cap.p130_7);
				System.out.println("RORO_130_ELSE_8:"+cap.p130_8);
				System.out.println("RORO_130_EXISTE_RESPONDIERON_ALGUNO");
				return false;
			}			
		}else {//NO EXISTE
			System.out.println("RORO_130_NO_EXISTE");
			return true;
		}
	}
			
	/**VALIDAR ANTES DE GUARDAR*/
	public boolean validarPreguntas(
	        String inP130I,
	        String in130_1,
	        String in130_2,
	        String in130_3,
	        String in130_4,
	        String in130_5,
	        String in130_6,
	        String in130_7,
	        String in130_8
			) {
	    boolean informanteLleno = inP130I != null && !inP130I.trim().isEmpty();
	    List<String> respuestas = Arrays.asList(
	    		in130_1,
	            in130_2,
	            in130_3,
	            in130_4,
	            in130_5,
	            in130_6,
	            in130_7,
	            in130_8
	    );
	    boolean hayOtraRespuesta  = false;

	    for (String respuesta : respuestas) {
	        if (respuesta != null && !respuesta.trim().isEmpty()) {
	        	hayOtraRespuesta  = true;
	            break;
	        }
	    }

	    //  Informante obligatorio
	    if (!informanteLleno) {
	        return false;
	    }

	    //  Debe haber al menos otra respuesta
	    if (!hayOtraRespuesta) {
	        return false;
	    }

	    return true;
	}
	
	/**VISUALIZAR EN TOOLBAR*/
	public static boolean mostrar(String conglome) throws SQLException {
		//ConglomeradoEntity c = AppContext.getServices().getSegmentacionService().findConglomeradoEntity(conglome);
		ConglomeradoEntity c = AppContext.getServices().getSegmentacionService().findConglomeradoEntity(conglome);
		if((Configuracion.nANHO>=2025 && StringUtil.StringtoInt(c.mes)>=1))
			return true;
		return false;
		
	}
	
}
