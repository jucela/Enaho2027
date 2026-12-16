package util.android.form.respuesta;

import java.util.Date;

import util.date.DateUtil;
import util.form.respuesta.StringInput;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import android.widget.TextView;

public class DateTimeInput 
extends EditTextInput
{

	private StringInput inDia;
	private StringInput inMes;
	private StringInput inAnho;
	
	public DateTimeInput(TextView textView) {
		super(textView);
	}
	
	public DateTimeInput setValor(Date fecha) throws Exception {
		setValor(DateUtil.DateToString(fecha, DateUtil.dateFormatFecha));
		return this;
	}
	
	@Override
	public String validar(String valor) throws Exception {
		//Seteando la fecha, por si acaso
		//try {
			soloSetValor(valor);
		//} catch (Exception e) {
		//	throw new InputInvalidoException(e);
		//}
		return super.validar(valor);
	}
	
	@Override
	protected void soloSetValor(String valor) throws Exception {
		super.soloSetValor(valor);
		
		String fecha = getValorRelevante();
		if(fecha!=null) {
			String s[] = fecha.split("/");
			if(s!=null && s.length==3) {
				if(inDia!=null && !s[0].isEmpty()) inDia.setValor(s[0]);
				if(inMes!=null && !s[1].isEmpty()) inMes.setValor(s[1]);
				if(inAnho!=null && !s[2].isEmpty()) inAnho.setValor(s[2]);
			}
		}
	}
	
	

	@Override
	public void registrarValor(RegistroImpl registro) throws Exception {
		super.registrarValor(registro);		
	}
	
	
	private void setearFecha() throws Exception {
		super.soloSetValor(inDia.getValor()+"/"+inMes.getValor()+"/"+inAnho.getValor());
	}
	
	public DateTimeInput setNombreDia(String nombreDia) throws Exception {
		inDia = new StringInput();
		inDia.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				setearFecha();
			}
		});
		
		//this.getSubInputs().agregar(nombreDia, inDia);
		super.agregar(nombreDia, inDia);
		
		return this;
	}

	public DateTimeInput setNombreMes(String nombreMes) throws Exception {
		inMes = new StringInput();
		inMes.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				setearFecha();
			}
		});
		
		//this.getSubInputs().agregar(nombreMes, inMes);
		super.agregar(nombreMes, inMes);
		
		return this;
	}


	public DateTimeInput setNombreAnho(String nombreAnho) throws Exception {
		inAnho = new StringInput();
		inAnho.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				setearFecha();
			}
		});
		
		//this.getSubInputs().agregar(nombreAnho, inAnho);
		super.agregar(nombreAnho, inAnho);
		
		return this;
	}
	
	

}
