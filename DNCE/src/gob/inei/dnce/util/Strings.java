package gob.inei.dnce.util;

import java.util.StringTokenizer;

public class Strings {

	public Strings() {
	}
	
	public static String toCapitalizeCase(String aString) {
		aString = aString.toLowerCase();
		StringTokenizer st = new StringTokenizer(aString, " ");
		aString = "";
		while (st.hasMoreElements()) {
			String word = (String) st.nextElement();
			word = word.substring(0, 1).toUpperCase() + word.substring(1);
			aString += word + " ";
		}
		return aString.trim();
	}
}
