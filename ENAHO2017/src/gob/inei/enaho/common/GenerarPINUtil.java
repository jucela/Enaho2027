package gob.inei.enaho.common;


import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class GenerarPINUtil {
	
	public static final DateFormat FORMAT_FECHA_DMA = new SimpleDateFormat("dd/MM/yyyy");// "25/12/2014"

	//https://stackoverflow.com/questions/33847225/generating-a-random-pin-of-5-digits
	public static void main(String[] args) {
		//test1();
		test2();
    }
	
	public static void test1() {
//		System.out.println(String.format("%04d", 1));
//		System.out.println(String.format("%04d", 12));
		
		String usuario = "RDELACRUZ";
		String anho = "2019";
		String conglomerado = "008424";
		String vivienda = "018";		
		
		String PIN = generarPINParaModoDigitador1(usuario,FORMAT_FECHA_DMA.format(new Date()),anho,conglomerado,vivienda);
		System.out.println(PIN);		
	}
	
	public static void test2() {
//		System.out.println(String.format("%04d", 1));
//		System.out.println(String.format("%04d", 12));
		
		String usuario = "YPATINO";	
		String anho = "2019";
		String conglomerado = "006056";	
		
		System.out.println(generarPINParaModoDigitador1(usuario,anho,conglomerado,"031"));
		System.out.println(generarPINParaModoDigitador1(usuario,anho,conglomerado,"047"));
		System.out.println(generarPINParaModoDigitador1(usuario,anho,conglomerado,"063"));		
	}
	
	public static String generarPINParaModoDigitador1(String usuario, String anho, String conglomerado, String vivienda) {
		return generarPINParaModoDigitador1(usuario,FORMAT_FECHA_DMA.format(new Date()),anho,conglomerado,vivienda);
	}
	
	public static String generarPINParaModoDigitador1(String usuario, String fecha, String anho, String conglomerado, String vivienda) {
		StringBuilder sb = new StringBuilder();
		sb.append(usuario);
		sb.append(anho);
		sb.append(conglomerado);
		sb.append(vivienda);
		sb.append(fecha);
		Random random = new Random(sb.toString().hashCode());
		int num = random.nextInt(10000);		
		String formatted = String.format("%04d", num); 
		//System.out.println(formatted);
		return formatted;
	}
}
