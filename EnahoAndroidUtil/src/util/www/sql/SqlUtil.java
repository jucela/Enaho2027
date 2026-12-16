package util.www.sql;

public class SqlUtil {

    //Elimina eñes
    public static String codificarString(String data) {
            return data!=null ? data
                    .replace("ñ", "nh")
                    .replace("Ñ", "NH") : null;
    }

    //Introduce eñes
    public static String decodificarString(String data) {
            return data!=null ? data
                    .replace("nh", "ñ")
                    .replace("NH", "Ñ") : null;
    }

}
