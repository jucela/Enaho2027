package util.date;

public enum Mes {
	
	ENE("Enero"),
    FEB("Febrero"),
    MAR("Marzo"),
    ABR("Abril"),
    MAY("Mayo"),
    JUN("Junio"),
    JUL("Julio"),
    AGO("Agosto"),
    SET("Setiembre"),
    OCT("Octubre"),
    NOV("Noviembre"),
    DIC("Diciembre");   
    
    private final String nombre;    
    
    private Mes(String nombre) {
        this.nombre = nombre;
    }
    
    public String getNombre() {
        return this.nombre;
    }
    
    public String getCodigoString(){
       int n = this.ordinal()+1;
       return n<10?"0"+n:""+n;
    }
    
    public static Mes getEnumByCodigo(String codigo){
        if(codigo==null)
            return null;
       int i = Integer.parseInt(codigo) - 1;
       return Mes.values()[i];
    }
    
    public static String getNombreByCodigo(String codigo) {
        Mes e = getEnumByCodigo(codigo);
        return e==null? null: e.getNombre();
    }

}
