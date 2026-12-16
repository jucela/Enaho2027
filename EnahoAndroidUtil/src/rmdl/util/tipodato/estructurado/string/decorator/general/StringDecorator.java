package rmdl.util.tipodato.estructurado.string.decorator.general;

import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.math.BigDecimal;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import rmdl.util.base.matematicas.i_analisis.funciones.Procedimiento;
import rmdl.util.base.patron.estructural.decorator.DecoratorObjectBase;
import rmdl.util.base.tipodato.estructurado.iterable.IterarListener;
import rmdl.util.base.tipodato.estructurado.iterable.ResultadoIteracion;
import rmdl.util.tipodato.TipoDatoException;


//StringBuffer is synchronized, StringBuilder is not.
//http://stackoverflow.com/questions/355089/stringbuilder-and-stringbuffer-in-java

//PrintStream (extends OutputStream) vs PrintWriter (extends Writer)
//As a general rule, if you're writing character data, use Writer instances. If you're writing binary (or mixed) data use OutputStream instances.
//https://stackoverflow.com/questions/11372546/printstream-vs-printwriter

//////////////////////////////
//  split() --> separar
//  join()  --> unir
/////////////////////////////

/*
NOTA: java.nio.charset.StandardCharsets recien soportado en API 19 de Android
https://docs.oracle.com/javase/7/docs/api/java/nio/charset/Charset.html
US-ASCII	Seven-bit ASCII, a.k.a. ISO646-US, a.k.a. the Basic Latin block of the Unicode character set
ISO-8859-1  ISO Latin Alphabet No. 1, a.k.a. ISO-LATIN-1
UTF-8		Eight-bit UCS Transformation Format
UTF-16BE	Sixteen-bit UCS Transformation Format, big-endian byte order
UTF-16LE	Sixteen-bit UCS Transformation Format, little-endian byte order
UTF-16		Sixteen-bit UCS Transformation Format, byte order identified by an optional byte-order mark
*/

public class StringDecorator 
extends DecoratorObjectBase<String>
{

	public StringDecorator(String cadena) {
		super(cadena);
	}
	
	public StringDecorator(byte[] bytesUTF8) throws UnsupportedEncodingException {
		//super(new String(bytesUTF8,StandardCharsets.UTF_8));
		super(new String(bytesUTF8,"UTF-8"));
	}
	
	//PREDICADOS	
	public boolean esVacioONulo() {
	    String valor = getComponente();    	
	    return valor==null || valor.trim().isEmpty();
    }
	    
    public boolean matchesSolo(char c) {
    	return getComponente().matches(c+"+");
    }
      
    public boolean matchesSoloNueves() {
    	//NO: ""
      	//SI: "9","99","999"
      	return getComponente().matches("9+");
    }
      
    public boolean matchesEnCualquierPosicion(String patron) {
    	//Ejemplo Si patron="ab"
      	//SI: abece, ambab 
      	//NO: afb
    	return getComponente().matches(".*"+patron+".*");
    }
    
    public boolean equalsIgnoreCaseAlguno(String ... valores) {
		for(String v : valores) {
			if(getComponente().equalsIgnoreCase(v))
				return true;
		}
		return false;
	}
	
	public boolean equalsIgnoreCaseTodos(String ... valores) {
		for(String v : valores) {
			if(!getComponente().equalsIgnoreCase(v))
				return false;
		}
		return true;
	}
	
	public boolean empiezaCon(String [] cadenas) {
		for(String c : cadenas) {
			if(componente.startsWith(c))
				return true;
		}
		return false;
	}
	
	
	//////////////////////////////////////////////////////////////////
	//Programacion funcional
	//https://stackoverflow.com/questions/2451650/how-do-i-apply-the-for-each-loop-to-every-character-in-a-string
	public final void paraCada(ProcedimientoChar p) throws Exception {
		for(char c : componente.toCharArray())
			p.ejecutar(c);
	}
	
	public final String mapear(FuncionChar f) throws TipoDatoException {
		//https://www.journaldev.com/13115/convert-char-to-string-java
		char arreglo[] = componente.toCharArray();	
		int i=0;
		for(char c : arreglo) {
			arreglo[i++]=f.aplicar(c);
		}
		return new String(arreglo);
	}
	///////////////////////////////
	
	//http://stackoverflow.com/questions/4545937/java-splitting-the-filename-into-a-base-and-extension
	private String[] dividirNombreArchivo() {
		return componente.split("\\.(?=[^\\.]+$)");//test.cool.awesome.txt --> ["test.cool.awesome", "txt"]
	}
		
	public String subcadenaFinal(int indiceInicial, String cadenaFinal) {
    	int pos = componente.lastIndexOf(cadenaFinal);
    	if (pos > 0) {
    		return componente.substring(0, pos);
    	}
    	return componente;
	}
	
	public String[] separar2(String separador) {
		int pos = componente.lastIndexOf(separador);
		if (pos >= 0) {
			return new String[] {componente.substring(0,pos),componente.substring(pos+separador.length())};
		}
		return null;
	}
	
	public boolean tieneExtension(String extension) {
		return componente.toLowerCase(Locale.getDefault()).endsWith("."+extension);
	}
	
	public String getExtension() {
		String[] tokens = dividirNombreArchivo();
    	if(tokens.length>1)
    		return tokens[1];
    	return null;
	}
	
	public String getSinExtension() {
		String[] tokens = dividirNombreArchivo();
    	if(tokens.length>0)
    		return tokens[0];//["test.cool.awesome", "txt"]
    	return null;
	}
	
	public String getConOtraExtension(String extensionNueva) {
		String nombreArchivo = componente;
    	int pos = nombreArchivo.lastIndexOf(".");
    	if (pos >= 0) {
    		return nombreArchivo.substring(0, pos)+"."+extensionNueva;
    	}
    	return nombreArchivo+"."+extensionNueva;
    }
		
    //http://stackoverflow.com/questions/10631715/splitting-a-comma-separated-string
    public String [] separar(String separadorEnExpresionRegular) {
        return getComponente().split(separadorEnExpresionRegular);
    }
    
    //https://localcoder.org/java-split-string-on-comma-except-when-between-parenthesis
	public String[] separarExcluyendoSeparadoresEntreParentesis(String separador) {
		return componente.split(separador+"(?![^()]*\\))");
	}
    
    public String [] separarPorEspacios() {
        return getComponente().split("[ \\t\\f\\r\\n]+");//considera 0 o mas espacios, tabulaciones, saltos de linea
    }
    
    public List<String> separarPorEspacios(List<String> excepto1) {
    	return separarPorEspacios(excepto1,null);
    }
    
    public List<String> separarPorEspacios(List<String> excepto1,List<String> excepto2) {  	
    	String palabras[] = separarPorEspacios();
    	if((excepto1==null || excepto1.isEmpty()) && (excepto2==null || excepto2.isEmpty())) {
    		return Arrays.asList(palabras);
    	}
    	else {
    		List<String> palabrasFiltradas = new ArrayList<String>();
    		if(excepto1!=null) {
    			if(excepto2!=null) {
    				for(String p: palabras) {
    					if(!excepto1.contains(p) && !excepto2.contains(p))
    		    			palabrasFiltradas.add(p);
    				}
    			}
    			else {
    				for(String p: palabras) {
    					if(!excepto1.contains(p))
    		    			palabrasFiltradas.add(p);
    				}
    			}
    		}
    		else {
    			if(excepto2!=null) {
    				for(String p: palabras) {
    					if(!excepto2.contains(p))
    		    			palabrasFiltradas.add(p);
    				}
    			}
    		}    			    	
	    	return palabrasFiltradas;
    	}   	
    }
	
    //http://stackoverflow.com/questions/7488643/java-how-to-convert-comma-separated-string-to-arraylist
    public String [] separarPorComasEspacios() {
        return getComponente().split("\\s*,\\s*");//considera 0 o mas espacios antes y despues de la coma
    }
    
    public String [] separarPorComas() {
        return getComponente().split(","); //no toma en cuenta los espacios antes y despues de las comas
    }
    
    public String [] separarPorLongitud(int longitud) {
    	String cadena = getComponente();
    	int n = cadena.length()/longitud;    	
    	String subcadenas[] = new String[n];    	
		if(n>0) {
			for (int i = 0; i < n; i++) {
				subcadenas[i] = cadena.substring(i*longitud, (i+1)*longitud);
			}
		}		
		return subcadenas;
    }
    
    public String [] separarPorPuntos() {
        return getComponente().split("\\.");
    }    

//  public static List<String> separarPorLongitudToList(String cadena, int longitud) {
//  	return Arrays.asList(separarPorLongitud(cadena,longitud));
//  }
            
//    public static List<String> splitToList(String cadena, String separadorEnExpresionRegular) {
//        return Arrays.asList( cadena.split(separadorEnExpresionRegular) );
//    }
    
    ////////////////////////////////////////////
    
    
      
    public String trim() {
    	String texto = getComponente();
        return texto==null? null : texto.trim();
    }
     
    
    
	public BigDecimal toBigDecimal() {
	    String v = trim();
	    if(v!=null && !v.isEmpty())
	        return new BigDecimal(v);
	    return null;
	}
      
	public BigDecimal toBigDecimalZero() {
		BigDecimal bd = toBigDecimal();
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
    
    public String StringVacioONulo(String valorSiEsVacioONulo) {
    	return esVacioONulo() ? valorSiEsVacioONulo : getComponente();
    }
      
    public String StringVacioONuloToNull() {
    	return StringVacioONulo(null);
    }
      
    public String StringNulo(String valorSiEsNulo) {
    	String valor = getComponente();
        return valor==null ? valorSiEsNulo : valor;
    }
      
    public String StringNuloToVacio() {
        return StringNulo("");
    } 
      
    public String replaceParameters(Map<Integer,String> parametros) {
      	return replaceParameter(parametros,"\\?");//usa el patron '?' por defecto
    }
    
    //Autor: RamÛn
    public String replaceParameter(Map<Integer,String> parametros,String patron) {
    	String texto = getComponente();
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

    public String completarIzquierda(String relleno, int tamanho) {
    	String texto = componente;
		if(texto==null)
			texto="";
		return new StringDecorator(relleno).repetir(tamanho-texto.length()) + texto;
    }
    
    public String completarDerecha(String relleno, int tamanho) {
    	String texto = getComponente();
		if(texto==null) 
			texto="";
		return texto + new StringDecorator(relleno).repetir(tamanho-texto.length());
    }
    
    //http://stackoverflow.com/questions/1235179/simple-way-to-repeat-a-string-in-java
    //https://gist.github.com/umidjons/10859940
    public String repetir(int nVeces) {
    	if(nVeces>0) {
    		return new String(new char[nVeces]).replace("\0", getComponente());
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
    
    public List<Integer> indicesDe(char caracter) {
    	String texto = getComponente();
      	List<Integer> indices = new ArrayList<Integer>();
      	for(int i =0; i < texto.length(); i++)
      	    if(texto.charAt(i) == caracter)
      	        indices.add(i);
      	return indices;
    }
    
    public int indiceUltimoDe(char caracter) {
    	String texto = getComponente();
      	for(int i=texto.length()-1; i >=0 ; i--)
      	    if(texto.charAt(i) == caracter)
      	        return i;
      	return -1;
    }
    
    /**
     *  System.out.println(StringUtil.extraerEntre("hola <ABC>", "<", ">")); // ABC
     * @param inicio
     * @param fin
     * @return 
     */    
    public String extraerEntre(String inicio, String fin) {
    	String cadena = getComponente();
        int a = cadena.indexOf(inicio);
        int b = cadena.indexOf(fin);
        return cadena.substring(a+inicio.length(),b);
    }
    
    public String decodificarUTF8() throws UnsupportedEncodingException {
    	String textoUTF8 = getComponente();
        return new String(textoUTF8.getBytes(),"UTF-8");
    	//return new String(textoUTF8.getBytes(),StandardCharsets.UTF_8);
    }
    
    //http://www.i18nqa.com/debug/utf8-debug.html    
    //https://stackoverflow.com/questions/14532657/java-trying-to-convert-a-string-which-contains-iso-8859-1-encoding-to-utf-8-but
    //PROBLEMA: bytes UTF-8 interpretados como bytes Windows-1252 (o ISO 8859-1)
    //https://stackoverflow.com/questions/16527576/httpservletrequest-utf-8-encoding
    public String decodificarUTF8_textoISO8859_1() throws UnsupportedEncodingException {
    	String texto = getComponente();
    	return new String(texto.getBytes("ISO-8859-1"),"UTF-8");
    	//return new String(texto.getBytes(StandardCharsets.ISO_8859_1),StandardCharsets.UTF_8);
    } 
   
    //https://stackoverflow.com/questions/5943152/string-decode-utf-8
    public byte[] codificarUTF8EnBytes() throws UnsupportedEncodingException {
    	String texto = getComponente();
    	if(texto==null)
    		return null;
        return texto.getBytes("UTF-8");
    	//return texto.getBytes(StandardCharsets.UTF_8);
    }
    
    public String codificarUTF8() throws UnsupportedEncodingException {
    	String texto = getComponente();
    	if(texto==null)
    		return null;
    	//return URLEncoder.encode(textoUTF8, "UTF-8");
        return new String(texto.getBytes("UTF-8"));
    	//return new String(texto.getBytes(StandardCharsets.UTF_8));
    }
    
    //javascript
    //encodeURIComponent()
    //decodeURIComponent()
    
    //Quitar acentos diacrÌticos o tildes
    //https://es.stackoverflow.com/questions/31178/c%C3%B3mo-limpiar-string-de-tildes-en-java
    public String quitarTildes() {//¡·…ÈÕÌ”Û⁄˙—Ò‹¸
    	String texto = getComponente();
    	texto = Normalizer.normalize(texto, Normalizer.Form.NFD);
    	texto = texto.replaceAll("[\\p{InCombiningDiacriticalMarks}]", "");
	    return texto;
	}
    
    //http://www.javamexico.org/blogs/jpaul/quitar_acentos_y_caracteres_especiales
    public String quitarTildesDeSoloVocales() {//¡·…ÈÕÌ”Û⁄˙
    	String texto = getComponente();
    	if (texto == null) {
            return null;
        }
        char[] arreglo = texto.toCharArray();
        for (int i = 0; i < arreglo.length; i++) {
        	int pos = "¡·…ÈÕÌ”Û⁄˙".indexOf(arreglo[i]);
            //int pos = "¡·…ÈÕÌ”Û⁄˙".indexOf(arreglo[i]);
            if (pos > -1) {
            	arreglo[i] = "AaEeIiOoUu".charAt(pos);
            }
        }
        return new String(arreglo);
	}
    
	public int contarOcurrencias(String subcadena) {
		String cadena = getComponente();
		//RAMON
		String s = cadena.replace(subcadena, "");
		return (cadena.length() - s.length())/subcadena.length();
		//OTRAS FORMAS
		//https://stackoverflow.com/questions/275944/how-do-i-count-the-number-of-occurrences-of-a-char-in-a-string
		//https://stackoverflow.com/questions/767759/occurrences-of-substring-in-a-string
		//https://www.baeldung.com/java-count-chars
	}

	public final Map<String,Integer> contarOcurrencias() {
		StringContador c = new StringContador();
		c.contar(componente);		
		return c.getFrecuencias();
	}
	
	//https://stackoverflow.com/questions/17307761/is-there-a-java-equivalent-to-pythons-easy-string-splicing
	public String slice(String parametros) {
		String cadena = getComponente();
		String p[] = parametros.split(":");
		int a=0,b=cadena.length(),c=1;		
		switch(p.length) {
			case 3:
				if(!p[2].isEmpty()) 
					c = Integer.parseInt(p[2]);
			case 2:
				if(!p[1].isEmpty()) 
					b = Integer.parseInt(p[1]);
				if(b<0) 
					b = cadena.length() + b;
			case 1:
				if(!p[0].isEmpty()) 
					a = Integer.parseInt(p[0]);
				if(a<0) 
					a = cadena.length() + a;
		}
		
		switch(p.length) {
			case 1:// a:
				return cadena.substring(a);
			case 2:// a:b
				return cadena.substring(a,b);
			case 3:// a:b:c				
				StringBuilder sb = new StringBuilder();
				if(c>0) {
					for(int i=a; i<b; i+=c) {
						sb.append(cadena.charAt(i));
					}
					return sb.toString();
				}
				else if(c<0) {
					for(int i=b-1; i>=a; i+=c) {
						sb.append(cadena.charAt(i));
					}
					return sb.toString();
				}
		}
		return null;
	}

	public String recodificar(String valorInicial, String valorFinal) {
		String obj = getComponente();
		return valorInicial.equals(obj) ? valorFinal : obj;
	}

	public String inverso() {
		return slice("::-1");
	}
	
	//https://www.geeksforgeeks.org/reverse-a-string-in-java/
	public String inverso1() {//demora m·s
		 byte [] original = getComponente().getBytes();		  
	     byte [] inverso = new byte [original.length]; 
	  
	     for (int i=0; i<original.length; i++) 
	    	 inverso[i] = original[original.length-i-1];
	     return new String(inverso);
	}

	//https://www.baeldung.com/java-write-reader-to-file
	public void escribir(File archivo) throws IOException {
		Writer writer = null;
		try {
			writer = new FileWriter(archivo);
			writer.write(getComponente());
		}
		finally {
			if(writer!=null) writer.close();
		}		
	}
	
	//http://stackoverflow.com/questions/11473805/create-a-xml-file-using-jsp-coding-and-store-in-local-disk-folder
	//https://www.baeldung.com/java-write-to-file
	public final void escribirBW(File archivo) throws IOException {
		BufferedWriter writer = null;
	    try {
			writer = new BufferedWriter(new FileWriter(archivo));
			writer.write(getComponente());
		}
		finally {
			if(writer!=null) writer.close();
		}
	}	
	
	public final void escribirPW(File archivo) throws FileNotFoundException  {
		PrintWriter writer = null;
		try {
			writer = new PrintWriter(archivo);
			writer.print(getComponente());
		}
		finally {
			if(writer!=null) writer.close();
		}
	}
	
	//Ventaja: UTF-8 soporta acentos y otros caracteres especiales
    //http://www.mkyong.com/java/how-to-write-utf-8-encoded-data-into-a-file-java/
    public final void escribirUTF8(File archivo) throws 
            UnsupportedEncodingException, IOException  {
    	FileOutputStream fos = null;
    	try {
	    	fos = new FileOutputStream(archivo);
	        Writer out = new BufferedWriter(new OutputStreamWriter(fos,"UTF8"));
	        //out.append("Website UTF-8").append("\r\n");
	        //out.append("?? UTF-8").append("\r\n");
	        //out.append("??????? UTF-8").append("\r\n");
	        out.write(getComponente());
	        out.flush();
	        out.close();
    	}
    	finally {
    		if(fos!=null)
    			fos.close();
    	}
    }
		
	public void escribir(OutputStream os) {
		PrintWriter writer = null;
		try {
			writer = new PrintWriter(os);
			writer.print(getComponente());
		}
		finally {
			if(writer!=null) writer.close();
		}
	}
	
	public void escribir_ISO_8859_1(OutputStream os) throws IOException {
		byte[] dataBytes = componente.getBytes("ISO-8859-1");
    	//os.write(dataBytes, 0, dataBytes.length);
		os.write(dataBytes);
	}

	//https://stackoverflow.com/questions/782178/how-do-i-convert-a-string-to-an-inputstream-in-java
    public InputStream toInputStreamUTF8() throws UnsupportedEncodingException {
        //return new ByteArrayInputStream(getComponente().getBytes(StandardCharsets.UTF_8));
    	return new ByteArrayInputStream(getComponente().getBytes("UTF-8"));
    }            
              
    public byte[] toBytes(boolean textoEsUTF8) 
              throws UnsupportedEncodingException {
    	String texto = getComponente();  
        //http://stackoverflow.com/questions/20227/how-do-i-use-3des-encryption-decryption-in-java
        if(textoEsUTF8) {
            return texto.getBytes("utf-8");
            //return texto.getBytes(Charset.forName("UTF-8")); 
        }
            
        //http://stackoverflow.com/questions/18571223/convert-java-string-to-byte-array
        return texto.getBytes();
    }
	
	//https://www.baeldung.com/java-convert-string-to-reader
	public void toReader(Procedimiento<Reader> listener) throws Exception {
		Reader reader = null;
		try {
			reader = new StringReader(getComponente());
			listener.ejecutar(reader);
		}
		finally {
			reader.close();
		}
	}
	
	public ResultadoIteracion iterarEntreEtiquetas(String etiqueta, IterarListener<String> listener) throws Exception {
		Pattern p = Pattern.compile("<"+etiqueta+">(.*?)</"+etiqueta+">");		
		Matcher m = p.matcher(componente);
		while(m.find()) {
			if(listener.onIterar(m.group(1))==ResultadoIteracion.BREAK)
				return ResultadoIteracion.BREAK;
		}
		return null;
	}

}
