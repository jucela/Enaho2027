package gob.inei.enaho.fragment.enaho01a;

import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.model.entity.DiccionarioActividad;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class Spelling {
	
	
	private List<DiccionarioActividad> diccionario = AppContext.getServices().getDiccionarioOcupacion();
	private final ConcurrentHashMap<String, Integer> nWords = new ConcurrentHashMap<String, Integer>();

	public Spelling() {
		for (DiccionarioActividad palabra :diccionario) {
			nWords.put(palabra.getNombre().trim(),1);
		}
	}
	
	public Spelling(String file) throws IOException {
		try {
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	private final ArrayList<String> edits(String word) {
		ArrayList<String> result = new ArrayList<String>();
		
		for (int i=0; i < word.length(); ++i) {
			result.add(word.substring(0, i) + word.substring(i+1));
		}
			
		for (int i=0; i < word.length()-1; ++i) {
			result.add(word.substring(0, i) + word.substring(i+1, i+2) + word.substring(i, i+1) + word.substring(i+2));
		}
		
		for (int i=0; i < word.length(); ++i) {
			for (char c='a'; c <= 'z'; ++c) {
				result.add(word.substring(0, i) + String.valueOf(c) + word.substring(i+1));
			}
		}
		
		for (int i=0; i <= word.length(); ++i) {
			for (char c='a'; c <= 'z'; ++c) {
				result.add(word.substring(0, i) + String.valueOf(c) + word.substring(i));
			}
		}
		
		return result;
	}

	public final String correct(String word) {
		
		if (nWords.containsKey(word)) {
			return word;
		}
		
		ArrayList<String> list = edits(word);
		HashMap<Integer, String> candidates = new HashMap<Integer, String>();
		
		for (String s : list) {
			if (nWords.containsKey(s)) {
				candidates.put(nWords.get(s),s);
			}
		}
		
		if (candidates.size() > 0) {
			return candidates.get(Collections.max(candidates.keySet()));
		}
		
		for (String s : list) {
			for (String w : edits(s)) {
				if (nWords.containsKey(w)) {
					candidates.put(nWords.get(w),w);
				}
			}
		}		
		return candidates.size() > 0 ? candidates.get(Collections.max(candidates.keySet())) : word;
	}
}