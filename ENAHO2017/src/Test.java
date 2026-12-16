import java.util.ArrayList;
import java.util.List;

//aguas aguas
public class Test {

	/**
	 * @param args
	 */
	public static void main(String[] args) {	
			
		/*
		String f[] = "20/07/2016".split("\\\\");
        //test de nuevo 
        System.out.println(f);
        */
		
		//RAMON Bowling abc
		//RAMON test hog rider
		// Como se resuelve un conflicto en GIT??
        List<String> cadenas = new ArrayList<String>();
        cadenas.add("1");
        cadenas.add("2");
        cadenas.add("3");
        for (int i = 0; i < cadenas.size(); i++) {
            cadenas.add(i, "'"+cadenas.get(i)+"'");
        }
        System.out.println(cadenas);
	}

}
