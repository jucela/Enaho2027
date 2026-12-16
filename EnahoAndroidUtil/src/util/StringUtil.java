package util;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;


//StringBuffer is synchronized, StringBuilder is not.
//http://stackoverflow.com/questions/355089/stringbuilder-and-stringbuffer-in-java

/**
 *
 * @author Rdelacruz
 * @version 2014.12.18
 */
public class StringUtil {
    
    //http://stackoverflow.com/questions/7488643/java-how-to-convert-comma-separated-string-to-arraylist
    public static String [] splitPorComasEspaciosToArray(String cadena) {
        return cadena.split("\\s*,\\s*");//considera 0 o mas espacios antes y despues de la coma
    }
    
    public static String [] splitPorComasToArray(String cadena) {
        return cadena.split(","); //no toma en cuenta los espacios antes y despues de las comas
    }
    
    public static List<String> splitPorLongitudToList(String cadena, int longitud) {
    	return Arrays.asList(splitPorLongitud(cadena,longitud));
    }
    public static String [] splitPorLongitud(String cadena, int longitud) {
    	int n = cadena.length()/longitud;    	
    	String subcadenas[] = new String[n];    	
		if(n>0) {
			for (int i = 0; i < n; i++) {
				subcadenas[i] = cadena.substring(i*longitud, (i+1)*longitud);
			}
		}		
		return subcadenas;
    }
    
    public static String [] splitToArray(String cadena, String separadorEnExpresionRegular) {
        return cadena.split(separadorEnExpresionRegular);
    }
    
    //http://stackoverflow.com/questions/10631715/splitting-a-comma-separated-string
    public static List<String> splitToList(String cadena, String separadorEnExpresionRegular) {
        return Arrays.asList( cadena.split(separadorEnExpresionRegular) );
    }
    
    //http://stackoverflow.com/questions/205555/the-most-sophisticated-way-for-creating-comma-separated-strings-from-a-collectio
    //http://stackoverflow.com/questions/6622974/convert-string-to-comma-separated-string-in-java
    public static String unirSeparadoPor(String cadenas[], String separador) {
        StringBuilder sb = new StringBuilder();
        for(String string : cadenas) {
            sb.append(string);
            //sb.append(",");//para el caso de una coma
            sb.append(separador);
        }
        //return sb.length() > 0 ? sb.substring(0, sb.length() - 1): "";//para el caso de una coma
        return sb.length() > 0 ? sb.substring(0, sb.length() - separador.length()): "";
    }
    
    public static String unirSeparadoPor(List<String> cadenas, String separador) {
        StringBuilder sb = new StringBuilder();
        for(String string : cadenas) {
            sb.append(string);
            sb.append(separador);
        }
        return sb.length() > 0 ? sb.substring(0, sb.length() - separador.length()): "";
    }
    
    public static Integer StringtoInteger(String numero) {
        if(numero!=null) {
            numero = numero.trim();
            if(!numero.isEmpty())
                return Integer.valueOf(numero);
        }
        return null;
        //return numero!=null ? Integer.valueOf(numero.trim()) : null;        
    }
    
    public static int StringtoIntExcepto2oMasNueves(String numero) {
		return StringtoInt(numero,"99+");
	}
    
    public static int StringtoInt(String numero) {
    	return StringtoInt(numero,null);
    }
    
    public static int StringtoInt(String numero, String exceptoPatron) {
        if(numero!=null) {
            numero = numero.trim();
            if(!numero.isEmpty() && (exceptoPatron==null || !numero.matches(exceptoPatron) )) {
            	try {
            		return Integer.parseInt(numero);
            	}
            	catch(NumberFormatException e1) {
            		try {
            			return (int)Double.parseDouble(numero);
            		}
            		catch(NumberFormatException e2) {
            			
            		}
            	}
            }
        }
        return 0;
        //return numero!=null ? Integer.parseInt(numero.trim()) : 0;
    }
    
    public static Boolean StringtoBoolean(String valor) {
        return StringtoBoolean(valor,"0");
    }
    
    public static Boolean StringtoBoolean(String valor, String valorFalso) {
        if(valorFalso==null)//para valores de checkbox
            return valor!=null;
        
        return valor!=null ? ! valor.trim().equals(valorFalso) : null;
    }
    
    public static String trim(String texto) {
        return texto==null? null : texto.trim();
    }
    
    //http://stackoverflow.com/questions/782178/how-do-i-convert-a-string-to-an-inputstream-in-java
    public static InputStream stringToInputStream(String texto) {
        return new ByteArrayInputStream(texto.getBytes());
    }
            
            
    public static byte[] stringToBytes(String texto, boolean textoEsUTF8) 
            throws UnsupportedEncodingException {
        
        //http://stackoverflow.com/questions/20227/how-do-i-use-3des-encryption-decryption-in-java
        if(textoEsUTF8) {
            return texto.getBytes("utf-8");
            //return texto.getBytes(Charset.forName("UTF-8")); 
        }
            
        //http://stackoverflow.com/questions/18571223/convert-java-string-to-byte-array
        return texto.getBytes();
    }

    public static BigDecimal StringtoBigDecimal(String valor) {
        String v = trim(valor);
        if(v!=null && !v.isEmpty())
            return new BigDecimal(v);
        return null;
    }
    
    public static BigDecimal StringtoBigDecimalZero(String valor) {
        BigDecimal bd = StringtoBigDecimal(valor);
        return bd==null ? BigDecimal.ZERO : bd;
    }
    
    /*
    //http://stackoverflow.com/questions/18231802/how-can-i-parse-a-string-to-bigdecimal
    public static BigDecimal StringtoBigDecimal(String numero) throws ParseException {
    	// Create a DecimalFormat that fits your requirements
    	DecimalFormatSymbols symbols = new DecimalFormatSymbols();
    	symbols.setGroupingSeparator(',');
    	symbols.setDecimalSeparator('.');
    	String pattern = "#,##0.0#";
    	DecimalFormat decimalFormat = new DecimalFormat(pattern, symbols);
    	decimalFormat.setParseBigDecimal(true);

    	// parse the string
    	//return (BigDecimal) decimalFormat.parse("10,692,467,440,017.120");      
    	return (BigDecimal) decimalFormat.parse(numero);      
    }
    */

    public static boolean esEntero(String valor) {
    	try {
    		Integer.parseInt(valor);
    		return true;
    	} catch(Exception e) {
    		return false;
    	}
    }
    
    public static boolean esVacioONulo(String valor) {
        return valor==null || valor.trim().isEmpty();
    }
    
    public static String filtrarVacioONulo(String valor) {
        return esVacioONulo(valor) ? null : valor;
    }
    
    public static String StringOVacio(String valor) {
        return valor==null ? "" : valor;
    }
    
    public static List<Integer> indicesDe(String texto, char caracter) {
    	List<Integer> indices = new ArrayList<Integer>();
    	for(int i =0; i < texto.length(); i++)
    	    if(texto.charAt(i) == caracter)
    	        indices.add(i);
    	return indices;
    }
    
    
    public static String replaceParameters(
    		String texto,
    		Map<Integer,String> parametros) {
    	return replaceParameter(texto,parametros,"\\?");//usa el patron '?' por defecto
    }
  
    //Autor: Ramón
    public static String replaceParameter(
    		String texto,    		
    		Map<Integer,String> parametros,
    		String patron) {
		String[] partes = texto.split(patron, -1);   		
		if(partes.length>1) {//si existen caracteres del patron
			StringBuilder sb =  new StringBuilder();
			sb.append(partes[0]);
			for(int i=1; i<partes.length; i++) {
				sb.append(parametros.get(i));
				sb.append(partes[i]);
			}
			return sb.toString();
		}
		return texto;
    }
    
    public static boolean matchesSoloNueves(String texto) {
    	//NO: ""
    	//SI: "9","99","999"
    	return texto.matches("9+");
    }
    
    public static boolean matchesEnCualquierPosicion(String texto, String patron) {
    	//Ejemplo Si patron="ab"
    	//SI: abece, ambab 
    	//NO: afb
    	return texto.matches(".*"+patron+".*");
    }
    
    /*
    public static boolean splitEqualsOr(String texto, String ... valores) {
    	int n = valores.length>0 ? valores[0].length() : 0;
    	return splitEqualsOr(texto,n,valores);
    }
    
    public static boolean splitEqualsOr(String texto, int longitud, String ... valores) {    	
    	if(longitud>0) {
	    	List<String> cadenas = splitPorLongitudToList(texto, longitud);    	
	    	for (int i = 0; i < valores.length; i++) {
				if(cadenas.contains(valores[i]))
					return true;
			}
	    	return false;
    	}
    	
    	return false;
    }
    
    public static boolean splitEqualsAnd(String texto, String ... valores) {
    	int n = valores.length>0 ? valores[0].length() : 0;
    	return splitEqualsAnd(texto,n,valores);
    }
    
    public static boolean splitEqualsAnd(String texto, int longitud, String ... valores) {
    	if(longitud>0) {
    		List<String> cadenas = splitPorLongitudToList(texto, longitud);    	
    		for (int i = 0; i < valores.length; i++) {
    			if(!cadenas.contains(valores[i]))
    				return false;
    		}
    		return true;
    	}
    	
    	return false;
    }
    */      
    
    //Nota: Listas creadas con Arrays.asList() no soportan remove()
	//http://stackoverflow.com/questions/2965747/why-i-get-unsupportedoperationexception-when-trying-to-remove-from-the-list
    public static List<String> asListRemovible(String[] arreglo) {
    	return new LinkedList<String>(Arrays.asList(arreglo)); 
    }
    
    //http://stackoverflow.com/questions/17279519/removing-items-from-list-in-java
    public static boolean contieneYRemover(List<String> lista, String valor) {
    	for (Iterator<String> it = lista.listIterator(); it.hasNext(); ) {
    	    String v = it.next();
    	    if (valor.equals(v)) {    	    	
    	        it.remove();
    	        return true;
    	    }
    	}
    	return false;
    }
    
    public static boolean contieneOR(String[] cadenas, String ... valoresOR) {    	
    	if(cadenas.length>0) {
	    	List<String> listaCadenas = Arrays.asList(cadenas);    	
	    	for (int i = 0; i < valoresOR.length; i++) {
				if(listaCadenas.contains(valoresOR[i]))
					return true;
			}
    	}    	
    	return false;
    }
    
    public static boolean contieneSoloOR(String[] cadenas, String ... valoresOR) {
    	if(cadenas.length>0) {
	    	return contieneSoloOR(Arrays.asList(cadenas),valoresOR);
    	}    	
    	return true;
    }
    
    public static boolean contieneSoloOR(List<String> listaCadenas, String ... valoresOR) {
    	if(listaCadenas!=null) {
	    	for (int i = 0; i < valoresOR.length; i++) {
				if(!listaCadenas.contains(valoresOR[i]))
					return false;
			}
    	}    	
    	return true;
    }
    
    /**
     * 
     * @param cadenas 
     * @param valorAND Valor que siempre debe estar (valor obligatorio)
     * @param valoresOR Por lo menos uno de estos valores debe estar (valores opcionales)
     * @return retorna si "cadenas" tiene solo valores: valorObligatorio y valoresOpcionales. Si tuviera otro valor, entonces retorna falso.
     */
    public static boolean contieneSoloAND_OR(String[] cadenas, String valorAND, String ... valoresOR ) {
    	List<String> lista = asListRemovible(cadenas);  	
    	
    	if(lista.contains(valorAND)) {
    		lista.remove(valorAND);//para considerar solo los otros valores diferentes a valorAND para el OR
    		
    		if(valoresOR.length>0) {
    			for (int i = 0; i < valoresOR.length; i++) {
    				String v = valoresOR[i];
					if(lista.contains(v))
						lista.remove(v);
				}
    		}    		
    		return lista.isEmpty();
    	}
    	return false;
    }
    
    public static String[] toArray(List<String> lista) {
    	String[] array = new String[lista.size()];
    	lista.toArray(array);
    	return array;
    }
    
    //http://stackoverflow.com/questions/1235179/simple-way-to-repeat-a-string-in-java
    //https://gist.github.com/umidjons/10859940
    public static String repetir(String texto, int nVeces) {
    	if(nVeces>0) {
    		return new String(new char[nVeces]).replace("\0", texto);
    	}
    	return "";
    }
    
    /*
    public static String repetirTexto(String texto, int nVeces) {
        String rep = "";
        for(int i=0; i<nVeces; i++) {
            rep = rep.concat(texto);
        }
        return rep;
    }
    */
    
}


