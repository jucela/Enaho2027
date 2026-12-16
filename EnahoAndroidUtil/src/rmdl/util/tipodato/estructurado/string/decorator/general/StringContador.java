package rmdl.util.tipodato.estructurado.string.decorator.general;

import java.util.Map;
import java.util.TreeMap;

//subsequence y substring solo se diferencia en el tipo de dato devuelto
//https://stackoverflow.com/questions/26560440/difference-between-subsequence-and-substring-methods-in-java-string-class

//CharSequence es una interface para cadenas de solo lectura 
//https://docs.oracle.com/javase/7/docs/api/java/lang/CharSequence.html

//https://www.w3resource.com/java-tutorial/java-maps.php
public class StringContador {

	private final Map<String,Integer> frecuencias;
	
	public StringContador() {
		this.frecuencias = new TreeMap<String, Integer>();
		//TreeMap has faster iteration speed compare to other map implementation.
		//TreeMap is sorted order collection either natural ordering or custom ordering as per comparator.
	}
	
	public final void contar(String texto) {
		String[] words = texto.split(" ");
		for (int i = 0; i < words.length; i++) {
			String key = words[i].toLowerCase();
			if (key.length() > 0) {
				if (frecuencias.get(key) == null) {
					frecuencias.put(key, 1);
				} else {
					int value = frecuencias.get(key).intValue();
					value++;
					frecuencias.put(key, value);
				}
			}
		}
	}
	
	public final void contar(Iterable<String> textos) {
		for(String texto: textos) {
			contar(texto);		
		}
	}

	public final Map<String,Integer> getFrecuencias() {
		return frecuencias;
	}
	
//	public final List<Map.Entry<String,Integer>> getFrecuenciasOrdenadas() {
//		return MapUtil.getOrdenadosList(frecuencias);
//	}
	
}
