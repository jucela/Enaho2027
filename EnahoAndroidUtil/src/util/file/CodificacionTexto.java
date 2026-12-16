package util.file;

public enum CodificacionTexto {
    UTF8("UTF-8"),
    ISO_8859_1("ISO-8859-1");//Sirve para leer caracteres latinos: ñ,ü, etc.
    
    private final String nombre;
    
    private CodificacionTexto(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
    
    
}
