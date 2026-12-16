package gob.inei.enaho.fragment.enaho01a;


import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.GridFormComponentListener;
import gob.inei.dnce.listeners.OnGuardarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P558E2Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500D;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.util.Date;
import java.util.List;

import util.android.form.ContenedorGoneView;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;

public class Cap500Fragment_017_P558E 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_17";
	private RegistroImpl rlt;
	
	public CheckGroupOtherField cgP558E;
	CheckGroupOtherFieldInput inP558E;
	
	public CheckGroupOtherField cgP558E2;
	CheckGroupOtherFieldInput inP558E2;
	
	public CheckGroupOtherField cgP558E3;
	CheckGroupOtherFieldInput inP558E3;
	
//	GridFormComponent grid558E2;
//	RadioGroupOtherField rg558E21;
//	RadioGroupOtherField rg558E22;
//	RadioButton r558E2_23;
//	LinearLayout ly558E2;
	
	@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rgP558F1A; 
	RadioGroupOtherFieldInput inP558F1A;

	LinearLayout lyP558f;
	@FieldAnnotation(orderIndex=2) 
	public RadioGroupOtherField rgP558F1B; 
	RadioGroupOtherFieldInput inP558F1B;

	public CheckGroupOtherField cgP558G;
	CheckGroupOtherFieldInput inP558G;
	
	public Hogar hogar;	

	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500D cap;
	
	LinearLayout ly401f;

	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
	}
	
	public void setRelevanciaP558FB() {
		CAMPOENA01A_CAP_500D cap = enaho01AService.findCap500DEntity(miembro);
//		String val = grid558E2.getValor("2");
//		boolean r = "2".equals(grid558E2.getValor("1")) 
//				|| ("2".equals(grid558E2.getValor("2")) && !r558E2_23.isChecked())
//				|| (cap!=null && "2".equals(cap.p558e3_1))
//				|| (cap!=null && "2".equals(cap.p558e3_2))
//				;
//		inP558F1B.setRelevancia(r);
		inP558F1B.setRelevancia(true);
		setRelevanciaP558F1();
	}
	
	private void setRelevanciaP558F1() {
		lyP558f.setVisibility( inP558F1A.isRelevante() || inP558F1B.isRelevante() ? View.VISIBLE : View.GONE);
		//lyP558f.setVisibility( inP558F1A.isRelevante() ? View.VISIBLE : View.GONE);

		//Porque se borraba 
		try {
			inP558F1B.setValor(cap.p558f1b);
		} catch (Exception e) {
			getActivityParent().manejarExcepcion(e);
		}
	}
	

	
	private void setVisibility558F1(){
		if(rgP558F1A.getVisibility()==View.GONE && rgP558F1B.getVisibility()==View.GONE){
			lyP558f.setVisibility(View.GONE);
		}
	}
	
	private boolean setRequerido558E1(String E2,String E3){
		if((E2.equals("") && E3.equals(""))||
		   (E2.equals("4") && E3.equals("910"))
				){
			System.out.println("CLICK requerido:"+E2+"-"+E3+".");
			inP558E3.setRequerido(true);
			return true;
		}else{
			inP558E3.setRequerido(false);
			System.out.println("CLICK requeridox:"+E2+"-"+E3+".");
			return false;
		}
//		return E2.equals("") && E3.equals("")? true: false;
	}
	
	private void setValidateE1_6(String E1,String E2,String E3){
		if((E1.equals("")&& E2.equals("") && E3.equals("")) ||
		   (E1.equals("")&& E2.equals("8")&& E3.equals("")) ||	
		   (E1.equals("")&& E2.equals("4")&& E3.equals("9"))||
		   (E1.equals("")&& E2.equals("48")&& E3.equals("9"))
			){
			lyP558f.setVisibility(View.GONE);
			rgP558F1A.setVisibility(View.GONE);
			inP558F1A.setRelevancia(false);
			rgP558F1B.setVisibility(View.GONE);
			inP558F1B.setRelevancia(false);
			setVisibility558F1();
			System.out.println("CLICK E1_6x:"+E1+"-"+E2+"-"+E3+".");
		}else {
			lyP558f.setVisibility(View.VISIBLE);
			if(E1.equals("6")){
				rgP558F1A.setVisibility(View.VISIBLE);
				inP558F1A.setRelevancia(true);
				System.out.println("CLICK E1_6xx:"+E1+"-"+E2+"-"+E3+".");
			}else {
				rgP558F1A.setVisibility(View.GONE);
				inP558F1A.setRelevancia(false);
				setVisibility558F1();
				System.out.println("CLICK E1_6xxx:"+E1+"-"+E2+"-"+E3+".");
		    }
		}
	}
	
	private void setValidateE2_4(String E2,String E3){
//		if(((E2.equals("4")||  E2.equals("48")) && E3.equals("")) ||
//		   ((E2.equals("4")||  E2.equals("48")) && E3.equals("10")) ||
//		     E2.equals("") || (E3.equals("10")  && E3.equals("910")) ||
//		   ((E2.equals("")||   E2.equals("8"))  && E3.equals("9"))
		if(((E2.equals("4") || E2.equals("48")) && E3.equals("10")) ||
		   ((E2.equals("4") || E2.equals("48")) && E3.equals("")  ) ||
		   ((E2.equals("")  || E2.equals("8") ) && E3.equals("910"))||
		   ((E2.equals("")  || E2.equals("8") ) && E3.equals("9"))  ||
		   ((E2.equals("")  || E2.equals("8") ) && E3.equals("10"))
		   ){
			lyP558f.setVisibility(View.VISIBLE);
			rgP558F1B.setVisibility(View.VISIBLE);
			inP558F1B.setRelevancia(true);
			System.out.println("CLICK E2_4:"+E2+"-"+E3+".");
		}else {
			rgP558F1B.setVisibility(View.GONE);
			inP558F1B.setRelevancia(false);
			setVisibility558F1();
			System.out.println("CLICK E2_4x:"+E2+"-"+E3+".");
		}
	}
		
	private void setValidateE3_910(String E2,String E3){
		if((E3.equals("9")   && (E2.equals("8")|| E2.equals("")  )) ||
		   (E3.equals("910") && (E2.equals("8")|| E2.equals("")  )) ||
		   (E3.equals("")    && (E2.equals("4")|| E2.equals("48")))	||
		   (E3.equals("10")  && (E2.equals("")|| E2.equals("4")|| E2.equals("8")|| E2.equals("48")  )) 
				){
			lyP558f.setVisibility(View.VISIBLE);
			rgP558F1B.setVisibility(View.VISIBLE);
			inP558F1B.setRelevancia(true);
			System.out.println("CLICK E1_9:"+E2+"-"+E3+".");
		}else {
			rgP558F1B.setVisibility(View.GONE);
			inP558F1B.setRelevancia(false);
			setVisibility558F1();
			System.out.println("CLICK E1_9x:"+E2+"-"+E3+".");
		}
	}
	
	private void setSaltoP558F1B(String E2,String E3){
//		if(((E2.equals("4")||  E2.equals("48")) && E3.equals("")) ||
//		   ((E2.equals("4")||  E2.equals("48")) && E3.equals("10")) ||
//		     E2.equals("") || (E3.equals("10")  && E3.equals("910")) ||
//		   ((E2.equals("")||   E2.equals("8"))  && E3.equals("9"))
		if(((E2.equals("4") || E2.equals("48")) && E3.equals("10")) ||
		   ((E2.equals("4") || E2.equals("48")) && E3.equals("")  ) ||
		   ((E2.equals("")  || E2.equals("8") ) && E3.equals("910"))||
		   ((E2.equals("")  || E2.equals("8") ) && E3.equals("9"))  ||
		   ((E2.equals("")  || E2.equals("8") ) && E3.equals("10"))
		   ){
			lyP558f.setVisibility(View.VISIBLE);
			rgP558F1B.setVisibility(View.VISIBLE);
			inP558F1B.setRelevancia(true);
			System.out.println("CLICK E2_4:"+E2+"-"+E3+".");
		}else {
			rgP558F1B.setVisibility(View.GONE);
			inP558F1B.setRelevancia(false);
			setVisibility558F1();
			System.out.println("CLICK E2_4x:"+E2+"-"+E3+".");
		}
	}
	
/*	private boolean setValidateP558F1B(String E2,String E3){
				if(((E2.equals("") || E2.equals("8")) && E3.equals(""))
				   ){
					lyP558f.setVisibility(View.VISIBLE);
					rgP558F1B.setVisibility(View.VISIBLE);
					inP558F1B.setRelevancia(true);
					System.out.println("CLICK E2_4:"+E2+"-"+E3+".");
				}else {
					rgP558F1B.setVisibility(View.GONE);
					inP558F1B.setRelevancia(false);
					setVisibility558F1();
					System.out.println("CLICK E2_4x:"+E2+"-"+E3+".");
				}
	}*/
	
			
	
	@Override
	protected void buildFields() throws Exception {
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				enaho01AService.guardarCap500D(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		/**P558E1*/	
		
		//Cuentas
		LabelComponent lbl1;
		cgP558E = new CheckGroupOtherField(getActivity(), "0", altoComponente, MATCH_PARENT );		 
		inP558E = new CheckGroupOtherFieldInput(cgP558E);
		inP558E
		.agregar("1", R.string.campoena01a_cap_500p558e_1,"P558E1")
		.agregar("2", R.string.campoena01a_cap_500p558e_2,"P558E2")
		.agregar("3", R.string.campoena01a_cap_500p558e_3,"P558E3")
		.agregar("7", R.string.campoena01a_cap_500p558e_7,"P558E7")
		.agregarExclusivo("6", R.string.campoena01a_cap_500p558e_6,"P558E6")
//		.agregar("4", R.string.campoena01a_cap_500p558e_4,"P558E4")
//		.agregar("8", R.string.campoena01a_cap_500p558e_8,"P558E8")
//		.agregar("9", R.string.campoena01a_cap_500p558e_9,"P558E9")
//		.agregar("10", R.string.campoena01a_cap_500p558e_10,"P558E10")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = "6".equals(valor);
				//inP558F1A.setRelevancia(r);	
				//setRelevanciaP558F1();
				//cgP558E2.setActivated(false);
				setValidateE1_6(valor,inP558E2.getValor(), inP558E3.getValor());
				
			}			
		})
		.setEtiquetaCorta("558E1-CUENTA")
		;	
	
		lbl1 = new LabelComponent(getActivity()).size(altoComponente, MATCH_PARENT);
		lbl1.setText(getActivity().getResources().getString(R.string.campoena01a_cap_500p558e_title1));		
		cgP558E.addView(lbl1,0);
		f.agregar(inP558E);
		
		//Pagos
		LabelComponent lbl2;
		cgP558E2 = new CheckGroupOtherField(getActivity(), "0", altoComponente, MATCH_PARENT );		 
		inP558E2 = new CheckGroupOtherFieldInput(cgP558E2);
		inP558E2
		.agregar("4", R.string.campoena01a_cap_500p558e_4,"P558E4")
		.agregar("8", R.string.campoena01a_cap_500p558e_8,"P558E8")
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				String msj = "si marco 4(Tarjeta de crédito) y 9(Prestamo), NO puede marcar 10";
				System.out.println("A:"+valor+"-"+inP558E3.getValor()+".");
				if((valor.equals("4")||valor.equals("48")) && inP558E3.getValor().equals("910")) {
					return msj;
				}
				return null;
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				//setValidateE2_4(valor, inP558E3.getValor());
				setSaltoP558F1B(valor, inP558E3.getValor());
				setRequerido558E1(valor, inP558E3.getValor());
				//System.out.println("EDDY:"+inP558E3.getValor());
				//System.out.println("EDDY:"+setRequerido558E1(inP558E2.getValor(),inP558E3.getValor()));
			}
		})
		.setEtiquetaCorta("558E1-PAGOS")
		.setRequerido(false)
		;	
		lbl2 = new LabelComponent(getActivity()).size(altoComponente, MATCH_PARENT);
		lbl2.setText(getActivity().getResources().getString(R.string.campoena01a_cap_500p558e_title2));		
		cgP558E2.addView(lbl2,0);
		f.agregar(inP558E2);
		
		//Deuda
		LabelComponent lbl3;
		cgP558E3 = new CheckGroupOtherField(getActivity(), "0", altoComponente, MATCH_PARENT );		 
		inP558E3 = new CheckGroupOtherFieldInput(cgP558E3);
		inP558E3
		.agregar("9", R.string.campoena01a_cap_500p558e_9,"P558E9")
		.agregar("10", R.string.campoena01a_cap_500p558e_10,"P558E10")
		//.agregarExclusivo("10", R.string.campoena01a_cap_500p558e_10,"P558E10")
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				String msj = "si marco 4(Tarjeta de crédito) y 9(Prestamo), NO puede marcar 10";
				System.out.println("A:"+valor+"-"+inP558E3.getValor()+".");
				if(valor.equals("910") && (inP558E2.getValor().equals("4")|| inP558E2.getValor().equals("48"))) {
					return msj;
				}
				return null;
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
//				boolean r = "10".equals(valor);
//				inP558F1B.setRelevancia(r);				
//				setRelevanciaP558F1();
				
/*				if(valor.matches("10")|| valor.matches("910") ) {
					System.out.println("hola1:"+valor+"/");
					inP558F1B.setRelevancia(true);
					setRelevanciaP558F1();
				}else {
					inP558F1B.setRelevancia(false);
					setRelevanciaP558F1();
					System.out.println("hola2:"+valor+"/");
				}*/
				setSaltoP558F1B(inP558E2.getValor(),valor);
				//setValidateE3_910(inP558E2.getValor(),valor);
				setRequerido558E1(inP558E2.getValor(),valor);
				//System.out.println("PRUEBA DE VALOR E0_x:"+inP558E.getValor());
				System.out.println("PRUEBA DE VALOR gael:"+valor);
				
				
			}			
		})
		.setEtiquetaCorta("558E1-DEUDA")
		//.setRequerido(false)
		//.setRequerido(setRequerido558E1(inP558E2.getValor(),inP558E3.getValor()))
		;	
		lbl3 = new LabelComponent(getActivity()).size(altoComponente, MATCH_PARENT);
		lbl3.setText(getActivity().getResources().getString(R.string.campoena01a_cap_500p558e_title3));		
		cgP558E3.addView(lbl3,0);
		f.agregar(inP558E3);
		
		/**P558E2*/
//		grid558E2 = new GridFormComponent(this, altoComponente, 550, P558E2Dialog.class);
//		rg558E21 = grid558E2.agregar("1", R.string.campoena01a_cap_500p558e2_1);
//		rg558E22 = grid558E2.agregar("2", R.string.campoena01a_cap_500p558e2_2);
//		
//		r558E2_23 = new RadioButton(this.getActivity());
//		r558E2_23.setText("3. Ya tiene");
//		r558E2_23.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {			
//			@Override
//			public void onCheckedChanged(CompoundButton arg0, boolean arg1) {
//				setRelevanciaP558FB();		
//			}
//		});
//		rg558E22.setSize(rg558E22.getLayoutParams().height+10,rg558E22.getLayoutParams().width+150);
//		rg558E22.addView(r558E2_23);
//		
//		grid558E2.setOnGuardar(new OnGuardarPregunta() {
//			@Override
//			public void onGuardar(Pregunta pregunta, boolean limpiar) throws Exception {
//				RegistroImpl reg = new RegistroImpl();
//				reg.agregar("CONGLOME", miembro.conglome);
//				reg.agregar("VIVIENDA", miembro.vivienda);
//				reg.agregar("HOGAR", miembro.hogar);
//				reg.agregar("CODPERSO", miembro.p201);
//				
//				reg.agregar("P558E2_"+pregunta.getCodigo(), "1");		
//				if(limpiar) {
//					reg.agregar("P558E2_"+pregunta.getCodigo(), "2");
//					reg.agregar("P558E3_"+pregunta.getCodigo(), (String)null);
//				}
//				
//				if(pregunta.getCodigo().equals("2")) {
//					if(r558E2_23.isChecked()) {
//						reg.agregar("P558E2_"+pregunta.getCodigo(), "3");
//						reg.agregar("P558E3_"+pregunta.getCodigo(), (String)null);
//					}
//				}
//				
//				enaho01AService.guardarCap500D(reg);
//			}
//			
//			@Override
//			public void onDespuesGuardar() throws Exception {
//				
//			}
//			
//			@Override
//			public List<? extends Item> onAntesGuardar() throws Exception {
//				return null;
//			}
//
//			@Override
//			public void onEliminarOtroDinamico(Pregunta pregunta)
//					throws Exception {			
//			}
//		});	
//		
//		grid558E2.setListener(new GridFormComponentListener() {			
//			@Override
//			public void onTodosNo() throws Exception {
//				
//			}
//			
//			@Override
//			public void onCambioValor(String codigo, String subcodigo, boolean si) throws Exception {
//				setRelevanciaP558FB();
//			}
//		});
//		
		/**P558F1*/
		LabelComponent lbl;
		rgP558F1A = new RadioGroupOtherField(getActivity());
		inP558F1A = new RadioGroupOtherFieldInput(rgP558F1A)
		.agregar("1", R.string.campoena01a_cap_500p558f1_1)
		.agregar("2", R.string.campoena01a_cap_500p558f1_2)
		.agregar("3", R.string.campoena01a_cap_500p558f1_3)
		.agregar("4", R.string.campoena01a_cap_500p558f1_4)
		.agregarOtro("5", getResources().getString(R.string.campoena01a_cap_500p558f1_5), new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558F", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P558F", "1", valor);
			}
		})		
		;		
		lbl = new LabelComponent(getActivity());
		lbl.setText(getActivity().getResources().getString(R.string.campoena01a_cap_500p558f1a));		
		rgP558F1A.addView(lbl,0);
		f.agregar("P558F1A",inP558F1A);
		
		rgP558F1B = new RadioGroupOtherField(getActivity());
		inP558F1B = new RadioGroupOtherFieldInput(rgP558F1B)
		.agregar("6", R.string.campoena01a_cap_500p558f1_6)
		.agregar("7", R.string.campoena01a_cap_500p558f1_7)
		.agregar("8", R.string.campoena01a_cap_500p558f1_8)
		.agregar("9", R.string.campoena01a_cap_500p558f1_9)
		.agregar("10", R.string.campoena01a_cap_500p558f1_10)
		.agregar("11", R.string.campoena01a_cap_500p558f1_11)
		.agregarOtro("12", getResources().getString(R.string.campoena01a_cap_500p558f1_12), new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558F", "2");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P558F", "2", valor);
			}
		})
		;		
		lbl = new LabelComponent(getActivity());
		lbl.setText(getActivity().getResources().getString(R.string.campoena01a_cap_500p558f1b));		
		rgP558F1B.addView(lbl,0);
		f.agregar("P558F1B",inP558F1B);		
		
		cgP558G = new CheckGroupOtherField(getActivity(), "0", altoComponente+15, MATCH_PARENT );		 
		inP558G = new CheckGroupOtherFieldInput(cgP558G);
		inP558G
		.agregar("1", R.string.campoena01a_cap_500p558g_1,"P558G1")
		.agregar("2", R.string.campoena01a_cap_500p558g_2,"P558G2")
		.agregar("3", R.string.campoena01a_cap_500p558g_3,"P558G3")
//		.agregar("4", R.string.campoena01a_cap_500p558g_4,"P558G4")
		.agregar("6", R.string.campoena01a_cap_500p558g_6,"P558G6")
		.agregar("7", R.string.campoena01a_cap_500p558g_7,"P558G7")
		.agregar("8", R.string.campoena01a_cap_500p558g_8,"P558G8")
		.agregarExclusivo("5", R.string.campoena01a_cap_500p558g_5,"P558G5")
		.setEtiquetaCorta("P558G");
		
		f.agregar(inP558G);
		
		
		
		f.setRequeridoInicial(true);
	}	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		LinearLayout ly;	
		/*Title**/
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p558e_tit));
		/*558E1**/
		contenedor.addView(ly = createQuestionSection(R.string.campoena01a_cap_500p558e,Gravity.START|Gravity.CENTER_VERTICAL,createQuestionLabel(R.string.acepte_alternativas),cgP558E,cgP558E2,cgP558E3));		
		inP558E.setContenedor(new ContenedorGoneView(ly));
		
		//contenedor.addView(ly = createQuestionSection(R.string.campoena01a_cap_500p558e,Gravity.START|Gravity.CENTER_VERTICAL,createQuestionLabel(R.string.acepte_alternativas),cgP558E));		
		//inP558E.setContenedor(new ContenedorGoneView(ly));
		
		/*558E2**/
		//contenedor.addView(ly558E2=createQuestionSection(R.string.campoena01a_cap_500p558e2, grid558E2.component()));
		//grid558E2.setContenedor(ly558E2);
		
		/*558F1**/
		contenedor.addView(lyP558f = createQuestionSection(R.string.campoena01a_cap_500p558f1, Gravity.START|Gravity.CENTER_VERTICAL, rgP558F1A, rgP558F1B));
		//contenedor.addView(lyP558f = createQuestionSection(R.string.campoena01a_cap_500p558f1, Gravity.START|Gravity.CENTER_VERTICAL, rgP558F1A));
		//inP558F1.setContenedor(new ContenedorGoneView(lyP558f));
		
		/*558**/
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558g,Gravity.START|Gravity.CENTER_VERTICAL,createQuestionLabel(R.string.acepte_alternativas),cgP558G));
		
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
		if(enaho01AService.correspondeInclusionFinanciera(miembro)) {
			return true;
		}
		
		if(adelantar) {
			f.setRelevancia(false);
			getActivityParent().continuar();
		}
		else {
			getActivityParent().nextFragment(FragmentoEnaho.CAP500_16.ordinal());
		}
		return false;
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		hogar = getActivityParent().getHogar();
		//miembro = getActivityParent().getMiembro();
		cap = enaho01AService.findCap500DEntity(miembro);
		entityToFormulario(cap, f);
		
		CAMPOENA01A_CAP_500 cap500 = enaho01AService.findCap500Entity(miembro);
		Date f500 = cap500.getFechaEntrevistaCapitulo();
		Periodo p1 = DateUtil.getUltimosMeses(12, f500);		
//		replaceText(ly558E2, Util.getListHashMap("$","del "+p1.getInicioFinStringNombreMes_Anho()));
		
//		grid558E2.setValue(new OnSetValue() {		
//			@Override
//			public String getValue(Pregunta it) throws Exception {
//				if(cap!=null) {					
//					if(it.getCodigo().equals("1"))
//						return cap.p558e2_1;
//					if(it.getCodigo().equals("2")) {
//						String val = cap.p558e2_2;
//						if("3".equals(val))
//							r558E2_23.setChecked(true);
//						return val;
//					}
//				}
//				return null;
//			}
//			
//			@Override
//			public String getEspecifique(Pregunta it) throws Exception {
//				return null;				
//			}
//		});
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			//grid558E2.setRelevanciaFija(false);
			
			inP558F1A.setRelevanciaFija(false);
			inP558F1B.setRelevanciaFija(false);
			lyP558f.setVisibility(View.GONE);
		}
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		if((inP558E2.getValor().equals("") || inP558E2.getValor().equals("8")) && inP558E3.getValor().equals("")){
			getCuestionarioContext().mostrarMensaje("558E1-SINO MARCO LA OPCION 4 Y/O 9 DEBE MARCAR OBLIGATORIAMENTE LA OPCION 10");
			inP558E3.requestFocus();
			System.out.println("MARQUINA");
			return false;
			}
		return f.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		//return f.guardarSinValidar() && grid558E2.guardarSinValidar();
		if((inP558E2.getValor().equals("") || inP558E2.getValor().equals("8")) && inP558E3.getValor().equals("")
				   ){
			getCuestionarioContext().mostrarMensaje("558E1-SINO MARCO LA OPCION 4 Y/O 9 DEBE MARCAR OBLIGATORIAMENTE LA OPCION 10");
			inP558E3.requestFocus();
			System.out.println("MARQUINA");
			return false;
					
				}
		return f.guardarSinValidar();
	}
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
}
