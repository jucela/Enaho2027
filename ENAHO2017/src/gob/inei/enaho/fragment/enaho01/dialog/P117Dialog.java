package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.enaho01.Cap100_4Fragment_P117;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap100Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.android.form.respuesta.EditTextInput;
import util.android.form.respuesta.TextViewInput;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.pregunta.TipoDato;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class P117Dialog
extends DialogFragmentComponentItem
{
	public IntegerField txt117_2;
	public Input1 in117_2;
	public IntegerField txt117_3;
	public Input1 in117_3;
	public IntegerField txt117_4;
	public Input1 in117_4;
	public RadioGroupOtherField rg117_5;
	RadioGroupOtherFieldInput in117_5;
	
	private Formulario f;
	private Hogar hogar;
	Cap100_4Fragment_P117 fragmCap100_4;
	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();	
	
	LinearLayout ly117a;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P117", codigo);
				reg.agregar("P117_1", "1");
				reg.agregar("COMPLETO", "1");
				if (!in117_2.isRelevante()) reg.agregar("P117_2", null);
				else if (in117_2.isVacio()) reg.agregar("P117_2", "0");
				if (!in117_3.isRelevante()) reg.agregar("P117_3", null);
				else if (in117_3.isVacio()) reg.agregar("P117_3", "0");
				if (!in117_4.isRelevante()) reg.agregar("P117_4", null); 
				else if (in117_4.isVacio()) reg.agregar("P117_4", "0");
				enaho01Service.guardarCap100A(reg);
				
				/*
				//Actualiza solo un item
				fragmCap100_4.setlbltotPagado(Integer.parseInt(codigo)-1, in117_2.getValor());
				fragmCap100_4.setlbltotRegalado(Integer.parseInt(codigo)-1, in117_3.getValor());
				fragmCap100_4.setlbltotAutoconsumo(Integer.parseInt(codigo)-1, in117_4.getValor());
				*/
				//Actualiza todos los items. Esto se necesita en caso que exista otro item que se descartó, pero sus montos aun se ven en la tabla
				fragmCap100_4.cargarMontos();
			}
		});
		final int c = Integer.parseInt(codigo);
		
		final Cap100Entity c100 = enaho01Service.findCap100EntityByHogar(hogar);
		
		//117A
		txt117_2 = EnahoUtil.getIntegerField(this.getActivity(), altoComponente).maxLength(6);
		in117_2 = procesarMonto("P117_2",txt117_2);
		in117_2.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				final int c = Integer.parseInt(getCodigo());
				if(c!=14) {
					if(in117_2.isVacio() && in117_3.isVacio() && in117_4.isVacio())
						return "Debe ingresar por lo menos uno de los montos";
				}
				return null;
			}
		})
		.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if (c==1 && valor!=null &&  !valor.trim().equals("") && c100.p110f!=null && c100.p110f.equals("2") )
					return "Verifique en pregunta 110F declara no pagar por el servicio de agua";
				return null;
			}
		})
		;
		
		//117B
		txt117_3 = EnahoUtil.getIntegerField(this.getActivity(), altoComponente).maxLength(6);
		in117_3 = procesarMonto("P117_3",txt117_3);
		
		//////////////////////////////////////////////////////
		//117C
		txt117_4 = EnahoUtil.getIntegerField(this.getActivity(), altoComponente).maxLength(6);
		in117_4 = procesarMonto("P117_4",txt117_4);
		
		//PREGUNTA: P117  EL ULTIMO GASTO MENSUAL POR CONSUMO DE…… FUE:
		
		if(codigo.matches("[12,5]") || (c>=11 && c<=14) || c==17) {//1,2,5,11-14,17
			in117_4.setRelevanciaFija(false);
		}
		
		/////////////////////////////////////////	
		rg117_5 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rg117_5.setOrientation(ORIENTATION.VERTICAL);
		in117_5 = (RadioGroupOtherFieldInput)new RadioGroupOtherFieldInput(rg117_5)		
		.agregar("1", "¿Incluido en el alquiler?")				
		.agregar("2", "¿No Gastó?")
		.agregar("3", "NO SABE / NO RESPONDE")
		.agregar("4", "Incluido en celular")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {				
				final int c = Integer.parseInt(getCodigo());
				boolean r;
				if(c==14) {
					r = true;
//					in117_2.setRequerido(false);
//					in117_3.setRequerido(false);
//					in117_4.setRequerido(false);
				}
				else
					r = (valor.equals(""));
				
				in117_2.setRelevancia(r);
				in117_3.setRelevancia(r);
				in117_4.setRelevancia(r);
			}
		})
		.addRestriccionSinPrefijo(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				//PREGUNTA: P117   EL ULTIMO GASTO MENSUAL POR CONSUMO DE…… FUE:
				String c110 = enaho01Service.findCap100ValorByColumna(hogar, "P110");
				String c117d = valor;
				
				if(c110!=null) {					
					if(c110.matches("[5,6]") && codigo.equals("1") && c117d!=null && !c117d.equals("2"))
						return "P110 y/o P117 no se relacionan";
				}

				//V_GR_Revision - V.12  -Caratula - Cap.100 - Cap.200
				//Hay ocasiones que el informante puede dar como respuesta No Gasto, y se tiene que aceptar.
				String c105 = enaho01Service.findCap100ValorByColumna(hogar, "P105A");
//				if(c117d.matches("[1,2]") && !c105.equals("1"))
				if(c117d.matches("[1]") && !c105.equals("1"))
					return "P117 y/o P105 no se relacionan"; 
				
				return null;
			}
		})		
		;
		
		f.agregar("P117_5",in117_5);
						
		//////////////////////////////////////////
		
		f.setRequeridoInicial(true);
		
	}
	
	
	public void onChangeMonto() throws Exception {
		if(in117_5!=null) {
			final int c = Integer.parseInt(getCodigo());
			if(c==14) {
				in117_5.setRelevancia(true);
				in117_5.setRequerido(false);
//				in117_5.setRelevancia("1",false);
//				in117_5.setRelevancia("2",false);
//				in117_5.setRelevancia("3",false);
			}
			else {
				in117_5.setRelevancia(in117_2.isVacio() && in117_3.isVacio() && in117_4.isVacio());
				in117_5.setRequerido(true);
				if(in117_5.isRelevante()) {				
					//PREGUNTA: P117  EL ULTIMO GASTO MENSUAL POR CONSUMO DE…… FUE:
					in117_5.setRelevancia("1",c<=2 || c==5 || c==13 || c==14);				
					in117_5.setRelevancia("4",c==14);
				}
			}			
		}
	}
	
	private TextViewInput procesarMonto(String columna, IntegerField tf) throws Exception {
		EditTextInput in = new IntegerFieldInput(tf);
		in.setTipo(TipoDato.ENTERO)
		.setPositivo()
		//.setValorPorDefecto("0")
		.setRequeridoInicial(false)//solo uno de los montos es necesario
		;		
		in.setOnCambioTextoListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				onChangeMonto();
			}
		})		
		;	
		f.agregar(columna,in);
		return in;
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		contenedor.addView(ly117a = createQuestionSection(R.string.p117a,createQuestionLabel(R.string.monto_mensual_soles),txt117_2));
		contenedor.addView(createQuestionSection(R.string.p117b,createQuestionLabel(R.string.monto_mensual_soles),txt117_3));
		contenedor.addView(createQuestionSection(R.string.p117c,createQuestionLabel(R.string.monto_mensual_soles),txt117_4));
		contenedor.addView(createQuestionSection(rg117_5));
		
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		f.update(enaho01Service.findCap100AByHogar(hogar,codigo,f.getNombresInputsEnTotal()));
		onChangeMonto();
		fragmCap100_4 = (Cap100_4Fragment_P117)getParent();
		ly117a.requestFocus();//foco al inicio
	}

	@Override
	protected boolean onAceptar() throws Exception {
		fragmCap100_4.txt117Otro.readOnly();
		return f.guardar();
	}

	
}
