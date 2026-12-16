package gob.inei.enaho.menu;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.enaho01a.saltos.CuadroE;
import gob.inei.enaho.fragment.enaho01a.saltos.CuadroG;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500B;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;

import java.sql.SQLException;

import org.json.JSONException;

import android.graphics.Color;
import android.graphics.Typeface;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;

public abstract class Cap500IrPagDialog extends DialogFragmentComponentWithoutXML	{
private TextView txt1;
private ButtonComponent btn1;
private ButtonComponent btn2;
private ButtonComponent btn3;
private ButtonComponent btn4;
private ButtonComponent btn5;
private ButtonComponent btn6;
private ButtonComponent btn7;
private ButtonComponent btn8;
private ButtonComponent btn9;
private ButtonComponent btn10;
private ButtonComponent btn11;
private ButtonComponent btn12;
private ButtonComponent btn13;
private ButtonComponent btn14;
private ButtonComponent btn15;
private ButtonComponent btn16;
private ButtonComponent btn17;
private ButtonComponent btn18;
private ButtonComponent btn19;
private ButtonComponent btn20;
private ButtonComponent btn21;
private ButtonComponent btn22;
public CuestionarioFragmentActivity a;

private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();

private CAMPOENA01A_CAP_500 cap500;
private CAMPOENA01A_CAP_500A cap500A;
private CAMPOENA01A_CAP_500B cap500B;
private Cap200Entity miembro;

	public Cap500IrPagDialog(CuestionarioFragmentActivity actividad) {
		this.a=actividad;
	}

	@Override
	protected void buildFields() throws Exception {
		
		int anchoBoton = 170;
		
		btn1= new ButtonComponent(getActivity());
		btn1.setSize(anchoBoton, altoComponente);
		btn1.setText("501 - 504");		
		btn1.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_1.ordinal());
				getBtnCancelar().performClick();
				
			}
		});
		
		btn2= new ButtonComponent(getActivity());
		btn2.setText("505 - 513A");
		btn2.setSize(anchoBoton, altoComponente);
		btn2.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_2.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn3= new ButtonComponent(getActivity());
		btn3.setText("514 - 515");	
		btn3.setSize(anchoBoton, altoComponente);
		btn3.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_3.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn4= new ButtonComponent(getActivity());
		btn4.setText("516 - 518");		
		btn4.setSize(anchoBoton, altoComponente);
		btn4.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_3A.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn5= new ButtonComponent(getActivity());
		btn5.setText("519 - 521B");	
		btn5.setSize(anchoBoton, altoComponente);
		btn5.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_4.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn6= new ButtonComponent(getActivity());
		btn6.setText("521C - 521D");		
		btn6.setSize(anchoBoton, altoComponente);
		btn6.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_4A.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn7= new ButtonComponent(getActivity());
		btn7.setText("523 - 529");		
		btn7.setSize(anchoBoton, altoComponente);
		btn7.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_5.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn8= new ButtonComponent(getActivity());
		btn8.setText("530 - 536");		
		btn8.setSize(anchoBoton, altoComponente);
		btn8.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_6.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn9= new ButtonComponent(getActivity());
		btn9.setText("537");	
		btn9.setSize(anchoBoton, altoComponente);
		btn9.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_7.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn10= new ButtonComponent(getActivity());
		btn10.setText("538 - 540");		
		btn10.setSize(anchoBoton, altoComponente);
		btn10.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_8.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn11= new ButtonComponent(getActivity());
		btn11.setText("541 - 543");		
		btn11.setSize(anchoBoton, altoComponente);
		btn11.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_9.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn12= new ButtonComponent(getActivity());
		btn12.setText("544");		
		btn12.setSize(anchoBoton, altoComponente);
		btn12.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_10.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn13= new ButtonComponent(getActivity());
		btn13.setText("545 - 551");		
		btn13.setSize(anchoBoton, altoComponente);
		btn13.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_11.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn14= new ButtonComponent(getActivity());
		btn14.setText("552 - 555");		
		btn14.setSize(anchoBoton, altoComponente);
		btn14.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_12.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn15= new ButtonComponent(getActivity());
		btn15.setText("556");		
		btn15.setSize(anchoBoton, altoComponente);
		btn15.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_13.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn16= new ButtonComponent(getActivity());
		btn16.setText("557");		
		btn16.setSize(anchoBoton, altoComponente);
		btn16.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_14.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn17= new ButtonComponent(getActivity());
		btn17.setText("558");		
		btn17.setSize(anchoBoton, altoComponente);
		btn17.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_15.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn18= new ButtonComponent(getActivity());
		btn18.setText("558A - 558D1");	
		btn18.setSize(anchoBoton, altoComponente);
		btn18.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_16.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn19= new ButtonComponent(getActivity());
		btn19.setText("558E - 558G");	
		btn19.setSize(anchoBoton, altoComponente);
		btn19.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_17.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn20= new ButtonComponent(getActivity());
		btn20.setText("558H");		
		btn20.setSize(anchoBoton, altoComponente);
		btn20.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_18.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn21= new ButtonComponent(getActivity());
		btn21.setText("559");		
		btn21.setSize(anchoBoton, altoComponente);
		btn21.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				a.nextFragment(FragmentoEnaho.CAP500_19.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		btn22= new ButtonComponent(getActivity());
		btn22.setText("560");		
		btn22.setSize(anchoBoton, altoComponente);
		btn22.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub				
				a.nextFragment(FragmentoEnaho.CAP500_20.ordinal());
				getBtnCancelar().performClick();
			}
		});
		
		
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {
		//contenedor.addView(createQuestionSection(0,txt1));
		LinearLayout ly1 = new LinearLayout(getActivity());
		LinearLayout ly2 = new LinearLayout(getActivity());
		LinearLayout ly3 = new LinearLayout(getActivity());
		LinearLayout ly4 = new LinearLayout(getActivity());
		LinearLayout ly5 = new LinearLayout(getActivity());
		LinearLayout ly6 = new LinearLayout(getActivity());
		
		
		ly1.setBackgroundColor(Color.WHITE);
		ly2.setBackgroundColor(Color.WHITE);
		ly3.setBackgroundColor(Color.WHITE);
		ly4.setBackgroundColor(Color.WHITE);
		ly5.setBackgroundColor(Color.WHITE);
		ly6.setBackgroundColor(Color.WHITE);
		/*GridLayout lyboton= new GridLayout(getActivity());
		lyboton.setBackgroundColor(Color.WHITE);
		lyboton.setColumnCount(4);*/
		LayoutParams lparams= new LayoutParams(LayoutParams.WRAP_CONTENT,LayoutParams.WRAP_CONTENT);
	
		lparams.gravity=Gravity.CENTER;
		//lyboton.setLayoutParams(lparams);
		ly1.setLayoutParams(lparams);
		ly2.setLayoutParams(lparams);
		ly3.setLayoutParams(lparams);
		ly4.setLayoutParams(lparams);
		ly5.setLayoutParams(lparams);
		ly6.setLayoutParams(lparams);
		
		ly1.addView(btn1);
		ly1.addView(btn2);
		ly1.addView(btn3);
		ly1.addView(btn4);
		
		ly2.addView(btn5);
		ly2.addView(btn6);
		ly2.addView(btn7);
		ly2.addView(btn8);
		
		ly3.addView(btn9);
		ly3.addView(btn10);
		ly3.addView(btn11);
		ly3.addView(btn12);
		
		ly4.addView(btn13);
		ly4.addView(btn14);
		ly4.addView(btn15);
		ly4.addView(btn16);
		
		ly5.addView(btn17);
		ly5.addView(btn18);
		ly5.addView(btn19);
		ly5.addView(btn20);
		
		ly6.addView(btn21);
		ly6.addView(btn22);
				
		contenedor.setBackgroundColor(Color.WHITE);
		contenedor.addView(ly1,lparams);
		contenedor.addView(ly2,lparams);
		contenedor.addView(ly3,lparams);
		contenedor.addView(ly4,lparams);
		contenedor.addView(ly5,lparams);
		contenedor.addView(ly6,lparams);
		getBtnAceptar().setVisibility(View.GONE);
		getBtnCancelar().setText("Salir");
		
		
		
		miembro =    a.getMiembro();
		cap500 = enaho01AService.findCap500(a.getHogar(), miembro.p201);
		cap500A = enaho01AService.findCap500AEntity(miembro);
		cap500B = enaho01AService.findCap500BEntity(miembro);
		
		if(cap500 != null) {
	
			if(cap500.saltoA545()) {
				//AndroidUtil.mostrarToast(getActivity(), "IR A PREGUNTA 545");
				btn2.setEnabled(false);
				btn3.setEnabled(false);
				btn4.setEnabled(false);
				btn5.setEnabled(false);
				btn6.setEnabled(false);
				btn7.setEnabled(false);
				btn8.setEnabled(false);
				btn9.setEnabled(false);
				btn10.setEnabled(false);
				btn11.setEnabled(false);
				btn12.setEnabled(false);
			}
			
			if(StringUtil.esVacioONulo(cap500.p505)) {
				btn2.setEnabled(false);
			}
			
			if(StringUtil.esVacioONulo(cap500.p514)) {
				btn3.setEnabled(false);
			}
			
			if(StringUtil.esVacioONulo(cap500.p516)) {
				btn4.setEnabled(false);
			}
			
			if(StringUtil.esVacioONulo(cap500.p519)) {
				btn5.setEnabled(false);
			}			
			
			if(StringUtil.esVacioONulo(cap500.p521c)) {
				btn6.setEnabled(false);
			}
			
			String s514 = cap500.p514 == null ? "" : cap500.p514;
			String s5151 = cap500.p5151 == null ? "" : cap500.p5151;
			String s5152 = cap500.p5152 == null ? "" : cap500.p5152;
			String s5153 = cap500.p5153 == null ? "" : cap500.p5153;
			String s5154 = cap500.p5154 == null ? "" : cap500.p5154;
			String s5155 = cap500.p5155 == null ? "" : cap500.p5155;
			String s5156 = cap500.p5156 == null ? "" : cap500.p5156;
			String s5157 = cap500.p5157 == null ? "" : cap500.p5157;
			String s5158 = cap500.p5158 == null ? "" : cap500.p5158;
			String s5159 = cap500.p5159 == null ? "" : cap500.p5159;
			String s51510 = cap500.p51510 == null ? "" : cap500.p51510;
			String s51511 = cap500.p51511 == null ? "" : cap500.p51511;
			if(s514.equals("2")) {			
				if(	s5151.equals("2") && s5152.equals("2") && s5153.equals("2")
					&& s5154.equals("2") && s5155.equals("2") && s5156.equals("2")
					&& s5157.equals("2") && s5158.equals("2") && s5159.equals("2")
					&& s51510.equals("2") && s51511.equals("2")
					) {
					
					btn4.setEnabled(false);
				}									
			}		
			
			if(cap500.recuadroD1paseG()) {			
				btn6.setEnabled(false);
				btn7.setEnabled(false);
				btn8.setEnabled(false);
				btn9.setEnabled(false);
				btn10.setEnabled(false);
				btn11.setEnabled(false);
				btn12.setEnabled(false);
			}
			
			CuadroE cuadroE = cap500.getCuadroE(getActivity());
			
			if(cuadroE!=null) {
	//			getActivityParent().setCuadroE(cuadro);
				
				switch(cuadroE) {
				
				case P556:				
					btn7.setEnabled(false);
					btn8.setEnabled(false);
					btn9.setEnabled(false);
					btn10.setEnabled(false);
					btn11.setEnabled(false);
					btn12.setEnabled(false);
					if ( (cap500B==null) ) btn13.setEnabled(false); 
					if ( (cap500B==null) ) btn14.setEnabled(false);
					if ( !(cap500B==null) && !cap500B.tieneP545_P551()) btn13.setEnabled(false); 
					if ( !(cap500B==null) && !cap500B.tieneP552_P555()) btn14.setEnabled(false);
					break;
				}
			}
			else {
				btn7.setEnabled(false);
				btn8.setEnabled(false);
			}
		
			String s507 = cap500.p507 == null ? "" : cap500.p507;
			String s517 = cap500.p517 == null ? "" : cap500.p517;
			
	
		
			if ((!(s507.isEmpty()) && !s507.matches("[1,2,5]")) || (!(s517.isEmpty()) && !s517.matches("[1,2,5]"))) {
			
			} else {
			
				btn12.setEnabled(false);
			}
		
				
			if(cuadroE!=null) {
				switch(cuadroE) {
				case P530:
					btn7.setEnabled(false);					
					break;
				}
				btn8.setEnabled(btn6.isEnabled() && cuadroE==CuadroE.P530);
			}			
			
			//String s517 = cap500.p517 == null ? "" : cap500.p517; 
			
			if(StringUtil.esVacioONulo(s517)) {
				btn9.setEnabled(false);
				btn10.setEnabled(false);
				btn11.setEnabled(false);
			}
			
			
			if(cap500A!=null) {
			
			String p53171 =  cap500A.p5371 == null ? "" : cap500A.p5371;
			String p53172 =  cap500A.p5372 == null ? "" : cap500A.p5372;
			String p53173 =  cap500A.p5373 == null ? "" : cap500A.p5373;
			String p53174 =  cap500A.p5374 == null ? "" : cap500A.p5374;
			String p53175 =  cap500A.p5375 == null ? "" : cap500A.p5375;
			String p53177 =  cap500A.p5377 == null ? "" : cap500A.p5377;
			String p53178 =  cap500A.p5378 == null ? "" : cap500A.p5378;
			String p53179 =  cap500A.p5379 == null ? "" : cap500A.p5379;
			String p531710 =  cap500A.p53710 == null ? "" : cap500A.p53710;
			String p531711 =  cap500A.p53711 == null ? "" : cap500A.p53711;
			String p531712 =  cap500A.p53712 == null ? "" : cap500A.p53712;
			
			
			
			String[] valores = {p53171,p53172,p53173,p53174,p53175,p53177,p53178,p53179,p531710,p531711,p531712};
			
			//String valores[] = StringUtil.splitPorLongitud(in537.getValor(), 2);
			
			
			if(StringUtil.contieneOR(valores, "7","8") && !StringUtil.contieneOR(valores, "1","2","3","4","5","10","11")) {
				/*List<String> lista = Arrays.asList(valores);
				Log.d("Mensaje", "lista "+lista);
				Log.d("Mensaje", "restriccion4");*/
				btn10.setEnabled(false);
			}
			
			if(StringUtil.contieneOR(valores, "9","12") && !StringUtil.contieneOR(valores, "1","2","3","4","5","10","11")) {
				Log.d("Mensaje", "restriccion5");
				btn10.setEnabled(false);
				btn11.setEnabled(false);
				if ( (cap500.p507.matches("[1257]") && Util.esVacio(cap500.p517)) || (cap500.p507.equals("5") && cap500.p517.matches("[1257]")) 
						|| (cap500.p507.matches("[1257]") && cap500.p517.matches("[1257]")) ) 
					{
					if (cap500.p507.equals("5") || cap500.p507.equals("7")) {
						if (Integer.parseInt(cap500.p513t) < 15) {							
							btn12.setEnabled(false);
						} else {
							btn12.setEnabled(false);
							//return FragmentoEnaho.CAP500_13.ordinal();
						}
					} else {
						btn12.setEnabled(false);
						//return FragmentoEnaho.CAP500_13.ordinal();
					}
					
				}			
				
			}
			
			boolean b541 =  cap500A.pase537_a541();
			boolean b544 =  cap500A.pase537_a544();
		    if(b541) {
		    	
		    	btn10.setEnabled(false);
		    }
		    
		    if(b544) {
		    	Log.d("Mensaje", "restriccion7");
		    	btn10.setEnabled(false);
				btn11.setEnabled(false);
		    }
		    
//		    String c542 = cap500A.p542 == null ? "" : cap500A.p542;
			
//			if(c542.matches("[2,3]")) {            
//	            if(!cap500A.correspondeP544(cap500)) {
//	            	btn12.setEnabled(false);
//	            }
//			}
		    
		    btn12.setEnabled(cap500A.correspondeP544(getActivity(),cap500));
			
			}
			
			else {
				btn10.setEnabled(false);
				btn11.setEnabled(false);
				btn12.setEnabled(false);
				if ( (cap500B==null) ) btn13.setEnabled(false); 
				if ( (cap500B==null) ) btn14.setEnabled(false);
				if (!(cap500B==null) && !cap500B.tieneP545_P551()) btn13.setEnabled(false); // @Observacion (Observaciones  26-01-2016(G).docx)
				if (!(cap500B==null) && !cap500B.tieneP552_P555()) btn14.setEnabled(false);
				btn15.setEnabled(false);
				btn16.setEnabled(false);
				btn17.setEnabled(false);
				btn18.setEnabled(false);
				btn19.setEnabled(false);
				btn20.setEnabled(false);
				btn21.setEnabled(false);
				btn22.setEnabled(false);
			}
			
			CuadroG c = cap500.getCuadroG();
			
			if(c==CuadroG.P556) {
				if ( (cap500B==null) ) btn13.setEnabled(false); 
				if ( (cap500B==null) ) btn14.setEnabled(false);
				if (!(cap500B==null) && !cap500B.tieneP545_P551()) btn13.setEnabled(false); // @Observacion (Observaciones  26-01-2016(G).docx) 
				if (!(cap500B==null) && !cap500B.tieneP552_P555()) btn14.setEnabled(false);
			}
			
//			if(btn8.isEnabled()) {
//				btn8.setEnabled(!btn7.isEnabled());
//			}
			
		}
		else {
			btn2.setEnabled(false);
			btn3.setEnabled(false);
			btn4.setEnabled(false);
			btn5.setEnabled(false);
			btn6.setEnabled(false);
			btn7.setEnabled(false);
			btn8.setEnabled(false);
			btn9.setEnabled(false);
			btn10.setEnabled(false);
			btn11.setEnabled(false);
			btn12.setEnabled(false);
			if ( (cap500B==null) ) btn13.setEnabled(false); 
			if ( (cap500B==null) ) btn14.setEnabled(false);
			if (!(cap500B==null) && !cap500B.tieneP545_P551()) btn13.setEnabled(false); // @Observacion (Observaciones  26-01-2016(G).docx)
			if (!(cap500B==null) && !cap500B.tieneP552_P555()) btn14.setEnabled(false);
			btn15.setEnabled(false);
			btn16.setEnabled(false);
			btn17.setEnabled(false);
			btn18.setEnabled(false);
			btn19.setEnabled(false);
			btn20.setEnabled(false);
			btn21.setEnabled(false);
			btn22.setEnabled(false);
		}
			
			/*			
			//btn2
			String s505 =  cap500.p505 == null ? "" : cap500.p505; 
			//btn3
			s514 =  cap500.p514 == null ? "" : cap500.p514;
			//btn4
			String s516 =  cap500.p516 == null ? "" : cap500.p516;
			//btn5
			String s519 =  cap500.p519 == null ? "" : cap500.p519;
			//btn6
			String s521c =  cap500.p521c == null ? "" : cap500.p521c;
			//btn7
			String s523 =  cap500A.p523 == null ? "" : cap500A.p523;
			*/
			
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			btn16.setEnabled(false);
			btn17.setEnabled(false);
//			btn18.setEnabled(false);
			btn19.setEnabled(false);
			btn20.setEnabled(false);
			btn21.setEnabled(false);
			btn22.setEnabled(false);
		}
	}


	@Override
	protected void onCancelar() throws Exception {		
	}

	public TextView getTxt1() {
		return txt1;
	}	
	
	public void formatoTextView(TextView tv) {
		tv.setPadding(14, 10, 7, 0);
		tv.setTextSize(getTextQuestionSize());
        tv.setTypeface(Typeface.DEFAULT_BOLD);		
	}

}

