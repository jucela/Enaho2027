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
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class Cap2600BDialog
extends DialogFragmentComponentWithoutXML
{	
	
	LinearLayout lyprincipal;
	LinearLayout lydetalle;
	LinearLayout lytotal;
	
	GridComponentEnaho grid2600detalle;
	int columnas=10;
	public DecimalField txtlechemes;
	public DecimalFieldInput inlechemes;
	
	public DecimalField txtlechedia;
	public DecimalFieldInput inlechedia;
	
	public DecimalField txtlechesem;
	public DecimalFieldInput inlechesem;
	
	
	public DecimalField txtquesomes;
	protected DecimalFieldInput inquesomes;

	public DecimalField txtquesodia;
	public DecimalFieldInput inquesodia;
	
	public DecimalField txtquesosem;
	public DecimalFieldInput inquesosem;
	
	public DecimalField txtmanteqmes;
	public DecimalFieldInput inmanteqmes;
	
	public DecimalField txtmanteqdia;
	public DecimalFieldInput inmanteqdia;
	
	public DecimalField txtmanteqsem;
	public DecimalFieldInput inmanteqsem;
	
	public DecimalField txttotalmesfila;
	public DecimalFieldInput intotalmesfila;
	
	public DecimalField txtlechemes2;
	public DecimalFieldInput inlechemes2;
	
	public DecimalField txtlechedia2;
	public DecimalFieldInput inlechedia2;
	
	public DecimalField txtlechesem2;
	public DecimalFieldInput inlechesem2;
	
	public DecimalField txtquesomes2;
	public DecimalFieldInput inquesomes2;
	
	public DecimalField txtquesodia2;
	public DecimalFieldInput inquesodia2;
	
	public DecimalField txtquesosem2;
	public DecimalFieldInput inquesosem2;
	
	public DecimalField txtmanteqmes2;
	public DecimalFieldInput inmanteqmes2;
	
	public DecimalField txtmanteqdia2;
	public DecimalFieldInput inmanteqdia2;
	
	public DecimalField txtmanteqsem2;
	public DecimalFieldInput inmanteqsem2;
	
	public DecimalField txttotalmesfila2;
	public DecimalFieldInput intotalmesfila2;
	
	public DecimalField txtlechemes3;
	public DecimalFieldInput inlechemes3;
	
	public DecimalField txtlechedia3;
	public DecimalFieldInput inlechedia3;
	
	public DecimalField txtlechesem3;
	public DecimalFieldInput inlechesem3;
	
	public DecimalField txtquesomes3;
	public DecimalFieldInput inquesomes3;
	
	public DecimalField txtquesodia3;
	public DecimalFieldInput inquesodia3;
	
	public DecimalField txtquesosem3;
	public DecimalFieldInput inquesosem3;
	
	public DecimalField txtmanteqmes3;
	public DecimalFieldInput inmanteqmes3;
	
	public DecimalField txtmanteqdia3;
	public DecimalFieldInput inmanteqdia3;
	
	public DecimalField txtmanteqsem3;
	public DecimalFieldInput inmanteqsem3;
	
	public DecimalField txttotalmesfila3;
	public DecimalFieldInput intotalmesfila3;
	
	public DecimalField txtlechemes4;
	public DecimalFieldInput inlechemes4;
	
	public DecimalField txtlechedia4;
	public DecimalFieldInput inlechedia4;
	
	public DecimalField txtlechesem4;
	public DecimalFieldInput inlechesem4;
	
	public DecimalField txtquesomes4;
	public DecimalFieldInput inquesomes4;
	
	public DecimalField txtquesodia4;
	public DecimalFieldInput inquesodia4;
	
	public DecimalField txtquesosem4;
	public DecimalFieldInput inquesosem4;
	
	public DecimalField txtmanteqmes4;
	public DecimalFieldInput inmanteqmes4;
	
	public DecimalField txtmanteqdia4;
	public DecimalFieldInput inmanteqdia4;
	
	public DecimalField txtmanteqsem4;
	public DecimalFieldInput inmanteqsem4;
	
	public DecimalField txttotalmesfila4;
	public DecimalFieldInput intotalmesfila4;
	
	public DecimalField txtlechemes5;
	public DecimalFieldInput inlechemes5;
	
	public DecimalField txtlechedia5;
	public DecimalFieldInput inlechedia5;

	public DecimalField txtlechesem5;
	public DecimalFieldInput inlechesem5;

	public DecimalField txtquesomes5;
	public DecimalFieldInput inquesomes5;

	public DecimalField txtquesodia5;
	public DecimalFieldInput inquesodia5;
	
	public DecimalField txtquesosem5;
	public DecimalFieldInput inquesosem5;
	
	public DecimalField txtmanteqmes5;
	public DecimalFieldInput inmanteqmes5;
	
	public DecimalField txtmanteqdia5;
	public DecimalFieldInput inmanteqdia5;
	
	public DecimalField txtmanteqsem5;
	public DecimalFieldInput inmanteqsem5;
	
	public DecimalField txttotalmesfila5;
	public DecimalFieldInput intotalmesfila5;
	
	public DecimalField txtlechemes6;
	public DecimalFieldInput inlechemes6;

	public DecimalField txtlechedia6;
	public DecimalFieldInput inlechedia6;
	
	public DecimalField txtlechesem6;
	public DecimalFieldInput inlechesem6;
	
	public DecimalField txtquesomes6;
	public DecimalFieldInput inquesomes6;
	
	public DecimalField txtquesodia6;
	public DecimalFieldInput inquesodia6;
	
	public DecimalField txtquesosem6;
	public DecimalFieldInput inquesosem6;
	
	public DecimalField txtmanteqmes6;
	public DecimalFieldInput inmanteqmes6;

	public DecimalField txtmanteqdia6;
	public DecimalFieldInput inmanteqdia6;
	
	public DecimalField txtmanteqsem6;
	public DecimalFieldInput inmanteqsem6;
	
	public DecimalField txttotalmesfila6;
	public DecimalFieldInput intotalmesfila6;
	
	public DecimalField txtlechemes7;
	public DecimalFieldInput inlechemes7;
	
	public DecimalField txtlechedia7;
	public DecimalFieldInput inlechedia7;

	public DecimalField txtlechesem7;
	public DecimalFieldInput inlechesem7;
	
	public DecimalField txtquesomes7;
	public DecimalFieldInput inquesomes7;
	
	public DecimalField txtquesodia7;
	public DecimalFieldInput inquesodia7;
	
	public DecimalField txtquesosem7;
	public DecimalFieldInput inquesosem7;
	
	public DecimalField txtmanteqmes7;
	public DecimalFieldInput inmanteqmes7;
	
	public DecimalField txtmanteqdia7;
	public DecimalFieldInput inmanteqdia7;
	
	public DecimalField txtmanteqsem7;
	public DecimalFieldInput inmanteqsem7;
	
	public DecimalField txttotalmesfila7;
	public DecimalFieldInput intotalmesfila7;
	
	public DecimalField txtlechemes8;
	public DecimalFieldInput inlechemes8;
	
	public DecimalField txtlechedia8;
	public DecimalFieldInput inlechedia8;

	public DecimalField txtlechesem8;
	public DecimalFieldInput inlechesem8;
	
	public DecimalField txtquesomes8;
	public DecimalFieldInput inquesomes8;
	
	public DecimalField txtquesodia8;
	public DecimalFieldInput inquesodia8;
	
	public DecimalField txtquesosem8;
	public DecimalFieldInput inquesosem8;
	
	public DecimalField txtmanteqmes8;
	public DecimalFieldInput inmanteqmes8;
	
	public DecimalField txtmanteqdia8;
	public DecimalFieldInput inmanteqdia8;

	public DecimalField txtmanteqsem8;
	public DecimalFieldInput inmanteqsem8;
	
	public DecimalField txttotalmesfila8;
	public DecimalFieldInput intotalmesfila8;
	
	public DecimalField txtlechemes9;
	public DecimalFieldInput inlechemes9;
	
	public DecimalField txtlechedia9;
	public DecimalFieldInput inlechedia9;
	
	public DecimalField txtlechesem9;
	public DecimalFieldInput inlechesem9;
	
	public DecimalField txtquesomes9;
	public DecimalFieldInput inquesomes9;
	
	public DecimalField txtquesodia9;
	public DecimalFieldInput inquesodia9;
	
	public DecimalField txtquesosem9;
	public DecimalFieldInput inquesosem9;
	
	public DecimalField txtmanteqmes9;
	public DecimalFieldInput inmanteqmes9;
	
	public DecimalField txtmanteqdia9;
	public DecimalFieldInput inmanteqdia9;
	
	public DecimalField txtmanteqsem9;
	public DecimalFieldInput inmanteqsem9;
	
	public DecimalField txttotalmesfila9;
	public DecimalFieldInput intotalmesfila9;
	
	public DecimalField txtlechemes10;
	public DecimalFieldInput inlechemes10;
	
	public DecimalField txtlechedia10;
	public DecimalFieldInput inlechedia10;

	public DecimalField txtlechesem10;
	public DecimalFieldInput inlechesem10;
	
	public DecimalField txtquesomes10;
	public DecimalFieldInput inquesomes10;
	
	public DecimalField txtquesodia10;
	public DecimalFieldInput inquesodia10;
	
	public DecimalField txtquesosem10;
	public DecimalFieldInput inquesosem10;
	
	public DecimalField txtmanteqmes10;
	public DecimalFieldInput inmanteqmes10;
	
	public DecimalField txtmanteqdia10;
	public DecimalFieldInput inmanteqdia10;
	
	public DecimalField txtmanteqsem10;
	public DecimalFieldInput inmanteqsem10;
	
	public DecimalField txttotalmesfila10;
	public DecimalFieldInput intotalmesfila10;
	
	public DecimalField txtlechemes11;
	public DecimalFieldInput inlechemes11;
	
	public DecimalField txtlechedia11;
	public DecimalFieldInput inlechedia11;
	
	public DecimalField txtlechesem11;
	public DecimalFieldInput inlechesem11;
	
	public DecimalField txtquesomes11;
	public DecimalFieldInput inquesomes11;
	
	public DecimalField txtquesodia11;
	public DecimalFieldInput inquesodia11;
	
	public DecimalField txtquesosem11;
	public DecimalFieldInput inquesosem11;
	
	public DecimalField txtmanteqmes11;
	public DecimalFieldInput inmanteqmes11;
	
	public DecimalField txtmanteqdia11;
	public DecimalFieldInput inmanteqdia11;
	
	public DecimalField txtmanteqsem11;
	public DecimalFieldInput inmanteqsem11;
	
	public DecimalField txttotalmesfila11;
	public DecimalFieldInput intotalmesfila11;
	
	public DecimalField txtlechemes12;
	public DecimalFieldInput inlechemes12;
	
	public DecimalField txtlechedia12;
	public DecimalFieldInput inlechedia12;

	public DecimalField txtlechesem12;
	public DecimalFieldInput inlechesem12;
	
	public DecimalField txtquesomes12;
	public DecimalFieldInput inquesomes12;
	
	public DecimalField txtquesodia12;
	public DecimalFieldInput inquesodia12;
	
	public DecimalField txtquesosem12;
	public DecimalFieldInput inquesosem12;
	
	public DecimalField txtmanteqmes12;
	public DecimalFieldInput inmanteqmes12;
	
	public DecimalField txtmanteqdia12;
	public DecimalFieldInput inmanteqdia12;
	
	public DecimalField txtmanteqsem12;
	public DecimalFieldInput inmanteqsem12;
	
	public DecimalField txttotalmesfila12;
	public DecimalFieldInput intotalmesfila12;
	
	public DecimalField txttotal;
	public DecimalFieldInput intotal;
			
	public boolean cambioAuto1=false,cambioAuto2=false,cambioAuto3=false,cambioAuto4=false,cambioAuto5=false,cambioAuto6=false,cambioAuto7=false,
			cambioAuto8=false,cambioAuto9=false,cambioAuto10=false,cambioAuto11=false,cambioAuto12=false;
	
	public boolean cambioAuto1q=false,cambioAuto2q=false,cambioAuto3q=false,cambioAuto4q=false,cambioAuto5q=false,cambioAuto6q=false,cambioAuto7q=false,
			cambioAuto8q=false,cambioAuto9q=false,cambioAuto10q=false,cambioAuto11q=false,cambioAuto12q=false;
	
	public boolean cambioAuto1m=false,cambioAuto2m=false,cambioAuto3m=false,cambioAuto4m=false,cambioAuto5m=false,cambioAuto6m=false,cambioAuto7m=false,
			cambioAuto8m=false,cambioAuto9m=false,cambioAuto10m=false,cambioAuto11m=false,cambioAuto12m=false;
	
	public Formulario f;
	
	public LabelComponent lbltotal;
	
	public ButtonComponent boton;
	
	public ProductoEntity productoqueso;
	public ProductoEntity productomanteq;
	//public List<Integer> totales;
	
	public Input1 inExterno;	
	public String etiquetames[];
	protected Cap200Entity miembro;
	public String codigo;
	
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	//private final HogarService hogarService = AppContext.getServices().getHogarService();
		
	//protected final AbstractP20Aialog fragmento;
	protected final Cap2600ADialog fragmento;
	
	public Cap2600BDialog(Cap2600ADialog fragmento,Input1 inex) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
		this.inExterno = inex;
		miembro = fragmento.miembro;
		this.codigo = fragmento.getP2600A();
	}
	
	@Override
	protected void buildFields() throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
			    
			    String vtotal=intotal.getValor()== null ? "0" : intotal.getValor();
				if(vtotal.isEmpty())
					vtotal = "0";
				inExterno.setValor(""+vtotal);
				if(productoqueso!=null) {
					calcularTotalQueso();
				}
				if(productomanteq!=null) {
					calcularTotalMantequilla();
				}
				
				enaho02Service.deleteCalculos(miembro, "2600", codigo, 1);
				
				double lechedia =0,lechemes=0,lechesem=0,lechedia2 =0,lechemes2=0,lechesem2=0,lechedia3=0,lechemes3=0,lechesem3=0,lechedia4=0,lechemes4=0,lechesem4=0,
					   lechedia5=0,lechemes5=0,lechesem5=0,lechedia6=0,lechemes6=0,lechesem6=0,lechedia7=0,lechemes7=0,lechesem7=0,lechedia8=0,lechemes8=0,lechesem8=0,
					   lechedia9=0,lechemes9=0,lechesem9=0,lechedia10=0,lechemes10=0,lechesem10=0,lechedia11=0,lechemes11=0,lechesem11=0,lechedia12=0,lechemes12=0,lechesem12=0;   
				
				double quesodia =0,quesomes=0,quesosem=0,quesodia2 =0,quesomes2=0,quesosem2=0,quesodia3=0,quesomes3=0,quesosem3=0,quesodia4=0,quesomes4=0,quesosem4=0,
					   quesodia5=0,quesomes5=0,quesosem5=0,quesodia6=0,quesomes6=0,quesosem6=0,quesodia7=0,quesomes7=0,quesosem7=0,quesodia8=0,quesomes8=0,quesosem8=0,
					   quesodia9=0,quesomes9=0,quesosem9=0,quesodia10=0,quesomes10=0,quesosem10=0,quesodia11=0,quesomes11=0,quesosem11=0,quesodia12=0,quesomes12=0,quesosem12=0; 
				
				double manteqdia =0,manteqmes=0,manteqsem=0,manteqdia2 =0,manteqmes2=0,manteqsem2=0,manteqdia3=0,manteqmes3=0,manteqsem3=0,manteqdia4=0,manteqmes4=0,manteqsem4=0,
					   manteqdia5=0,manteqmes5=0,manteqsem5=0,manteqdia6=0,manteqmes6=0,manteqsem6=0,manteqdia7=0,manteqmes7=0,manteqsem7=0,manteqdia8=0,manteqmes8=0,manteqsem8=0,
					   manteqdia9=0,manteqmes9=0,manteqsem9=0,manteqdia10=0,manteqmes10=0,manteqsem10=0,manteqdia11=0,manteqmes11=0,manteqsem11=0,manteqdia12=0,manteqmes12=0,manteqsem12=0; 
				
				lechedia= inlechedia.getValor() == null || inlechedia.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia.getValor()) ;  lechemes=inlechemes.getValor() == null || inlechemes.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes.getValor()) ;  lechesem=inlechesem.getValor() == null || inlechesem.getValor().isEmpty() ? 0 : Double.parseDouble(inlechesem.getValor()) ;
				lechedia2=inlechedia2.getValor() == null || inlechedia2.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia2.getValor()) ;  lechemes2=inlechemes2.getValor() == null || inlechemes2.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes2.getValor()) ; lechesem2=inlechesem2.getValor() == null || inlechesem2.getValor().isEmpty() ? 0 : Double.parseDouble(inlechesem2.getValor()) ;
				lechedia3=inlechedia3.getValor() == null || inlechedia3.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia3.getValor()) ;  lechemes3=inlechemes3.getValor() == null || inlechemes3.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes3.getValor()) ; lechesem3=inlechesem3.getValor() == null || inlechesem3.getValor().isEmpty() ? 0 : Double.parseDouble(inlechesem3.getValor()) ;
				lechedia4=inlechedia4.getValor() == null || inlechedia4.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia4.getValor()) ;  lechemes4=inlechemes4.getValor() == null || inlechemes4.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes4.getValor()) ; lechesem4=inlechesem4.getValor() == null || inlechesem4.getValor().isEmpty() ? 0 : Double.parseDouble(inlechesem4.getValor()) ;
				lechedia5=inlechedia5.getValor() == null || inlechedia5.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia5.getValor()) ;  lechemes5=inlechemes5.getValor() == null || inlechemes5.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes5.getValor()) ; lechesem5=inlechesem5.getValor() == null || inlechesem5.getValor().isEmpty() ? 0 : Double.parseDouble(inlechesem5.getValor()) ;
				lechedia6=inlechedia6.getValor() == null || inlechedia6.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia6.getValor()) ;  lechemes6=inlechemes6.getValor() == null || inlechemes6.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes6.getValor()) ; lechesem6=inlechesem6.getValor() == null || inlechesem6.getValor().isEmpty() ? 0 : Double.parseDouble(inlechesem6.getValor()) ;
				lechedia7=inlechedia7.getValor() == null || inlechedia7.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia7.getValor()) ;  lechemes7=inlechemes7.getValor() == null || inlechemes7.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes7.getValor()) ; lechesem7=inlechesem7.getValor() == null || inlechesem7.getValor().isEmpty() ? 0 : Double.parseDouble(inlechesem7.getValor()) ;
				lechedia8=inlechedia8.getValor() == null || inlechedia8.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia8.getValor()) ;  lechemes8=inlechemes8.getValor() == null || inlechemes8.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes8.getValor()) ; lechesem8=inlechesem8.getValor() == null || inlechesem8.getValor().isEmpty() ? 0 : Double.parseDouble(inlechesem8.getValor()) ;
				lechedia9=inlechedia9.getValor() == null || inlechedia9.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia9.getValor()) ;  lechemes9=inlechemes9.getValor() == null || inlechemes9.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes9.getValor()) ; lechesem9=inlechesem9.getValor() == null || inlechesem9.getValor().isEmpty() ? 0 : Double.parseDouble(inlechesem9.getValor()) ;
				lechedia10=inlechedia10.getValor() == null || inlechedia10.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia10.getValor()) ;  lechemes10=inlechemes10.getValor() == null || inlechemes10.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes10.getValor()) ; lechesem10=inlechesem10.getValor() == null || inlechesem10.getValor().isEmpty() ? 0 : Double.parseDouble(inlechesem10.getValor()) ;
				lechedia11=inlechedia11.getValor() == null || inlechedia11.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia11.getValor()) ;  lechemes11=inlechemes11.getValor() == null || inlechemes11.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes11.getValor()) ; lechesem11=inlechesem11.getValor() == null || inlechesem11.getValor().isEmpty() ? 0 : Double.parseDouble(inlechesem11.getValor()) ;
				lechedia12=inlechedia12.getValor() == null || inlechedia12.getValor().isEmpty() ? 0 : Double.parseDouble(inlechedia12.getValor()) ;  lechemes12=inlechemes12.getValor() == null || inlechemes12.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes12.getValor()) ; lechesem12=inlechesem12.getValor() == null || inlechesem12.getValor().isEmpty() ? 0 : Double.parseDouble(inlechesem12.getValor()) ;
				if(productoqueso!=null) {
				quesodia= inquesodia.getValor() == null || inquesodia.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia.getValor()) ;  quesomes=inquesomes.getValor() == null || inquesomes.getValor().isEmpty() ? 0 : Double.parseDouble(inquesomes.getValor()) ;  quesosem=inquesosem.getValor() == null || inquesosem.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem.getValor()) ;
				quesodia2=inquesodia2.getValor() == null || inquesodia2.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia2.getValor()) ;  quesomes2=inquesomes2.getValor() == null || inquesomes2.getValor().isEmpty() ? 0 : Double.parseDouble(inquesomes2.getValor()) ; quesosem2=inquesosem2.getValor() == null || inquesosem2.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem2.getValor()) ;
				quesodia3=inquesodia3.getValor() == null || inquesodia3.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia3.getValor()) ;  quesomes3=inquesomes3.getValor() == null || inquesomes3.getValor().isEmpty() ? 0 : Double.parseDouble(inquesomes3.getValor()) ; quesosem3=inquesosem3.getValor() == null || inquesosem3.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem3.getValor()) ;
				quesodia4=inquesodia4.getValor() == null || inquesodia4.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia4.getValor()) ;  quesomes4=inquesomes4.getValor() == null || inquesomes4.getValor().isEmpty() ? 0 : Double.parseDouble(inquesomes4.getValor()) ; quesosem4=inquesosem4.getValor() == null || inquesosem4.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem4.getValor()) ;
				quesodia5=inquesodia5.getValor() == null || inquesodia5.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia5.getValor()) ;  quesomes5=inquesomes5.getValor() == null || inquesomes5.getValor().isEmpty() ? 0 : Double.parseDouble(inquesomes5.getValor()) ; quesosem5=inquesosem5.getValor() == null || inquesosem5.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem5.getValor()) ;
				quesodia6=inquesodia6.getValor() == null || inquesodia6.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia6.getValor()) ;  quesomes6=inquesomes6.getValor() == null || inquesomes6.getValor().isEmpty() ? 0 : Double.parseDouble(inquesomes6.getValor()) ; quesosem6=inquesosem6.getValor() == null || inquesosem6.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem6.getValor()) ;
				quesodia7=inquesodia7.getValor() == null || inquesodia7.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia7.getValor()) ;  quesomes7=inquesomes7.getValor() == null || inquesomes7.getValor().isEmpty() ? 0 : Double.parseDouble(inquesomes7.getValor()) ; quesosem7=inquesosem7.getValor() == null || inquesosem7.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem7.getValor()) ;
				quesodia8=inquesodia8.getValor() == null || inquesodia8.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia8.getValor()) ;  quesomes8=inquesomes8.getValor() == null || inquesomes8.getValor().isEmpty() ? 0 : Double.parseDouble(inquesomes8.getValor()) ; quesosem8=inquesosem8.getValor() == null || inquesosem8.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem8.getValor()) ;
				quesodia9=inquesodia9.getValor() == null || inquesodia9.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia9.getValor()) ;  quesomes9=inquesomes9.getValor() == null || inquesomes9.getValor().isEmpty() ? 0 : Double.parseDouble(inquesomes9.getValor()) ; quesosem9=inquesosem9.getValor() == null || inquesosem9.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem9.getValor()) ;
				quesodia10=inquesodia10.getValor() == null || inquesodia10.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia10.getValor()) ;  quesomes10=inquesomes10.getValor() == null || inquesomes10.getValor().isEmpty() ? 0 : Double.parseDouble(inquesomes10.getValor()) ; quesosem10=inquesosem10.getValor() == null || inquesosem10.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem10.getValor()) ;
				quesodia11=inquesodia11.getValor() == null || inquesodia11.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia11.getValor()) ;  quesomes11=inquesomes11.getValor() == null || inquesomes11.getValor().isEmpty() ? 0 : Double.parseDouble(inquesomes11.getValor()) ; quesosem11=inquesosem11.getValor() == null || inquesosem11.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem11.getValor()) ;
				quesodia12=inquesodia12.getValor() == null || inquesodia12.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia12.getValor()) ;  quesomes12=inquesomes12.getValor() == null || inquesomes12.getValor().isEmpty() ? 0 : Double.parseDouble(inquesomes12.getValor()) ; quesosem12=inquesosem12.getValor() == null || inquesosem12.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem12.getValor()) ;
				}
				
				if(productomanteq!=null) {
				
				manteqdia= inmanteqdia.getValor() == null || inmanteqdia.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia.getValor()) ;  manteqmes=inmanteqmes.getValor() == null || inmanteqmes.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqmes.getValor()) ;  manteqsem=inmanteqsem.getValor() == null || inmanteqsem.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem.getValor()) ;
				manteqdia2=inmanteqdia2.getValor() == null || inmanteqdia2.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia2.getValor()) ;  manteqmes2=inmanteqmes2.getValor() == null || inmanteqmes2.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqmes2.getValor()) ; manteqsem2=inmanteqsem2.getValor() == null || inmanteqsem2.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem2.getValor()) ;
				manteqdia3=inmanteqdia3.getValor() == null || inmanteqdia3.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia3.getValor()) ;  manteqmes3=inmanteqmes3.getValor() == null || inmanteqmes3.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqmes3.getValor()) ; manteqsem3=inmanteqsem3.getValor() == null || inmanteqsem3.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem3.getValor()) ;
				manteqdia4=inmanteqdia4.getValor() == null || inmanteqdia4.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia4.getValor()) ;  manteqmes4=inmanteqmes4.getValor() == null || inmanteqmes4.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqmes4.getValor()) ; manteqsem4=inmanteqsem4.getValor() == null || inmanteqsem4.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem4.getValor()) ;
				manteqdia5=inmanteqdia5.getValor() == null || inmanteqdia5.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia5.getValor()) ;  manteqmes5=inmanteqmes5.getValor() == null || inmanteqmes5.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqmes5.getValor()) ; manteqsem5=inmanteqsem5.getValor() == null || inmanteqsem5.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem5.getValor()) ;
				manteqdia6=inmanteqdia6.getValor() == null || inmanteqdia6.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia6.getValor()) ;  manteqmes6=inmanteqmes6.getValor() == null || inmanteqmes6.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqmes6.getValor()) ; manteqsem6=inmanteqsem6.getValor() == null || inmanteqsem6.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem6.getValor()) ;
				manteqdia7=inmanteqdia7.getValor() == null || inmanteqdia7.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia7.getValor()) ;  manteqmes7=inmanteqmes7.getValor() == null || inmanteqmes7.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqmes7.getValor()) ; manteqsem7=inmanteqsem7.getValor() == null || inmanteqsem7.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem7.getValor()) ;
				manteqdia8=inmanteqdia8.getValor() == null || inmanteqdia8.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia8.getValor()) ;  manteqmes8=inmanteqmes8.getValor() == null || inmanteqmes8.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqmes8.getValor()) ; manteqsem8=inmanteqsem8.getValor() == null || inmanteqsem8.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem8.getValor()) ;
				manteqdia9=inmanteqdia9.getValor() == null || inmanteqdia9.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia9.getValor()) ;  manteqmes9=inmanteqmes9.getValor() == null || inmanteqmes9.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqmes9.getValor()) ; manteqsem9=inmanteqsem9.getValor() == null || inmanteqsem9.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem9.getValor()) ;
				manteqdia10=inmanteqdia10.getValor() == null || inmanteqdia10.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia10.getValor()) ;  manteqmes10=inmanteqmes10.getValor() == null || inmanteqmes10.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqmes10.getValor()) ; manteqsem10=inmanteqsem10.getValor() == null || inmanteqsem10.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem10.getValor()) ;
				manteqdia11=inmanteqdia11.getValor() == null || inmanteqdia11.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia11.getValor()) ;  manteqmes11=inmanteqmes11.getValor() == null || inmanteqmes11.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqmes11.getValor()) ; manteqsem11=inmanteqsem11.getValor() == null || inmanteqsem11.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem11.getValor()) ;
				manteqdia12=inmanteqdia12.getValor() == null || inmanteqdia12.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia12.getValor()) ;  manteqmes12=inmanteqmes12.getValor() == null || inmanteqmes12.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqmes12.getValor()) ; manteqsem12=inmanteqsem12.getValor() == null || inmanteqsem12.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem12.getValor()) ;
				}
				
				enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 1, lechedia, lechemes, lechesem,quesodia,quesomes,quesosem,manteqdia,manteqmes,manteqsem);
				enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 2, lechedia2, lechemes2, lechesem2,quesodia2,quesomes2,quesosem2,manteqdia2,manteqmes2,manteqsem2);
				enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 3, lechedia3, lechemes3, lechesem3,quesodia3,quesomes3,quesosem3,manteqdia3,manteqmes3,manteqsem3);
				enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 4, lechedia4, lechemes4, lechesem4,quesodia4,quesomes4,quesosem4,manteqdia4,manteqmes4,manteqsem4);
				enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 5, lechedia5, lechemes5, lechesem5,quesodia5,quesomes5,quesosem5,manteqdia5,manteqmes5,manteqsem5);
				enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 6, lechedia6, lechemes6, lechesem6,quesodia6,quesomes6,quesosem6,manteqdia6,manteqmes6,manteqsem6);
				enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 7, lechedia7, lechemes7, lechesem7,quesodia7,quesomes7,quesosem7,manteqdia7,manteqmes7,manteqsem7);
				enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 8, lechedia8, lechemes8, lechesem8,quesodia8,quesomes8,quesosem8,manteqdia8,manteqmes8,manteqsem8);
				enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 9, lechedia9, lechemes9, lechesem9,quesodia9,quesomes9,quesosem9,manteqdia9,manteqmes9,manteqsem9);
				enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 10, lechedia10, lechemes10, lechesem10,quesodia10,quesomes10,quesosem10,manteqdia10,manteqmes10,manteqsem10);
				enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 11, lechedia11, lechemes11, lechesem11,quesodia11,quesomes11,quesosem11,manteqdia11,manteqmes11,manteqsem11);
				enaho02Service.insertarCalculos(miembro, "2600", codigo, 1, 12, lechedia12, lechemes12, lechesem12,quesodia12,quesomes12,quesosem12,manteqdia12,manteqmes12,manteqsem12);
					
				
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
				    inlechesem.setSoloLectura(true);
				    cambioAuto1=true;
				    inlechemes.setValor(""+lechemes);											
				} 
				else {
					cambioAuto1=false;
					if(!inlechedia.getPregunta().isSoloLectura())
					{
					inlechemes.setSoloLectura(false);
					inlechesem.setSoloLectura(false);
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
				    inlechesem2.setSoloLectura(true);
				    cambioAuto2=true;
					inlechemes2.setValor(""+lechemes2);	
				} 
				else {
					cambioAuto2=false;
					if(!inlechedia2.getPregunta().isSoloLectura())
					{					
					inlechesem2.setSoloLectura(false);
					inlechemes2.setSoloLectura(false);
					inlechemes2.setValor("");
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
				    inlechesem3.setSoloLectura(true);
				    cambioAuto3=true;
					inlechemes3.setValor(""+lechemes3);	
				} 
				else {
					cambioAuto3=false;
					if(!inlechedia3.getPregunta().isSoloLectura())
					{
					inlechesem3.setSoloLectura(false);
					inlechemes3.setSoloLectura(false);	
					inlechemes3.setValor("");
					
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
				    inlechesem4.setSoloLectura(true);
				    cambioAuto4=true;
					inlechemes4.setValor(""+lechemes4);	
				} 
				else {
					cambioAuto4=false;
					if(!inlechedia4.getPregunta().isSoloLectura())
					{
					inlechemes4.setSoloLectura(false);
					inlechesem4.setSoloLectura(false);
					inlechemes4.setValor("");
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
				    inlechesem5.setSoloLectura(true);
				    cambioAuto5=true;
				    inlechemes5.setValor(""+lechemes5);	
				} 
				else {
					cambioAuto5=false;
					if(!inlechedia5.getPregunta().isSoloLectura())
					{					
					inlechemes5.setSoloLectura(false);
					inlechesem5.setSoloLectura(false);
					inlechemes5.setValor("");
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
				    inlechesem6.setSoloLectura(true);
				    cambioAuto6=true;
				    inlechemes6.setValor(""+lechemes6);	
				} 
				else {
					cambioAuto6=false;
					if(!inlechedia6.getPregunta().isSoloLectura())
					{
					inlechemes6.setSoloLectura(false);
					inlechesem6.setSoloLectura(false);
					inlechemes6.setValor("");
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
				    inlechesem7.setSoloLectura(true);
				    cambioAuto7=true;
				    inlechemes7.setValor(""+lechemes7);	
				} 
				else {
					cambioAuto7=false;
					if(!inlechedia7.getPregunta().isSoloLectura())
					{
					inlechemes7.setSoloLectura(false);
					inlechesem7.setSoloLectura(false);
					inlechemes7.setValor("");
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
				    inlechesem8.setSoloLectura(true);
				    cambioAuto8=true;
				    inlechemes8.setValor(""+lechemes8);	
				} 
				else {
					cambioAuto8=false;
					if(!inlechedia8.getPregunta().isSoloLectura())
					{
					inlechemes8.setSoloLectura(false);
					inlechesem8.setSoloLectura(false);
					inlechemes8.setValor("");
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
				    inlechesem9.setSoloLectura(true);
				    cambioAuto9=true;
				    inlechemes9.setValor(""+lechemes9);	
				} 
				else {
					cambioAuto9=false;
					if(!inlechedia9.getPregunta().isSoloLectura())
					{
					inlechemes9.setSoloLectura(false);
					inlechesem9.setSoloLectura(false);
					inlechemes9.setValor("");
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
				    inlechesem10.setSoloLectura(true);
				    cambioAuto10=true;
				    inlechemes10.setValor(""+lechemes10);	
				} 
				else {
					cambioAuto10=false;
					if(!inlechedia10.getPregunta().isSoloLectura())
					{
					inlechemes10.setSoloLectura(false);
					inlechesem10.setSoloLectura(false);
					inlechemes10.setValor("");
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
				    inlechesem11.setSoloLectura(true);
				    cambioAuto11=true;
				    inlechemes11.setValor(""+lechemes11);	
				} 
				else {
					cambioAuto11=false;
					if(!inlechedia11.getPregunta().isSoloLectura())
					{
					inlechemes11.setSoloLectura(false);
					inlechesem11.setSoloLectura(false);
					inlechemes11.setValor("");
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
				    inlechesem12.setSoloLectura(true);
				    cambioAuto12=true;
				    inlechemes12.setValor(""+lechemes12);	
				} 
				else {
					cambioAuto12=false;
					if(!inlechedia12.getPregunta().isSoloLectura())
					{
					inlechemes12.setSoloLectura(false);
					inlechesem12.setSoloLectura(false);
					inlechemes12.setValor("");
					}
				}
			}			
		};

		OnCambioValor1Listener listener01q = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesomes =0;
				
				if(inquesodia.getValor()!=null && !inquesodia.getValor().isEmpty() && !inquesodia.getValor().equals("."))  {
					quesomes = Double.parseDouble(inquesodia.getValor()) * 30;
				    inquesomes.setSoloLectura(true);
				    inquesosem.setSoloLectura(true);
				    cambioAuto1q=true;
				    inquesomes.setValor(""+quesomes);											
				} 
				else {
					cambioAuto1q=false;
					if(!inquesodia.getPregunta().isSoloLectura())
					{
					inquesomes.setSoloLectura(false);
					inquesosem.setSoloLectura(false);
					inquesomes.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener02q = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesomes2 =0;
				
				if(inquesodia2.getValor()!=null && !inquesodia2.getValor().isEmpty() && !inquesodia2.getValor().equals("."))  {
					quesomes2 = Double.parseDouble(inquesodia2.getValor()) * 30;
				    inquesomes2.setSoloLectura(true);
				    inquesosem2.setSoloLectura(true);
				    cambioAuto2q=true;
				    inquesomes2.setValor(""+quesomes2);											
				} 
				else {
					cambioAuto2q=false;
					if(!inquesodia2.getPregunta().isSoloLectura())
					{
					inquesomes2.setSoloLectura(false);
					inquesosem2.setSoloLectura(false);
					inquesomes2.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener03q = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesomes3 =0;
				
				if(inquesodia3.getValor()!=null && !inquesodia3.getValor().isEmpty() && !inquesodia3.getValor().equals("."))  {
					quesomes3 = Double.parseDouble(inquesodia3.getValor()) * 30;
				    inquesomes3.setSoloLectura(true);
				    inquesosem3.setSoloLectura(true);
				    cambioAuto3q=true;
				    inquesomes3.setValor(""+quesomes3);											
				} 
				else {
					cambioAuto3q=false;
					if(!inquesodia3.getPregunta().isSoloLectura())
					{
					inquesomes3.setSoloLectura(false);
					inquesosem3.setSoloLectura(false);
					inquesomes3.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener04q = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesomes4 =0;
				
				if(inquesodia4.getValor()!=null && !inquesodia4.getValor().isEmpty() && !inquesodia4.getValor().equals("."))  {
					quesomes4 = Double.parseDouble(inquesodia4.getValor()) * 30;
				    inquesomes4.setSoloLectura(true);
				    inquesosem4.setSoloLectura(true);
				    cambioAuto4q=true;
				    inquesomes4.setValor(""+quesomes4);											
				} 
				else {
					cambioAuto4q=false;
					if(!inquesodia4.getPregunta().isSoloLectura())
					{
					inquesomes4.setSoloLectura(false);
					inquesosem4.setSoloLectura(false);
					inquesomes4.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener05q = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesomes5 =0;
				
				if(inquesodia5.getValor()!=null && !inquesodia5.getValor().isEmpty() && !inquesodia5.getValor().equals("."))  {
					quesomes5 = Double.parseDouble(inquesodia5.getValor()) * 30;
				    inquesomes5.setSoloLectura(true);
				    inquesosem5.setSoloLectura(true);
				    cambioAuto5q=true;
				    inquesomes5.setValor(""+quesomes5);											
				} 
				else {
					cambioAuto5q=false;
					if(!inquesodia5.getPregunta().isSoloLectura())
					{
					inquesomes5.setSoloLectura(false);
					inquesosem5.setSoloLectura(false);
					inquesomes5.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener06q = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesomes6 =0;
				
				if(inquesodia6.getValor()!=null && !inquesodia6.getValor().isEmpty() && !inquesodia6.getValor().equals("."))  {
					quesomes6 = Double.parseDouble(inquesodia6.getValor()) * 30;
				    inquesomes6.setSoloLectura(true);
				    inquesosem6.setSoloLectura(true);
				    cambioAuto6q=true;
				    inquesomes6.setValor(""+quesomes6);											
				} 
				else {
					cambioAuto6q=false;
					if(!inquesodia6.getPregunta().isSoloLectura())
					{
					inquesomes6.setSoloLectura(false);
					inquesosem6.setSoloLectura(false);
					inquesomes6.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener07q = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesomes7 =0;
				
				if(inquesodia7.getValor()!=null && !inquesodia7.getValor().isEmpty() && !inquesodia7.getValor().equals("."))  {
					quesomes7 = Double.parseDouble(inquesodia7.getValor()) * 30;
				    inquesomes7.setSoloLectura(true);
				    inquesosem7.setSoloLectura(true);
				    cambioAuto7q=true;
				    inquesomes7.setValor(""+quesomes7);											
				} 
				else {
					cambioAuto7q=false;
					if(!inquesodia7.getPregunta().isSoloLectura())
					{
					inquesomes7.setSoloLectura(false);
					inquesosem7.setSoloLectura(false);
					inquesomes7.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener08q = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesomes8 =0;
				
				if(inquesodia8.getValor()!=null && !inquesodia8.getValor().isEmpty() && !inquesodia8.getValor().equals("."))  {
					quesomes8 = Double.parseDouble(inquesodia8.getValor()) * 30;
				    inquesomes8.setSoloLectura(true);
				    inquesosem8.setSoloLectura(true);
				    cambioAuto8q=true;
				    inquesomes8.setValor(""+quesomes8);											
				} 
				else {
					cambioAuto8q=false;
					if(!inquesodia8.getPregunta().isSoloLectura())
					{
					inquesomes8.setSoloLectura(false);
					inquesosem8.setSoloLectura(false);
					inquesomes8.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener09q = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesomes9 =0;
				
				if(inquesodia9.getValor()!=null && !inquesodia9.getValor().isEmpty() && !inquesodia9.getValor().equals("."))  {
					quesomes9 = Double.parseDouble(inquesodia9.getValor()) * 30;
				    inquesomes9.setSoloLectura(true);
				    inquesosem9.setSoloLectura(true);
				    cambioAuto9q=true;
				    inquesomes9.setValor(""+quesomes9);											
				} 
				else {
					cambioAuto9q=false;
					if(!inquesodia9.getPregunta().isSoloLectura())
					{
					inquesomes9.setSoloLectura(false);
					inquesosem9.setSoloLectura(false);
					inquesomes9.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener010q = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesomes10 =0;
				
				if(inquesodia10.getValor()!=null && !inquesodia10.getValor().isEmpty() && !inquesodia10.getValor().equals("."))  {
					quesomes10 = Double.parseDouble(inquesodia10.getValor()) * 30;
				    inquesomes10.setSoloLectura(true);
				    inquesosem10.setSoloLectura(true);
				    cambioAuto10q=true;
				    inquesomes10.setValor(""+quesomes10);											
				} 
				else {
					cambioAuto10q=false;
					if(!inquesodia10.getPregunta().isSoloLectura())
					{
					inquesomes10.setSoloLectura(false);
					inquesosem10.setSoloLectura(false);
					inquesomes10.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener011q = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesomes11 =0;
				
				if(inquesodia11.getValor()!=null && !inquesodia11.getValor().isEmpty() && !inquesodia11.getValor().equals("."))  {
					quesomes11 = Double.parseDouble(inquesodia11.getValor()) * 30;
				    inquesomes11.setSoloLectura(true);
				    inquesosem11.setSoloLectura(true);
				    cambioAuto11q=true;
				    inquesomes11.setValor(""+quesomes11);											
				} 
				else {
					cambioAuto11q=false;
					if(!inquesodia11.getPregunta().isSoloLectura())
					{
					inquesomes11.setSoloLectura(false);
					inquesosem11.setSoloLectura(false);
					inquesomes11.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener012q = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesomes12 =0;
				
				if(inquesodia12.getValor()!=null && !inquesodia12.getValor().isEmpty() && !inquesodia12.getValor().equals("."))  {
					quesomes12 = Double.parseDouble(inquesodia12.getValor()) * 30;
				    inquesomes12.setSoloLectura(true);
				    inquesosem12.setSoloLectura(true);
				    cambioAuto12q=true;
				    inquesomes12.setValor(""+quesomes12);											
				} 
				else {
					cambioAuto12q=false;
					if(!inquesodia12.getPregunta().isSoloLectura())
					{
					inquesomes12.setSoloLectura(false);
					inquesosem12.setSoloLectura(false);
					inquesomes12.setValor("");					
					}
				}
			}			
		};
		
		
		OnCambioValor1Listener listener01m = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqmes =0;
				
				if(inmanteqdia.getValor()!=null && !inmanteqdia.getValor().isEmpty() && !inmanteqdia.getValor().equals("."))  {
					manteqmes = Double.parseDouble(inmanteqdia.getValor()) * 30;
				    inmanteqmes.setSoloLectura(true);
				    inmanteqsem.setSoloLectura(true);
				    cambioAuto1m=true;
				    inmanteqmes.setValor(""+manteqmes);											
				} 
				else {
					cambioAuto1m=false;
					if(!inmanteqdia.getPregunta().isSoloLectura())
					{
					inmanteqmes.setSoloLectura(false);
					inmanteqsem.setSoloLectura(false);
					inmanteqmes.setValor("");					
					}
				}
			}			
		};
		
		
		OnCambioValor1Listener listener02m = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqmes2 =0;
				
				if(inmanteqdia2.getValor()!=null && !inmanteqdia2.getValor().isEmpty() && !inmanteqdia2.getValor().equals("."))  {
					manteqmes2 = Double.parseDouble(inmanteqdia2.getValor()) * 30;
				    inmanteqmes2.setSoloLectura(true);
				    inmanteqsem2.setSoloLectura(true);
				    cambioAuto2m=true;
				    inmanteqmes2.setValor(""+manteqmes2);											
				} 
				else {
					cambioAuto2m=false;
					if(!inmanteqdia2.getPregunta().isSoloLectura())
					{
					inmanteqmes2.setSoloLectura(false);
					inmanteqsem2.setSoloLectura(false);
					inmanteqmes2.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener03m = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqmes3 =0;
				
				if(inmanteqdia3.getValor()!=null && !inmanteqdia3.getValor().isEmpty() && !inmanteqdia3.getValor().equals("."))  {
					manteqmes3 = Double.parseDouble(inmanteqdia3.getValor()) * 30;
				    inmanteqmes3.setSoloLectura(true);
				    inmanteqsem3.setSoloLectura(true);
				    cambioAuto3m=true;
				    inmanteqmes3.setValor(""+manteqmes3);											
				} 
				else {
					cambioAuto3m=false;
					if(!inmanteqdia3.getPregunta().isSoloLectura())
					{
					inmanteqmes3.setSoloLectura(false);
					inmanteqsem3.setSoloLectura(false);
					inmanteqmes3.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener04m = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqmes4 =0;
				
				if(inmanteqdia4.getValor()!=null && !inmanteqdia4.getValor().isEmpty() && !inmanteqdia4.getValor().equals("."))  {
					manteqmes4 = Double.parseDouble(inmanteqdia4.getValor()) * 30;
				    inmanteqmes4.setSoloLectura(true);
				    inmanteqsem4.setSoloLectura(true);
				    cambioAuto4m=true;
				    inmanteqmes4.setValor(""+manteqmes4);											
				} 
				else {
					cambioAuto4m=false;
					if(!inmanteqdia4.getPregunta().isSoloLectura())
					{
					inmanteqmes4.setSoloLectura(false);
					inmanteqsem4.setSoloLectura(false);
					inmanteqmes4.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener05m = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqmes5 =0;
				
				if(inmanteqdia5.getValor()!=null && !inmanteqdia5.getValor().isEmpty() && !inmanteqdia5.getValor().equals("."))  {
					manteqmes5 = Double.parseDouble(inmanteqdia5.getValor()) * 30;
				    inmanteqmes5.setSoloLectura(true);
				    inmanteqsem5.setSoloLectura(true);
				    cambioAuto5m=true;
				    inmanteqmes5.setValor(""+manteqmes5);											
				} 
				else {
					cambioAuto5m=false;
					if(!inmanteqdia5.getPregunta().isSoloLectura())
					{
					inmanteqmes5.setSoloLectura(false);
					inmanteqsem5.setSoloLectura(false);
					inmanteqmes5.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener06m = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqmes6 =0;
				
				if(inmanteqdia6.getValor()!=null && !inmanteqdia6.getValor().isEmpty() && !inmanteqdia6.getValor().equals("."))  {
					manteqmes6 = Double.parseDouble(inmanteqdia6.getValor()) * 30;
				    inmanteqmes6.setSoloLectura(true);
				    inmanteqsem6.setSoloLectura(true);
				    cambioAuto6m=true;
				    inmanteqmes6.setValor(""+manteqmes6);											
				} 
				else {
					cambioAuto6m=false;
					if(!inmanteqdia6.getPregunta().isSoloLectura())
					{
					inmanteqmes6.setSoloLectura(false);
					inmanteqsem6.setSoloLectura(false);
					inmanteqmes6.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener07m = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqmes7 =0;
				
				if(inmanteqdia7.getValor()!=null && !inmanteqdia7.getValor().isEmpty() && !inmanteqdia7.getValor().equals("."))  {
					manteqmes7 = Double.parseDouble(inmanteqdia7.getValor()) * 30;
				    inmanteqmes7.setSoloLectura(true);
				    inmanteqsem7.setSoloLectura(true);
				    cambioAuto7m=true;
				    inmanteqmes7.setValor(""+manteqmes7);											
				} 
				else {
					cambioAuto7m=false;
					if(!inmanteqdia7.getPregunta().isSoloLectura())
					{
					inmanteqmes7.setSoloLectura(false);
					inmanteqsem7.setSoloLectura(false);
					inmanteqmes7.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener08m = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqmes8 =0;
				
				if(inmanteqdia8.getValor()!=null && !inmanteqdia8.getValor().isEmpty() && !inmanteqdia8.getValor().equals("."))  {
					manteqmes8 = Double.parseDouble(inmanteqdia8.getValor()) * 30;
				    inmanteqmes8.setSoloLectura(true);
				    inmanteqsem8.setSoloLectura(true);
				    cambioAuto8m=true;
				    inmanteqmes8.setValor(""+manteqmes8);											
				} 
				else {
					cambioAuto8m=false;
					if(!inmanteqdia8.getPregunta().isSoloLectura())
					{
					inmanteqmes8.setSoloLectura(false);
					inmanteqsem8.setSoloLectura(false);
					inmanteqmes8.setValor("");					
					}
				}
			}			
		};
				
		OnCambioValor1Listener listener09m = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqmes9 =0;
				
				if(inmanteqdia9.getValor()!=null && !inmanteqdia9.getValor().isEmpty() && !inmanteqdia9.getValor().equals("."))  {
					manteqmes9 = Double.parseDouble(inmanteqdia9.getValor()) * 30;
				    inmanteqmes9.setSoloLectura(true);
				    inmanteqsem9.setSoloLectura(true);
				    cambioAuto9m=true;
				    inmanteqmes9.setValor(""+manteqmes9);											
				} 
				else {
					cambioAuto9m=false;
					if(!inmanteqdia9.getPregunta().isSoloLectura())
					{
					inmanteqmes9.setSoloLectura(false);
					inmanteqsem9.setSoloLectura(false);
					inmanteqmes9.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener010m = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqmes10 =0;
				
				if(inmanteqdia10.getValor()!=null && !inmanteqdia10.getValor().isEmpty() && !inmanteqdia10.getValor().equals("."))  {
					manteqmes10 = Double.parseDouble(inmanteqdia10.getValor()) * 30;
				    inmanteqmes10.setSoloLectura(true);
				    inmanteqsem10.setSoloLectura(true);
				    cambioAuto10m=true;
				    inmanteqmes10.setValor(""+manteqmes10);											
				} 
				else {
					cambioAuto10m=false;
					if(!inmanteqdia10.getPregunta().isSoloLectura())
					{
					inmanteqmes10.setSoloLectura(false);
					inmanteqsem10.setSoloLectura(false);
					inmanteqmes10.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener011m = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqmes11 =0;
				
				if(inmanteqdia11.getValor()!=null && !inmanteqdia11.getValor().isEmpty() && !inmanteqdia11.getValor().equals("."))  {
					manteqmes11 = Double.parseDouble(inmanteqdia11.getValor()) * 30;
				    inmanteqmes11.setSoloLectura(true);
				    inmanteqsem11.setSoloLectura(true);
				    cambioAuto11m=true;
				    inmanteqmes11.setValor(""+manteqmes11);											
				} 
				else {
					cambioAuto11m=false;
					if(!inmanteqdia11.getPregunta().isSoloLectura())
					{
					inmanteqmes11.setSoloLectura(false);
					inmanteqsem11.setSoloLectura(false);
					inmanteqmes11.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener012m = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqmes12 =0;
				
				if(inmanteqdia12.getValor()!=null && !inmanteqdia12.getValor().isEmpty() && !inmanteqdia12.getValor().equals("."))  {
					manteqmes12 = Double.parseDouble(inmanteqdia12.getValor()) * 30;
				    inmanteqmes12.setSoloLectura(true);
				    inmanteqsem12.setSoloLectura(true);
				    cambioAuto12m=true;
				    inmanteqmes12.setValor(""+manteqmes12);											
				} 
				else {
					cambioAuto12m=false;
					if(!inmanteqdia12.getPregunta().isSoloLectura())
					{
					inmanteqmes12.setSoloLectura(false);
					inmanteqsem12.setSoloLectura(false);
					inmanteqmes12.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener01a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila=0.0;
				double lechemes =0, quesomes=0, manteqmes=0;
				
				
				if(inlechemes.getValor()!=null && !inlechemes.getValor().isEmpty() && !inlechemes.getValor().equals(".")) {
				    lechemes = Double.parseDouble(inlechemes.getValor());	
				    if(!cambioAuto1) {
				    inlechedia.setSoloLectura(true);
				    inlechesem.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inlechemes.getPregunta().isSoloLectura())
					{
					inlechedia.setSoloLectura(false);
					inlechesem.setSoloLectura(false);
					//inlechedia.setValor("");
					}
				} 
				
				if(inquesomes.getValor()!=null && !inquesomes.getValor().isEmpty()  && !inquesomes.getValor().equals(".")) {
				    quesomes = Double.parseDouble(inquesomes.getValor());
				} 
				
				if(inmanteqmes.getValor()!=null && !inmanteqmes.getValor().isEmpty() && !inmanteqmes.getValor().equals(".")) {
				    manteqmes = Double.parseDouble(inmanteqmes.getValor());		
				} 
				
				fila= lechemes;
				
				if(productoqueso!=null) { 
					fila= fila - quesomes;
				}
				
				if(productomanteq!=null) {
					fila= fila - manteqmes;					
				}
				
				intotalmesfila.setValor(""+fila);
			}			
		};
		
		OnCambioValor1Listener listener02a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila2=0.0;
				double lechemes2 =0, quesomes2=0, manteqmes2=0;
				if(inlechemes2.getValor()!=null && !inlechemes2.getValor().isEmpty() && !inlechemes2.getValor().equals(".")) {
				    lechemes2 = Double.parseDouble(inlechemes2.getValor());	
				    if(!cambioAuto2) {
				    inlechedia2.setSoloLectura(true);
				    inlechesem2.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes2.getPregunta().isSoloLectura())
					{
					//inlechedia2.setValor("");
					inlechedia2.setSoloLectura(false);
					inlechesem2.setSoloLectura(false);
					}
				}  
				
				if(inquesomes2.getValor()!=null && !inquesomes2.getValor().isEmpty()  && !inquesomes2.getValor().equals(".")) {
				    quesomes2 = Double.parseDouble(inquesomes2.getValor());
				} 
				
				if(inmanteqmes2.getValor()!=null && !inmanteqmes2.getValor().isEmpty() && !inmanteqmes2.getValor().equals(".")) {
				    manteqmes2 = Double.parseDouble(inmanteqmes2.getValor());		
				} 
				
				
				fila2= lechemes2;
				
				if(productoqueso!=null) { 
					fila2= fila2 - quesomes2;
				}
				
				if(productomanteq!=null) {
					fila2= fila2 - manteqmes2;					
				}
			
				intotalmesfila2.setValor(""+fila2);
							
				
			}			
		};
		
		OnCambioValor1Listener listener03a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila3=0.0;
				double lechemes3 =0, quesomes3=0, manteqmes3=0;
				if(inlechemes3.getValor()!=null && !inlechemes3.getValor().isEmpty() && !inlechemes3.getValor().equals(".")) {
				    lechemes3 = Double.parseDouble(inlechemes3.getValor());	
				    if(!cambioAuto3) {
				    inlechedia3.setSoloLectura(true);
				    inlechesem3.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes3.getPregunta().isSoloLectura())
					{
					//inlechedia3.setValor("");
					inlechedia3.setSoloLectura(false);
					inlechesem3.setSoloLectura(false);
					}
				}  


				if(inquesomes3.getValor()!=null && !inquesomes3.getValor().isEmpty()  && !inquesomes3.getValor().equals(".")) {
				    quesomes3 = Double.parseDouble(inquesomes3.getValor());
				} 
				
				if(inmanteqmes3.getValor()!=null && !inmanteqmes3.getValor().isEmpty() && !inmanteqmes3.getValor().equals(".")) {
				    manteqmes3 = Double.parseDouble(inmanteqmes3.getValor());		
				} 
				
				fila3= lechemes3;
				
				if(productoqueso!=null) { 
					fila3= fila3 - quesomes3;
				}
				
				if(productomanteq!=null) {
					fila3= fila3 - manteqmes3;					
				}
				intotalmesfila3.setValor(""+fila3);
			}			
		};
		
		OnCambioValor1Listener listener04a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila4=0.0;
				double lechemes4 =0, quesomes4=0, manteqmes4=0;
				if(inlechemes4.getValor()!=null && !inlechemes4.getValor().isEmpty() && !inlechemes4.getValor().equals(".")) {
				    lechemes4 = Double.parseDouble(inlechemes4.getValor());	
				    if(!cambioAuto4) {
				    inlechedia4.setSoloLectura(true);
				    inlechesem4.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes4.getPregunta().isSoloLectura())
					{
					//inlechedia4.setValor("");
					inlechedia4.setSoloLectura(false);
					inlechesem4.setSoloLectura(false);
					}
				}  

				if(inquesomes4.getValor()!=null && !inquesomes4.getValor().isEmpty()  && !inquesomes4.getValor().equals(".")) {
				    quesomes4 = Double.parseDouble(inquesomes4.getValor());
				} 
				
				if(inmanteqmes4.getValor()!=null && !inmanteqmes4.getValor().isEmpty() && !inmanteqmes4.getValor().equals(".")) {
				    manteqmes4 = Double.parseDouble(inmanteqmes4.getValor());		
				} 
				
				fila4= lechemes4;
				
				if(productoqueso!=null) { 
					fila4= fila4 - quesomes4;
				}
				
				if(productomanteq!=null) {
					fila4= fila4 - manteqmes4;					
				}
				intotalmesfila4.setValor(""+fila4);
			}			
		};
		
		OnCambioValor1Listener listener05a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila5=0.0;
				double lechemes5 =0, quesomes5=0, manteqmes5=0;
				if(inlechemes5.getValor()!=null && !inlechemes5.getValor().isEmpty() && !inlechemes5.getValor().equals(".")) {
				    lechemes5 = Double.parseDouble(inlechemes5.getValor());	
				    if(!cambioAuto5) {
				    inlechedia5.setSoloLectura(true);
				    inlechesem5.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes5.getPregunta().isSoloLectura())
					{
					//inlechedia5.setValor("");
					inlechedia5.setSoloLectura(false);
					inlechesem5.setSoloLectura(false);
					}
				}  

				if(inquesomes5.getValor()!=null && !inquesomes5.getValor().isEmpty()  && !inquesomes5.getValor().equals(".")) {
				    quesomes5 = Double.parseDouble(inquesomes5.getValor());
				} 
				
				if(inmanteqmes5.getValor()!=null && !inmanteqmes5.getValor().isEmpty() && !inmanteqmes5.getValor().equals(".")) {
				    manteqmes5 = Double.parseDouble(inmanteqmes5.getValor());		
				} 
				
				fila5= lechemes5;
				
				if(productoqueso!=null) { 
					fila5= fila5 - quesomes5;
				}
				
				if(productomanteq!=null) {
					fila5= fila5 - manteqmes5;					
				}
				intotalmesfila5.setValor(""+fila5);
			}			
		};
		
		OnCambioValor1Listener listener06a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila6=0.0;
				double lechemes6 =0, quesomes6=0, manteqmes6=0;
				if(inlechemes6.getValor()!=null && !inlechemes6.getValor().isEmpty() && !inlechemes6.getValor().equals(".")) {
				    lechemes6 = Double.parseDouble(inlechemes6.getValor());	
				    if(!cambioAuto6) {
				    inlechedia6.setSoloLectura(true);
				    inlechesem6.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes6.getPregunta().isSoloLectura())
					{
					//inlechedia6.setValor("");
					inlechedia6.setSoloLectura(false);
					inlechesem6.setSoloLectura(false);
					}
				}  

				if(inquesomes6.getValor()!=null && !inquesomes6.getValor().isEmpty()  && !inquesomes6.getValor().equals(".")) {
				    quesomes6 = Double.parseDouble(inquesomes6.getValor());
				} 
				
				if(inmanteqmes6.getValor()!=null && !inmanteqmes6.getValor().isEmpty() && !inmanteqmes6.getValor().equals(".")) {
				    manteqmes6 = Double.parseDouble(inmanteqmes6.getValor());		
				} 
				
				fila6= lechemes6;
				
				if(productoqueso!=null) { 
					fila6= fila6 - quesomes6;
				}
				
				if(productomanteq!=null) {
					fila6= fila6 - manteqmes6;					
				}
				intotalmesfila6.setValor(""+fila6);
			}			
		};
		
		OnCambioValor1Listener listener07a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila7=0.0;
				double lechemes7 =0, quesomes7=0, manteqmes7=0;
				if(inlechemes7.getValor()!=null && !inlechemes7.getValor().isEmpty() && !inlechemes7.getValor().equals(".")) {
				    lechemes7 = Double.parseDouble(inlechemes7.getValor());	
				    if(!cambioAuto7) {
				    inlechedia7.setSoloLectura(true);
				    inlechesem7.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes7.getPregunta().isSoloLectura())
					{
					//inlechedia7.setValor("");
					inlechedia7.setSoloLectura(false);
					inlechesem7.setSoloLectura(false);
					}
				}  

				if(inquesomes7.getValor()!=null && !inquesomes7.getValor().isEmpty()  && !inquesomes7.getValor().equals(".")) {
				    quesomes7 = Double.parseDouble(inquesomes7.getValor());
				} 
				
				if(inmanteqmes7.getValor()!=null && !inmanteqmes7.getValor().isEmpty() && !inmanteqmes7.getValor().equals(".")) {
				    manteqmes7 = Double.parseDouble(inmanteqmes7.getValor());		
				} 
				
				fila7= lechemes7;
				
				if(productoqueso!=null) { 
					fila7= fila7 - quesomes7;
				}
				
				if(productomanteq!=null) {
					fila7= fila7 - manteqmes7;					
				}
				intotalmesfila7.setValor(""+fila7);
			}			
		};
		
		OnCambioValor1Listener listener08a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila8=0.0;
				double lechemes8 =0, quesomes8=0, manteqmes8=0;
				if(inlechemes8.getValor()!=null && !inlechemes8.getValor().isEmpty() && !inlechemes8.getValor().equals(".")) {
				    lechemes8 = Double.parseDouble(inlechemes8.getValor());	
				    if(!cambioAuto8) {
				    inlechedia8.setSoloLectura(true);
				    inlechesem8.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes8.getPregunta().isSoloLectura())
					{
					//inlechedia8.setValor("");
					inlechedia8.setSoloLectura(false);
					inlechesem8.setSoloLectura(false);
					}
				}  

				if(inquesomes8.getValor()!=null && !inquesomes8.getValor().isEmpty()  && !inquesomes8.getValor().equals(".")) {
				    quesomes8 = Double.parseDouble(inquesomes8.getValor());
				} 
				
				if(inmanteqmes8.getValor()!=null && !inmanteqmes8.getValor().isEmpty() && !inmanteqmes8.getValor().equals(".")) {
				    manteqmes8 = Double.parseDouble(inmanteqmes8.getValor());		
				} 
				
				fila8= lechemes8;
				
				if(productoqueso!=null) { 
					fila8= fila8 - quesomes8;
				}
				
				if(productomanteq!=null) {
					fila8= fila8 - manteqmes8;					
				}
				intotalmesfila8.setValor(""+fila8);
			}			
		};
		
		OnCambioValor1Listener listener09a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila9=0.0;
				double lechemes9 =0, quesomes9=0, manteqmes9=0;
				if(inlechemes9.getValor()!=null && !inlechemes9.getValor().isEmpty() && !inlechemes9.getValor().equals(".")) {
				    lechemes9 = Double.parseDouble(inlechemes9.getValor());	
				    if(!cambioAuto9) {
				    inlechedia9.setSoloLectura(true);
				    inlechesem9.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes9.getPregunta().isSoloLectura())
					{
					//inlechedia9.setValor("");
					inlechedia9.setSoloLectura(false);
					inlechesem9.setSoloLectura(false);
					}
				}  

				if(inquesomes9.getValor()!=null && !inquesomes9.getValor().isEmpty()  && !inquesomes9.getValor().equals(".")) {
				    quesomes9 = Double.parseDouble(inquesomes9.getValor());
				} 
				
				if(inmanteqmes9.getValor()!=null && !inmanteqmes9.getValor().isEmpty() && !inmanteqmes9.getValor().equals(".")) {
				    manteqmes9 = Double.parseDouble(inmanteqmes9.getValor());		
				} 
				
				fila9= lechemes9;
				
				if(productoqueso!=null) { 
					fila9= fila9 - quesomes9;
				}
				
				if(productomanteq!=null) {
					fila9= fila9 - manteqmes9;					
				}
				intotalmesfila9.setValor(""+fila9);
			}			
		};
		
		
		OnCambioValor1Listener listener010a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila10=0.0;
				double lechemes10 =0, quesomes10=0, manteqmes10=0;
				if(inlechemes10.getValor()!=null && !inlechemes10.getValor().isEmpty() && !inlechemes10.getValor().equals(".")) {
				    lechemes10 = Double.parseDouble(inlechemes10.getValor());	
				    if(!cambioAuto10) {
				    inlechedia10.setSoloLectura(true);
				    inlechesem10.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes10.getPregunta().isSoloLectura())
					{
					//inlechedia10.setValor("");
					inlechedia10.setSoloLectura(false);
					inlechesem10.setSoloLectura(false);
					}
				}  

				if(inquesomes10.getValor()!=null && !inquesomes10.getValor().isEmpty()  && !inquesomes10.getValor().equals(".")) {
				    quesomes10 = Double.parseDouble(inquesomes10.getValor());
				} 
				
				if(inmanteqmes10.getValor()!=null && !inmanteqmes10.getValor().isEmpty() && !inmanteqmes10.getValor().equals(".")) {
				    manteqmes10 = Double.parseDouble(inmanteqmes10.getValor());		
				} 
				
				fila10= lechemes10;
				
				if(productoqueso!=null) { 
					fila10= fila10 - quesomes10;
				}
				
				if(productomanteq!=null) {
					fila10= fila10 - manteqmes10;					
				}
				intotalmesfila10.setValor(""+fila10);
			}			
		};
		
		OnCambioValor1Listener listener011a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila11=0.0;
				double lechemes11 =0, quesomes11=0, manteqmes11=0;
				if(inlechemes11.getValor()!=null && !inlechemes11.getValor().isEmpty() && !inlechemes11.getValor().equals(".")) {
				    lechemes11 = Double.parseDouble(inlechemes11.getValor());	
				    if(!cambioAuto11) {
				    inlechedia11.setSoloLectura(true);
				    inlechesem11.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes11.getPregunta().isSoloLectura())
					{
					//inlechedia11.setValor("");
					inlechedia11.setSoloLectura(false);
					inlechesem11.setSoloLectura(false);
					}
				}  

				if(inquesomes11.getValor()!=null && !inquesomes11.getValor().isEmpty()  && !inquesomes11.getValor().equals(".")) {
				    quesomes11 = Double.parseDouble(inquesomes11.getValor());
				} 
				
				if(inmanteqmes11.getValor()!=null && !inmanteqmes11.getValor().isEmpty() && !inmanteqmes11.getValor().equals(".")) {
				    manteqmes11 = Double.parseDouble(inmanteqmes11.getValor());		
				} 
				
				fila11= lechemes11;
				
				if(productoqueso!=null) { 
					fila11= fila11 - quesomes11;
				}
				
				if(productomanteq!=null) {
					fila11= fila11 - manteqmes11;					
				}
				intotalmesfila11.setValor(""+fila11);
			}			
		};
		
		OnCambioValor1Listener listener012a = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila12=0.0;
				double lechemes12 =0, quesomes12=0, manteqmes12=0;
				if(inlechemes12.getValor()!=null && !inlechemes12.getValor().isEmpty() && !inlechemes12.getValor().equals(".")) {
				    lechemes12 = Double.parseDouble(inlechemes12.getValor());	
				    if(!cambioAuto12) {
				    inlechedia12.setSoloLectura(true);
				    inlechesem12.setSoloLectura(true);
				    }
				} 
				else {
					if(!inlechemes12.getPregunta().isSoloLectura())
					{
					//inlechedia12.setValor("");
					inlechedia12.setSoloLectura(false);
					inlechesem12.setSoloLectura(false);
					}
				}  

				if(inquesomes12.getValor()!=null && !inquesomes12.getValor().isEmpty()  && !inquesomes12.getValor().equals(".")) {
				    quesomes12 = Double.parseDouble(inquesomes12.getValor());
				} 
				
				if(inmanteqmes12.getValor()!=null && !inmanteqmes12.getValor().isEmpty() && !inmanteqmes12.getValor().equals(".")) {
				    manteqmes12 = Double.parseDouble(inmanteqmes12.getValor());		
				} 
				
				fila12= lechemes12;
				
				if(productoqueso!=null) { 
					fila12= fila12 - quesomes12;
				}
				
				if(productomanteq!=null) {
					fila12= fila12 - manteqmes12;					
				}
				intotalmesfila12.setValor(""+fila12);
			}			
		};
		
		
		OnCambioValor1Listener listener01aq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila=0.0;
				double lechemes =0, quesomes=0, manteqmes=0;
				
				
				if(inquesomes.getValor()!=null && !inquesomes.getValor().isEmpty() && !inquesomes.getValor().equals(".")) {
				    quesomes = Double.parseDouble(inquesomes.getValor());	
				    if(!cambioAuto1q) {
				    inquesodia.setSoloLectura(true);
				    inquesosem.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inquesomes.getPregunta().isSoloLectura())
					{
					inquesodia.setSoloLectura(false);
					inquesosem.setSoloLectura(false);
					}
				} 
				
				if(inlechemes.getValor()!=null && !inlechemes.getValor().isEmpty()  && !inlechemes.getValor().equals(".")) {
				    lechemes = Double.parseDouble(inlechemes.getValor());	
				} 
				
				if(inmanteqmes.getValor()!=null && !inmanteqmes.getValor().isEmpty() && !inmanteqmes.getValor().equals(".")) {
				    manteqmes = Double.parseDouble(inmanteqmes.getValor());		
				} 
				
				fila= lechemes;
				
				if(productoqueso!=null) { 
					fila= fila - quesomes;
				}
				
				if(productomanteq!=null) {
					fila= fila - manteqmes;					
				}
				intotalmesfila.setValor(""+fila);
			}			
		};
		
		OnCambioValor1Listener listener02aq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila2=0.0;
				double lechemes2 =0, quesomes2=0, manteqmes2=0;
				
				
				if(inquesomes2.getValor()!=null && !inquesomes2.getValor().isEmpty() && !inquesomes2.getValor().equals(".")) {
				    quesomes2 = Double.parseDouble(inquesomes2.getValor());	
				    if(!cambioAuto2q) {
				    inquesodia2.setSoloLectura(true);
				    inquesosem2.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inquesomes2.getPregunta().isSoloLectura())
					{
					inquesodia2.setSoloLectura(false);
					inquesosem2.setSoloLectura(false);
					}
				} 
				
				if(inlechemes2.getValor()!=null && !inlechemes2.getValor().isEmpty()  && !inlechemes2.getValor().equals(".")) {
				    lechemes2 = Double.parseDouble(inlechemes2.getValor());	
				} 
				
				if(inmanteqmes2.getValor()!=null && !inmanteqmes2.getValor().isEmpty() && !inmanteqmes2.getValor().equals(".")) {
				    manteqmes2 = Double.parseDouble(inmanteqmes2.getValor());		
				} 
				
				fila2= lechemes2;
				
				if(productoqueso!=null) { 
					fila2= fila2 - quesomes2;
				}
				
				if(productomanteq!=null) {
					fila2= fila2 - manteqmes2;					
				}
				intotalmesfila2.setValor(""+fila2);
			}			
		};
		
		OnCambioValor1Listener listener03aq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila3=0.0;
				double lechemes3 =0, quesomes3=0, manteqmes3=0;
				
				
				if(inquesomes3.getValor()!=null && !inquesomes3.getValor().isEmpty() && !inquesomes3.getValor().equals(".")) {
				    quesomes3 = Double.parseDouble(inquesomes3.getValor());	
				    if(!cambioAuto3q) {
				    inquesodia3.setSoloLectura(true);
				    inquesosem3.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inquesomes3.getPregunta().isSoloLectura())
					{
					inquesodia3.setSoloLectura(false);
					inquesosem3.setSoloLectura(false);
					}
				} 
				
				if(inlechemes3.getValor()!=null && !inlechemes3.getValor().isEmpty()  && !inlechemes3.getValor().equals(".")) {
				    lechemes3 = Double.parseDouble(inlechemes3.getValor());	
				} 
				
				if(inmanteqmes3.getValor()!=null && !inmanteqmes3.getValor().isEmpty() && !inmanteqmes3.getValor().equals(".")) {
				    manteqmes3 = Double.parseDouble(inmanteqmes3.getValor());		
				} 
				
				fila3= lechemes3;
				
				if(productoqueso!=null) { 
					fila3= fila3 - quesomes3;
				}
				
				if(productomanteq!=null) {
					fila3= fila3 - manteqmes3;					
				}
				intotalmesfila3.setValor(""+fila3);
				
				
			}			
		};
		
		OnCambioValor1Listener listener04aq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila4=0.0;
				double lechemes4 =0, quesomes4=0, manteqmes4=0;
				
				
				if(inquesomes4.getValor()!=null && !inquesomes4.getValor().isEmpty() && !inquesomes4.getValor().equals(".")) {
				    quesomes4 = Double.parseDouble(inquesomes4.getValor());	
				    if(!cambioAuto4q) {
				    inquesodia4.setSoloLectura(true);
				    inquesosem4.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inquesomes4.getPregunta().isSoloLectura())
					{
					inquesodia4.setSoloLectura(false);
					inquesosem4.setSoloLectura(false);
					}
				} 
				
				if(inlechemes4.getValor()!=null && !inlechemes4.getValor().isEmpty()  && !inlechemes4.getValor().equals(".")) {
				    lechemes4 = Double.parseDouble(inlechemes4.getValor());	
				} 
				
				if(inmanteqmes4.getValor()!=null && !inmanteqmes4.getValor().isEmpty() && !inmanteqmes4.getValor().equals(".")) {
				    manteqmes4 = Double.parseDouble(inmanteqmes4.getValor());		
				} 
				
				fila4= lechemes4;
				
				if(productoqueso!=null) { 
					fila4= fila4 - quesomes4;
				}
				
				if(productomanteq!=null) {
					fila4= fila4 - manteqmes4;					
				}
				intotalmesfila4.setValor(""+fila4);
			}			
		};
		
		OnCambioValor1Listener listener05aq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila5=0.0;
				double lechemes5 =0, quesomes5=0, manteqmes5=0;
				
				
				if(inquesomes5.getValor()!=null && !inquesomes5.getValor().isEmpty() && !inquesomes5.getValor().equals(".")) {
				    quesomes5 = Double.parseDouble(inquesomes5.getValor());	
				    if(!cambioAuto5q) {
				    inquesodia5.setSoloLectura(true);
				    inquesosem5.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inquesomes5.getPregunta().isSoloLectura())
					{
					inquesodia5.setSoloLectura(false);
					inquesosem5.setSoloLectura(false);
					}
				} 
				
				if(inlechemes5.getValor()!=null && !inlechemes5.getValor().isEmpty()  && !inlechemes5.getValor().equals(".")) {
				    lechemes5 = Double.parseDouble(inlechemes5.getValor());	
				} 
				
				if(inmanteqmes5.getValor()!=null && !inmanteqmes5.getValor().isEmpty() && !inmanteqmes5.getValor().equals(".")) {
				    manteqmes5 = Double.parseDouble(inmanteqmes5.getValor());		
				} 
				
				fila5= lechemes5;
				
				if(productoqueso!=null) { 
					fila5= fila5 - quesomes5;
				}
				
				if(productomanteq!=null) {
					fila5= fila5 - manteqmes5;					
				}
				
				intotalmesfila5.setValor(""+fila5);
			}			
		};
		
		OnCambioValor1Listener listener06aq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila6=0.0;
				double lechemes6 =0, quesomes6=0, manteqmes6=0;
				
				
				if(inquesomes6.getValor()!=null && !inquesomes6.getValor().isEmpty() && !inquesomes6.getValor().equals(".")) {
				    quesomes6 = Double.parseDouble(inquesomes6.getValor());	
				    if(!cambioAuto6q) {
				    inquesodia6.setSoloLectura(true);
				    inquesosem6.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inquesomes6.getPregunta().isSoloLectura())
					{
					inquesodia6.setSoloLectura(false);
					inquesosem6.setSoloLectura(false);
					}
				} 
				
				if(inlechemes6.getValor()!=null && !inlechemes6.getValor().isEmpty()  && !inlechemes6.getValor().equals(".")) {
				    lechemes6 = Double.parseDouble(inlechemes6.getValor());	
				} 
				
				if(inmanteqmes6.getValor()!=null && !inmanteqmes6.getValor().isEmpty() && !inmanteqmes6.getValor().equals(".")) {
				    manteqmes6 = Double.parseDouble(inmanteqmes6.getValor());		
				} 
				
				fila6= lechemes6;
				
				if(productoqueso!=null) { 
					fila6= fila6 - quesomes6;
				}
				
				if(productomanteq!=null) {
					fila6= fila6 - manteqmes6;					
				}
				intotalmesfila6.setValor(""+fila6);
			}			
		};
		
		OnCambioValor1Listener listener07aq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila7=0.0;
				double lechemes7 =0, quesomes7=0, manteqmes7=0;
				
				
				if(inquesomes7.getValor()!=null && !inquesomes7.getValor().isEmpty() && !inquesomes7.getValor().equals(".")) {
				    quesomes7 = Double.parseDouble(inquesomes7.getValor());	
				    if(!cambioAuto7q) {
				    inquesodia7.setSoloLectura(true);
				    inquesosem7.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inquesomes7.getPregunta().isSoloLectura())
					{
					inquesodia7.setSoloLectura(false);
					inquesosem7.setSoloLectura(false);
					}
				} 
				
				if(inlechemes7.getValor()!=null && !inlechemes7.getValor().isEmpty()  && !inlechemes7.getValor().equals(".")) {
				    lechemes7 = Double.parseDouble(inlechemes7.getValor());	
				} 
				
				if(inmanteqmes7.getValor()!=null && !inmanteqmes7.getValor().isEmpty() && !inmanteqmes7.getValor().equals(".")) {
				    manteqmes7 = Double.parseDouble(inmanteqmes7.getValor());		
				} 
				
				fila7= lechemes7;
				
				if(productoqueso!=null) { 
					fila7= fila7 - quesomes7;
				}
				
				if(productomanteq!=null) {
					fila7= fila7 - manteqmes7;					
				}
				intotalmesfila7.setValor(""+fila7);
			}			
		};
				
		
		OnCambioValor1Listener listener08aq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila8=0.0;
				double lechemes8 =0, quesomes8=0, manteqmes8=0;
				
				
				if(inquesomes8.getValor()!=null && !inquesomes8.getValor().isEmpty() && !inquesomes8.getValor().equals(".")) {
				    quesomes8 = Double.parseDouble(inquesomes8.getValor());	
				    if(!cambioAuto8q) {
				    inquesodia8.setSoloLectura(true);
				    inquesosem8.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inquesomes8.getPregunta().isSoloLectura())
					{
					inquesodia8.setSoloLectura(false);
					inquesosem8.setSoloLectura(false);
					}
				} 
				
				if(inlechemes8.getValor()!=null && !inlechemes8.getValor().isEmpty()  && !inlechemes8.getValor().equals(".")) {
				    lechemes8 = Double.parseDouble(inlechemes8.getValor());	
				} 
				
				if(inmanteqmes8.getValor()!=null && !inmanteqmes8.getValor().isEmpty() && !inmanteqmes8.getValor().equals(".")) {
				    manteqmes8 = Double.parseDouble(inmanteqmes8.getValor());		
				} 
				
				fila8= lechemes8;
				
				if(productoqueso!=null) { 
					fila8= fila8 - quesomes8;
				}
				
				if(productomanteq!=null) {
					fila8= fila8 - manteqmes8;					
				}
				intotalmesfila8.setValor(""+fila8);
			}			
		};
		
		OnCambioValor1Listener listener09aq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila9=0.0;
				double lechemes9 =0, quesomes9=0, manteqmes9=0;
				
				
				if(inquesomes9.getValor()!=null && !inquesomes9.getValor().isEmpty() && !inquesomes9.getValor().equals(".")) {
				    quesomes9 = Double.parseDouble(inquesomes9.getValor());	
				    if(!cambioAuto9q) {
				    inquesodia9.setSoloLectura(true);
				    inquesosem9.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inquesomes9.getPregunta().isSoloLectura())
					{
					inquesodia9.setSoloLectura(false);
					inquesosem9.setSoloLectura(false);
					}
				} 
				
				if(inlechemes9.getValor()!=null && !inlechemes9.getValor().isEmpty()  && !inlechemes9.getValor().equals(".")) {
				    lechemes9 = Double.parseDouble(inlechemes9.getValor());	
				} 
				
				if(inmanteqmes9.getValor()!=null && !inmanteqmes9.getValor().isEmpty() && !inmanteqmes9.getValor().equals(".")) {
				    manteqmes9 = Double.parseDouble(inmanteqmes9.getValor());		
				} 
				
				fila9= lechemes9;
				
				if(productoqueso!=null) { 
					fila9= fila9 - quesomes9;
				}
				
				if(productomanteq!=null) {
					fila9= fila9 - manteqmes9;					
				}
				intotalmesfila9.setValor(""+fila9);
			}			
		};
		
		OnCambioValor1Listener listener010aq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila10=0.0;
				double lechemes10 =0, quesomes10=0, manteqmes10=0;
				
				
				if(inquesomes10.getValor()!=null && !inquesomes10.getValor().isEmpty() && !inquesomes10.getValor().equals(".")) {
				    quesomes10 = Double.parseDouble(inquesomes10.getValor());	
				    if(!cambioAuto10q) {
				    inquesodia10.setSoloLectura(true);
				    inquesosem10.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inquesomes10.getPregunta().isSoloLectura())
					{
					inquesodia10.setSoloLectura(false);
					inquesosem10.setSoloLectura(false);
					}
				} 
				
				if(inlechemes10.getValor()!=null && !inlechemes10.getValor().isEmpty()  && !inlechemes10.getValor().equals(".")) {
				    lechemes10 = Double.parseDouble(inlechemes10.getValor());	
				} 
				
				if(inmanteqmes10.getValor()!=null && !inmanteqmes10.getValor().isEmpty() && !inmanteqmes10.getValor().equals(".")) {
				    manteqmes10 = Double.parseDouble(inmanteqmes10.getValor());		
				} 
				
				fila10= lechemes10;
				
				if(productoqueso!=null) { 
					fila10= fila10 - quesomes10;
				}
				
				if(productomanteq!=null) {
					fila10= fila10 - manteqmes10;					
				}
				intotalmesfila10.setValor(""+fila10);
			}			
		};
		
		OnCambioValor1Listener listener011aq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila11=0.0;
				double lechemes11 =0, quesomes11=0, manteqmes11=0;
				
				
				if(inquesomes11.getValor()!=null && !inquesomes11.getValor().isEmpty() && !inquesomes11.getValor().equals(".")) {
				    quesomes11 = Double.parseDouble(inquesomes11.getValor());	
				    if(!cambioAuto11q) {
				    inquesodia11.setSoloLectura(true);
				    inquesosem11.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inquesomes11.getPregunta().isSoloLectura())
					{
					inquesodia11.setSoloLectura(false);
					inquesosem11.setSoloLectura(false);
					}
				} 
				
				if(inlechemes11.getValor()!=null && !inlechemes11.getValor().isEmpty()  && !inlechemes11.getValor().equals(".")) {
				    lechemes11 = Double.parseDouble(inlechemes11.getValor());	
				} 
				
				if(inmanteqmes11.getValor()!=null && !inmanteqmes11.getValor().isEmpty() && !inmanteqmes11.getValor().equals(".")) {
				    manteqmes11 = Double.parseDouble(inmanteqmes11.getValor());		
				} 
				
				fila11= lechemes11;
				
				if(productoqueso!=null) { 
					fila11= fila11 - quesomes11;
				}
				
				if(productomanteq!=null) {
					fila11= fila11 - manteqmes11;					
				}
				intotalmesfila11.setValor(""+fila11);
			}			
		};
		
		OnCambioValor1Listener listener012aq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila12=0.0;
				double lechemes12 =0, quesomes12=0, manteqmes12=0;
				
				
				if(inquesomes12.getValor()!=null && !inquesomes12.getValor().isEmpty() && !inquesomes12.getValor().equals(".")) {
				    quesomes12 = Double.parseDouble(inquesomes12.getValor());	
				    if(!cambioAuto12q) {
				    inquesodia12.setSoloLectura(true);
				    inquesosem12.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inquesomes12.getPregunta().isSoloLectura())
					{
					inquesodia12.setSoloLectura(false);
					inquesosem12.setSoloLectura(false);
					}
				} 
				
				if(inlechemes12.getValor()!=null && !inlechemes12.getValor().isEmpty()  && !inlechemes12.getValor().equals(".")) {
				    lechemes12 = Double.parseDouble(inlechemes12.getValor());	
				} 
				
				if(inmanteqmes12.getValor()!=null && !inmanteqmes12.getValor().isEmpty() && !inmanteqmes12.getValor().equals(".")) {
				    manteqmes12 = Double.parseDouble(inmanteqmes12.getValor());		
				} 
				
				fila12= lechemes12;
				
				if(productoqueso!=null) { 
					fila12= fila12 - quesomes12;
				}
				
				if(productomanteq!=null) {
					fila12= fila12 - manteqmes12;					
				}
				intotalmesfila12.setValor(""+fila12);
			}			
		};
		
		
		OnCambioValor1Listener listener01am = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila=0.0;
				double lechemes =0, quesomes=0, manteqmes=0;
				
				
				if(inmanteqmes.getValor()!=null && !inmanteqmes.getValor().isEmpty() && !inmanteqmes.getValor().equals(".")) {
				    manteqmes = Double.parseDouble(inmanteqmes.getValor());	
				    if(!cambioAuto1m) {
				    inmanteqdia.setSoloLectura(true);
				    inmanteqsem.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inmanteqmes.getPregunta().isSoloLectura())
					{
					inmanteqdia.setSoloLectura(false);
					inmanteqsem.setSoloLectura(false);
					}
				} 
				
				if(inlechemes.getValor()!=null && !inlechemes.getValor().isEmpty()  && !inlechemes.getValor().equals(".")) {
				    lechemes = Double.parseDouble(inlechemes.getValor());	
				} 
				
				if(inquesomes.getValor()!=null && !inquesomes.getValor().isEmpty() && !inquesomes.getValor().equals(".")) {
				    quesomes = Double.parseDouble(inquesomes.getValor());		
				} 
				
				fila= lechemes;
				
				if(productoqueso!=null) { 
					fila= fila - quesomes;
				}
				
				if(productomanteq!=null) {
					fila= fila - manteqmes;					
				}
				intotalmesfila.setValor(""+fila);
			}			
		};
		
		OnCambioValor1Listener listener02am = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila2=0.0;
				double lechemes2 =0, quesomes2=0, manteqmes2=0;
				
				
				if(inmanteqmes2.getValor()!=null && !inmanteqmes2.getValor().isEmpty() && !inmanteqmes2.getValor().equals(".")) {
				    manteqmes2 = Double.parseDouble(inmanteqmes2.getValor());	
				    if(!cambioAuto2m) {
				    inmanteqdia2.setSoloLectura(true);
				    inmanteqsem2.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inmanteqmes2.getPregunta().isSoloLectura())
					{
					inmanteqdia2.setSoloLectura(false);
					inmanteqsem2.setSoloLectura(false);
					}
				} 
				
				if(inlechemes2.getValor()!=null && !inlechemes2.getValor().isEmpty()  && !inlechemes2.getValor().equals(".")) {
				    lechemes2 = Double.parseDouble(inlechemes2.getValor());	
				} 
				
				if(inquesomes2.getValor()!=null && !inquesomes2.getValor().isEmpty() && !inquesomes2.getValor().equals(".")) {
				    quesomes2 = Double.parseDouble(inquesomes2.getValor());		
				} 
				
				fila2= lechemes2;
				
				if(productoqueso!=null) { 
					fila2= fila2 - quesomes2;
				}
				
				if(productomanteq!=null) {
					fila2= fila2 - manteqmes2;					
				}
				intotalmesfila2.setValor(""+fila2);
			}			
		};
		
		
		OnCambioValor1Listener listener03am = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila3=0.0;
				double lechemes3 =0, quesomes3=0, manteqmes3=0;
				
				
				if(inmanteqmes3.getValor()!=null && !inmanteqmes3.getValor().isEmpty() && !inmanteqmes3.getValor().equals(".")) {
				    manteqmes3 = Double.parseDouble(inmanteqmes3.getValor());	
				    if(!cambioAuto3m) {
				    inmanteqdia3.setSoloLectura(true);
				    inmanteqsem3.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inmanteqmes3.getPregunta().isSoloLectura())
					{
					inmanteqdia3.setSoloLectura(false);
					inmanteqsem3.setSoloLectura(false);
					}
				} 
				
				if(inlechemes3.getValor()!=null && !inlechemes3.getValor().isEmpty()  && !inlechemes3.getValor().equals(".")) {
				    lechemes3 = Double.parseDouble(inlechemes3.getValor());	
				} 
				
				if(inquesomes3.getValor()!=null && !inquesomes3.getValor().isEmpty() && !inquesomes3.getValor().equals(".")) {
				    quesomes3 = Double.parseDouble(inquesomes3.getValor());		
				} 
				
				fila3= lechemes3;
				
				if(productoqueso!=null) { 
					fila3= fila3 - quesomes3;
				}
				
				if(productomanteq!=null) {
					fila3= fila3 - manteqmes3;					
				}
				intotalmesfila3.setValor(""+fila3);
			}			
		};
		
		OnCambioValor1Listener listener04am = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila4=0.0;
				double lechemes4 =0, quesomes4=0, manteqmes4=0;
				
				
				if(inmanteqmes4.getValor()!=null && !inmanteqmes4.getValor().isEmpty() && !inmanteqmes4.getValor().equals(".")) {
				    manteqmes4 = Double.parseDouble(inmanteqmes4.getValor());	
				    if(!cambioAuto4m) {
				    inmanteqdia4.setSoloLectura(true);
				    inmanteqsem4.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inmanteqmes4.getPregunta().isSoloLectura())
					{
					inmanteqdia4.setSoloLectura(false);
					inmanteqsem4.setSoloLectura(false);
					}
				} 
				
				if(inlechemes4.getValor()!=null && !inlechemes4.getValor().isEmpty()  && !inlechemes4.getValor().equals(".")) {
				    lechemes4 = Double.parseDouble(inlechemes4.getValor());	
				} 
				
				if(inquesomes4.getValor()!=null && !inquesomes4.getValor().isEmpty() && !inquesomes4.getValor().equals(".")) {
				    quesomes4 = Double.parseDouble(inquesomes4.getValor());		
				} 
				
				fila4= lechemes4;
				
				if(productoqueso!=null) { 
					fila4= fila4 - quesomes4;
				}
				
				if(productomanteq!=null) {
					fila4= fila4 - manteqmes4;					
				}
				intotalmesfila4.setValor(""+fila4);
			}			
		};
		
		OnCambioValor1Listener listener05am = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila5=0.0;
				double lechemes5 =0, quesomes5=0, manteqmes5=0;
				
				
				if(inmanteqmes5.getValor()!=null && !inmanteqmes5.getValor().isEmpty() && !inmanteqmes5.getValor().equals(".")) {
				    manteqmes5 = Double.parseDouble(inmanteqmes5.getValor());	
				    if(!cambioAuto5m) {
				    inmanteqdia5.setSoloLectura(true);
				    inmanteqsem5.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inmanteqmes5.getPregunta().isSoloLectura())
					{
					inmanteqdia5.setSoloLectura(false);
					inmanteqsem5.setSoloLectura(false);
					}
				} 
				
				if(inlechemes5.getValor()!=null && !inlechemes5.getValor().isEmpty()  && !inlechemes5.getValor().equals(".")) {
				    lechemes5 = Double.parseDouble(inlechemes5.getValor());	
				} 
				
				if(inquesomes5.getValor()!=null && !inquesomes5.getValor().isEmpty() && !inquesomes5.getValor().equals(".")) {
				    quesomes5 = Double.parseDouble(inquesomes5.getValor());		
				} 
				
				fila5= lechemes5;
				
				if(productoqueso!=null) { 
					fila5= fila5 - quesomes5;
				}
				
				if(productomanteq!=null) {
					fila5= fila5 - manteqmes5;					
				}
				intotalmesfila5.setValor(""+fila5);
			}			
		};
		
		OnCambioValor1Listener listener06am = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila6=0.0;
				double lechemes6 =0, quesomes6=0, manteqmes6=0;
				
				
				if(inmanteqmes6.getValor()!=null && !inmanteqmes6.getValor().isEmpty() && !inmanteqmes6.getValor().equals(".")) {
				    manteqmes6 = Double.parseDouble(inmanteqmes6.getValor());	
				    if(!cambioAuto6m) {
				    inmanteqdia6.setSoloLectura(true);
				    inmanteqsem6.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inmanteqmes6.getPregunta().isSoloLectura())
					{
					inmanteqdia6.setSoloLectura(false);
					inmanteqsem6.setSoloLectura(false);
					}
				} 
				
				if(inlechemes6.getValor()!=null && !inlechemes6.getValor().isEmpty()  && !inlechemes6.getValor().equals(".")) {
				    lechemes6 = Double.parseDouble(inlechemes6.getValor());	
				} 
				
				if(inquesomes6.getValor()!=null && !inquesomes6.getValor().isEmpty() && !inquesomes6.getValor().equals(".")) {
				    quesomes6 = Double.parseDouble(inquesomes6.getValor());		
				} 
				
				fila6= lechemes6;
				
				if(productoqueso!=null) { 
					fila6= fila6 - quesomes6;
				}
				
				if(productomanteq!=null) {
					fila6= fila6 - manteqmes6;					
				}
				intotalmesfila6.setValor(""+fila6);
			}			
		};
		
		OnCambioValor1Listener listener07am = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila7=0.0;
				double lechemes7 =0, quesomes7=0, manteqmes7=0;
				
				
				if(inmanteqmes7.getValor()!=null && !inmanteqmes7.getValor().isEmpty() && !inmanteqmes7.getValor().equals(".")) {
				    manteqmes7 = Double.parseDouble(inmanteqmes7.getValor());	
				    if(!cambioAuto7m) {
				    inmanteqdia7.setSoloLectura(true);
				    inmanteqsem7.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inmanteqmes7.getPregunta().isSoloLectura())
					{
					inmanteqdia7.setSoloLectura(false);
					inmanteqsem7.setSoloLectura(false);
					}
				} 
				
				if(inlechemes7.getValor()!=null && !inlechemes7.getValor().isEmpty()  && !inlechemes7.getValor().equals(".")) {
				    lechemes7 = Double.parseDouble(inlechemes7.getValor());	
				} 
				
				if(inquesomes7.getValor()!=null && !inquesomes7.getValor().isEmpty() && !inquesomes7.getValor().equals(".")) {
				    quesomes7 = Double.parseDouble(inquesomes7.getValor());		
				} 
				
				fila7= lechemes7;
				
				if(productoqueso!=null) { 
					fila7= fila7 - quesomes7;
				}
				
				if(productomanteq!=null) {
					fila7= fila7 - manteqmes7;					
				}
				intotalmesfila7.setValor(""+fila7);
			}			
		};
		
		OnCambioValor1Listener listener08am = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila8=0.0;
				double lechemes8 =0, quesomes8=0, manteqmes8=0;
				
				
				if(inmanteqmes8.getValor()!=null && !inmanteqmes8.getValor().isEmpty() && !inmanteqmes8.getValor().equals(".")) {
				    manteqmes8 = Double.parseDouble(inmanteqmes8.getValor());	
				    if(!cambioAuto8m) {
				    inmanteqdia8.setSoloLectura(true);
				    inmanteqsem8.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inmanteqmes8.getPregunta().isSoloLectura())
					{
					inmanteqdia8.setSoloLectura(false);
					inmanteqsem8.setSoloLectura(false);
					}
				} 
				
				if(inlechemes8.getValor()!=null && !inlechemes8.getValor().isEmpty()  && !inlechemes8.getValor().equals(".")) {
				    lechemes8 = Double.parseDouble(inlechemes8.getValor());	
				} 
				
				if(inquesomes8.getValor()!=null && !inquesomes8.getValor().isEmpty() && !inquesomes8.getValor().equals(".")) {
				    quesomes8 = Double.parseDouble(inquesomes8.getValor());		
				} 
				
				fila8= lechemes8;
				
				if(productoqueso!=null) { 
					fila8= fila8 - quesomes8;
				}
				
				if(productomanteq!=null) {
					fila8= fila8 - manteqmes8;					
				}
				intotalmesfila8.setValor(""+fila8);
			}			
		};
		
		OnCambioValor1Listener listener09am = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila9=0.0;
				double lechemes9 =0, quesomes9=0, manteqmes9=0;
				
				
				if(inmanteqmes9.getValor()!=null && !inmanteqmes9.getValor().isEmpty() && !inmanteqmes9.getValor().equals(".")) {
				    manteqmes9 = Double.parseDouble(inmanteqmes9.getValor());	
				    if(!cambioAuto9m) {
				    inmanteqdia9.setSoloLectura(true);
				    inmanteqsem9.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inmanteqmes9.getPregunta().isSoloLectura())
					{
					inmanteqdia9.setSoloLectura(false);
					inmanteqsem9.setSoloLectura(false);
					}
				} 
				
				if(inlechemes9.getValor()!=null && !inlechemes9.getValor().isEmpty()  && !inlechemes9.getValor().equals(".")) {
				    lechemes9 = Double.parseDouble(inlechemes9.getValor());	
				} 
				
				if(inquesomes9.getValor()!=null && !inquesomes9.getValor().isEmpty() && !inquesomes9.getValor().equals(".")) {
				    quesomes9 = Double.parseDouble(inquesomes9.getValor());		
				} 
				
				fila9= lechemes9;
				
				if(productoqueso!=null) { 
					fila9= fila9 - quesomes9;
				}
				
				if(productomanteq!=null) {
					fila9= fila9 - manteqmes9;					
				}
				intotalmesfila9.setValor(""+fila9);
			}			
		};
		
		OnCambioValor1Listener listener010am = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila10=0.0;
				double lechemes10 =0, quesomes10=0, manteqmes10=0;
				
				
				if(inmanteqmes10.getValor()!=null && !inmanteqmes10.getValor().isEmpty() && !inmanteqmes10.getValor().equals(".")) {
				    manteqmes10 = Double.parseDouble(inmanteqmes10.getValor());	
				    if(!cambioAuto10m) {
				    inmanteqdia10.setSoloLectura(true);
				    inmanteqsem10.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inmanteqmes10.getPregunta().isSoloLectura())
					{
					inmanteqdia10.setSoloLectura(false);
					inmanteqsem10.setSoloLectura(false);
					}
				} 
				
				if(inlechemes10.getValor()!=null && !inlechemes10.getValor().isEmpty()  && !inlechemes10.getValor().equals(".")) {
				    lechemes10 = Double.parseDouble(inlechemes10.getValor());	
				} 
				
				if(inquesomes10.getValor()!=null && !inquesomes10.getValor().isEmpty() && !inquesomes10.getValor().equals(".")) {
				    quesomes10 = Double.parseDouble(inquesomes10.getValor());		
				} 
				
				fila10= lechemes10;
				
				if(productoqueso!=null) { 
					fila10= fila10 - quesomes10;
				}
				
				if(productomanteq!=null) {
					fila10= fila10 - manteqmes10;					
				}
				intotalmesfila10.setValor(""+fila10);
			}			
		};
		
		OnCambioValor1Listener listener011am = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila11=0.0;
				double lechemes11 =0, quesomes11=0, manteqmes11=0;
				
				
				if(inmanteqmes11.getValor()!=null && !inmanteqmes11.getValor().isEmpty() && !inmanteqmes11.getValor().equals(".")) {
				    manteqmes11 = Double.parseDouble(inmanteqmes11.getValor());	
				    if(!cambioAuto11m) {
				    inmanteqdia11.setSoloLectura(true);
				    inmanteqsem11.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inmanteqmes11.getPregunta().isSoloLectura())
					{
					inmanteqdia11.setSoloLectura(false);
					inmanteqsem11.setSoloLectura(false);
					}
				} 
				
				if(inlechemes11.getValor()!=null && !inlechemes11.getValor().isEmpty()  && !inlechemes11.getValor().equals(".")) {
				    lechemes11 = Double.parseDouble(inlechemes11.getValor());	
				} 
				
				if(inquesomes11.getValor()!=null && !inquesomes11.getValor().isEmpty() && !inquesomes11.getValor().equals(".")) {
				    quesomes11 = Double.parseDouble(inquesomes11.getValor());		
				} 
				
				fila11= lechemes11;
				
				if(productoqueso!=null) { 
					fila11= fila11 - quesomes11;
				}
				
				if(productomanteq!=null) {
					fila11= fila11 - manteqmes11;					
				}
				intotalmesfila11.setValor(""+fila11);
			}			
		};
		
		OnCambioValor1Listener listener012am = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double fila12=0.0;
				double lechemes12 =0, quesomes12=0, manteqmes12=0;
				
				
				if(inmanteqmes12.getValor()!=null && !inmanteqmes12.getValor().isEmpty() && !inmanteqmes12.getValor().equals(".")) {
				    manteqmes12 = Double.parseDouble(inmanteqmes12.getValor());	
				    if(!cambioAuto12m) {
				    inmanteqdia12.setSoloLectura(true);
				    inmanteqsem12.setSoloLectura(true);
				    }
				    
				} 
				else {
					if(!inmanteqmes12.getPregunta().isSoloLectura())
					{
					inmanteqdia12.setSoloLectura(false);
					inmanteqsem12.setSoloLectura(false);
					}
				} 
				
				if(inlechemes12.getValor()!=null && !inlechemes12.getValor().isEmpty()  && !inlechemes12.getValor().equals(".")) {
				    lechemes12 = Double.parseDouble(inlechemes12.getValor());	
				} 
				
				if(inquesomes12.getValor()!=null && !inquesomes12.getValor().isEmpty() && !inquesomes12.getValor().equals(".")) {
				    quesomes12 = Double.parseDouble(inquesomes12.getValor());		
				} 
				
				fila12= lechemes12;
				
				if(productoqueso!=null) { 
					fila12= fila12 - quesomes12;
				}
				
				if(productomanteq!=null) {
					fila12= fila12 - manteqmes12;					
				}
				intotalmesfila12.setValor(""+fila12);
			}			
		};
		
		
		
		OnCambioValor1Listener listener01b = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechesem =0;
				
				if(inlechesem.getValor()!=null && !inlechesem.getValor().isEmpty() && !inlechesem.getValor().equals("."))  {
				    lechesem = Double.parseDouble(inlechesem.getValor()) * 4.33;
				    inlechedia.setSoloLectura(true);
				    inlechemes.setSoloLectura(true);
				    cambioAuto1=true;
				    inlechemes.setValor(""+lechesem);											
				} 
				else {
					cambioAuto1=false;
					if(!inlechesem.getPregunta().isSoloLectura() )
					{
					inlechedia.setSoloLectura(false);
					inlechemes.setSoloLectura(false);
					inlechemes.setValor("");					
					}
				}
			}			
		};
		
		
		OnCambioValor1Listener listener02b = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechesem2 =0;
				
				if(inlechesem2.getValor()!=null && !inlechesem2.getValor().isEmpty() && !inlechesem2.getValor().equals("."))  {
				    lechesem2 = Double.parseDouble(inlechesem2.getValor()) * 4.33;
				    inlechedia2.setSoloLectura(true);
				    inlechemes2.setSoloLectura(true);
				    cambioAuto2=true;
				    inlechemes2.setValor(""+lechesem2);											
				} 
				else {
					cambioAuto2=false;
					if(!inlechesem2.getPregunta().isSoloLectura() )
					{
					inlechedia2.setSoloLectura(false);
					inlechemes2.setSoloLectura(false);
					inlechemes2.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener03b = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechesem3 =0;
				
				if(inlechesem3.getValor()!=null && !inlechesem3.getValor().isEmpty() && !inlechesem3.getValor().equals("."))  {
				    lechesem3 = Double.parseDouble(inlechesem3.getValor()) * 4.33;
				    inlechedia3.setSoloLectura(true);
				    inlechemes3.setSoloLectura(true);
				    cambioAuto3=true;
				    inlechemes3.setValor(""+lechesem3);											
				} 
				else {
					cambioAuto3=false;
					if(!inlechesem3.getPregunta().isSoloLectura() )
					{
					inlechedia3.setSoloLectura(false);
					inlechemes3.setSoloLectura(false);
					inlechemes3.setValor("");					
					}  
				}  
			} 		
		};
		
		OnCambioValor1Listener listener04b = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechesem4 =0;
				
				if(inlechesem4.getValor()!=null && !inlechesem4.getValor().isEmpty() && !inlechesem4.getValor().equals("."))  {
				    lechesem4 = Double.parseDouble(inlechesem4.getValor()) * 4.33;
				    inlechedia4.setSoloLectura(true);
				    inlechemes4.setSoloLectura(true);
				    cambioAuto4=true;
				    inlechemes4.setValor(""+lechesem4);											
				} 
				else {
					cambioAuto4=false;
					if(!inlechesem4.getPregunta().isSoloLectura() )
					{
					inlechedia4.setSoloLectura(false);
					inlechemes4.setSoloLectura(false);
					inlechemes4.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener05b = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechesem5 =0;
				
				if(inlechesem5.getValor()!=null && !inlechesem5.getValor().isEmpty() && !inlechesem5.getValor().equals("."))  {
				    lechesem5 = Double.parseDouble(inlechesem5.getValor()) * 4.33;
				    inlechedia5.setSoloLectura(true);
				    inlechemes5.setSoloLectura(true);
				    cambioAuto5=true;
				    inlechemes5.setValor(""+lechesem5);											
				} 
				else {
					cambioAuto5=false;
					if(!inlechesem5.getPregunta().isSoloLectura() )
					{
					inlechedia5.setSoloLectura(false);
					inlechemes5.setSoloLectura(false);
					inlechemes5.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener06b = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechesem6 =0;
				
				if(inlechesem6.getValor()!=null && !inlechesem6.getValor().isEmpty() && !inlechesem6.getValor().equals("."))  {
				    lechesem6 = Double.parseDouble(inlechesem6.getValor()) * 4.33;
				    inlechedia6.setSoloLectura(true);
				    inlechemes6.setSoloLectura(true);
				    cambioAuto6=true;
				    inlechemes6.setValor(""+lechesem6);											
				} 
				else {
					cambioAuto6=false;
					if(!inlechesem6.getPregunta().isSoloLectura() )
					{
					inlechedia6.setSoloLectura(false);
					inlechemes6.setSoloLectura(false);
					inlechemes6.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener07b = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechesem7 =0;
				
				if(inlechesem7.getValor()!=null && !inlechesem7.getValor().isEmpty() && !inlechesem7.getValor().equals("."))  {
				    lechesem7 = Double.parseDouble(inlechesem7.getValor()) * 4.33;
				    inlechedia7.setSoloLectura(true);
				    inlechemes7.setSoloLectura(true);
				    cambioAuto7=true;
				    inlechemes7.setValor(""+lechesem7);											
				} 
				else {
					cambioAuto7=false;
					if(!inlechesem7.getPregunta().isSoloLectura() )
					{
					inlechedia7.setSoloLectura(false);
					inlechemes7.setSoloLectura(false);
					inlechemes7.setValor("");					
					}
				}
			}			
		};
		
		
		OnCambioValor1Listener listener08b = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechesem8 =0;
				
				if(inlechesem8.getValor()!=null && !inlechesem8.getValor().isEmpty() && !inlechesem8.getValor().equals("."))  {
				    lechesem8 = Double.parseDouble(inlechesem8.getValor()) * 4.33;
				    inlechedia8.setSoloLectura(true);
				    inlechemes8.setSoloLectura(true);
				    cambioAuto8=true;
				    inlechemes8.setValor(""+lechesem8);											
				} 
				else {
					cambioAuto8=false;
					if(!inlechesem8.getPregunta().isSoloLectura() )
					{
					inlechedia8.setSoloLectura(false);
					inlechemes8.setSoloLectura(false);
					inlechemes8.setValor("");					
					}
				}
			}			
		};
		
		
		OnCambioValor1Listener listener09b = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechesem9 =0;
				
				if(inlechesem9.getValor()!=null && !inlechesem9.getValor().isEmpty() && !inlechesem9.getValor().equals("."))  {
				    lechesem9 = Double.parseDouble(inlechesem9.getValor()) * 4.33;
				    inlechedia9.setSoloLectura(true);
				    inlechemes9.setSoloLectura(true);
				    cambioAuto9=true;
				    inlechemes9.setValor(""+lechesem9);											
				} 
				else {
					cambioAuto9=false;
					if(!inlechesem9.getPregunta().isSoloLectura() )
					{
					inlechedia9.setSoloLectura(false);
					inlechemes9.setSoloLectura(false);
					inlechemes9.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener010b = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechesem10 =0;
				
				if(inlechesem10.getValor()!=null && !inlechesem10.getValor().isEmpty() && !inlechesem10.getValor().equals("."))  {
				    lechesem10 = Double.parseDouble(inlechesem10.getValor()) * 4.33;
				    inlechedia10.setSoloLectura(true);
				    inlechemes10.setSoloLectura(true);
				    cambioAuto10=true;
				    inlechemes10.setValor(""+lechesem10);											
				} 
				else {
					cambioAuto10=false;
					if(!inlechesem10.getPregunta().isSoloLectura() )
					{
					inlechedia10.setSoloLectura(false);
					inlechemes10.setSoloLectura(false);
					inlechemes10.setValor("");					
					}
				}
			}			
		};
	
		OnCambioValor1Listener listener011b = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechesem11 =0;
				
				if(inlechesem11.getValor()!=null && !inlechesem11.getValor().isEmpty() && !inlechesem11.getValor().equals("."))  {
				    lechesem11 = Double.parseDouble(inlechesem11.getValor()) * 4.33;
				    inlechedia11.setSoloLectura(true);
				    inlechemes11.setSoloLectura(true);
				    cambioAuto11=true;
				    inlechemes11.setValor(""+lechesem11);											
				} 
				else {
					cambioAuto11=false;
					if(!inlechesem11.getPregunta().isSoloLectura() )
					{
					inlechedia11.setSoloLectura(false);
					inlechemes11.setSoloLectura(false);
					inlechemes11.setValor("");					
					}
				}
			}			
		};

		OnCambioValor1Listener listener012b = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double lechesem12 =0;
				
				if(inlechesem12.getValor()!=null && !inlechesem12.getValor().isEmpty() && !inlechesem12.getValor().equals("."))  {
				    lechesem12 = Double.parseDouble(inlechesem12.getValor()) * 4.33;
				    inlechedia12.setSoloLectura(true);
				    inlechemes12.setSoloLectura(true);
				    cambioAuto12=true;
				    inlechemes12.setValor(""+lechesem12);											
				} 
				else {
					cambioAuto12=false;
					if(!inlechesem12.getPregunta().isSoloLectura() )
					{
					inlechedia12.setSoloLectura(false);
					inlechemes12.setSoloLectura(false);
					inlechemes12.setValor("");					
					}
				}
			}			
		};

		
		OnCambioValor1Listener listener01bq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesosem =0;
				
				if(inquesosem.getValor()!=null && !inquesosem.getValor().isEmpty() && !inquesosem.getValor().equals("."))  {
				    quesosem = Double.parseDouble(inquesosem.getValor()) * 4.33;
				    inquesodia.setSoloLectura(true);
				    inquesomes.setSoloLectura(true);
				    cambioAuto1q=true;
				    inquesomes.setValor(""+quesosem);											
				} 
				else {
					cambioAuto1q=false;
					if(!inquesosem.getPregunta().isSoloLectura() )
					{
					inquesodia.setSoloLectura(false);
					inquesomes.setSoloLectura(false);
					inquesomes.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener02bq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesosem2 =0;
				
				if(inquesosem2.getValor()!=null && !inquesosem2.getValor().isEmpty() && !inquesosem2.getValor().equals("."))  {
				    quesosem2 = Double.parseDouble(inquesosem2.getValor()) * 4.33;
				    inquesodia2.setSoloLectura(true);
				    inquesomes2.setSoloLectura(true);
				    cambioAuto2q=true;
				    inquesomes2.setValor(""+quesosem2);											
				} 
				else {
					cambioAuto2q=false;
					if(!inquesosem2.getPregunta().isSoloLectura() )
					{
					inquesodia2.setSoloLectura(false);
					inquesomes2.setSoloLectura(false);
					inquesomes2.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener03bq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesosem3 =0;
				
				if(inquesosem3.getValor()!=null && !inquesosem3.getValor().isEmpty() && !inquesosem3.getValor().equals("."))  {
				    quesosem3 = Double.parseDouble(inquesosem3.getValor()) * 4.33;
				    inquesodia3.setSoloLectura(true);
				    inquesomes3.setSoloLectura(true);
				    cambioAuto3q=true;
				    inquesomes3.setValor(""+quesosem3);											
				} 
				else {
					cambioAuto3q=false;
					if(!inquesosem3.getPregunta().isSoloLectura() )
					{
					inquesodia3.setSoloLectura(false);
					inquesomes3.setSoloLectura(false);
					inquesomes3.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener04bq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesosem4 =0;
				
				if(inquesosem4.getValor()!=null && !inquesosem4.getValor().isEmpty() && !inquesosem4.getValor().equals("."))  {
				    quesosem4 = Double.parseDouble(inquesosem4.getValor()) * 4.33;
				    inquesodia4.setSoloLectura(true);
				    inquesomes4.setSoloLectura(true);
				    cambioAuto4q=true;
				    inquesomes4.setValor(""+quesosem4);											
				} 
				else {
					cambioAuto4q=false;
					if(!inquesosem4.getPregunta().isSoloLectura() )
					{
					inquesodia4.setSoloLectura(false);
					inquesomes4.setSoloLectura(false);
					inquesomes4.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener05bq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesosem5 =0;
				
				if(inquesosem5.getValor()!=null && !inquesosem5.getValor().isEmpty() && !inquesosem5.getValor().equals("."))  {
				    quesosem5 = Double.parseDouble(inquesosem5.getValor()) * 4.33;
				    inquesodia5.setSoloLectura(true);
				    inquesomes5.setSoloLectura(true);
				    cambioAuto5q=true;
				    inquesomes5.setValor(""+quesosem5);											
				} 
				else {
					cambioAuto5q=false;
					if(!inquesosem5.getPregunta().isSoloLectura() )
					{
					inquesodia5.setSoloLectura(false);
					inquesomes5.setSoloLectura(false);
					inquesomes5.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener06bq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesosem6 =0;
				
				if(inquesosem6.getValor()!=null && !inquesosem6.getValor().isEmpty() && !inquesosem6.getValor().equals("."))  {
				    quesosem6 = Double.parseDouble(inquesosem6.getValor()) * 4.33;
				    inquesodia6.setSoloLectura(true);
				    inquesomes6.setSoloLectura(true);
				    cambioAuto6q=true;
				    inquesomes6.setValor(""+quesosem6);											
				} 
				else {
					cambioAuto6q=false;
					if(!inquesosem6.getPregunta().isSoloLectura() )
					{
					inquesodia6.setSoloLectura(false);
					inquesomes6.setSoloLectura(false);
					inquesomes6.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener07bq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesosem7 =0;
				
				if(inquesosem7.getValor()!=null && !inquesosem7.getValor().isEmpty() && !inquesosem7.getValor().equals("."))  {
				    quesosem7 = Double.parseDouble(inquesosem7.getValor()) * 4.33;
				    inquesodia7.setSoloLectura(true);
				    inquesomes7.setSoloLectura(true);
				    cambioAuto7q=true;
				    inquesomes7.setValor(""+quesosem7);											
				} 
				else {
					cambioAuto7q=false;
					if(!inquesosem7.getPregunta().isSoloLectura() )
					{
					inquesodia7.setSoloLectura(false);
					inquesomes7.setSoloLectura(false);
					inquesomes7.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener08bq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesosem8 =0;
				
				if(inquesosem8.getValor()!=null && !inquesosem8.getValor().isEmpty() && !inquesosem8.getValor().equals("."))  {
				    quesosem8 = Double.parseDouble(inquesosem8.getValor()) * 4.33;
				    inquesodia8.setSoloLectura(true);
				    inquesomes8.setSoloLectura(true);
				    cambioAuto8q=true;
				    inquesomes8.setValor(""+quesosem8);											
				} 
				else {
					cambioAuto8q=false;
					if(!inquesosem8.getPregunta().isSoloLectura() )
					{
					inquesodia8.setSoloLectura(false);
					inquesomes8.setSoloLectura(false);
					inquesomes8.setValor("");					
					}
				}
			}			
		};
		
		
		OnCambioValor1Listener listener09bq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesosem9 =0;
				
				if(inquesosem9.getValor()!=null && !inquesosem9.getValor().isEmpty() && !inquesosem9.getValor().equals("."))  {
				    quesosem9 = Double.parseDouble(inquesosem9.getValor()) * 4.33;
				    inquesodia9.setSoloLectura(true);
				    inquesomes9.setSoloLectura(true);
				    cambioAuto9q=true;
				    inquesomes9.setValor(""+quesosem9);											
				} 
				else {
					cambioAuto9q=false;
					if(!inquesosem9.getPregunta().isSoloLectura() )
					{
					inquesodia9.setSoloLectura(false);
					inquesomes9.setSoloLectura(false);
					inquesomes9.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener010bq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesosem10 =0;
				
				if(inquesosem10.getValor()!=null && !inquesosem10.getValor().isEmpty() && !inquesosem10.getValor().equals("."))  {
				    quesosem10 = Double.parseDouble(inquesosem10.getValor()) * 4.33;
				    inquesodia10.setSoloLectura(true);
				    inquesomes10.setSoloLectura(true);
				    cambioAuto10q=true;
				    inquesomes10.setValor(""+quesosem10);											
				} 
				else {
					cambioAuto10q=false;
					if(!inquesosem10.getPregunta().isSoloLectura() )
					{
					inquesodia10.setSoloLectura(false);
					inquesomes10.setSoloLectura(false);
					inquesomes10.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener011bq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesosem11 =0;
				
				if(inquesosem11.getValor()!=null && !inquesosem11.getValor().isEmpty() && !inquesosem11.getValor().equals("."))  {
				    quesosem11 = Double.parseDouble(inquesosem11.getValor()) * 4.33;
				    inquesodia11.setSoloLectura(true);
				    inquesomes11.setSoloLectura(true);
				    cambioAuto11q=true;
				    inquesomes11.setValor(""+quesosem11);											
				} 
				else {
					cambioAuto11q=false;
					if(!inquesosem11.getPregunta().isSoloLectura() )
					{
					inquesodia11.setSoloLectura(false);
					inquesomes11.setSoloLectura(false);
					inquesomes11.setValor("");					
					}
				}
			}			
		};
		
		
		OnCambioValor1Listener listener012bq = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double quesosem12 =0;
				
				if(inquesosem12.getValor()!=null && !inquesosem12.getValor().isEmpty() && !inquesosem12.getValor().equals("."))  {
				    quesosem12 = Double.parseDouble(inquesosem12.getValor()) * 4.33;
				    inquesodia12.setSoloLectura(true);
				    inquesomes12.setSoloLectura(true);
				    cambioAuto12q=true;
				    inquesomes12.setValor(""+quesosem12);											
				} 
				else {
					cambioAuto12q=false;
					if(!inquesosem12.getPregunta().isSoloLectura() )
					{
					inquesodia12.setSoloLectura(false);
					inquesomes12.setSoloLectura(false);
					inquesomes12.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener01bm = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqsem =0;
				
				if(inmanteqsem.getValor()!=null && !inmanteqsem.getValor().isEmpty() && !inmanteqsem.getValor().equals("."))  {
				    manteqsem = Double.parseDouble(inmanteqsem.getValor()) * 4.33;
				    inmanteqdia.setSoloLectura(true);
				    inmanteqmes.setSoloLectura(true);
				    cambioAuto1m=true;
				    inmanteqmes.setValor(""+manteqsem);											
				} 
				else {
					cambioAuto1m=false;
					if(!inmanteqsem.getPregunta().isSoloLectura() )
					{
					inmanteqdia.setSoloLectura(false);
					inmanteqmes.setSoloLectura(false);
					inmanteqmes.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener02bm = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqsem2 =0;
				
				if(inmanteqsem2.getValor()!=null && !inmanteqsem2.getValor().isEmpty() && !inmanteqsem2.getValor().equals("."))  {
				    manteqsem2 = Double.parseDouble(inmanteqsem2.getValor()) * 4.33;
				    inmanteqdia2.setSoloLectura(true);
				    inmanteqmes2.setSoloLectura(true);
				    cambioAuto2m=true;
				    inmanteqmes2.setValor(""+manteqsem2);											
				} 
				else {
					cambioAuto2m=false;
					if(!inmanteqsem2.getPregunta().isSoloLectura() )
					{
					inmanteqdia2.setSoloLectura(false);
					inmanteqmes2.setSoloLectura(false);
					inmanteqmes2.setValor("");					
					}
				}
			}			
		};
		
		
		OnCambioValor1Listener listener03bm = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqsem3 =0;
				
				if(inmanteqsem3.getValor()!=null && !inmanteqsem3.getValor().isEmpty() && !inmanteqsem3.getValor().equals("."))  {
				    manteqsem3 = Double.parseDouble(inmanteqsem3.getValor()) * 4.33;
				    inmanteqdia3.setSoloLectura(true);
				    inmanteqmes3.setSoloLectura(true);
				    cambioAuto3m=true;
				    inmanteqmes3.setValor(""+manteqsem3);											
				} 
				else {
					cambioAuto3m=false;
					if(!inmanteqsem3.getPregunta().isSoloLectura() )
					{
					inmanteqdia3.setSoloLectura(false);
					inmanteqmes3.setSoloLectura(false);
					inmanteqmes3.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener04bm = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqsem4 =0;
				
				if(inmanteqsem4.getValor()!=null && !inmanteqsem4.getValor().isEmpty() && !inmanteqsem4.getValor().equals("."))  {
				    manteqsem4 = Double.parseDouble(inmanteqsem4.getValor()) * 4.33;
				    inmanteqdia4.setSoloLectura(true);
				    inmanteqmes4.setSoloLectura(true);
				    cambioAuto4m=true;
				    inmanteqmes4.setValor(""+manteqsem4);											
				} 
				else {
					cambioAuto4m=false;
					if(!inmanteqsem4.getPregunta().isSoloLectura() )
					{
					inmanteqdia4.setSoloLectura(false);
					inmanteqmes4.setSoloLectura(false);
					inmanteqmes4.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener05bm = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqsem5 =0;
				
				if(inmanteqsem5.getValor()!=null && !inmanteqsem5.getValor().isEmpty() && !inmanteqsem5.getValor().equals("."))  {
				    manteqsem5 = Double.parseDouble(inmanteqsem5.getValor()) * 4.33;
				    inmanteqdia5.setSoloLectura(true);
				    inmanteqmes5.setSoloLectura(true);
				    cambioAuto5m=true;
				    inmanteqmes5.setValor(""+manteqsem5);											
				} 
				else {
					cambioAuto5m=false;
					if(!inmanteqsem5.getPregunta().isSoloLectura() )
					{
					inmanteqdia5.setSoloLectura(false);
					inmanteqmes5.setSoloLectura(false);
					inmanteqmes5.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener06bm = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqsem6 =0;
				
				if(inmanteqsem6.getValor()!=null && !inmanteqsem6.getValor().isEmpty() && !inmanteqsem6.getValor().equals("."))  {
				    manteqsem6 = Double.parseDouble(inmanteqsem6.getValor()) * 4.33;
				    inmanteqdia6.setSoloLectura(true);
				    inmanteqmes6.setSoloLectura(true);
				    cambioAuto6m=true;
				    inmanteqmes6.setValor(""+manteqsem6);											
				} 
				else {
					cambioAuto6m=false;
					if(!inmanteqsem6.getPregunta().isSoloLectura() )
					{
					inmanteqdia6.setSoloLectura(false);
					inmanteqmes6.setSoloLectura(false);
					inmanteqmes6.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener07bm = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqsem7 =0;
				
				if(inmanteqsem7.getValor()!=null && !inmanteqsem7.getValor().isEmpty() && !inmanteqsem7.getValor().equals("."))  {
				    manteqsem7 = Double.parseDouble(inmanteqsem7.getValor()) * 4.33;
				    inmanteqdia7.setSoloLectura(true);
				    inmanteqmes7.setSoloLectura(true);
				    cambioAuto7m=true;
				    inmanteqmes7.setValor(""+manteqsem7);											
				} 
				else {
					cambioAuto7m=false;
					if(!inmanteqsem7.getPregunta().isSoloLectura() )
					{
					inmanteqdia7.setSoloLectura(false);
					inmanteqmes7.setSoloLectura(false);
					inmanteqmes7.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener08bm = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqsem8 =0;
				
				if(inmanteqsem8.getValor()!=null && !inmanteqsem8.getValor().isEmpty() && !inmanteqsem8.getValor().equals("."))  {
				    manteqsem8 = Double.parseDouble(inmanteqsem8.getValor()) * 4.33;
				    inmanteqdia8.setSoloLectura(true);
				    inmanteqmes8.setSoloLectura(true);
				    cambioAuto8m=true;
				    inmanteqmes8.setValor(""+manteqsem8);											
				} 
				else {
					cambioAuto8m=false;
					if(!inmanteqsem8.getPregunta().isSoloLectura() )
					{
					inmanteqdia8.setSoloLectura(false);
					inmanteqmes8.setSoloLectura(false);
					inmanteqmes8.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener09bm = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqsem9 =0;
				
				if(inmanteqsem9.getValor()!=null && !inmanteqsem9.getValor().isEmpty() && !inmanteqsem9.getValor().equals("."))  {
				    manteqsem9 = Double.parseDouble(inmanteqsem9.getValor()) * 4.33;
				    inmanteqdia9.setSoloLectura(true);
				    inmanteqmes9.setSoloLectura(true);
				    cambioAuto9m=true;
				    inmanteqmes9.setValor(""+manteqsem9);											
				} 
				else {
					cambioAuto9m=false;
					if(!inmanteqsem9.getPregunta().isSoloLectura() )
					{
					inmanteqdia9.setSoloLectura(false);
					inmanteqmes9.setSoloLectura(false);
					inmanteqmes9.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener010bm = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqsem10 =0;
				
				if(inmanteqsem10.getValor()!=null && !inmanteqsem10.getValor().isEmpty() && !inmanteqsem10.getValor().equals("."))  {
				    manteqsem10 = Double.parseDouble(inmanteqsem10.getValor()) * 4.33;
				    inmanteqdia10.setSoloLectura(true);
				    inmanteqmes10.setSoloLectura(true);
				    cambioAuto10m=true;
				    inmanteqmes10.setValor(""+manteqsem10);											
				} 
				else {
					cambioAuto10m=false;
					if(!inmanteqsem10.getPregunta().isSoloLectura() )
					{
					inmanteqdia10.setSoloLectura(false);
					inmanteqmes10.setSoloLectura(false);
					inmanteqmes10.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener011bm = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqsem11 =0;
				
				if(inmanteqsem11.getValor()!=null && !inmanteqsem11.getValor().isEmpty() && !inmanteqsem11.getValor().equals("."))  {
				    manteqsem11 = Double.parseDouble(inmanteqsem11.getValor()) * 4.33;
				    inmanteqdia11.setSoloLectura(true);
				    inmanteqmes11.setSoloLectura(true);
				    cambioAuto11m=true;
				    inmanteqmes11.setValor(""+manteqsem11);											
				} 
				else {
					cambioAuto11m=false;
					if(!inmanteqsem11.getPregunta().isSoloLectura() )
					{
					inmanteqdia11.setSoloLectura(false);
					inmanteqmes11.setSoloLectura(false);
					inmanteqmes11.setValor("");					
					}
				}
			}			
		};
				
		OnCambioValor1Listener listener012bm = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double manteqsem12 =0;
				
				if(inmanteqsem12.getValor()!=null && !inmanteqsem12.getValor().isEmpty() && !inmanteqsem12.getValor().equals("."))  {
				    manteqsem12 = Double.parseDouble(inmanteqsem12.getValor()) * 4.33;
				    inmanteqdia12.setSoloLectura(true);
				    inmanteqmes12.setSoloLectura(true);
				    cambioAuto12m=true;
				    inmanteqmes12.setValor(""+manteqsem12);											
				} 
				else {
					cambioAuto12m=false;
					if(!inmanteqsem12.getPregunta().isSoloLectura() )
					{
					inmanteqdia12.setSoloLectura(false);
					inmanteqmes12.setSoloLectura(false);
					inmanteqmes12.setValor("");					
					}
				}
			}			
		};
		
		OnCambioValor1Listener listener3 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				double fila=0,fila2=0,fila3=0,fila4=0,fila5=0,fila6=0,
						fila7=0,fila8=0,fila9=0,fila10=0,fila11=0,fila12=0;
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
		
		
		Restriccion1 restricionf1 = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes.getValor() == null || inlechemes.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes.getValor());	
				double cantidadquesosem = inquesosem.getValor() == null || inquesosem.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem.getValor())*4.33;
				double cantidadmanteqsem = inmanteqsem.getValor() == null || inmanteqsem.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem.getValor())*4.33;
													
				if(cantidadlechemes < cantidadquesosem + cantidadmanteqsem)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf1a = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes.getValor() == null || inlechemes.getValor().isEmpty()  ? 0 : Double.parseDouble(inlechemes.getValor());	
				double cantidadquesodia = inquesodia.getValor() == null || inquesodia.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia.getValor()) * 30;
				double cantidadmanteqdia = inmanteqdia.getValor() == null || inmanteqdia.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia.getValor()) *30;
													
				if(cantidadlechemes < cantidadquesodia + cantidadmanteqdia)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		
		Restriccion1 restricionf2 = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes2.getValor() == null || inlechemes2.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes2.getValor());	
				double cantidadquesosem = inquesosem2.getValor() == null || inquesosem2.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem2.getValor())*4.33;
				double cantidadmanteqsem = inmanteqsem2.getValor() == null || inmanteqsem2.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem2.getValor())*4.33;
													
				if(cantidadlechemes < cantidadquesosem + cantidadmanteqsem)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf2a = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes2.getValor() == null || inlechemes2.getValor().isEmpty()  ? 0 : Double.parseDouble(inlechemes2.getValor());	
				double cantidadquesodia = inquesodia2.getValor() == null || inquesodia2.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia2.getValor()) * 30;
				double cantidadmanteqdia = inmanteqdia2.getValor() == null || inmanteqdia2.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia2.getValor()) *30;
													
				if(cantidadlechemes < cantidadquesodia + cantidadmanteqdia)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf3 = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes3.getValor() == null || inlechemes3.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes3.getValor());	
				double cantidadquesosem = inquesosem3.getValor() == null || inquesosem3.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem3.getValor())*4.33;
				double cantidadmanteqsem = inmanteqsem3.getValor() == null || inmanteqsem3.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem3.getValor())*4.33;
													
				if(cantidadlechemes < cantidadquesosem + cantidadmanteqsem)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf3a = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes3.getValor() == null || inlechemes3.getValor().isEmpty()  ? 0 : Double.parseDouble(inlechemes3.getValor());	
				double cantidadquesodia = inquesodia3.getValor() == null || inquesodia3.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia3.getValor()) * 30;
				double cantidadmanteqdia = inmanteqdia3.getValor() == null || inmanteqdia3.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia3.getValor()) *30;
													
				if(cantidadlechemes < cantidadquesodia + cantidadmanteqdia)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf4 = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes4.getValor() == null || inlechemes4.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes4.getValor());	
				double cantidadquesosem = inquesosem4.getValor() == null || inquesosem4.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem4.getValor())*4.33;
				double cantidadmanteqsem = inmanteqsem4.getValor() == null || inmanteqsem4.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem4.getValor())*4.33;
													
				if(cantidadlechemes < cantidadquesosem + cantidadmanteqsem)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf4a = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes4.getValor() == null || inlechemes4.getValor().isEmpty()  ? 0 : Double.parseDouble(inlechemes4.getValor());	
				double cantidadquesodia = inquesodia4.getValor() == null || inquesodia4.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia4.getValor()) * 30;
				double cantidadmanteqdia = inmanteqdia4.getValor() == null || inmanteqdia4.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia4.getValor()) *30;
													
				if(cantidadlechemes < cantidadquesodia + cantidadmanteqdia)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf5 = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes5.getValor() == null || inlechemes5.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes5.getValor());	
				double cantidadquesosem = inquesosem5.getValor() == null || inquesosem5.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem5.getValor())*4.33;
				double cantidadmanteqsem = inmanteqsem5.getValor() == null || inmanteqsem5.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem5.getValor())*4.33;
													
				if(cantidadlechemes < cantidadquesosem + cantidadmanteqsem)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf5a = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes5.getValor() == null || inlechemes5.getValor().isEmpty()  ? 0 : Double.parseDouble(inlechemes5.getValor());	
				double cantidadquesodia = inquesodia5.getValor() == null || inquesodia5.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia5.getValor()) * 30;
				double cantidadmanteqdia = inmanteqdia5.getValor() == null || inmanteqdia5.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia5.getValor()) *30;
													
				if(cantidadlechemes < cantidadquesodia + cantidadmanteqdia)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};

		Restriccion1 restricionf6 = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes6.getValor() == null || inlechemes6.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes6.getValor());	
				double cantidadquesosem = inquesosem6.getValor() == null || inquesosem6.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem6.getValor())*4.33;
				double cantidadmanteqsem = inmanteqsem6.getValor() == null || inmanteqsem6.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem6.getValor())*4.33;
													
				if(cantidadlechemes < cantidadquesosem + cantidadmanteqsem)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf6a = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes6.getValor() == null || inlechemes6.getValor().isEmpty()  ? 0 : Double.parseDouble(inlechemes6.getValor());	
				double cantidadquesodia = inquesodia6.getValor() == null || inquesodia6.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia6.getValor()) * 30;
				double cantidadmanteqdia = inmanteqdia6.getValor() == null || inmanteqdia6.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia6.getValor()) *30;
													
				if(cantidadlechemes < cantidadquesodia + cantidadmanteqdia)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf7 = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes7.getValor() == null || inlechemes7.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes7.getValor());	
				double cantidadquesosem = inquesosem7.getValor() == null || inquesosem7.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem7.getValor())*4.33;
				double cantidadmanteqsem = inmanteqsem7.getValor() == null || inmanteqsem7.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem7.getValor())*4.33;
													
				if(cantidadlechemes < cantidadquesosem + cantidadmanteqsem)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf7a = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes7.getValor() == null || inlechemes7.getValor().isEmpty()  ? 0 : Double.parseDouble(inlechemes7.getValor());	
				double cantidadquesodia = inquesodia7.getValor() == null || inquesodia7.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia7.getValor()) * 30;
				double cantidadmanteqdia = inmanteqdia7.getValor() == null || inmanteqdia7.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia7.getValor()) *30;
													
				if(cantidadlechemes < cantidadquesodia + cantidadmanteqdia)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf8 = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes8.getValor() == null || inlechemes8.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes8.getValor());	
				double cantidadquesosem = inquesosem8.getValor() == null || inquesosem8.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem8.getValor())*4.33;
				double cantidadmanteqsem = inmanteqsem8.getValor() == null || inmanteqsem8.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem8.getValor())*4.33;
													
				if(cantidadlechemes < cantidadquesosem + cantidadmanteqsem)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf8a = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes8.getValor() == null || inlechemes8.getValor().isEmpty()  ? 0 : Double.parseDouble(inlechemes8.getValor());	
				double cantidadquesodia = inquesodia8.getValor() == null || inquesodia8.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia8.getValor()) * 30;
				double cantidadmanteqdia = inmanteqdia8.getValor() == null || inmanteqdia8.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia8.getValor()) *30;
													
				if(cantidadlechemes < cantidadquesodia + cantidadmanteqdia)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf9 = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes9.getValor() == null || inlechemes9.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes9.getValor());	
				double cantidadquesosem = inquesosem9.getValor() == null || inquesosem9.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem9.getValor())*4.33;
				double cantidadmanteqsem = inmanteqsem9.getValor() == null || inmanteqsem9.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem9.getValor())*4.33;
													
				if(cantidadlechemes < cantidadquesosem + cantidadmanteqsem)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf9a = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes9.getValor() == null || inlechemes9.getValor().isEmpty()  ? 0 : Double.parseDouble(inlechemes9.getValor());	
				double cantidadquesodia = inquesodia9.getValor() == null || inquesodia9.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia9.getValor()) * 30;
				double cantidadmanteqdia = inmanteqdia9.getValor() == null || inmanteqdia9.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia9.getValor()) *30;
													
				if(cantidadlechemes < cantidadquesodia + cantidadmanteqdia)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf10 = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes10.getValor() == null || inlechemes10.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes10.getValor());	
				double cantidadquesosem = inquesosem10.getValor() == null || inquesosem10.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem10.getValor())*4.33;
				double cantidadmanteqsem = inmanteqsem10.getValor() == null || inmanteqsem10.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem10.getValor())*4.33;
													
				if(cantidadlechemes < cantidadquesosem + cantidadmanteqsem)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf10a = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes10.getValor() == null || inlechemes10.getValor().isEmpty()  ? 0 : Double.parseDouble(inlechemes10.getValor());	
				double cantidadquesodia = inquesodia10.getValor() == null || inquesodia10.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia10.getValor()) * 30;
				double cantidadmanteqdia = inmanteqdia10.getValor() == null || inmanteqdia10.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia10.getValor()) *30;
													
				if(cantidadlechemes < cantidadquesodia + cantidadmanteqdia)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf11 = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes11.getValor() == null || inlechemes11.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes11.getValor());	
				double cantidadquesosem = inquesosem11.getValor() == null || inquesosem11.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem11.getValor())*4.33;
				double cantidadmanteqsem = inmanteqsem11.getValor() == null || inmanteqsem11.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem11.getValor())*4.33;
													
				if(cantidadlechemes < cantidadquesosem + cantidadmanteqsem)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf11a = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes11.getValor() == null || inlechemes11.getValor().isEmpty()  ? 0 : Double.parseDouble(inlechemes11.getValor());	
				double cantidadquesodia = inquesodia11.getValor() == null || inquesodia11.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia11.getValor()) * 30;
				double cantidadmanteqdia = inmanteqdia11.getValor() == null || inmanteqdia11.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia11.getValor()) *30;
													
				if(cantidadlechemes < cantidadquesodia + cantidadmanteqdia)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf12 = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes12.getValor() == null || inlechemes12.getValor().isEmpty() ? 0 : Double.parseDouble(inlechemes12.getValor());	
				double cantidadquesosem = inquesosem12.getValor() == null || inquesosem12.getValor().isEmpty() ? 0 : Double.parseDouble(inquesosem12.getValor())*4.33;
				double cantidadmanteqsem = inmanteqsem12.getValor() == null || inmanteqsem12.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqsem12.getValor())*4.33;
													
				if(cantidadlechemes < cantidadquesosem + cantidadmanteqsem)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		Restriccion1 restricionf12a = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				double cantidadlechemes = inlechemes12.getValor() == null || inlechemes12.getValor().isEmpty()  ? 0 : Double.parseDouble(inlechemes12.getValor());	
				double cantidadquesodia = inquesodia12.getValor() == null || inquesodia12.getValor().isEmpty() ? 0 : Double.parseDouble(inquesodia12.getValor()) * 30;
				double cantidadmanteqdia = inmanteqdia12.getValor() == null || inmanteqdia12.getValor().isEmpty() ? 0 : Double.parseDouble(inmanteqdia12.getValor()) *30;
													
				if(cantidadlechemes < cantidadquesodia + cantidadmanteqdia)
					return "La cantidad ingresada supera a la cantidad mensual";
				
				return null;
			}
		};
		
		txtlechemes = iniciaCampo(txtlechemes);
		txtlechemes.setHint("mes");
		inlechemes = iniciaInput(txtlechemes, inlechemes, listener01a,null);
		txtlechedia = iniciaCampo(txtlechedia);
		txtlechedia.setHint("dia");
		inlechedia = iniciaInput(txtlechedia, inlechedia, listener01,null);
		txtlechesem = iniciaCampo(txtlechesem);
		txtlechesem.setHint("sem");
		inlechesem = iniciaInput(txtlechesem, inlechesem, listener01b,null);
		txtquesomes = iniciaCampo(txtquesomes);
		txtquesomes.setHint("mes");
		inquesomes = iniciaInput(txtquesomes, inquesomes, listener01aq,null);
		f.agregar("quesomes",inquesomes);
		txtquesodia = iniciaCampo(txtquesodia);
		txtquesodia.setHint("dia");
		inquesodia = iniciaInput(txtquesodia, inquesodia, listener01q,restricionf1a);
		f.agregar("quesodia",inquesodia);
		txtquesosem = iniciaCampo(txtquesosem);
		txtquesosem.setHint("sem");
		inquesosem = iniciaInput(txtquesosem, inquesosem, listener01bq,restricionf1);
		f.agregar("quesosemana",inquesosem);
		txtmanteqmes = iniciaCampo(txtmanteqmes);
		txtmanteqmes.setHint("mes");
		inmanteqmes = iniciaInput(txtmanteqmes, inmanteqmes, listener01am,null);
		f.agregar("mantequillames",inmanteqmes);
		txtmanteqdia = iniciaCampo(txtmanteqdia);
		txtmanteqdia.setHint("dia");
		inmanteqdia = iniciaInput(txtmanteqdia, inmanteqdia, listener01m,restricionf1a);
		f.agregar("mantequilladia",inmanteqdia);
		txtmanteqsem = iniciaCampo(txtmanteqsem);
		txtmanteqsem.setHint("sem");
		inmanteqsem = iniciaInput(txtmanteqsem, inmanteqsem, listener01bm,restricionf1);
		f.agregar("mantequillasemana",inmanteqsem);
		txttotalmesfila = iniciaCampo(txttotalmesfila);
		intotalmesfila = iniciaInput(txttotalmesfila, intotalmesfila, listener3,null);
		intotalmesfila.setSoloLectura(true);
		
		txtlechemes2 = iniciaCampo(txtlechemes2);
		txtlechemes2.setHint("mes");
		inlechemes2 = iniciaInput(txtlechemes2, inlechemes2, listener02a,null);
		txtlechedia2 = iniciaCampo(txtlechedia2);
		txtlechedia2.setHint("dia");
		inlechedia2 = iniciaInput(txtlechedia2, inlechedia2, listener02,null);
		txtlechesem2 = iniciaCampo(txtlechesem2);
		txtlechesem2.setHint("sem");
		inlechesem2 = iniciaInput(txtlechesem2, inlechesem2, listener02b,null);
		txtquesomes2 = iniciaCampo(txtquesomes2);
		txtquesomes2.setHint("mes");
		inquesomes2 = iniciaInput(txtquesomes2, inquesomes2, listener02aq,null);
		f.agregar("quesomes2",inquesomes2);
		txtquesodia2 = iniciaCampo(txtquesodia2);
		txtquesodia2.setHint("dia");
		inquesodia2 = iniciaInput(txtquesodia2, inquesodia2, listener02q,restricionf2a);
		f.agregar("quesodia2",inquesodia2);
		txtquesosem2 = iniciaCampo(txtquesosem2);
		txtquesosem2.setHint("sem");
		inquesosem2 = iniciaInput(txtquesosem2, inquesosem2, listener02bq,restricionf2);
		f.agregar("quesomes2",inquesosem2);
		txtmanteqmes2 = iniciaCampo(txtmanteqmes2);
		txtmanteqmes2.setHint("mes");
		inmanteqmes2 = iniciaInput(txtmanteqmes2, inmanteqmes2, listener02am,null);
		f.agregar("mantequillames2",inmanteqmes2);
		txtmanteqdia2 = iniciaCampo(txtmanteqdia2);
		txtmanteqdia2.setHint("dia");
		inmanteqdia2 = iniciaInput(txtmanteqdia2, inmanteqdia2, listener02m,restricionf2a);
		f.agregar("mantequilladia2",inmanteqdia2);
		txtmanteqsem2 = iniciaCampo(txtmanteqsem2);
		txtmanteqsem2.setHint("sem");
		inmanteqsem2 = iniciaInput(txtmanteqsem2, inmanteqsem2, listener02bm,restricionf2);
		f.agregar("mantequillasemana2",inmanteqsem2);
		txttotalmesfila2 = iniciaCampo(txttotalmesfila2);
		intotalmesfila2 = iniciaInput(txttotalmesfila2, intotalmesfila2, listener3,null);
		intotalmesfila2.setSoloLectura(true);
		
		txtlechemes3 = iniciaCampo(txtlechemes3);
		txtlechemes3.setHint("mes");
		inlechemes3 = iniciaInput(txtlechemes3, inlechemes3, listener03a,null);
		txtlechedia3 = iniciaCampo(txtlechedia3);
		txtlechedia3.setHint("dia");
		inlechedia3 = iniciaInput(txtlechedia3, inlechedia3, listener03,null);
		txtlechesem3 = iniciaCampo(txtlechesem3);
		txtlechesem3.setHint("sem");
		inlechesem3 = iniciaInput(txtlechesem3, inlechesem3, listener03b,null);
		txtquesomes3 = iniciaCampo(txtquesomes3);
		txtquesomes3.setHint("mes");
		inquesomes3 = iniciaInput(txtquesomes3, inquesomes3, listener03aq,null);
		f.agregar("quesomes3",inquesomes3);
		txtquesodia3 = iniciaCampo(txtquesodia3);
		txtquesodia3.setHint("dia");
		inquesodia3 = iniciaInput(txtquesodia3, inquesodia3, listener03q,restricionf3a);
		f.agregar("quesodia3",inquesodia3);
		txtquesosem3 = iniciaCampo(txtquesosem3);
		txtquesosem3.setHint("sem");
		inquesosem3 = iniciaInput(txtquesosem3, inquesosem3, listener03bq,restricionf3);
		f.agregar("quesosem3",inquesosem3);
		txtmanteqmes3 = iniciaCampo(txtmanteqmes3);
		txtmanteqmes3.setHint("mes");
		inmanteqmes3 = iniciaInput(txtmanteqmes3, inmanteqmes3, listener03am,null);
		f.agregar("mantequillames3",inmanteqmes3);
		txtmanteqdia3 = iniciaCampo(txtmanteqdia3);
		txtmanteqdia3.setHint("dia");
		inmanteqdia3 = iniciaInput(txtmanteqdia3, inmanteqdia3, listener03m,restricionf3a);
		f.agregar("inmantequilladia3",inmanteqdia3);
		txtmanteqsem3 = iniciaCampo(txtmanteqsem3);
		txtmanteqsem3.setHint("sem");
		inmanteqsem3 = iniciaInput(txtmanteqsem3, inmanteqsem3, listener03bm,restricionf3);
		f.agregar("inmantequillasemana3",inmanteqsem3);
		txttotalmesfila3 = iniciaCampo(txttotalmesfila3);
		intotalmesfila3 = iniciaInput(txttotalmesfila3, intotalmesfila3, listener3,null);
		intotalmesfila3.setSoloLectura(true);
		
		txtlechemes4 = iniciaCampo(txtlechemes4);
		txtlechemes4.setHint("mes");
		inlechemes4 = iniciaInput(txtlechemes4, inlechemes4, listener04a,null);
		txtlechedia4 = iniciaCampo(txtlechedia4);
		txtlechedia4.setHint("dia");
		inlechedia4 = iniciaInput(txtlechedia4, inlechedia4, listener04,null);
		txtlechesem4 = iniciaCampo(txtlechesem4);
		txtlechesem4.setHint("sem");
		inlechesem4 = iniciaInput(txtlechesem4, inlechesem4, listener04b,null);
		txtquesomes4 = iniciaCampo(txtquesomes4);
		txtquesomes4.setHint("mes");
		inquesomes4 = iniciaInput(txtquesomes4, inquesomes4, listener04aq,null);
		f.agregar("quesomes4",inquesomes4);
		txtquesodia4 = iniciaCampo(txtquesodia4);
		txtquesodia4.setHint("dia");
		inquesodia4 = iniciaInput(txtquesodia4, inquesodia4, listener04q,restricionf4a);
		f.agregar("quesodia4",inquesodia4);
		txtquesosem4 = iniciaCampo(txtquesosem4);
		txtquesosem4.setHint("sem");
		inquesosem4 = iniciaInput(txtquesosem4, inquesosem4, listener04bq,restricionf4);
		f.agregar("quesosem4",inquesosem4);
		txtmanteqmes4 = iniciaCampo(txtmanteqmes4);
		txtmanteqmes4.setHint("mes");
		inmanteqmes4 = iniciaInput(txtmanteqmes4, inmanteqmes4, listener04am,null);
		f.agregar("mantequillames4",inmanteqmes4);
		txtmanteqdia4 = iniciaCampo(txtmanteqdia4);
		txtmanteqdia4.setHint("dia");
		inmanteqdia4 = iniciaInput(txtmanteqdia4, inmanteqdia4, listener04m,restricionf4a);
		f.agregar("mantequilladia4",inmanteqdia4);
		txtmanteqsem4 = iniciaCampo(txtmanteqsem4);
		txtmanteqsem4.setHint("sem");
		inmanteqsem4 = iniciaInput(txtmanteqsem4, inmanteqsem4, listener04bm,restricionf1);
		f.agregar("mantequillasemana4",inmanteqsem4);
		txttotalmesfila4 = iniciaCampo(txttotalmesfila4);
		intotalmesfila4 = iniciaInput(txttotalmesfila4, intotalmesfila4, listener3,null);
		intotalmesfila4.setSoloLectura(true);
		
		txtlechemes5 = iniciaCampo(txtlechemes5);
		txtlechemes5.setHint("mes");
		inlechemes5 = iniciaInput(txtlechemes5, inlechemes5, listener05a,null);
		txtlechedia5 = iniciaCampo(txtlechedia5);		
		txtlechedia5.setHint("dia");
		inlechedia5 = iniciaInput(txtlechedia5, inlechedia5, listener05,null);
		txtlechesem5 = iniciaCampo(txtlechesem5);
		txtlechesem5.setHint("sem");
		inlechesem5 = iniciaInput(txtlechesem5, inlechesem5, listener05b,null);
		txtquesomes5 = iniciaCampo(txtquesomes5);
		txtquesomes5.setHint("mes");
		inquesomes5 = iniciaInput(txtquesomes5, inquesomes5, listener05aq,null);
		f.agregar("quesomes5",inquesomes5);
		txtquesodia5 = iniciaCampo(txtquesodia5);
		txtquesodia5.setHint("dia");
		inquesodia5 = iniciaInput(txtquesodia5, inquesodia5, listener05q,restricionf5a);
		f.agregar("quesodia5",inquesodia5);
		txtquesosem5 = iniciaCampo(txtquesosem5);
		txtquesosem5.setHint("sem");
		inquesosem5 = iniciaInput(txtquesosem5, inquesosem5, listener05bq,restricionf5);
		f.agregar("quesosem5",inquesosem5);
		txtmanteqmes5 = iniciaCampo(txtmanteqmes5);
		txtmanteqmes5.setHint("mes");
		inmanteqmes5 = iniciaInput(txtmanteqmes5, inmanteqmes5, listener05am,null);
		f.agregar("mantequillames5",inmanteqmes5);
		txtmanteqdia5 = iniciaCampo(txtmanteqdia5);
		txtmanteqdia5.setHint("dia");
		inmanteqdia5 = iniciaInput(txtmanteqdia5, inmanteqdia5, listener05m,restricionf5a);
		f.agregar("mantequilladia5",inmanteqdia5);
		txtmanteqsem5 = iniciaCampo(txtmanteqsem5);
		txtmanteqsem5.setHint("sem");
		inmanteqsem5 = iniciaInput(txtmanteqsem5, inmanteqsem5, listener05bm,restricionf5);
		f.agregar("inmantequillasemana5",inmanteqsem5);
		txttotalmesfila5 = iniciaCampo(txttotalmesfila5);
		intotalmesfila5 = iniciaInput(txttotalmesfila5, intotalmesfila5, listener3,null);
		intotalmesfila5.setSoloLectura(true);
		
		txtlechemes6 = iniciaCampo(txtlechemes6);
		txtlechemes6.setHint("mes");
		inlechemes6 = iniciaInput(txtlechemes6, inlechemes6, listener06a,null);
		txtlechedia6 = iniciaCampo(txtlechedia6);
		txtlechedia6.setHint("dia");
		inlechedia6 = iniciaInput(txtlechedia6, inlechedia6, listener06,null);
		txtlechesem6 = iniciaCampo(txtlechesem6);
		txtlechesem6.setHint("sem");
		inlechesem6 = iniciaInput(txtlechesem6, inlechesem6, listener06b,null);
		txtquesomes6 = iniciaCampo(txtquesomes6);
		txtquesomes6.setHint("mes");
		inquesomes6 = iniciaInput(txtquesomes6, inquesomes6, listener06aq,null);
		f.agregar("quesomes6",inquesomes6);
		txtquesodia6 = iniciaCampo(txtquesodia6);
		txtquesodia6.setHint("dia");
		inquesodia6 = iniciaInput(txtquesodia6, inquesodia6, listener06q,restricionf6a);
		f.agregar("quesodia6",inquesodia6);
		txtquesosem6 = iniciaCampo(txtquesosem6);
		txtquesosem6.setHint("sem");
		inquesosem6 = iniciaInput(txtquesosem6, inquesosem6, listener06bq,restricionf6);
		f.agregar("quesosem6",inquesosem6);
		txtmanteqmes6 = iniciaCampo(txtmanteqmes6);
		txtmanteqmes6.setHint("mes");
		inmanteqmes6 = iniciaInput(txtmanteqmes6, inmanteqmes6, listener06am,null);
		f.agregar("mantequillames6",inmanteqmes6);
		txtmanteqdia6 = iniciaCampo(txtmanteqdia6);
		txtmanteqdia6.setHint("dia");
		inmanteqdia6 = iniciaInput(txtmanteqdia6, inmanteqdia6, listener06m,restricionf6a);
		f.agregar("mantequilladia6",inmanteqdia6);
		txtmanteqsem6 = iniciaCampo(txtmanteqsem6);
		txtmanteqsem6.setHint("sem");
		inmanteqsem6 = iniciaInput(txtmanteqsem6, inmanteqsem6, listener06bm,restricionf6);
		f.agregar("mantequillasemana6",inmanteqsem6);
		txttotalmesfila6 = iniciaCampo(txttotalmesfila6);
		intotalmesfila6 = iniciaInput(txttotalmesfila6, intotalmesfila6, listener3,null);
		intotalmesfila6.setSoloLectura(true);
		
		txtlechemes7 = iniciaCampo(txtlechemes7);
		txtlechemes7.setHint("mes");
		inlechemes7 = iniciaInput(txtlechemes7, inlechemes7, listener07a,null);
		txtlechedia7 = iniciaCampo(txtlechedia7);
		txtlechedia7.setHint("dia");
		inlechedia7 = iniciaInput(txtlechedia7, inlechedia7, listener07,null);
		txtlechesem7 = iniciaCampo(txtlechesem7);
		txtlechesem7.setHint("sem");
		inlechesem7 = iniciaInput(txtlechesem7, inlechesem7, listener07b,null);
		txtquesomes7 = iniciaCampo(txtquesomes7);
		txtquesomes7.setHint("mes");
		inquesomes7 = iniciaInput(txtquesomes7, inquesomes7, listener07aq,null);
		f.agregar("quesomes7",inquesomes7);
		txtquesodia7 = iniciaCampo(txtquesodia7);
		txtquesodia7.setHint("dia");
		inquesodia7 = iniciaInput(txtquesodia7, inquesodia7, listener07q,restricionf7a);
		f.agregar("quesodia7",inquesodia7);
		txtquesosem7 = iniciaCampo(txtquesosem7);
		txtquesosem7.setHint("sem");
		inquesosem7 = iniciaInput(txtquesosem7, inquesosem7, listener07bq,restricionf7);
		f.agregar("quesosem7",inquesosem7);
		txtmanteqmes7 = iniciaCampo(txtmanteqmes7);
		txtmanteqmes7.setHint("mes");
		inmanteqmes7 = iniciaInput(txtmanteqmes7, inmanteqmes7, listener07am,null);
		f.agregar("mantequillames7",inmanteqmes7);
		txtmanteqdia7 = iniciaCampo(txtmanteqdia7);
		txtmanteqdia7.setHint("dia");
		inmanteqdia7 = iniciaInput(txtmanteqdia7, inmanteqdia7, listener07m,restricionf7a);
		f.agregar("mantequilladia7",inmanteqdia7);
		txtmanteqsem7 = iniciaCampo(txtmanteqsem7);
		txtmanteqsem7.setHint("sem");
		inmanteqsem7 = iniciaInput(txtmanteqsem7, inmanteqsem7, listener07bm,restricionf7);
		f.agregar("mantequillasemana7",inmanteqsem7);
		txttotalmesfila7 = iniciaCampo(txttotalmesfila7);
		intotalmesfila7 = iniciaInput(txttotalmesfila7, intotalmesfila7, listener3,null);
		intotalmesfila7.setSoloLectura(true);
		
		txtlechemes8 = iniciaCampo(txtlechemes8);
		txtlechemes8.setHint("mes");
		inlechemes8 = iniciaInput(txtlechemes8, inlechemes8, listener08a,null);
		txtlechedia8 = iniciaCampo(txtlechedia8);
		txtlechedia8.setHint("dia");
		inlechedia8 = iniciaInput(txtlechedia8, inlechedia8, listener08,null);
		txtlechesem8 = iniciaCampo(txtlechesem8);
		txtlechesem8.setHint("sem");
		inlechesem8 = iniciaInput(txtlechesem8, inlechesem8, listener08b,null);
		txtquesomes8 = iniciaCampo(txtquesomes8);
		txtquesomes8.setHint("mes");
		inquesomes8 = iniciaInput(txtquesomes8, inquesomes8, listener08aq,null);
		f.agregar("quesomes8",inquesomes8);
		txtquesodia8 = iniciaCampo(txtquesodia8);
		txtquesodia8.setHint("dia");
		inquesodia8 = iniciaInput(txtquesodia8, inquesodia8, listener08q,restricionf8a);
		f.agregar("quesodia8",inquesodia8);
		txtquesosem8 = iniciaCampo(txtquesosem8);
		txtquesosem8.setHint("sem");
		inquesosem8 = iniciaInput(txtquesosem8, inquesosem8, listener08bq,restricionf8);
		f.agregar("quesosem8",inquesosem8);
		txtmanteqmes8 = iniciaCampo(txtmanteqmes8);
		txtmanteqmes8.setHint("mes");
		inmanteqmes8 = iniciaInput(txtmanteqmes8, inmanteqmes8, listener08am,null);
		f.agregar("mantequillames8",inmanteqmes8);
		txtmanteqdia8 = iniciaCampo(txtmanteqdia8);
		txtmanteqdia8.setHint("dia");
		inmanteqdia8 = iniciaInput(txtmanteqdia8, inmanteqdia8, listener08m,restricionf8a);
		f.agregar("mantequilladia8",inmanteqdia8);
		txtmanteqsem8 = iniciaCampo(txtmanteqsem8);
		txtmanteqsem8.setHint("sem");
		inmanteqsem8 = iniciaInput(txtmanteqsem8, inmanteqsem8, listener08bm,restricionf8);
		f.agregar("mantequillasemana8",inmanteqsem8);
		txttotalmesfila8 = iniciaCampo(txttotalmesfila8);
		intotalmesfila8 = iniciaInput(txttotalmesfila8, intotalmesfila8, listener3,null);
		intotalmesfila8.setSoloLectura(true);
		
		txtlechemes9 = iniciaCampo(txtlechemes9);
		txtlechemes9.setHint("mes");
		inlechemes9 = iniciaInput(txtlechemes9, inlechemes9, listener09a,null);
		txtlechedia9 = iniciaCampo(txtlechedia9);
		txtlechedia9.setHint("dia");
		inlechedia9 = iniciaInput(txtlechedia9, inlechedia9, listener09,null);
		txtlechesem9 = iniciaCampo(txtlechesem9);
		txtlechesem9.setHint("sem");
		inlechesem9 = iniciaInput(txtlechesem9, inlechesem9, listener09b,null);
		txtquesomes9 = iniciaCampo(txtquesomes9);
		txtquesomes9.setHint("mes");
		inquesomes9 = iniciaInput(txtquesomes9, inquesomes9, listener09aq,null);
		f.agregar("quesomes9",inquesomes9);
		txtquesodia9 = iniciaCampo(txtquesodia9);
		txtquesodia9.setHint("dia");
		inquesodia9 = iniciaInput(txtquesodia9, inquesodia9, listener09q,restricionf9a);
		f.agregar("quesodia9",inquesodia9);
		txtquesosem9 = iniciaCampo(txtquesosem9);
		txtquesosem9.setHint("sem");
		inquesosem9 = iniciaInput(txtquesosem9, inquesosem9, listener09bq,restricionf9);
		f.agregar("quesosem9",inquesosem9);
		txtmanteqmes9 = iniciaCampo(txtmanteqmes9);
		txtmanteqmes9.setHint("mes");
		inmanteqmes9 = iniciaInput(txtmanteqmes9, inmanteqmes9, listener09am,null);
		f.agregar("manteqmes9",inmanteqmes9);
		txtmanteqdia9 = iniciaCampo(txtmanteqdia9);
		txtmanteqdia9.setHint("dia");
		inmanteqdia9 = iniciaInput(txtmanteqdia9, inmanteqdia9, listener09m,restricionf9a);
		f.agregar("manteqdia9",inmanteqdia9);
		txtmanteqsem9 = iniciaCampo(txtmanteqsem9);
		txtmanteqsem9.setHint("sem");
		inmanteqsem9 = iniciaInput(txtmanteqsem9, inmanteqsem9, listener09bm,restricionf9);
		f.agregar("mantequillasemana9",inmanteqsem9);
		txttotalmesfila9 = iniciaCampo(txttotalmesfila9);
		intotalmesfila9 = iniciaInput(txttotalmesfila9, intotalmesfila9, listener3,null);
		intotalmesfila9.setSoloLectura(true);
		
		txtlechemes10 = iniciaCampo(txtlechemes10);
		txtlechemes10.setHint("mes");
		inlechemes10 = iniciaInput(txtlechemes10, inlechemes10, listener010a,null);
		txtlechedia10 = iniciaCampo(txtlechedia10);
		txtlechedia10.setHint("dia");
		inlechedia10 = iniciaInput(txtlechedia10, inlechedia10, listener010,null);
		txtlechesem10 = iniciaCampo(txtlechesem10);
		txtlechesem10.setHint("sem");
		inlechesem10 = iniciaInput(txtlechesem10, inlechesem10, listener010b,null);
		txtquesomes10 = iniciaCampo(txtquesomes10);
		txtquesomes10.setHint("mes");
		inquesomes10 = iniciaInput(txtquesomes10, inquesomes10, listener010aq,null);
		f.agregar("quesomes10",inquesomes10);
		txtquesodia10 = iniciaCampo(txtquesodia10);
		txtquesodia10.setHint("dia");
		inquesodia10 = iniciaInput(txtquesodia10, inquesodia10, listener010q,restricionf10a);
		f.agregar("quesodia10",inquesodia10);
		txtquesosem10 = iniciaCampo(txtquesosem10);
		txtquesosem10.setHint("sem");
		inquesosem10 = iniciaInput(txtquesosem10, inquesosem10, listener010bq,restricionf10);
		f.agregar("quesosem10",inquesosem10);
		txtmanteqmes10 = iniciaCampo(txtmanteqmes10);
		txtmanteqmes10.setHint("mes");
		inmanteqmes10 = iniciaInput(txtmanteqmes10, inmanteqmes10, listener010am,null);
		f.agregar("manteqmes10",inmanteqmes10);
		txtmanteqdia10 = iniciaCampo(txtmanteqdia10);
		txtmanteqdia10.setHint("dia");
		inmanteqdia10 = iniciaInput(txtmanteqdia10, inmanteqdia10, listener010m,restricionf10a);
		f.agregar("manteqdia10",inmanteqdia10);
		txtmanteqsem10 = iniciaCampo(txtmanteqsem10);
		txtmanteqsem10.setHint("sem");
		inmanteqsem10 = iniciaInput(txtmanteqsem10, inmanteqsem10, listener010bm,restricionf10);
		f.agregar("manteqsem10",inmanteqsem10);
		txttotalmesfila10 = iniciaCampo(txttotalmesfila10);
		intotalmesfila10 = iniciaInput(txttotalmesfila10, intotalmesfila10, listener3,null);
		intotalmesfila10.setSoloLectura(true);
		
		txtlechemes11 = iniciaCampo(txtlechemes11);
		txtlechemes11.setHint("mes");
		inlechemes11 = iniciaInput(txtlechemes11, inlechemes11, listener011a,null);
		txtlechedia11 = iniciaCampo(txtlechedia11);
		txtlechedia11.setHint("dia");
		inlechedia11 = iniciaInput(txtlechedia11, inlechedia11, listener011,null);
		txtlechesem11 = iniciaCampo(txtlechesem11);
		txtlechesem11.setHint("sem");
		inlechesem11 = iniciaInput(txtlechesem11, inlechesem11, listener011b,null);
		txtquesomes11 = iniciaCampo(txtquesomes11);
		txtquesomes11.setHint("mes");
		inquesomes11 = iniciaInput(txtquesomes11, inquesomes11, listener011aq,null);
		f.agregar("quesomes11",inquesomes11);
		txtquesodia11 = iniciaCampo(txtquesodia11);
		txtquesodia11.setHint("dia");
		inquesodia11 = iniciaInput(txtquesodia11, inquesodia11, listener011q,restricionf11a);
		f.agregar("quesodia11",inquesodia11);
		txtquesosem11 = iniciaCampo(txtquesosem11);
		txtquesosem11.setHint("sem");
		inquesosem11 = iniciaInput(txtquesosem11, inquesosem11, listener011bq,restricionf11);
		f.agregar("quesosem11",inquesosem11);
		txtmanteqmes11 = iniciaCampo(txtmanteqmes11);
		txtmanteqmes11.setHint("mes");
		inmanteqmes11 = iniciaInput(txtmanteqmes11, inmanteqmes11, listener011am,null);
		f.agregar("manteqmes11",inmanteqmes11);
		txtmanteqdia11 = iniciaCampo(txtmanteqdia11);
		txtmanteqdia11.setHint("dia");
		inmanteqdia11 = iniciaInput(txtmanteqdia11, inmanteqdia11, listener011m,restricionf11a);
		f.agregar("manteqdia11",inmanteqdia11);
		txtmanteqsem11 = iniciaCampo(txtmanteqsem11);
		txtmanteqsem11.setHint("sem");
		inmanteqsem11 = iniciaInput(txtmanteqsem11, inmanteqsem11, listener011bm,restricionf11);
		f.agregar("inmantequillasemana11",inmanteqsem11);
		txttotalmesfila11 = iniciaCampo(txttotalmesfila11);
		intotalmesfila11 = iniciaInput(txttotalmesfila11, intotalmesfila11, listener3,null);
		intotalmesfila11.setSoloLectura(true);
		
		txtlechemes12 = iniciaCampo(txtlechemes12);
		txtlechemes12.setHint("mes");
		inlechemes12 = iniciaInput(txtlechemes12, inlechemes12, listener012a,null);
		txtlechedia12 = iniciaCampo(txtlechedia12);
		txtlechedia12.setHint("dia");
		inlechedia12 = iniciaInput(txtlechedia12, inlechedia12, listener012,null);
		txtlechesem12 = iniciaCampo(txtlechesem12);
		txtlechesem12.setHint("sem");
		inlechesem12 = iniciaInput(txtlechesem12, inlechesem12, listener012b,null);
		txtquesomes12 = iniciaCampo(txtquesomes12);
		txtquesomes12.setHint("mes");
		inquesomes12 = iniciaInput(txtquesomes12, inquesomes12, listener012aq,null);
		f.agregar("quesomes12",inquesomes12);
		txtquesodia12 = iniciaCampo(txtquesodia12);
		txtquesodia12.setHint("dia");
		inquesodia12 = iniciaInput(txtquesodia12, inquesodia12, listener012q,restricionf12a);
		f.agregar("quesodia12",inquesodia12);
		txtquesosem12 = iniciaCampo(txtquesosem12);
		txtquesosem12.setHint("sem");
		inquesosem12 = iniciaInput(txtquesosem12, inquesosem12, listener012bq,restricionf12);
		f.agregar("quesosem12",inquesosem12);
		txtmanteqmes12 = iniciaCampo(txtmanteqmes12);
		txtmanteqmes12.setHint("mes");
		inmanteqmes12 = iniciaInput(txtmanteqmes12, inmanteqmes12, listener012am,null);
		f.agregar("manteqmes12",inmanteqmes12);
		txtmanteqdia12 = iniciaCampo(txtmanteqdia12);
		txtmanteqdia12.setHint("dia");
		inmanteqdia12 = iniciaInput(txtmanteqdia12, inmanteqdia12, listener012m,restricionf12a);
		f.agregar("manteqdia12",inmanteqdia12);
		txtmanteqsem12 = iniciaCampo(txtmanteqsem12);
		txtmanteqsem12.setHint("sem");
		inmanteqsem12 = iniciaInput(txtmanteqsem12, inmanteqsem12, listener012bm,restricionf12);
		f.agregar("mantequillasemana12",inmanteqsem12);
		txttotalmesfila12 = iniciaCampo(txttotalmesfila12);
		intotalmesfila12 = iniciaInput(txttotalmesfila12, intotalmesfila12, listener3,null);
		intotalmesfila12.setSoloLectura(true);
		
		cargarMes();
		
		txttotal = new DecimalField(getActivity()).decimales(2);
		configuraDecimalFieldTotal(txttotal);
		intotal = new DecimalFieldInput(txttotal);		
		intotal.setSoloLectura(true);
		
		grid2600detalle = gridComponent();
		
		grid2600detalle.agregarLabelComponent(0, altoComponente, 80);
		LabelComponent lbla = getLabel();
		lbla.setText("Leche");
		grid2600detalle.addComponent(3,lbla);
		
		if(productoqueso!=null) {
		LabelComponent lbl2a = getLabel();
		lbl2a.setText("Destina Queso");
		grid2600detalle.addComponent(3,lbl2a);
		}
		if(productomanteq!=null) {
		LabelComponent lbl3a = getLabel();
		lbl3a.setText("Destina Mant.");
		grid2600detalle.addComponent(3,lbl3a);
		}
		
		LabelComponent lbl4a= getLabel();
		lbl4a.setText("");
		grid2600detalle.addComponent(lbl4a);
			
		grid2600detalle.agregarLabelComponent(0, altoComponente, 80);
		LabelComponent lbl = getLabel();
		lbl.setText("Mes");
		grid2600detalle.addComponent(lbl);
		
		LabelComponent lbl8 = getLabel();
		lbl8.setText("Sem.");
		grid2600detalle.addComponent(lbl8);
		
		LabelComponent lbl2 = getLabel();
		lbl2.setText("dia");
		grid2600detalle.addComponent(lbl2);
		
		if(productoqueso!=null) {
		LabelComponent lbl3 = getLabel();
		lbl3.setText("Mes");
		grid2600detalle.addComponent(lbl3);
		LabelComponent lbl9 = getLabel();
		lbl9.setText("Sem.");
		grid2600detalle.addComponent(lbl9);
		LabelComponent lbl4 = getLabel();
		lbl4.setText("dia");
		grid2600detalle.addComponent(lbl4);
		}
		
		if(productomanteq!=null) {
		LabelComponent lbl5 = getLabel();
		lbl5.setText("Mes");
		grid2600detalle.addComponent(lbl5);
		LabelComponent lbl10 = getLabel();
		lbl10.setText("Sem.");
		grid2600detalle.addComponent(lbl10);
		LabelComponent lbl6 = getLabel();
		lbl6.setText("dia");
		grid2600detalle.addComponent(lbl6);
		}
		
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
			grid2600detalle.addComponent(txtlechesem);
			grid2600detalle.addComponent(txtlechedia);
			
			if(productoqueso!=null) {
			grid2600detalle.addComponent(txtquesomes);
			grid2600detalle.addComponent(txtquesosem);
			grid2600detalle.addComponent(txtquesodia);
			}
			if(productomanteq!=null){
			grid2600detalle.addComponent(txtmanteqmes);	
			grid2600detalle.addComponent(txtmanteqsem);
			grid2600detalle.addComponent(txtmanteqdia);
			}
			grid2600detalle.addComponent(txttotalmesfila);
			
			grid2600detalle.agregarLabelComponent(etiquetames[1],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes2);
			grid2600detalle.addComponent(txtlechesem2);
			grid2600detalle.addComponent(txtlechedia2);
			
			if(productoqueso!=null) {
				grid2600detalle.addComponent(txtquesomes2);
				grid2600detalle.addComponent(txtquesosem2);
				grid2600detalle.addComponent(txtquesodia2);
			}
	
			if(productomanteq!=null){
			grid2600detalle.addComponent(txtmanteqmes2);
			grid2600detalle.addComponent(txtmanteqsem2);
			grid2600detalle.addComponent(txtmanteqdia2);
				
			}

			grid2600detalle.addComponent(txttotalmesfila2);
			
			grid2600detalle.agregarLabelComponent(etiquetames[2],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes3);
			grid2600detalle.addComponent(txtlechesem3);
			grid2600detalle.addComponent(txtlechedia3);
			if(productoqueso!=null) {
			grid2600detalle.addComponent(txtquesomes3);
			grid2600detalle.addComponent(txtquesosem3);
			grid2600detalle.addComponent(txtquesodia3);
			}
			if(productomanteq!=null){
			grid2600detalle.addComponent(txtmanteqmes3);
			grid2600detalle.addComponent(txtmanteqsem3);
			grid2600detalle.addComponent(txtmanteqdia3);
			}
			grid2600detalle.addComponent(txttotalmesfila3);
			
			grid2600detalle.agregarLabelComponent(etiquetames[3],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes4);
			grid2600detalle.addComponent(txtlechesem4);
			grid2600detalle.addComponent(txtlechedia4);
			if(productoqueso!=null) {
			grid2600detalle.addComponent(txtquesomes4);
			grid2600detalle.addComponent(txtquesosem4);
			grid2600detalle.addComponent(txtquesodia4);
			}
			if(productomanteq!=null){
			grid2600detalle.addComponent(txtmanteqmes4);
			grid2600detalle.addComponent(txtmanteqsem4);
			grid2600detalle.addComponent(txtmanteqdia4);
			}
			grid2600detalle.addComponent(txttotalmesfila4);
			
			grid2600detalle.agregarLabelComponent(etiquetames[4],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes5);
			grid2600detalle.addComponent(txtlechesem5);
			grid2600detalle.addComponent(txtlechedia5);
			if(productoqueso!=null) {
			grid2600detalle.addComponent(txtquesomes5);
			grid2600detalle.addComponent(txtquesosem5);
			grid2600detalle.addComponent(txtquesodia5);
			}
			if(productomanteq!=null){
			grid2600detalle.addComponent(txtmanteqmes5);
			grid2600detalle.addComponent(txtmanteqsem5);
			grid2600detalle.addComponent(txtmanteqdia5);
			}
			grid2600detalle.addComponent(txttotalmesfila5);
		
			grid2600detalle.agregarLabelComponent(etiquetames[5],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes6);
			grid2600detalle.addComponent(txtlechesem6);
			grid2600detalle.addComponent(txtlechedia6);
			if(productoqueso!=null) {
			grid2600detalle.addComponent(txtquesomes6);
			grid2600detalle.addComponent(txtquesosem6);
			grid2600detalle.addComponent(txtquesodia6);
			}
			if(productomanteq!=null){
			grid2600detalle.addComponent(txtmanteqmes6);
			grid2600detalle.addComponent(txtmanteqsem6);
			grid2600detalle.addComponent(txtmanteqdia6);
			}
			grid2600detalle.addComponent(txttotalmesfila6);
			
			grid2600detalle.agregarLabelComponent(etiquetames[6],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes7);
			grid2600detalle.addComponent(txtlechesem7);
			grid2600detalle.addComponent(txtlechedia7);
			if(productoqueso!=null) {
			grid2600detalle.addComponent(txtquesomes7);
			grid2600detalle.addComponent(txtquesosem7);
			grid2600detalle.addComponent(txtquesodia7);
			}
			if(productomanteq!=null){
			grid2600detalle.addComponent(txtmanteqmes7);
			grid2600detalle.addComponent(txtmanteqsem7);
			grid2600detalle.addComponent(txtmanteqdia7);
			}
			grid2600detalle.addComponent(txttotalmesfila7);
			
			grid2600detalle.agregarLabelComponent(etiquetames[7],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes8);
			grid2600detalle.addComponent(txtlechesem8);
			grid2600detalle.addComponent(txtlechedia8);
			if(productoqueso!=null) {
			grid2600detalle.addComponent(txtquesomes8);
			grid2600detalle.addComponent(txtquesosem8);
			grid2600detalle.addComponent(txtquesodia8);
			}
			if(productomanteq!=null){
			grid2600detalle.addComponent(txtmanteqmes8);
			grid2600detalle.addComponent(txtmanteqsem8);
			grid2600detalle.addComponent(txtmanteqdia8);
			}
			grid2600detalle.addComponent(txttotalmesfila8);
			
			grid2600detalle.agregarLabelComponent(etiquetames[8],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes9);
			grid2600detalle.addComponent(txtlechesem9);
			grid2600detalle.addComponent(txtlechedia9);
			if(productoqueso!=null) {
			grid2600detalle.addComponent(txtquesomes9);
			grid2600detalle.addComponent(txtquesosem9);
			grid2600detalle.addComponent(txtquesodia9);
			}
			if(productomanteq!=null){
			grid2600detalle.addComponent(txtmanteqmes9);
			grid2600detalle.addComponent(txtmanteqsem9);
			grid2600detalle.addComponent(txtmanteqdia9);
			}
			grid2600detalle.addComponent(txttotalmesfila9);
			
			grid2600detalle.agregarLabelComponent(etiquetames[9],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes10);
			grid2600detalle.addComponent(txtlechesem10);
			grid2600detalle.addComponent(txtlechedia10);
			if(productoqueso!=null) {
			grid2600detalle.addComponent(txtquesomes10);
			grid2600detalle.addComponent(txtquesosem10);
			grid2600detalle.addComponent(txtquesodia10);
			}
			if(productomanteq!=null){
			grid2600detalle.addComponent(txtmanteqmes10);
			grid2600detalle.addComponent(txtmanteqsem10);
			grid2600detalle.addComponent(txtmanteqdia10);
			}
			grid2600detalle.addComponent(txttotalmesfila10);
			
			grid2600detalle.agregarLabelComponent(etiquetames[10],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes11);
			grid2600detalle.addComponent(txtlechesem11);
			grid2600detalle.addComponent(txtlechedia11);
			if(productoqueso!=null) {
			grid2600detalle.addComponent(txtquesomes11);
			grid2600detalle.addComponent(txtquesosem11);
			grid2600detalle.addComponent(txtquesodia11);
			}
			if(productomanteq!=null){
			grid2600detalle.addComponent(txtmanteqmes11);
			grid2600detalle.addComponent(txtmanteqsem11);
			grid2600detalle.addComponent(txtmanteqdia11);
			}
			grid2600detalle.addComponent(txttotalmesfila11);
			
			grid2600detalle.agregarLabelComponent(etiquetames[11],altoComponente,80);
			grid2600detalle.addComponent(txtlechemes12);
			grid2600detalle.addComponent(txtlechesem12);
			grid2600detalle.addComponent(txtlechedia12);
			if(productoqueso!=null) {
			grid2600detalle.addComponent(txtquesomes12);
			grid2600detalle.addComponent(txtquesosem12);
			grid2600detalle.addComponent(txtquesodia12);
			}
			if(productomanteq!=null){
			grid2600detalle.addComponent(txtmanteqmes12);
			grid2600detalle.addComponent(txtmanteqsem12);
			grid2600detalle.addComponent(txtmanteqdia12);
			}
			grid2600detalle.addComponent(txttotalmesfila12);
			
	}
	
	public void cargarMes() throws SQLException, ParseException {	
		etiquetames= new String[12];
		int meses[] = {R.string.campoena02_cap_2600_enero,R.string.campoena02_cap_2600_febrero,R.string.campoena02_cap_2600_marzo,
				R.string.campoena02_cap_2600_abril,R.string.campoena02_cap_2600_mayo,R.string.campoena02_cap_2600_junio,
				R.string.campoena02_cap_2600_julio,R.string.campoena02_cap_2600_agosto,R.string.campoena02_cap_2600_septiembre,
				R.string.campoena02_cap_2600_octubre,R.string.campoena02_cap_2600_noviembre,R.string.campoena02_cap_2600_diciembre};
		
		CAMPOENA02_FECHAVISITA cap02visita =  enaho02Service.findFechaVisitaEntityByHogar(fragmento.miembro);
		//Date d = new Date();
		
		Calendar c = Calendar.getInstance();
		
		int mes_actual;
		int anho_actual;
		if(cap02visita==null)
			{ mes_actual =  c.get(Calendar.MONTH)+1;
			anho_actual =  c.get(Calendar.YEAR)-1;
			
			}
		else {						
			//mes_actual =  Integer.parseInt(cap02visita.dmes);
			//anho_actual =  Integer.parseInt(cap02visita.danio)-1;
			
			c.setTime(FechaCapituloUtil.getFecha(cap02visita.fecha_visita));
			mes_actual =  c.get(Calendar.MONTH) + 1;
			anho_actual = c.get(Calendar.YEAR) - 1;
		 	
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
			
			etiquetames[i] =  (String) getResources().getText(meses[mes_indice-1])+" "+anho_actual; 
			
			j++;
		}		
	} 

	public GridComponentEnaho gridComponent() {
		if(productoqueso==null)
			columnas-=3;
		if(productomanteq==null)
			columnas-=3;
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
		
		return f.guardar();
	}
	
	
	@Override
	protected void onCerrar() throws Exception {
		fragmento.estadoVentana();
		//((AbstractP20Aialog)getParent()).cargarValor(""+calcularTotal());
		super.onCerrar();
	}
	
	public void calcularTotalQueso() {
		double suma=0;
	    
		String squesomes = inquesomes.getValor() == null ? "" : inquesomes.getValor();
		String squesomes2 = inquesomes2.getValor() == null ? "" : inquesomes2.getValor();
		String squesomes3 = inquesomes3.getValor() == null ? "" : inquesomes3.getValor();
		String squesomes4 = inquesomes4.getValor() == null ? "" : inquesomes4.getValor();
		String squesomes5 = inquesomes5.getValor() == null ? "" : inquesomes5.getValor();
		String squesomes6 = inquesomes6.getValor() == null ? "" : inquesomes6.getValor();
		String squesomes7 = inquesomes7.getValor() == null ? "" : inquesomes7.getValor();
		String squesomes8 = inquesomes8.getValor() == null ? "" : inquesomes8.getValor();
		String squesomes9 = inquesomes9.getValor() == null ? "" : inquesomes9.getValor();
		String squesomes10 = inquesomes10.getValor() == null ? "" : inquesomes10.getValor();
		String squesomes11 = inquesomes11.getValor() == null ? "" : inquesomes11.getValor();
		String squesomes12 = inquesomes12.getValor() == null ? "" : inquesomes12.getValor();
		
		double qdia=0,qdia2=0,qdia3=0,qdia4=0,qdia5=0,qdia6=0,qdia7=0,qdia8=0,qdia9=0,qdia10=0,qdia11=0,qdia12=0;
		if(!squesomes.isEmpty())
			qdia = Double.parseDouble(squesomes);
		
		if(!squesomes2.isEmpty())
			qdia2 = Double.parseDouble(squesomes2);
		
		if(!squesomes3.isEmpty())
			qdia3 = Double.parseDouble(squesomes3);
		
		if(!squesomes4.isEmpty())
			qdia4 = Double.parseDouble(squesomes4);
		
		if(!squesomes5.isEmpty())
			qdia5 = Double.parseDouble(squesomes5);
		
		if(!squesomes6.isEmpty())
			qdia6 = Double.parseDouble(squesomes6);
		
		if(!squesomes7.isEmpty())
			qdia7 = Double.parseDouble(squesomes7);
		
		if(!squesomes8.isEmpty())
			qdia8 = Double.parseDouble(squesomes8);
		
		if(!squesomes9.isEmpty())
			qdia9 = Double.parseDouble(squesomes9);
		
		if(!squesomes10.isEmpty())
			qdia10 = Double.parseDouble(squesomes10);
		
		if(!squesomes11.isEmpty())
			qdia11 = Double.parseDouble(squesomes11);
		
		if(!squesomes12.isEmpty())
			qdia12 = Double.parseDouble(squesomes12);
			
		suma = qdia + qdia2+ qdia3 + qdia4 + qdia5 + qdia6 +
			   qdia7 + qdia8 + qdia9 + qdia10 + qdia11 + qdia12;
		
		productoqueso.cantidad =""+suma;
	}
	

	public void calcularTotalMantequilla() {
		double suma=0;
	    
		String smanteqmes = inmanteqmes.getValor() == null ? "" : inmanteqmes.getValor();
		String smanteqmes2 = inmanteqmes2.getValor() == null ? "" : inmanteqmes2.getValor();
		String smanteqmes3 = inmanteqmes3.getValor() == null ? "" : inmanteqmes3.getValor();
		String smanteqmes4 = inmanteqmes4.getValor() == null ? "" : inmanteqmes4.getValor();
		String smanteqmes5 = inmanteqmes5.getValor() == null ? "" : inmanteqmes5.getValor();
		String smanteqmes6 = inmanteqmes6.getValor() == null ? "" : inmanteqmes6.getValor();
		String smanteqmes7 = inmanteqmes7.getValor() == null ? "" : inmanteqmes7.getValor();
		String smanteqmes8 = inmanteqmes8.getValor() == null ? "" : inmanteqmes8.getValor();
		String smanteqmes9 = inmanteqmes9.getValor() == null ? "" : inmanteqmes9.getValor();
		String smanteqmes10 = inmanteqmes10.getValor() == null ? "" : inmanteqmes10.getValor();
		String smanteqmes11 = inmanteqmes11.getValor() == null ? "" : inmanteqmes11.getValor();
		String smanteqmes12 = inmanteqmes12.getValor() == null ? "" : inmanteqmes12.getValor();
		
		double qdia=0,qdia2=0,qdia3=0,qdia4=0,qdia5=0,qdia6=0,qdia7=0,qdia8=0,qdia9=0,qdia10=0,qdia11=0,qdia12=0;
		if(!smanteqmes.isEmpty())
			qdia = Double.parseDouble(smanteqmes);
		
		if(!smanteqmes2.isEmpty())
			qdia2 = Double.parseDouble(smanteqmes2);
		
		if(!smanteqmes3.isEmpty())
			qdia3 = Double.parseDouble(smanteqmes3);
		
		if(!smanteqmes4.isEmpty())
			qdia4 = Double.parseDouble(smanteqmes4);
		
		if(!smanteqmes5.isEmpty())
			qdia5 = Double.parseDouble(smanteqmes5);
		
		if(!smanteqmes6.isEmpty())
			qdia6 = Double.parseDouble(smanteqmes6);
		
		if(!smanteqmes7.isEmpty())
			qdia7 = Double.parseDouble(smanteqmes7);
		
		if(!smanteqmes8.isEmpty())
			qdia8 = Double.parseDouble(smanteqmes8);
		
		if(!smanteqmes9.isEmpty())
			qdia9 = Double.parseDouble(smanteqmes9);
		
		if(!smanteqmes10.isEmpty())
			qdia10 = Double.parseDouble(smanteqmes10);
		
		if(!smanteqmes11.isEmpty())
			qdia11 = Double.parseDouble(smanteqmes11);
		
		if(!smanteqmes12.isEmpty())
			qdia12 = Double.parseDouble(smanteqmes12);
			
		suma = qdia + qdia2+ qdia3 + qdia4 + qdia5 + qdia6 +
			   qdia7 + qdia8 + qdia9 + qdia10 + qdia11 + qdia12;
		
		productomanteq.cantidad =""+suma;
	}
	
	
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {		
		List<CAMPOENA02_DETALLECALCULO> lista = enaho02Service.findDetalleCalculo(miembro, "2600", codigo, 1);
		String dialeche,diaqueso,diamanteq;
		String mesleche,mesqueso,mesmanteq;
		String semleche,semqueso,semmanteq;
		for (CAMPOENA02_DETALLECALCULO detalleCalculo : lista) {
			
			dialeche = detalleCalculo.getCanlechedia()==null?"0":detalleCalculo.getCanlechedia().toString();
			mesleche = detalleCalculo.getCanlechemes()==null?"0":detalleCalculo.getCanlechemes().toString();
			semleche = detalleCalculo.getCanlechesem()==null?"0":detalleCalculo.getCanlechesem().toString();
			
			diaqueso = detalleCalculo.getCanquesodia()==null?"0":detalleCalculo.getCanquesodia().toString();
			mesqueso = detalleCalculo.getCanquesomes()==null?"0":detalleCalculo.getCanquesomes().toString();
			semqueso = detalleCalculo.getCanquesosem()==null?"0":detalleCalculo.getCanquesosem().toString();
			
			diamanteq = detalleCalculo.getCanmanteqdia()==null?"0":detalleCalculo.getCanmanteqdia().toString();
			mesmanteq = detalleCalculo.getCanmanteqmes()==null?"0":detalleCalculo.getCanmanteqmes().toString();
			semmanteq = detalleCalculo.getCanmanteqsem()==null?"0":detalleCalculo.getCanmanteqsem().toString();
			//Log.d("mensaje" ,detalleCalculo.codop+" dia mes "+ dia + " - "+mes);
			if(detalleCalculo.codop == 1) {
				if(!dialeche.equals("") && !dialeche.equals("0.00")) {
					inlechedia.setValor(dialeche);
				}
				else if(!semleche.equals("") && !semleche.equals("0.00")) {
					inlechesem.setValor(semleche);
				}
				else if(!mesleche.equals("") && !mesleche.equals("0.00")) {
					inlechemes.setValor(mesleche);
				}	
				
				if(!diaqueso.equals("") && !diaqueso.equals("0.00")) {
					inquesodia.setValor(diaqueso);
				}
				else if(!semqueso.equals("") && !semqueso.equals("0.00")) {
					inquesosem.setValor(semqueso);
				}
				else if(!mesqueso.equals("") && !mesqueso.equals("0.00")) {
					inquesomes.setValor(mesqueso);
				}	
				
				if(!diamanteq.equals("") && !diamanteq.equals("0.00")) {
					inmanteqdia.setValor(diamanteq);
				}
				else if(!semmanteq.equals("") && !semmanteq.equals("0.00")) {
					inmanteqsem.setValor(semmanteq);
				}
				else if(!mesmanteq.equals("") && !mesmanteq.equals("0.00")) {
					inmanteqmes.setValor(mesmanteq);
				}	
				
			}
			else if(detalleCalculo.codop == 2) {
				if(!dialeche.equals("") && !dialeche.equals("0.00")) {
					inlechedia2.setValor(dialeche);
				}
				else if(!semleche.equals("") && !semleche.equals("0.00")) {
					inlechesem2.setValor(semleche);
				}
				else if(!mesleche.equals("") && !mesleche.equals("0.00")) {
					inlechemes2.setValor(mesleche);
				}	
				
				if(!diaqueso.equals("") && !diaqueso.equals("0.00")) {
					inquesodia2.setValor(diaqueso);
				}
				else if(!semqueso.equals("") && !semqueso.equals("0.00")) {
					inquesosem2.setValor(semqueso);
				}
				else if(!mesqueso.equals("") && !mesqueso.equals("0.00")) {
					inquesomes2.setValor(mesqueso);
				}	
				
				if(!diamanteq.equals("") && !diamanteq.equals("0.00")) {
					inmanteqdia2.setValor(diamanteq);
				}
				else if(!semmanteq.equals("") && !semmanteq.equals("0.00")) {
					inmanteqsem2.setValor(semmanteq);
				}
				else if(!mesmanteq.equals("") && !mesmanteq.equals("0.00")) {
					inmanteqmes2.setValor(mesmanteq);
				}	
				
				
			}
			else if(detalleCalculo.codop == 3) {
				if(!dialeche.equals("") && !dialeche.equals("0.00")) {
					inlechedia3.setValor(dialeche);
				}
				else if(!semleche.equals("") && !semleche.equals("0.00")) {
					inlechesem3.setValor(semleche);
				}
				else if(!mesleche.equals("") && !mesleche.equals("0.00")) {
					inlechemes3.setValor(mesleche);
				}	
				
				if(!diaqueso.equals("") && !diaqueso.equals("0.00")) {
					inquesodia3.setValor(diaqueso);
				}
				else if(!semqueso.equals("") && !semqueso.equals("0.00")) {
					inquesosem3.setValor(semqueso);
				}
				else if(!mesqueso.equals("") && !mesqueso.equals("0.00")) {
					inquesomes3.setValor(mesqueso);
				}	
				
				if(!diamanteq.equals("") && !diamanteq.equals("0.00")) {
					inmanteqdia3.setValor(diamanteq);
				}
				else if(!semmanteq.equals("") && !semmanteq.equals("0.00")) {
					inmanteqsem3.setValor(semmanteq);
				}
				else if(!mesmanteq.equals("") && !mesmanteq.equals("0.00")) {
					inmanteqmes3.setValor(mesmanteq);
				}	
				
			}
			else if(detalleCalculo.codop == 4) {
				if(!dialeche.equals("") && !dialeche.equals("0.00")) {
					inlechedia4.setValor(dialeche);
				}
				else if(!semleche.equals("") && !semleche.equals("0.00")) {
					inlechesem4.setValor(semleche);
				}
				else if(!mesleche.equals("") && !mesleche.equals("0.00")) {
					inlechemes4.setValor(mesleche);
				}	
				
				if(!diaqueso.equals("") && !diaqueso.equals("0.00")) {
					inquesodia4.setValor(diaqueso);
				}
				else if(!semqueso.equals("") && !semqueso.equals("0.00")) {
					inquesosem4.setValor(semqueso);
				}
				else if(!mesqueso.equals("") && !mesqueso.equals("0.00")) {
					inquesomes4.setValor(mesqueso);
				}	
				
				if(!diamanteq.equals("") && !diamanteq.equals("0.00")) {
					inmanteqdia4.setValor(diamanteq);
				}
				else if(!semmanteq.equals("") && !semmanteq.equals("0.00")) {
					inmanteqsem4.setValor(semmanteq);
				}
				else if(!mesmanteq.equals("") && !mesmanteq.equals("0.00")) {
					inmanteqmes4.setValor(mesmanteq);
				}	
				
			}
			else if(detalleCalculo.codop == 5) {
				if(!dialeche.equals("") && !dialeche.equals("0.00")) {
					inlechedia5.setValor(dialeche);
				}
				else if(!semleche.equals("") && !semleche.equals("0.00")) {
					inlechesem5.setValor(semleche);
				}
				else if(!mesleche.equals("") && !mesleche.equals("0.00")) {
					inlechemes5.setValor(mesleche);
				}	
				
				if(!diaqueso.equals("") && !diaqueso.equals("0.00")) {
					inquesodia5.setValor(diaqueso);
				}
				else if(!semqueso.equals("") && !semqueso.equals("0.00")) {
					inquesosem5.setValor(semqueso);
				}
				else if(!mesqueso.equals("") && !mesqueso.equals("0.00")) {
					inquesomes5.setValor(mesqueso);
				}	
				
				if(!diamanteq.equals("") && !diamanteq.equals("0.00")) {
					inmanteqdia5.setValor(diamanteq);
				}
				else if(!semmanteq.equals("") && !semmanteq.equals("0.00")) {
					inmanteqsem5.setValor(semmanteq);
				}
				else if(!mesmanteq.equals("") && !mesmanteq.equals("0.00")) {
					inmanteqmes5.setValor(mesmanteq);
				}	
				
			}
			else if(detalleCalculo.codop == 6) {
				if(!dialeche.equals("") && !dialeche.equals("0.00")) {
					inlechedia6.setValor(dialeche);
				}
				else if(!semleche.equals("") && !semleche.equals("0.00")) {
					inlechesem6.setValor(semleche);
				}
				else if(!mesleche.equals("") && !mesleche.equals("0.00")) {
					inlechemes6.setValor(mesleche);
				}	
				
				if(!diaqueso.equals("") && !diaqueso.equals("0.00")) {
					inquesodia6.setValor(diaqueso);
				}
				else if(!semqueso.equals("") && !semqueso.equals("0.00")) {
					inquesosem6.setValor(semqueso);
				}
				else if(!mesqueso.equals("") && !mesqueso.equals("0.00")) {
					inquesomes6.setValor(mesqueso);
				}	
				
				if(!diamanteq.equals("") && !diamanteq.equals("0.00")) {
					inmanteqdia6.setValor(diamanteq);
				}
				else if(!semmanteq.equals("") && !semmanteq.equals("0.00")) {
					inmanteqsem6.setValor(semmanteq);
				}
				else if(!mesmanteq.equals("") && !mesmanteq.equals("0.00")) {
					inmanteqmes6.setValor(mesmanteq);
				}	
				
			}
			else if(detalleCalculo.codop == 7) {
				if(!dialeche.equals("") && !dialeche.equals("0.00")) {
					inlechedia7.setValor(dialeche);
				}
				else if(!semleche.equals("") && !semleche.equals("0.00")) {
					inlechesem7.setValor(semleche);
				}
				else if(!mesleche.equals("") && !mesleche.equals("0.00")) {
					inlechemes7.setValor(mesleche);
				}	
				
				if(!diaqueso.equals("") && !diaqueso.equals("0.00")) {
					inquesodia7.setValor(diaqueso);
				}
				else if(!semqueso.equals("") && !semqueso.equals("0.00")) {
					inquesosem7.setValor(semqueso);
				}
				else if(!mesqueso.equals("") && !mesqueso.equals("0.00")) {
					inquesomes7.setValor(mesqueso);
				}	
								
				if(!diamanteq.equals("") && !diamanteq.equals("0.00")) {
					inmanteqdia7.setValor(diamanteq);
				}
				else if(!semmanteq.equals("") && !semmanteq.equals("0.00")) {
					inmanteqsem7.setValor(semmanteq);
				}
				else if(!mesmanteq.equals("") && !mesmanteq.equals("0.00")) {
					inmanteqmes7.setValor(mesmanteq);
				}	
			}
			else if(detalleCalculo.codop == 8) {
				if(!dialeche.equals("") && !dialeche.equals("0.00")) {
					inlechedia8.setValor(dialeche);
				}
				else if(!semleche.equals("") && !semleche.equals("0.00")) {
					inlechesem8.setValor(semleche);
				}
				else if(!mesleche.equals("") && !mesleche.equals("0.00")) {
					inlechemes8.setValor(mesleche);
				}	
				
				if(!diaqueso.equals("") && !diaqueso.equals("0.00")) {
					inquesodia8.setValor(diaqueso);
				}
				else if(!semqueso.equals("") && !semqueso.equals("0.00")) {
					inquesosem8.setValor(semqueso);
				}
				else if(!mesqueso.equals("") && !mesqueso.equals("0.00")) {
					inquesomes8.setValor(mesqueso);
				}	
				
				if(!diamanteq.equals("") && !diamanteq.equals("0.00")) {
					inmanteqdia8.setValor(diamanteq);
				}
				else if(!semmanteq.equals("") && !semmanteq.equals("0.00")) {
					inmanteqsem8.setValor(semmanteq);
				}
				else if(!mesmanteq.equals("") && !mesmanteq.equals("0.00")) {
					inmanteqmes8.setValor(mesmanteq);
				}	
			}
			
			else if(detalleCalculo.codop == 9) {
				if(!dialeche.equals("") && !dialeche.equals("0.00")) {
					inlechedia9.setValor(dialeche);
				}
				else if(!semleche.equals("") && !semleche.equals("0.00")) {
					inlechesem9.setValor(semleche);
				}
				else if(!mesleche.equals("") && !mesleche.equals("0.00")) {
					inlechemes9.setValor(mesleche);
				}	
				
				if(!diaqueso.equals("") && !diaqueso.equals("0.00")) {
					inquesodia9.setValor(diaqueso);
				}
				else if(!semqueso.equals("") && !semqueso.equals("0.00")) {
					inquesosem9.setValor(semqueso);
				}
				else if(!mesqueso.equals("") && !mesqueso.equals("0.00")) {
					inquesomes9.setValor(mesqueso);
				}	
				
				if(!diamanteq.equals("") && !diamanteq.equals("0.00")) {
					inmanteqdia9.setValor(diamanteq);
				}
				else if(!semmanteq.equals("") && !semmanteq.equals("0.00")) {
					inmanteqsem9.setValor(semmanteq);
				}
				else if(!mesmanteq.equals("") && !mesmanteq.equals("0.00")) {
					inmanteqmes9.setValor(mesmanteq);
				}	
			}
			
			else if(detalleCalculo.codop == 10) {
				if(!dialeche.equals("") && !dialeche.equals("0.00")) {
					inlechedia10.setValor(dialeche);
				}
				else if(!semleche.equals("") && !semleche.equals("0.00")) {
					inlechesem10.setValor(semleche);
				}
				else if(!mesleche.equals("") && !mesleche.equals("0.00")) {
					inlechemes10.setValor(mesleche);
				}	
				
				if(!diaqueso.equals("") && !diaqueso.equals("0.00")) {
					inquesodia10.setValor(diaqueso);
				}
				else if(!semqueso.equals("") && !semqueso.equals("0.00")) {
					inquesosem10.setValor(semqueso);
				}
				else if(!mesqueso.equals("") && !mesqueso.equals("0.00")) {
					inquesomes10.setValor(mesqueso);
				}	
				
				if(!diamanteq.equals("") && !diamanteq.equals("0.00")) {
					inmanteqdia10.setValor(diamanteq);
				}
				else if(!semmanteq.equals("") && !semmanteq.equals("0.00")) {
					inmanteqsem10.setValor(semmanteq);
				}
				else if(!mesmanteq.equals("") && !mesmanteq.equals("0.00")) {
					inmanteqmes10.setValor(mesmanteq);
				}	
			}
			
			else if(detalleCalculo.codop == 11) {
				if(!dialeche.equals("") && !dialeche.equals("0.00")) {
					inlechedia11.setValor(dialeche);
				}
				else if(!semleche.equals("") && !semleche.equals("0.00")) {
					inlechesem11.setValor(semleche);
				}
				else if(!mesleche.equals("") && !mesleche.equals("0.00")) {
					inlechemes11.setValor(mesleche);
				}	
				
				if(!diaqueso.equals("") && !diaqueso.equals("0.00")) {
					inquesodia11.setValor(diaqueso);
				}
				else if(!semqueso.equals("") && !semqueso.equals("0.00")) {
					inquesosem11.setValor(semqueso);
				}
				else if(!mesqueso.equals("") && !mesqueso.equals("0.00")) {
					inquesomes11.setValor(mesqueso);
				}	
				
				if(!diamanteq.equals("") && !diamanteq.equals("0.00")) {
					inmanteqdia11.setValor(diamanteq);
				}
				else if(!semmanteq.equals("") && !semmanteq.equals("0.00")) {
					inmanteqsem11.setValor(semmanteq);
				}
				else if(!mesmanteq.equals("") && !mesmanteq.equals("0.00")) {
					inmanteqmes11.setValor(mesmanteq);
				}	
				
			}
			
			else if(detalleCalculo.codop == 12) {
				if(!dialeche.equals("") && !dialeche.equals("0.00")) {
					inlechedia12.setValor(dialeche);
				}
				else if(!semleche.equals("") && !semleche.equals("0.00")) {
					inlechesem12.setValor(semleche);
				}
				else if(!mesleche.equals("") && !mesleche.equals("0.00")) {
					inlechemes12.setValor(mesleche);
				}	
				
				if(!diaqueso.equals("") && !diaqueso.equals("0.00")) {
					inquesodia12.setValor(diaqueso);
				}
				else if(!semqueso.equals("") && !semqueso.equals("0.00")) {
					inquesosem12.setValor(semqueso);
				}
				else if(!mesqueso.equals("") && !mesqueso.equals("0.00")) {
					inquesomes12.setValor(mesqueso);
				}	
				
				if(!diamanteq.equals("") && !diamanteq.equals("0.00")) {
					inmanteqdia12.setValor(diamanteq);
				}
				else if(!semmanteq.equals("") && !semmanteq.equals("0.00")) {
					inmanteqsem12.setValor(semmanteq);
				}
				else if(!mesmanteq.equals("") && !mesmanteq.equals("0.00")) {
					inmanteqmes12.setValor(mesmanteq);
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
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
						
		contenedor.addView(createQuestionSection(0, grid2600detalle.component()));
		//contenedor.addView(createQuestionSection(0, ));		
		//contenedor.addView(createQuestionSection(0, gridResultado.component()));		
		//lyprincipal = contenedor;
	}
	
	
	public DecimalField iniciaCampo(DecimalField ifield) {

			ifield = new DecimalField(getActivity()).decimales(2);
			configuraDecimalField(ifield);
		return ifield;
	}
	public DecimalFieldInput iniciaInput(DecimalField ifield,DecimalFieldInput ifieldinput,OnCambioValor1Listener listener,Restriccion1 restriccion) {
	ifieldinput = new DecimalFieldInput(ifield);
	ifieldinput.setOnCambioTextoListener(listener);
	if(restriccion!=null)
		ifieldinput.addRestriccionInmediata(restriccion);
	return ifieldinput;
	}
	
	public void configuraDecimalField(DecimalField campo) {
		campo.setTextSize(16);
		campo.size(altoComponente, 85);		
		campo.negrita();		
	}	
	
	public void configuraDecimalFieldTotal(DecimalField campo) {
		campo.setTextSize(16);	
		campo.size(54, 85)		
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
