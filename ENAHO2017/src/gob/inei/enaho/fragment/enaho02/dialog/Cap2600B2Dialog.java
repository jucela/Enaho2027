package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.common.FechaCapituloUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.model.entity.CAMPOENA02_DETALLECALCULO;
import gob.inei.enaho.model.entity.CAMPOENA02_FECHAVISITA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.Calendar;
import java.util.List;

import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class Cap2600B2Dialog
extends DialogFragmentComponentWithoutXML
{	
	
	LinearLayout lyprincipal;
	LinearLayout lydetalle;
	LinearLayout lytotal;
	
	GridComponentEnaho grid2600detalle;
	int columnas=7;
	
	//@FieldAnnotation(orderIndex=1)
	public DecimalField txtlechemes;
	public DecimalFieldInput inlechemes;
	
	//@FieldAnnotation(orderIndex=2)	
	public DecimalField txtlechedia;
	public DecimalFieldInput inlechedia;
	
	//@FieldAnnotation(orderIndex=3)
	public DecimalField txttotalmesfila;
	public DecimalFieldInput intotalmesfila;
	
	//@FieldAnnotation(orderIndex=4)
	public DecimalField txtlechemes2;
	public DecimalFieldInput inlechemes2;
	
	//@FieldAnnotation(orderIndex=5)
	public DecimalField txtlechedia2;
	public DecimalFieldInput inlechedia2;
	
	//@FieldAnnotation(orderIndex=6)	
	public DecimalField txttotalmesfila2;
	public DecimalFieldInput intotalmesfila2;
	
	//@FieldAnnotation(orderIndex=7)
	public DecimalField txtlechemes3;
	public DecimalFieldInput inlechemes3;
	
	//@FieldAnnotation(orderIndex=8)
	public DecimalField txtlechedia3;
	public DecimalFieldInput inlechedia3;
		
	//@FieldAnnotation(orderIndex=9)
	public DecimalField txttotalmesfila3;
	public DecimalFieldInput intotalmesfila3;
	
	//@FieldAnnotation(orderIndex=10)
	public DecimalField txtlechemes4;
	public DecimalFieldInput inlechemes4;
	
	//@FieldAnnotation(orderIndex=11)
	public DecimalField txtlechedia4;
	public DecimalFieldInput inlechedia4;
		
	//@FieldAnnotation(orderIndex=12)
	public DecimalField txttotalmesfila4;
	public DecimalFieldInput intotalmesfila4;
	
	//@FieldAnnotation(orderIndex=13)
	public DecimalField txtlechemes5;
	public DecimalFieldInput inlechemes5;
	
	//@FieldAnnotation(orderIndex=14)
	public DecimalField txtlechedia5;
	public DecimalFieldInput inlechedia5;
	
	//@FieldAnnotation(orderIndex=15)
	public DecimalField txttotalmesfila5;
	public DecimalFieldInput intotalmesfila5;
	
	//@FieldAnnotation(orderIndex=16)
	public DecimalField txtlechemes6;
	public DecimalFieldInput inlechemes6;

	//@FieldAnnotation(orderIndex=17)
	public DecimalField txtlechedia6;
	public DecimalFieldInput inlechedia6;
	
	//@FieldAnnotation(orderIndex=18)
	public DecimalField txttotalmesfila6;
	public DecimalFieldInput intotalmesfila6;
	
	//@FieldAnnotation(orderIndex=19)
	public DecimalField txtlechemes7;
	public DecimalFieldInput inlechemes7;
	
	//@FieldAnnotation(orderIndex=20)
	public DecimalField txtlechedia7;
	public DecimalFieldInput inlechedia7;
	
	//@FieldAnnotation(orderIndex=21)
	public DecimalField txttotalmesfila7;
	public DecimalFieldInput intotalmesfila7;
	
	//@FieldAnnotation(orderIndex=22)
	public DecimalField txtlechemes8;
	public DecimalFieldInput inlechemes8;
	
	//@FieldAnnotation(orderIndex=23)
	public DecimalField txtlechedia8;
	public DecimalFieldInput inlechedia8;
	
	//@FieldAnnotation(orderIndex=24)
	public DecimalField txttotalmesfila8;
	public DecimalFieldInput intotalmesfila8;
	
	//@FieldAnnotation(orderIndex=25)
	public DecimalField txtlechemes9;
	public DecimalFieldInput inlechemes9;
	
	//@FieldAnnotation(orderIndex=26)
	public DecimalField txtlechedia9;
	public DecimalFieldInput inlechedia9;
	
	//@FieldAnnotation(orderIndex=27)
	public DecimalField txttotalmesfila9;
	public DecimalFieldInput intotalmesfila9;
	
	//@FieldAnnotation(orderIndex=28)
	public DecimalField txtlechemes10;
	public DecimalFieldInput inlechemes10;
	
	//@FieldAnnotation(orderIndex=29)
	public DecimalField txtlechedia10;
	public DecimalFieldInput inlechedia10;
	
	//@FieldAnnotation(orderIndex=30)
	public DecimalField txttotalmesfila10;
	public DecimalFieldInput intotalmesfila10;
	
	//@FieldAnnotation(orderIndex=31)
	public DecimalField txtlechemes11;
	public DecimalFieldInput inlechemes11;
	
	//@FieldAnnotation(orderIndex=32)
	public DecimalField txtlechedia11;
	public DecimalFieldInput inlechedia11;
	
	//@FieldAnnotation(orderIndex=33)
	public DecimalField txttotalmesfila11;
	public DecimalFieldInput intotalmesfila11;
	
	//@FieldAnnotation(orderIndex=34)
	public DecimalField txtlechemes12;
	public DecimalFieldInput inlechemes12;
	
	//@FieldAnnotation(orderIndex=35)
	public DecimalField txtlechedia12;
	public DecimalFieldInput inlechedia12;
	
	//@FieldAnnotation(orderIndex=36)
	public DecimalField txttotalmesfila12;
	public DecimalFieldInput intotalmesfila12;
	
	
	public DecimalField txttotal;
	public DecimalFieldInput intotal;
			
	public Formulario f;
	
	public LabelComponent lbltotal;
	
	public ButtonComponent boton;
	protected Cap200Entity miembro;
	public ProductoEntity productoqueso;
	public ProductoEntity productomanteq;
	//public List<Integer> totales;
	
	public Input1 inExterno;
	
	public boolean cambioAuto1=false,cambioAuto2=false,cambioAuto3=false,cambioAuto4=false,cambioAuto5=false,cambioAuto6=false,cambioAuto7=false,
			cambioAuto8=false,cambioAuto9=false,cambioAuto10=false,cambioAuto11=false,cambioAuto12=false;
	
	public String etiquetames[];
		
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();	
	//protected final AbstractP20Aialog fragmento;
	protected final Cap2600ADialog fragmento;
	public String codigo;
	
	public Cap2600B2Dialog(Cap2600ADialog fragmento,Input1 inex) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
		this.inExterno = inex;
		this.miembro = fragmento.miembro;
		this.codigo = fragmento.getP2600A();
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
		
		
		OnCambioValor1Listener listener01 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechemes =0;
				
				if(inlechedia.getValor()!=null && !inlechedia.getValor().isEmpty() && !inlechedia.getValor().equals("."))  {
				    lechemes = Double.parseDouble(inlechedia.getValor()) * 30;
				    inlechemes.setSoloLectura(true);
				    cambioAuto1=true;
				    inlechemes.setValor(""+lechemes);											
				} 
				else {
					cambioAuto1=false;
					if(!inlechedia.getPregunta().isSoloLectura() )
					{
					inlechemes.setSoloLectura(false);	
					inlechemes.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener02 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechemes2 =0;
				
				if(inlechedia2.getValor()!=null && !inlechedia2.getValor().isEmpty() && !inlechedia2.getValor().equals(".")) {
				    lechemes2 = Double.parseDouble(inlechedia2.getValor()) * 30;
				    inlechemes2.setSoloLectura(true);
				    cambioAuto2=true;
					inlechemes2.setValor(""+lechemes2);	
				} 
				else {
					cambioAuto2=false;
					if(!inlechedia2.getPregunta().isSoloLectura())
					{
					inlechemes2.setValor("");
					inlechemes2.setSoloLectura(false);
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener03 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechemes3 =0;
				
				if(inlechedia3.getValor()!=null && !inlechedia3.getValor().isEmpty() && !inlechedia3.getValor().equals(".")) {
				    lechemes3 = Double.parseDouble(inlechedia3.getValor()) * 30;
				    inlechemes3.setSoloLectura(true);
				    cambioAuto3=true;
					inlechemes3.setValor(""+lechemes3);	
				} 
				else {
					cambioAuto3=false;
					if(!inlechedia3.getPregunta().isSoloLectura())
					{
					inlechemes3.setValor("");
					inlechemes3.setSoloLectura(false);
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener04 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechemes4 =0;
				
				if(inlechedia4.getValor()!=null && !inlechedia4.getValor().isEmpty() && !inlechedia4.getValor().equals(".")) {
				    lechemes4 = Double.parseDouble(inlechedia4.getValor()) * 30;
				    inlechemes4.setSoloLectura(true);
				    cambioAuto4=true;
					inlechemes4.setValor(""+lechemes4);	
				} 
				else {
					cambioAuto4=false;
					if(!inlechedia4.getPregunta().isSoloLectura())
					{
					inlechemes4.setValor("");
					inlechemes4.setSoloLectura(false);
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener05 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechemes5 =0;
				
				if(inlechedia5.getValor()!=null && !inlechedia5.getValor().isEmpty() && !inlechedia5.getValor().equals(".")) {
				    lechemes5 = Double.parseDouble(inlechedia5.getValor()) * 30;
				    inlechemes5.setSoloLectura(true);
				    cambioAuto5=true;
				    inlechemes5.setValor(""+lechemes5);	
				} 
				else {
					cambioAuto5=false;
					if(!inlechedia5.getPregunta().isSoloLectura())
					{
					inlechemes5.setValor("");
					inlechemes5.setSoloLectura(false);
					}
				}
			}			
		};

		
		OnCambioValor1Listener listener06 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechemes6 =0;
				
				if(inlechedia6.getValor()!=null && !inlechedia6.getValor().isEmpty() && !inlechedia6.getValor().equals(".")) {
				    lechemes6 = Double.parseDouble(inlechedia6.getValor()) * 30;
				    inlechemes6.setSoloLectura(true);
				    cambioAuto6=true;
				    inlechemes6.setValor(""+lechemes6);	
				} 
				else {
					cambioAuto6=false;
					if(!inlechedia6.getPregunta().isSoloLectura())
					{
					inlechemes6.setValor("");
					inlechemes6.setSoloLectura(false);
					}
				}
			}			
		};

		
		OnCambioValor1Listener listener07 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechemes7 =0;
				
				if(inlechedia7.getValor()!=null && !inlechedia7.getValor().isEmpty() && !inlechedia7.getValor().equals(".")) {
				    lechemes7 = Double.parseDouble(inlechedia7.getValor()) * 30;
				    inlechemes7.setSoloLectura(true);
				    cambioAuto7=true;
				    inlechemes7.setValor(""+lechemes7);	
				} 
				else {
					cambioAuto7=false;
					if(!inlechedia7.getPregunta().isSoloLectura())
					{
					inlechemes7.setValor("");
					inlechemes7.setSoloLectura(false);
					}
				}
			}			
		};

		
		OnCambioValor1Listener listener08 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechemes8 =0;
				
				if(inlechedia8.getValor()!=null && !inlechedia8.getValor().isEmpty() && !inlechedia8.getValor().equals(".")) {
				    lechemes8 = Double.parseDouble(inlechedia8.getValor()) * 30;
				    inlechemes8.setSoloLectura(true);
				    cambioAuto8=true;
				    inlechemes8.setValor(""+lechemes8);	
				} 
				else {
					cambioAuto8=false;
					if(!inlechedia8.getPregunta().isSoloLectura())
					{
					inlechemes8.setValor("");
					inlechemes8.setSoloLectura(false);
					}
				}
			}			
		};

		
		OnCambioValor1Listener listener09 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechemes9 =0;
				
				if(inlechedia9.getValor()!=null && !inlechedia9.getValor().isEmpty() && !inlechedia9.getValor().equals(".")) {
				    lechemes9 = Double.parseDouble(inlechedia9.getValor()) * 30;
				    inlechemes9.setSoloLectura(true);
				    cambioAuto9=true;
				    inlechemes9.setValor(""+lechemes9);	
				} 
				else {
					cambioAuto9=false;
					if(!inlechedia9.getPregunta().isSoloLectura())
					{
					inlechemes9.setValor("");
					inlechemes9.setSoloLectura(false);
					}
				}
			}			
		};

		
		OnCambioValor1Listener listener010 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechemes10 =0;
				
				if(inlechedia10.getValor()!=null && !inlechedia10.getValor().isEmpty() && !inlechedia10.getValor().equals(".")) {
				    lechemes10 = Double.parseDouble(inlechedia10.getValor()) * 30;
				    inlechemes10.setSoloLectura(true);
				    cambioAuto10=true;
				    inlechemes10.setValor(""+lechemes10);	
				} 
				else {
					cambioAuto10=false;
					if(!inlechedia10.getPregunta().isSoloLectura())
					{
					inlechemes10.setValor("");
					inlechemes10.setSoloLectura(false);
					}
				}
			}			
		};

		
		OnCambioValor1Listener listener011 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechemes11 =0;
				
				if(inlechedia11.getValor()!=null && !inlechedia11.getValor().isEmpty() && !inlechedia11.getValor().equals(".")) {
				    lechemes11 = Double.parseDouble(inlechedia11.getValor()) * 30;
				    inlechemes11.setSoloLectura(true);
				    cambioAuto11=true;
				    inlechemes11.setValor(""+lechemes11);	
				} 
				else {
					cambioAuto11=false;
					if(!inlechedia11.getPregunta().isSoloLectura())
					{
					inlechemes11.setValor("");
					inlechemes11.setSoloLectura(false);
					}
				}
			}			
		};

		OnCambioValor1Listener listener012 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechemes12 =0;
				
				if(inlechedia12.getValor()!=null && !inlechedia12.getValor().isEmpty() && !inlechedia12.getValor().equals(".")) {
				    lechemes12 = Double.parseDouble(inlechedia12.getValor()) * 30;
				    inlechemes12.setSoloLectura(true);
				    cambioAuto12=true;
				    inlechemes12.setValor(""+lechemes12);	
				} 
				else {
					cambioAuto12=false;
					if(!inlechedia12.getPregunta().isSoloLectura())
					{
					inlechemes12.setValor("");
					inlechemes12.setSoloLectura(false);
					}
				}
			}			
		};

		
	
		
		OnCambioValor1Listener listener01a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila=0.0;
				double lechemes =0;
				
				
				if(inlechemes.getValor()!=null && !inlechemes.getValor().isEmpty() && !inlechemes.getValor().equals(".")) {
				    lechemes = Double.parseDouble(inlechemes.getValor());	
				    if(!cambioAuto1) {
				    inlechedia.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inlechemes.getPregunta().isSoloLectura())
					{
					inlechedia.setSoloLectura(false);
					//inlechedia.setValor("");
					}
				} 
				
				fila= lechemes;
				intotalmesfila.setValor(""+fila);
			}			
		};
		
		OnCambioValor1Listener listener02a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila2=0.0;
				double lechemes2 =0;
				if(inlechemes2.getValor()!=null && !inlechemes2.getValor().isEmpty() && !inlechemes2.getValor().equals(".")) {
				    lechemes2 = Double.parseDouble(inlechemes2.getValor());	
				    if(!cambioAuto2) {
				    inlechedia2.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes2.getPregunta().isSoloLectura())
					{
					//inlechedia2.setValor("");
					inlechedia2.setSoloLectura(false);

					}
				}  

				fila2= lechemes2;
				intotalmesfila2.setValor(""+fila2);
			}			
		};
		
		OnCambioValor1Listener listener03a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila3=0.0;
				double lechemes3 =0;
				if(inlechemes3.getValor()!=null && !inlechemes3.getValor().isEmpty() && !inlechemes3.getValor().equals(".")) {
				    lechemes3 = Double.parseDouble(inlechemes3.getValor());	
				    if(!cambioAuto3) {
				    inlechedia3.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes3.getPregunta().isSoloLectura())
					{
					//inlechedia3.setValor("");
					inlechedia3.setSoloLectura(false);

					}
				}  

				fila3= lechemes3;
				intotalmesfila3.setValor(""+fila3);
			}			
		};
		
		OnCambioValor1Listener listener04a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila4=0.0;
				double lechemes4 =0;
				if(inlechemes4.getValor()!=null && !inlechemes4.getValor().isEmpty() && !inlechemes4.getValor().equals(".")) {
				    lechemes4 = Double.parseDouble(inlechemes4.getValor());	
				    if(!cambioAuto4) {
				    inlechedia4.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes4.getPregunta().isSoloLectura())
					{
					//inlechedia4.setValor("");
					inlechedia4.setSoloLectura(false);

					}
				}  

				fila4= lechemes4;
				intotalmesfila4.setValor(""+fila4);
			}			
		};
		
		OnCambioValor1Listener listener05a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila5=0.0;
				double lechemes5 =0;
				if(inlechemes5.getValor()!=null && !inlechemes5.getValor().isEmpty() && !inlechemes5.getValor().equals(".")) {
				    lechemes5 = Double.parseDouble(inlechemes5.getValor());	
				    if(!cambioAuto5) {
				    inlechedia5.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes5.getPregunta().isSoloLectura())
					{
					//inlechedia5.setValor("");
					inlechedia5.setSoloLectura(false);

					}
				}  

				fila5= lechemes5;
				intotalmesfila5.setValor(""+fila5);
			}			
		};
		
		OnCambioValor1Listener listener06a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila6=0.0;
				double lechemes6 =0;
				if(inlechemes6.getValor()!=null && !inlechemes6.getValor().isEmpty() && !inlechemes6.getValor().equals(".")) {
				    lechemes6 = Double.parseDouble(inlechemes6.getValor());	
				    if(!cambioAuto6) {
				    inlechedia6.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes6.getPregunta().isSoloLectura())
					{
					//inlechedia6.setValor("");
					inlechedia6.setSoloLectura(false);

					}
				}  

				fila6= lechemes6;
				intotalmesfila6.setValor(""+fila6);
			}			
		};
		
		OnCambioValor1Listener listener07a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila7=0.0;
				double lechemes7 =0;
				if(inlechemes7.getValor()!=null && !inlechemes7.getValor().isEmpty() && !inlechemes7.getValor().equals(".")) {
				    lechemes7 = Double.parseDouble(inlechemes7.getValor());	
				    if(!cambioAuto7) {
				    inlechedia7.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes7.getPregunta().isSoloLectura())
					{
					//inlechedia7.setValor("");
					inlechedia7.setSoloLectura(false);

					}
				}  

				fila7= lechemes7;
				intotalmesfila7.setValor(""+fila7);
			}			
		};
		
		OnCambioValor1Listener listener08a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila8=0.0;
				double lechemes8 =0;
				if(inlechemes8.getValor()!=null && !inlechemes8.getValor().isEmpty() && !inlechemes8.getValor().equals(".")) {
				    lechemes8 = Double.parseDouble(inlechemes8.getValor());	
				    if(!cambioAuto8) {
				    inlechedia8.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes8.getPregunta().isSoloLectura())
					{
					//inlechedia8.setValor("");
					inlechedia8.setSoloLectura(false);

					}
				}  

				fila8= lechemes8;
				intotalmesfila8.setValor(""+fila8);
			}			
		};
		
		OnCambioValor1Listener listener09a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila9=0.0;
				double lechemes9 =0;
				if(inlechemes9.getValor()!=null && !inlechemes9.getValor().isEmpty() && !inlechemes9.getValor().equals(".")) {
				    lechemes9 = Double.parseDouble(inlechemes9.getValor());	
				    if(!cambioAuto9) {
				    inlechedia9.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes9.getPregunta().isSoloLectura())
					{
					//inlechedia9.setValor("");
					inlechedia9.setSoloLectura(false);

					}
				}  

				fila9= lechemes9;
				intotalmesfila9.setValor(""+fila9);
			}			
		};
		
		
		OnCambioValor1Listener listener010a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila10=0.0;
				double lechemes10 =0;
				if(inlechemes10.getValor()!=null && !inlechemes10.getValor().isEmpty() && !inlechemes10.getValor().equals(".")) {
				    lechemes10 = Double.parseDouble(inlechemes10.getValor());	
				    if(!cambioAuto10) {
				    inlechedia10.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes10.getPregunta().isSoloLectura())
					{
					//inlechedia10.setValor("");
					inlechedia10.setSoloLectura(false);

					}
				}  

				fila10= lechemes10;
				intotalmesfila10.setValor(""+fila10);
			}			
		};
		
		OnCambioValor1Listener listener011a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila11=0.0;
				double lechemes11 =0;
				if(inlechemes11.getValor()!=null && !inlechemes11.getValor().isEmpty() && !inlechemes11.getValor().equals(".")) {
				    lechemes11 = Double.parseDouble(inlechemes11.getValor());	
				    if(!cambioAuto11) {
				    inlechedia11.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes11.getPregunta().isSoloLectura())
					{
					//inlechedia11.setValor("");
					inlechedia11.setSoloLectura(false);

					}
				}  

				fila11= lechemes11;
				intotalmesfila11.setValor(""+fila11);
			}			
		};
		
		OnCambioValor1Listener listener012a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila12=0.0;
				double lechemes12 =0;
				if(inlechemes12.getValor()!=null && !inlechemes12.getValor().isEmpty() && !inlechemes12.getValor().equals(".")) {
				    lechemes12 = Double.parseDouble(inlechemes12.getValor());	
				    if(!cambioAuto12) {
				    inlechedia12.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes12.getPregunta().isSoloLectura())
					{
					//inlechedia12.setValor("");
					inlechedia12.setSoloLectura(false);

					}
				}  

				fila12= lechemes12;
				intotalmesfila12.setValor(""+fila12);
			}			
		};
		
		
	
		OnCambioValor1Listener listener3 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila=0.0,fila2=0.0,fila3=0.0,fila4=0.0,fila5=0.0,fila6=0.0,
						fila7=0.0,fila8=0.0,fila9=0.0,fila10=0.0,fila11=0.0,fila12=0.0;
				if(intotalmesfila.getValor()!=null && !intotalmesfila.getValor().isEmpty()) {
					fila = Double.parseDouble(intotalmesfila.getValor());		
				} 
				if(intotalmesfila2.getValor()!=null && !intotalmesfila2.getValor().isEmpty()) {
					fila2 = Double.parseDouble(intotalmesfila2.getValor());		
				}
				if(intotalmesfila3.getValor()!=null && !intotalmesfila3.getValor().isEmpty()) {
					fila3 = Double.parseDouble(intotalmesfila3.getValor());		
				}
				if(intotalmesfila4.getValor()!=null && !intotalmesfila4.getValor().isEmpty()) {
					fila4 = Double.parseDouble(intotalmesfila4.getValor());		
				}
				if(intotalmesfila5.getValor()!=null && !intotalmesfila5.getValor().isEmpty()) {
					fila5 = Double.parseDouble(intotalmesfila5.getValor());		
				}
				if(intotalmesfila6.getValor()!=null && !intotalmesfila6.getValor().isEmpty()) {
					fila6 = Double.parseDouble(intotalmesfila6.getValor());		
				}
				if(intotalmesfila7.getValor()!=null && !intotalmesfila7.getValor().isEmpty()) {
					fila7 = Double.parseDouble(intotalmesfila7.getValor());		
				}
				if(intotalmesfila8.getValor()!=null && !intotalmesfila8.getValor().isEmpty()) {
					fila8 = Double.parseDouble(intotalmesfila8.getValor());		
				}
				if(intotalmesfila9.getValor()!=null && !intotalmesfila9.getValor().isEmpty()) {
					fila9 = Double.parseDouble(intotalmesfila9.getValor());		
				}
				if(intotalmesfila10.getValor()!=null && !intotalmesfila10.getValor().isEmpty()) {
					fila10 = Double.parseDouble(intotalmesfila10.getValor());		
				}
				if(intotalmesfila11.getValor()!=null && !intotalmesfila11.getValor().isEmpty()) {
					fila11 = Double.parseDouble(intotalmesfila11.getValor());		
				}
				if(intotalmesfila12.getValor()!=null && !intotalmesfila12.getValor().isEmpty()) {
					fila12 = Double.parseDouble(intotalmesfila12.getValor());		
				}
				double total = fila+fila2+fila3+fila4+fila5+fila6+fila7+fila8+fila9+fila10+fila11+fila12;
				intotal.setValor(""+total);
			}	 
		};

		txtlechemes = iniciaCampo(txtlechemes);
		inlechemes = iniciaInput(txtlechemes, inlechemes, listener01a);
		txtlechedia = iniciaCampo(txtlechedia);
		inlechedia = iniciaInput(txtlechedia, inlechedia, listener01);

		txttotalmesfila = iniciaCampo(txttotalmesfila);
		intotalmesfila = iniciaInput(txttotalmesfila, intotalmesfila, listener3);
		
		txtlechemes2 = iniciaCampo(txtlechemes2);
		inlechemes2 = iniciaInput(txtlechemes2, inlechemes2, listener02a);
		txtlechedia2 = iniciaCampo(txtlechedia2);
		inlechedia2 = iniciaInput(txtlechedia2, inlechedia2, listener02);

		txttotalmesfila2 = iniciaCampo(txttotalmesfila2);
		intotalmesfila2 = iniciaInput(txttotalmesfila2, intotalmesfila2, listener3);
		
		txtlechemes3 = iniciaCampo(txtlechemes3);
		inlechemes3 = iniciaInput(txtlechemes3, inlechemes3, listener03a);
		txtlechedia3 = iniciaCampo(txtlechedia3);
		inlechedia3 = iniciaInput(txtlechedia3, inlechedia3, listener03);

		txttotalmesfila3 = iniciaCampo(txttotalmesfila3);
		intotalmesfila3 = iniciaInput(txttotalmesfila3, intotalmesfila3, listener3);
		
		txtlechemes4 = iniciaCampo(txtlechemes4);
		inlechemes4 = iniciaInput(txtlechemes4, inlechemes4, listener04a);
		txtlechedia4 = iniciaCampo(txtlechedia4);
		inlechedia4 = iniciaInput(txtlechedia4, inlechedia4, listener04);

		txttotalmesfila4 = iniciaCampo(txttotalmesfila4);
		intotalmesfila4 = iniciaInput(txttotalmesfila4, intotalmesfila4, listener3);
		
		txtlechemes5 = iniciaCampo(txtlechemes5);
		inlechemes5 = iniciaInput(txtlechemes5, inlechemes5, listener05a);
		txtlechedia5 = iniciaCampo(txtlechedia5);
		inlechedia5 = iniciaInput(txtlechedia5, inlechedia5, listener05);

		txttotalmesfila5 = iniciaCampo(txttotalmesfila5);
		intotalmesfila5 = iniciaInput(txttotalmesfila5, intotalmesfila5, listener3);
		
		txtlechemes6 = iniciaCampo(txtlechemes6);
		inlechemes6 = iniciaInput(txtlechemes6, inlechemes6, listener06a);
		txtlechedia6 = iniciaCampo(txtlechedia6);
		inlechedia6 = iniciaInput(txtlechedia6, inlechedia6, listener06);

		txttotalmesfila6 = iniciaCampo(txttotalmesfila6);
		intotalmesfila6 = iniciaInput(txttotalmesfila6, intotalmesfila6, listener3);
		
		
		txtlechemes7 = iniciaCampo(txtlechemes7);
		inlechemes7 = iniciaInput(txtlechemes7, inlechemes7, listener07a);
		txtlechedia7 = iniciaCampo(txtlechedia7);
		inlechedia7 = iniciaInput(txtlechedia7, inlechedia7, listener07);

		txttotalmesfila7 = iniciaCampo(txttotalmesfila7);
		intotalmesfila7 = iniciaInput(txttotalmesfila7, intotalmesfila7, listener3);
		
		txtlechemes8 = iniciaCampo(txtlechemes8);
		inlechemes8 = iniciaInput(txtlechemes8, inlechemes8, listener08a);
		txtlechedia8 = iniciaCampo(txtlechedia8);
		inlechedia8 = iniciaInput(txtlechedia8, inlechedia8, listener08);

		txttotalmesfila8 = iniciaCampo(txttotalmesfila8);
		intotalmesfila8 = iniciaInput(txttotalmesfila8, intotalmesfila8, listener3);
		
		txtlechemes9 = iniciaCampo(txtlechemes9);
		inlechemes9 = iniciaInput(txtlechemes9, inlechemes9, listener09a);
		txtlechedia9 = iniciaCampo(txtlechedia9);
		inlechedia9 = iniciaInput(txtlechedia9, inlechedia9, listener09);

		txttotalmesfila9 = iniciaCampo(txttotalmesfila9);
		intotalmesfila9 = iniciaInput(txttotalmesfila9, intotalmesfila9, listener3);
		
		txtlechemes10 = iniciaCampo(txtlechemes10);
		inlechemes10 = iniciaInput(txtlechemes10, inlechemes10, listener010a);
		txtlechedia10 = iniciaCampo(txtlechedia10);
		inlechedia10 = iniciaInput(txtlechedia10, inlechedia10, listener010);

		txttotalmesfila10 = iniciaCampo(txttotalmesfila10);
		intotalmesfila10 = iniciaInput(txttotalmesfila10, intotalmesfila10, listener3);
		
		txtlechemes11 = iniciaCampo(txtlechemes11);
		inlechemes11 = iniciaInput(txtlechemes11, inlechemes11, listener011a);
		txtlechedia11 = iniciaCampo(txtlechedia11);
		inlechedia11 = iniciaInput(txtlechedia11, inlechedia11, listener011);

		txttotalmesfila11 = iniciaCampo(txttotalmesfila11);
		intotalmesfila11 = iniciaInput(txttotalmesfila11, intotalmesfila11, listener3);
		
		txtlechemes12 = iniciaCampo(txtlechemes12);
		inlechemes12 = iniciaInput(txtlechemes12, inlechemes12, listener012a);
		txtlechedia12 = iniciaCampo(txtlechedia12);
		inlechedia12 = iniciaInput(txtlechedia12, inlechedia12, listener012);

		txttotalmesfila12 = iniciaCampo(txttotalmesfila12);
		intotalmesfila12 = iniciaInput(txttotalmesfila12, intotalmesfila12, listener3);
		
		cargarMes();
		
		txttotal = new DecimalField(getActivity()).decimales(2);
		configuraDecimalFieldTotal(txttotal);
		intotal = new DecimalFieldInput(txttotal);		
		intotal.setSoloLectura(true);
		
		grid2600detalle = gridComponent();
		
		/*grid2600detalle.agregarLabelComponent(0, altoComponente, 80);
		LabelComponent lbla = getLabel();
		lbla.setText("Leche");
		grid2600detalle.addComponent(2,lbla);
		
		LabelComponent lbl4a= getLabel();
		lbl4a.setText("");
		grid2600detalle.addComponent(lbl4a);
		*/
		grid2600detalle.agregarLabelComponent(0, altoComponente, 80);
		LabelComponent lbl = getLabel();
		lbl.setText("Mes");
		grid2600detalle.addComponent(lbl);
		
		LabelComponent lbl2 = getLabel();
		lbl2.setText("dia");
		grid2600detalle.addComponent(lbl2);
		
	
		LabelComponent lbl7 = getLabel();
		lbl7.setText("Cant. Tot.");
		grid2600detalle.addComponent(lbl7);
			
		cargaFilas();
		
		LabelComponent lbltotal = getLabel();
		lbltotal.setText("Total");
		
		grid2600detalle.addComponent(columnas,lbltotal);
		
		grid2600detalle.addComponent(txttotal);
	}
	
	public void cargaFilas() {
		
			grid2600detalle.agregarLabelComponent(etiquetames[0],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes);
			grid2600detalle.addComponent(txtlechedia);
			
			
			grid2600detalle.addComponent(txttotalmesfila);
			
			grid2600detalle.agregarLabelComponent(etiquetames[1],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes2);
			grid2600detalle.addComponent(txtlechedia2);
			
			grid2600detalle.addComponent(txttotalmesfila2);
			
			grid2600detalle.agregarLabelComponent(etiquetames[2],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes3);
			grid2600detalle.addComponent(txtlechedia3);
	
			grid2600detalle.addComponent(txttotalmesfila3);
			
			grid2600detalle.agregarLabelComponent(etiquetames[3],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes4);
			grid2600detalle.addComponent(txtlechedia4);

			grid2600detalle.addComponent(txttotalmesfila4);
			
			grid2600detalle.agregarLabelComponent(etiquetames[4],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes5);
			grid2600detalle.addComponent(txtlechedia5);

			grid2600detalle.addComponent(txttotalmesfila5);
		
			grid2600detalle.agregarLabelComponent(etiquetames[5],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes6);
			grid2600detalle.addComponent(txtlechedia6);

			grid2600detalle.addComponent(txttotalmesfila6);
			
			grid2600detalle.agregarLabelComponent(etiquetames[6],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes7);
			grid2600detalle.addComponent(txtlechedia7);

			grid2600detalle.addComponent(txttotalmesfila7);
			
			grid2600detalle.agregarLabelComponent(etiquetames[7],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes8);
			grid2600detalle.addComponent(txtlechedia8);

			grid2600detalle.addComponent(txttotalmesfila8);
			
			grid2600detalle.agregarLabelComponent(etiquetames[8],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes9);
			grid2600detalle.addComponent(txtlechedia9);

			grid2600detalle.addComponent(txttotalmesfila9);
			
			grid2600detalle.agregarLabelComponent(etiquetames[9],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes10);
			grid2600detalle.addComponent(txtlechedia10);

			grid2600detalle.addComponent(txttotalmesfila10);
			
			grid2600detalle.agregarLabelComponent(etiquetames[10],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes11);
			grid2600detalle.addComponent(txtlechedia11);

			grid2600detalle.addComponent(txttotalmesfila11);
			
			grid2600detalle.agregarLabelComponent(etiquetames[11],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes12);
			grid2600detalle.addComponent(txtlechedia12);
	
			grid2600detalle.addComponent(txttotalmesfila12);
			
	}
	
	public void cargarMes() throws SQLException, ParseException {	
		etiquetames= new String[12];
		int meses[] = {R.string.campoena02_cap_2600_enero,R.string.campoena02_cap_2600_febrero,R.string.campoena02_cap_2600_marzo,
				R.string.campoena02_cap_2600_abril,R.string.campoena02_cap_2600_mayo,R.string.campoena02_cap_2600_junio,
				R.string.campoena02_cap_2600_julio,R.string.campoena02_cap_2600_agosto,R.string.campoena02_cap_2600_septiembre,
				R.string.campoena02_cap_2600_octubre,R.string.campoena02_cap_2600_noviembre,R.string.campoena02_cap_2600_diciembre};
		
		CAMPOENA02_FECHAVISITA cap02visita =  enaho02Service.findFechaVisitaEntityByHogar(fragmento.miembro);
		
		Calendar c = Calendar.getInstance();
		
		int mes_actual;
		int anho_actual;
		if(cap02visita==null)
			{ mes_actual =  c.get(Calendar.MONTH)+1;
			anho_actual =  c.get(Calendar.YEAR)-1;		}
		else {
			//mes_actual =  Integer.parseInt(cap02visita.dmes);
			//anho_actual =  Integer.parseInt(cap02visita.danio)-1;	
			
			c.setTime(FechaCapituloUtil.getFecha(cap02visita.fecha_visita));
			mes_actual =  c.get(Calendar.MONTH)+1;
			anho_actual = c.get(Calendar.YEAR)-1;
		}
		
		int j=0;
		int mes_indice=0;
		for(int i=0;i<12; i++) {
			if(mes_indice==12) {
				j=0;
				mes_actual=1;
			}		
			mes_indice = mes_actual + j;
		
			if(mes_indice==1 && i!=0) {
				anho_actual+=1;
			}
			
			if(mes_indice==0 && mes_actual!=0 ) {
				mes_indice=12;
			}
			
			if(mes_indice==0 && mes_actual==0 ) {
				mes_indice=1;
				mes_actual=1;
			}
			
			etiquetames[i] = (String) getResources().getText(meses[mes_indice-1])+" "+anho_actual; 
			j++;
		}		
	} 

	public GridComponentEnaho gridComponent() {
		if(productoqueso==null)
			columnas-=2;
		if(productomanteq==null)
			columnas-=2;
		return new GridComponentEnaho(getActivity(),columnas+1);
	}
	
	public LabelComponent getLabel() {
		return new LabelComponent(getActivity()).size(altoComponente, 90);
	}
	
	public LinearLayout linearLayout() {
		return new LinearLayout(this.getActivity());
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
			//((Cap20Fragment_001)getParent()).limpiarGrupoProgramas();
		String vtotal=intotal.getValor()== null ? "0" : intotal.getValor();
		if(vtotal.isEmpty())
			vtotal = "0";
		inExterno.setValor(""+vtotal);
		
		enaho02Service.deleteCalculos(miembro, "2600", codigo, 1);
		
		double lechedia =0,lechemes=0,lechedia2 =0,lechemes2=0,lechedia3=0,lechemes3=0,lechedia4=0,lechemes4=0,
			   lechedia5=0,lechemes5=0,lechedia6=0,lechemes6=0,lechedia7=0,lechemes7=0,lechedia8=0,lechemes8=0,
			   lechedia9=0,lechemes9=0,lechedia10=0,lechemes10=0,lechedia11=0,lechemes11=0,lechedia12=0,lechemes12=0;   
		
		lechedia= inlechedia.getValor() == null || inlechedia.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia.getValor()) ;  lechemes=inlechemes.getValor() == null || inlechemes.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes.getValor()) ;
		lechedia2=inlechedia2.getValor() == null || inlechedia2.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia2.getValor()) ;  lechemes2=inlechemes2.getValor() == null || inlechemes2.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes2.getValor()) ;
		lechedia3=inlechedia3.getValor() == null || inlechedia3.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia3.getValor()) ;  lechemes3=inlechemes3.getValor() == null || inlechemes3.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes3.getValor()) ;
		lechedia4=inlechedia4.getValor() == null || inlechedia4.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia4.getValor()) ;  lechemes4=inlechemes4.getValor() == null || inlechemes4.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes4.getValor()) ;
		lechedia5=inlechedia5.getValor() == null || inlechedia5.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia5.getValor()) ;  lechemes5=inlechemes5.getValor() == null || inlechemes5.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes5.getValor()) ;
		lechedia6=inlechedia6.getValor() == null || inlechedia6.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia6.getValor()) ;  lechemes6=inlechemes6.getValor() == null || inlechemes6.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes6.getValor()) ;
		lechedia7=inlechedia7.getValor() == null || inlechedia7.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia7.getValor()) ;  lechemes7=inlechemes7.getValor() == null || inlechemes7.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes7.getValor()) ;
		lechedia8=inlechedia8.getValor() == null || inlechedia8.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia8.getValor()) ;  lechemes8=inlechemes8.getValor() == null || inlechemes8.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes8.getValor()) ;
		lechedia9=inlechedia9.getValor() == null || inlechedia9.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia9.getValor()) ;  lechemes9=inlechemes9.getValor() == null || inlechemes9.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes9.getValor()) ;
		lechedia10=inlechedia10.getValor() == null || inlechedia10.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia10.getValor()) ;  lechemes10=inlechemes10.getValor() == null || inlechemes10.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes10.getValor()) ;
		lechedia11=inlechedia11.getValor() == null || inlechedia11.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia11.getValor()) ;  lechemes11=inlechemes11.getValor() == null || inlechemes11.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes11.getValor()) ;
		lechedia12=inlechedia12.getValor() == null || inlechedia12.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia12.getValor()) ;  lechemes12=inlechemes12.getValor() == null || inlechemes12.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes12.getValor()) ;
		
		enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 1, lechedia, lechemes);
		enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 2, lechedia2, lechemes2);
		enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 3, lechedia3, lechemes3);
		enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 4, lechedia4, lechemes4);
		enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 5, lechedia5, lechemes5);
		enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 6, lechedia6, lechemes6);
		enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 7, lechedia7, lechemes7);
		enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 8, lechedia8, lechemes8);
		enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 9, lechedia9, lechemes9);
		enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 10, lechedia10, lechemes10);
		enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 11, lechedia11, lechemes11);
		enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 12, lechedia12, lechemes12);		
		
		return true;
	}
	
	
	@Override
	protected void onCerrar() throws Exception {
		
		//((AbstractP20Aialog)getParent()).cargarValor(""+calcularTotal());
		fragmento.estadoVentana();
		super.onCerrar();
	}
	

	
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {		
		List<CAMPOENA02_DETALLECALCULO> lista = enaho02Service.findDetalleCalculo(miembro, "2600", codigo, 1);
		String dia;
		String mes;
		Double dCant;
		Double dValUni;
		Integer valorTotalCalculo;
		
		for (CAMPOENA02_DETALLECALCULO detalleCalculo : lista) {
			
			dia = detalleCalculo.getCantidad()==null?"0":detalleCalculo.getCantidad().toString();
			mes = detalleCalculo.getValoruni()==null?"0":detalleCalculo.getValoruni().toString();
			//Log.d("mensaje" ,detalleCalculo.codop+" dia mes "+ dia + " - "+mes);
			if(detalleCalculo.codop == 1) {
				if(!dia.equals("") && !dia.equals("0.00")) {
					inlechedia.setValor(dia);
				}
				else if(!mes.equals("") && !mes.equals("0.00")) {
					inlechemes.setValor(mes);
				}	
			}
			else if(detalleCalculo.codop == 2) {
				if(!dia.equals("") && !dia.equals("0.00")) {
					inlechedia2.setValor(dia);
				}
				else if(!mes.equals("") && !mes.equals("0.00")) {
					inlechemes2.setValor(mes);
				}	
			}
			else if(detalleCalculo.codop == 3) {
				if(!dia.equals("") && !dia.equals("0.00")) {
					inlechedia3.setValor(dia);
				}
				else if(!mes.equals("") && !mes.equals("0.00")) {
					inlechemes3.setValor(mes);
				}	
			}
			else if(detalleCalculo.codop == 4) {
				if(!dia.equals("") && !dia.equals("0.00")) {
					inlechedia4.setValor(dia);
				}
				else if(!mes.equals("") && !mes.equals("0.00")) {
					inlechemes4.setValor(mes);
				}	
			}
			else if(detalleCalculo.codop == 5) {
				if(!dia.equals("") && !dia.equals("0.00")) {
					inlechedia5.setValor(dia);
				}
				else if(!mes.equals("") && !mes.equals("0.00")) {
					inlechemes5.setValor(mes);
				}	
			}
			else if(detalleCalculo.codop == 6) {
				if(!dia.equals("") && !dia.equals("0.00")) {
					inlechedia6.setValor(dia);
				}
				else if(!mes.equals("") && !mes.equals("0.00")) {
					inlechemes6.setValor(mes);
				}	
			}
			else if(detalleCalculo.codop == 7) {
				if(!dia.equals("") && !dia.equals("0.00")) {
					inlechedia7.setValor(dia);
				}
				else if(!mes.equals("") && !mes.equals("0.00")) {
					inlechemes7.setValor(mes);
				}	
			}
			else if(detalleCalculo.codop == 8) {
				if(!dia.equals("") && !dia.equals("0.00")) {
					inlechedia8.setValor(dia);
				}
				else if(!mes.equals("") && !mes.equals("0.00")) {
					inlechemes8.setValor(mes);
				}	
			}
			
			else if(detalleCalculo.codop == 9) {
				if(!dia.equals("") && !dia.equals("0.00")) {
					inlechedia9.setValor(dia);
				}
				else if(!mes.equals("") && !mes.equals("0.00")) {
					inlechemes9.setValor(mes);
				}	
			}
			
			else if(detalleCalculo.codop == 10) {
				if(!dia.equals("") && !dia.equals("0.00")) {
					inlechedia10.setValor(dia);
				}
				else if(!mes.equals("") && !mes.equals("0.00")) {
					inlechemes10.setValor(mes);
				}	
			}
			
			else if(detalleCalculo.codop == 11) {
				if(!dia.equals("") && !dia.equals("0.00")) {
					inlechedia11.setValor(dia);
				}
				else if(!mes.equals("") && !mes.equals("0.00")) {
					inlechemes11.setValor(mes);
				}	
			}
			
			else if(detalleCalculo.codop == 12) {
				if(!dia.equals("") && !dia.equals("0.00")) {
					inlechedia12.setValor(dia);
				}
				else if(!mes.equals("") && !mes.equals("0.00")) {
					inlechemes12.setValor(mes);
				}	
			}
			/*
			dCant = sCant.equals("")?Double.parseDouble("0.0"):Double.parseDouble(sCant);
			dValUni = sValUni.equals("")?Double.parseDouble("0.0"):Double.parseDouble(sValUni);
			
			if (dCant>0 && dValUni>0) {
				valorTotalCalculo = (int) ( Math.round(dCant*dValUni) );
				agregarCalculo(sCant, sValUni, valorTotalCalculo.toString());
			}*/
		}
		/*if (lista.size()==0) {
			String sExterno1 = inExterno1==null?"0.0":inExterno1.getValor();
			String sExterno2 = inExterno2==null?"0.0":inExterno2.getValor();
			String sExterno3 = inExterno3==null?"0":inExterno3.getValor();
			Double dExterno1 = sExterno1.equals("")?
					Double.parseDouble("0.0"):
					Double.parseDouble(sExterno1);
			Double dExterno2 = sExterno2.equals("")?
							Double.parseDouble("0.0"):
							Double.parseDouble(sExterno2);
			int   iExterno3 = ((sExterno3.equals(""))?0:Integer.parseInt(sExterno3));

			if (dExterno1>0 && dExterno2>0 && iExterno3 >0) {
				agregarCalculo(inExterno1.getValor(),inExterno2.getValor(),inExterno3.getValor());
			}
		}  */
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
						
		contenedor.addView(createQuestionSection(0, grid2600detalle.component()));
		//contenedor.addView(createQuestionSection(0, ));		
		//contenedor.addView(createQuestionSection(0, gridResultado.component()));		
		//lyprincipal = contenedor;
	}
	
/*	txtcantidad = new DecimalField(getActivity()).size(altoComponente, 290).decimales(2);
	incantidad = new DecimalFieldInput(txtcantidad);
	incantidad.addRestriccion(new Restriccion1() {
		@Override
		public String validar(String valor) throws Exception {
			
			Double cantidad = Double.parseDouble(valor);
			
			if(cantidad<=0) {
				return "Ingrese una cantidad mayor que cero";
			}
		
			return null;
		}
	});
	*/
	
	public DecimalField iniciaCampo(DecimalField ifield) {
			ifield = new DecimalField(getActivity()).decimales(2);
			configuraDecimalField(ifield);
		return ifield;
	}
	
	
	public DecimalFieldInput iniciaInput(DecimalField ifield,DecimalFieldInput ifieldinput,OnCambioValor1Listener listener) {
	ifieldinput = new DecimalFieldInput(ifield);
	ifieldinput.setOnCambioTextoListener(listener);
	return ifieldinput;
	}
	
	public void configuraDecimalField(DecimalField campo) {
		campo.setTextSize(16);
		//campo.setDecimales(2);
		campo.size(altoComponente, 110);		
		campo.negrita();			
	}	
	
	public void configuraDecimalFieldTotal(DecimalField campo) {
		campo.setTextSize(16);	
		campo.size(54, 110)		
		.negrita().setBackgroundColor(getResources().getColor(R.color.amarillo));			
	}

	public ProductoEntity getProductoqueso() {
		return productoqueso;
	}

	public void setProductoqueso(ProductoEntity productoqueso) {
		this.productoqueso = productoqueso;
	}

	public ProductoEntity getProductomanteq() {
		return productomanteq;
	}

	public void setProductomanteq(ProductoEntity productomanteq) {
		this.productomanteq = productomanteq;
	}	
	
}
