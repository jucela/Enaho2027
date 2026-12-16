package gob.inei.enaho.dnce.components.input;

import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.DateTimeField.TIPO_DIALOGO;
import gob.inei.enaho.common.FechaCapituloUtil;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho2027.R;

import java.util.Date;

import util.date.DateUtil;
import util.form.respuesta.StringInput;
import android.content.Context;

public class FechaCapituloInput 
extends StringInput
{
	//private final TextField txtFecha;
	private final DateTimeField dtFecha;
	private final DateTimeFieldInput inFecha;
	
	public FechaCapituloInput(Context context, int altoComponente) {		
		super();
		
		//txtFecha = new TextField(context).size(altoComponente+10, 200).readOnly().alfanumerico();
		
		dtFecha = new DateTimeField(context, TIPO_DIALOGO.FECHA)
		.size(altoComponente, 300).readOnly().negrita();
		dtFecha.setColorTexto(R.color.blanco);
		dtFecha.setTextSize(24);
		
		inFecha = new DateTimeFieldInput(dtFecha);
		//.setNombreDia("DIA").setNombreMes("MES").setNombreAnho("AÑO")
		
		/*
		this.setOnCambioValorInternoListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				actualizarValor();
			}
		});
		*/
		
	}
			
	@Override
	protected void soloSetValor(String valor) throws Exception {		
		super.soloSetValor(valor);
		
		Date dt = FechaCapituloUtil.getFecha(valor);

		//String valorMostrado = DateUtil.DateToString(dt, DateUtil.dateFormatFecha);
		//txtFecha.setValue(valorMostrado);		
		//dtFecha.setValue(valorMostrado);
		inFecha.setValor(dt);
	}

	public void actualizarValor(FechaReferenciaListener listener) throws Exception {
		if(isVacio()) {
			//String fechaSistema[] = DateUtil.getFechaHoyString().split("/");
			//inDia.setValor(fechaSistema[0]);
			//inMes.setValor(fechaSistema[1]);
			//inAnho.setValor(fechaSistema[2]);
			
			//Date fechaReferencia = new Date();
			Date fechaReferencia = listener.getFechaReferencia();				
			String fechaCap = DateUtil.DateToString(fechaReferencia, Configuracion.PATRON_FECHA_CAPITULO);
			setValor(fechaCap);								
		}
		
		soloSetValor(getValor());
		
	}

	public DateTimeField getDtFecha() {
		return dtFecha;
	}
	


}
