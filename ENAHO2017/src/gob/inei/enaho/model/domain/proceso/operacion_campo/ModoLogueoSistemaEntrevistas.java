package gob.inei.enaho.model.domain.proceso.operacion_campo;

public enum ModoLogueoSistemaEntrevistas {
	ENCUESTADOR(1,"Encuestador"),
    DIGITADOR(2,"Digitador");
    
    private final int codigo;
    private final String nombre;
    
    private ModoLogueoSistemaEntrevistas(int cod, String nombre) {        
        this.codigo = cod;
        this.nombre = nombre;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }    
    
}

