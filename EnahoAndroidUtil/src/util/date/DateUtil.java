
package util.date;

import android.annotation.SuppressLint;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import util.StringUtil;

/*
SimpleDateFormat
http://developer.android.com/reference/java/text/SimpleDateFormat.html
*/

/**
 *
 * @author Rdelacruz
 * @version 21/01/2015
 */
public class DateUtil {
    
	public static final DateFormat dateFormatAnho = new SimpleDateFormat("yyyy");// 
	public static final DateFormat dateFormatMes = new SimpleDateFormat("MM");// "01,02,03,...,12"
    public static final DateFormat dateFormatFecha = new SimpleDateFormat("dd/MM/yyyy");// "25/12/2014"
    public static final DateFormat dateFormatHora = new SimpleDateFormat("HH:mm");// 23:10
    public static final DateFormat dateFormatDefault = dateFormatFecha;
    public static final DateFormat dateFormatSufijoFechaDDMMYYYYHora = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss");// "25/12/2014"
    public static final DateFormat dateFormatSufijoFechaYYYYMMDDHora = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
    
    public static final long DIA = 24*60*60*1000;//en milisegundos
    public static final long SEMANA = 7*DIA;//en milisegundos
    
    public static enum CAMBIO_SEMANA {
    	SABADO_MEDIODIA, 
    	DOMINGO_00HRS, 
    	LUNES_00HRS;
    }
    
    public static String sumar(String fecha, int dias) throws ParseException {
        if(fecha==null || fecha.isEmpty())
            return "";
        Date f = StringToDate(fecha);
        return DateToString(new Date(f.getTime()+dias*DIA));
    }
    
    //http://jbviera.blogspot.com/2012/04/validar-si-una-fecha-es-valida-con-java.html
    public static boolean isFecha(String fecha) {
    	try {
    		//SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
    		dateFormatFecha.setLenient(false);
    		dateFormatFecha.parse(fecha);
		} catch (ParseException e) {
			return false;
		}
    	return true;
    }
    
    ///////////////// STRING_TO_DATE ///////////////////////////////////////
    
    public static Date StringToDate(String fecha) throws ParseException {
        return StringToDate(fecha,dateFormatDefault);
    }
    
    public static Date FechaStringToDate(String fecha) throws ParseException {
        return StringToDate(fecha,dateFormatFecha);
    }
    
    public static Date HoraStringToDate(String hora) throws ParseException {
        return StringToDate(hora,dateFormatHora);
    }
    
    public static Date StringToDate(String fecha, DateFormat dateFormat) throws ParseException {
        if(fecha==null)
            return null;        
        return dateFormat.parse(fecha);
    }
    
    public static Date StringToDate(String fecha, String patron) throws ParseException {
    	DateFormat dateFormat = new SimpleDateFormat(patron);    
    	return StringToDate(fecha,dateFormat);
    }
    
    ///////////////// DATE_TO_STRING ///////////////////////////////////////
    
    public static String DateToString(Date fecha) {   
        return DateToString(fecha,dateFormatDefault);
    }
    
    public static String DateToString(Date fecha, DateFormat dateFormat) {   
        if(fecha==null)
            return null;
        return dateFormat.format(fecha);       
    }
    
    public static String DateToString(Date fecha, String patron) {
    	DateFormat dateFormat = new SimpleDateFormat(patron);
    	return DateToString(fecha, dateFormat);       
    }
    
    public static String DateToNombreMes_Anho(Date fecha) {
		String fechaString = DateUtil.dateFormatFecha.format(fecha);
		String[] f = fechaString.split("/");		
		return Mes.getNombreByCodigo(f[1])+" "+f[2];
	}
    
    public static String DateToAnhoMes(Date fecha) {
		String fechaString = DateUtil.dateFormatFecha.format(fecha);
		String[] f = fechaString.split("/");		
		return f[2]+f[1];
	}
    
    public static int DateToAnho(Date fecha) {
    	return Integer.parseInt(DateToAnhoString(fecha));
    }
    
    public static int DateToMes(Date fecha) {
    	return Integer.parseInt(DateToMesString(fecha));
    }
    
    public static String DateToAnhoString(Date fecha) {
    	return DateUtil.dateFormatAnho.format(fecha);
    }
    
    public static String DateToMesString(Date fecha) {
    	return DateUtil.dateFormatMes.format(fecha);
    }
    
    @SuppressLint("SimpleDateFormat")
	public static String getMesAnhoAnterior(Date fecha) {
    	Calendar cal = Calendar.getInstance();	
		cal.setTime(fecha);
		cal.add(Calendar.MONTH, -1);
		
    	DateFormat formato = new SimpleDateFormat("MM/yyyy");
    	String s[] = formato.format(cal.getTime()).split("/");
    	return Mes.getNombreByCodigo(s[0])+" "+s[1];
    }
    
    ////////////////// PERIODOS ///////////////////////////////////////////////////
    
    //http://carloszuluaga.wikidot.com/articulos:manejo-de-fechas-en-java-ii    
    public static Periodo getUltimosDias(int nDias, Date fechaReferencia) {
    	Periodo interv = new Periodo();
    	
		Calendar cal = Calendar.getInstance();
		cal.setTime(fechaReferencia);
		cal.add(Calendar.DAY_OF_YEAR, -nDias);
		interv.setInicio(cal.getTime());
		
		cal.setTime(fechaReferencia);
		cal.add(Calendar.DAY_OF_YEAR, -1);
		interv.setFin(cal.getTime());
		
		return interv;  	
    }
    
    public static Periodo getUltimosMeses(int nMeses, Date fechaReferencia) {
    	return getUltimosMeses(nMeses,fechaReferencia,false);
    }
    
    public static Periodo getUltimosMeses(int nMeses, Date fechaReferencia, boolean incluirMesActual) {
    	Periodo interv = new Periodo();
    	
		Calendar cal = Calendar.getInstance();
		cal.setTime(fechaReferencia);
		cal.add(Calendar.MONTH, -nMeses);
		interv.setInicio(cal.getTime());
		
		cal.setTime(fechaReferencia);
		if(incluirMesActual)
			cal.add(Calendar.MONTH, 0);
		else
			cal.add(Calendar.MONTH, -1);
		
		interv.setFin(cal.getTime());
		
		return interv;
    }
        
    public static Periodo getMesesSiguientes(int nMeses, Date fechaReferencia) {
    	Periodo interv = new Periodo();    	
		Calendar cal = Calendar.getInstance();
		cal.setTime(fechaReferencia);
		cal.add(Calendar.MONTH, +nMeses);
		interv.setFin(cal.getTime());		
		cal.setTime(fechaReferencia);
		cal.add(Calendar.MONTH, +1);
		interv.setInicio(cal.getTime());		
		return interv;
    }
    
   
    
    public static Periodo getSemanaPasadaDesdeDomingo(Date fechaReferencia) {
    	Periodo interv = new Periodo();
    	
		Calendar cal = Calendar.getInstance();	
		cal.setTime(fechaReferencia);		
		int numDia = cal.get(Calendar.DAY_OF_WEEK);
		
		cal.add(Calendar.DAY_OF_WEEK, -numDia - 7 + 1);
		interv.setInicio(cal.getTime());//Domingo anterior
		
		cal.setTime(fechaReferencia);
		cal.add(Calendar.DAY_OF_WEEK, -numDia - 1 + 1);
		interv.setFin(cal.getTime());//Sábado anterior
		
		return interv;
    }
    
    public static Periodo getUltimasSemanas_SabadoMediodia(int nSemanas, Date fechaReferencia) {
    	return getUltimasSemanas(nSemanas,fechaReferencia,CAMBIO_SEMANA.SABADO_MEDIODIA);
    }
    
    public static Periodo getUltimasSemanas(int nSemanas, Date fechaReferencia, CAMBIO_SEMANA cambioSemana) {
    	//Por defecto es cambioSemana en Java = DOMINGO_00HRS
    	
    	//Calendar.SUNDAY (Domingo) = 1
    	//Calendar.MONDAY (Lunes) = 2
    	//...
    	//Calendar.SATURDAY (Sabado) = 7
    	
    	Periodo interv = new Periodo();
    	
		Calendar cal = Calendar.getInstance();	
		cal.setTime(fechaReferencia);		
		int numDia = cal.get(Calendar.DAY_OF_WEEK);
		int horDia = cal.get(Calendar.HOUR_OF_DAY);
		
		int sumando_semanaActual_primerDia = -numDia +1; 
		int sumando_semanaActual_ultimoDia = sumando_semanaActual_primerDia + 6; 
		
		int sumando_inicio = sumando_semanaActual_primerDia - 7*nSemanas;//primer dia hace "n" semanas
		int sumando_fin = sumando_semanaActual_ultimoDia - 7;//ultimo dia de semana pasada
		
		if(cambioSemana==CAMBIO_SEMANA.SABADO_MEDIODIA) {
			if(numDia==Calendar.SATURDAY) {//si es sabado
				if(horDia>12) {//estamos en la siguiente semana, entonces periodo calculado se adelanta una semana
					sumando_inicio += 7;
					sumando_fin += 7;
				}
			}
		}
		else if(cambioSemana==CAMBIO_SEMANA.LUNES_00HRS) {
			if(numDia==Calendar.SUNDAY) {//si es domingo
				//todavia seguimos en la semana y ya cambio de semana, entoncesces retrocedemos una semana
				sumando_inicio -= 7;
				sumando_fin -= 7;
			}
			
			sumando_inicio += 1;//Pasar de domingo a lunes
			sumando_fin += 1;//Pasar de sabado a domingo			
		}
		
		cal.add(Calendar.DAY_OF_YEAR, sumando_inicio);		
		interv.setInicio(cal.getTime());
		
		cal.setTime(fechaReferencia);
		cal.add(Calendar.DAY_OF_WEEK, sumando_fin);
		interv.setFin(cal.getTime());
		
		return interv;
    }
    
    ////////////////////////////////////////////////////////////////////////////
    
    //http://stackoverflow.com/questions/6531632/conversion-from-12-hours-time-to-24-hours-time-in-java
    public static String convertir12HorasTo24Horas(String tiempo12Horas) throws ParseException {
       SimpleDateFormat displayFormat = new SimpleDateFormat("HH:mm");
       SimpleDateFormat parseFormat = new SimpleDateFormat("hh:mm a");
       Date date = parseFormat.parse(tiempo12Horas);  
       //System.out.println(parseFormat.format(date) + " = " + displayFormat.format(date));
       return displayFormat.format(date);
    }
    
    //http://stackoverflow.com/questions/6907968/how-to-convert-24-hr-format-time-in-to-12-hr-format
    public static String convertir24HorasTo12Horas(String tiempo24Horas, boolean mostrarAMPM) throws ParseException {
        String formato = mostrarAMPM ? "h:mm a" : "h:mm";
        final SimpleDateFormat displayFormat = new SimpleDateFormat(formato);
        final SimpleDateFormat parseFormat = new SimpleDateFormat("H:mm");
        final Date date = parseFormat.parse(tiempo24Horas);
        //System.out.println(date);
        //System.out.println(displayFormat.format(date));
        return displayFormat.format(date);
    }
    
    //Autor: Ramon De la Cruz
    public static String convertirVarios24HorasSeparadorPorComasTo12Horas(String tiemposEn24Horas) throws ParseException {
        return convertirVarios24HorasSeparadorPorComasTo12Horas(tiemposEn24Horas, true);
    }
    
    //Autor: Ramon De la Cruz
    public static String convertirVarios24HorasSeparadorPorComasTo12Horas(String tiemposEn24Horas, boolean mostrarAMPM) throws ParseException {
        String tiempos24[] = StringUtil.splitPorComasEspaciosToArray(tiemposEn24Horas);
        StringBuilder sb = new StringBuilder();
        for(String t24 : tiempos24) {
            sb.append(convertir24HorasTo12Horas(t24+":00",mostrarAMPM));
            sb.append(", ");
        }        
        sb.deleteCharAt(sb.length()-1);//borrando la coma        
        sb.deleteCharAt(sb.length()-1);//borrando el espacio
        return sb.toString();
    }
    
    public static String getHoyString(DateFormat dateFormat) {    	
    	return dateFormat.format(getHoy());
    }
    
    public static String getHoyString(String patronFecha) {        
        DateFormat dateFormat = new SimpleDateFormat(patronFecha);
        return getHoyString(dateFormat);
    }
    
    public static Date getFechaHoy() throws ParseException {
    	return getHoy(dateFormatFecha);
    }
    
    public static Date getHoy(DateFormat dateFormat) throws ParseException {
    	Date hoy = getHoy();
    	return dateFormatFecha.parse(dateFormatFecha.format(hoy));
    }
  
    public static Date getHoy() {
    	//Con Calendar
    	Calendar cal = Calendar.getInstance();
    	//System.out.println(dateFormat.format(cal.getTime()));
    	return cal.getTime();
    }  
    
    public static String getFechaHoraHoyString() {
        return getHoyString("yyyy/MM/dd HH:mm:ss");
    }
    
    public static String getFechaHoyString() {
        return getHoyString(dateFormatFecha);
    }
    
    public static int getAnhoActual() {
        return Integer.parseInt(getHoyString("yyyy"));
    }
    
    public static int getMesActual() {
        return Integer.parseInt(getHoyString("MM"));
    }
    
    public static String getFechaHoraHoyString2() {
        //Con Date
        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Date date = new Date();
        //System.out.println(dateFormat.format(date));
        return dateFormat.format(date);
    }
    
    public static Date sumar(Date fecha, long milisegundos) {
        return new Date(fecha.getTime()+milisegundos);
    }    
    
    
    
    public static int[] split(String fecha) {        
        String[] datos = fecha.split("/");        
        int[] datosInt = new int[3];
        datosInt[0] = Integer.parseInt(datos[0]);
        datosInt[1] = Integer.parseInt(datos[1]);
        datosInt[2] = Integer.parseInt(datos[2]);
        return datosInt;
    }
    

    
    public static int getDiferenciaMesesNominales(String inicio, String fin) throws ParseException {
    	return getDiferenciaMesesNominales(StringToDate(inicio), StringToDate(fin));
    }
    
    public static int getDiferenciaMesesNominales(Date inicio, Date fin) {
    	return getDiferenciaMeses(inicio,fin,false);
    }
    
    public static int getDiferenciaMesesReales(String inicio, String fin) throws ParseException {
    	return getDiferenciaMesesReales(StringToDate(inicio), StringToDate(fin));
    }
    
    public static int getDiferenciaMesesReales(Date inicio, Date fin) {
    	return getDiferenciaMeses(inicio,fin,true);
    }
    
    /*
    ("27/07/2015","29/07/2015") Nominal --> 0  Real--> 0
	("27/07/2015","03/08/2015") Nominal --> 1  Real--> 0		
	("27/07/2015","27/08/2015") Nominal --> 1  Real--> 1
	("27/07/2015","28/08/2015") Nominal --> 1  Real--> 1
	("27/07/2015","31/08/2015") Nominal --> 1  Real--> 1
	("27/07/2015","01/09/2015") Nominal --> 2  Real--> 1
	("27/07/2015","27/09/2015") Nominal --> 2  Real--> 2
	("27/07/2015","28/09/2015") Nominal --> 2  Real--> 2
     */
    //http://stackoverflow.com/questions/16558898/get-difference-between-two-dates-in-months-using-java
    private static int getDiferenciaMeses(Date inicio, Date fin, boolean mesesReales) {
    	Calendar inicioCalendar = Calendar.getInstance();
    	inicioCalendar.setTime(inicio);
    	Calendar finCalendar = Calendar.getInstance();
    	finCalendar.setTime(fin);
    	
    	int correccion = 0;
    	if(mesesReales) {
    		int diaIni = inicioCalendar.get(Calendar.DAY_OF_MONTH);
    		int diaFin = finCalendar.get(Calendar.DAY_OF_MONTH);
    		if(diaFin<diaIni)
    			correccion = -1;
    	}
    	
    	int difAnhos = finCalendar.get(Calendar.YEAR) - inicioCalendar.get(Calendar.YEAR);
    	return difAnhos * 12 + finCalendar.get(Calendar.MONTH) - inicioCalendar.get(Calendar.MONTH) + correccion;
    }
    
    public static long getDiferenciaMinutos(Date inicio, Date fin) {
    	long dif = fin.getTime() - inicio.getTime();    	
    	return dif / (60 * 1000) % 60;
    }
    
    public static Integer getEdad(String fechaNacimiento, String fechaReferencia) throws ParseException {
    	if(fechaNacimiento==null)
    		return null;
    	return getEdad(StringToDate(fechaNacimiento), StringToDate(fechaReferencia));
    }
    
    public static Integer getEdad(String fechaNacimiento) throws ParseException {
    	if(fechaNacimiento==null)
            return null;
    	return getEdad(StringToDate(fechaNacimiento), new Date());
    }
    
    //http://www.forosdelweb.com/f45/calcular-edad-apartir-fecha-nacimiento-692695/    
    //Otro método: http://www.informaticosmurcia.es/calcular-edad-de-una-persona-en-java/
    public static Integer getEdad(Date fechaNacimiento, Date fechaReferencia) {     //fecha_nac debe tener el formato dd/MM/yyyy   
        Calendar cal1 = Calendar.getInstance();
		cal1.setTime(fechaNacimiento);
		
		Calendar cal2 = Calendar.getInstance();
		cal2.setTime(fechaReferencia);
		
        int anhos = cal2.get(Calendar.YEAR) - cal1.get(Calendar.YEAR);
        int mes = cal2.get(Calendar.MONTH) - cal1.get(Calendar.MONTH);
        if (mes < 0) {
          anhos = anhos - 1;
        } else if (mes == 0) {
        	int dia_referencia = cal2.get(Calendar.DAY_OF_MONTH);
        	int dia_cumpleanhos = cal1.get(Calendar.DAY_OF_MONTH);
		    if (dia_referencia < dia_cumpleanhos) {
		      anhos = anhos - 1;
		    }
        }
        return anhos;
    }
    



    
}
