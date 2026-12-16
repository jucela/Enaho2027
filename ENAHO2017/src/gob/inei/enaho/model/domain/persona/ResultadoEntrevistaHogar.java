/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package gob.inei.enaho.model.domain.persona;

/**
 *
 * 
Desocupado (5) y Otros (7) causan un reemplazo de la vivienda, 
a que aquellas viviendas no tienen hogares

 * @author Rdelacruz
 */
// Regla nemotecnica: CIRADOS
// Observaciones:
// ENCUESTA RURAL: OTRO (6), SIN RESULTADO (7)
// ENAHO: SIN INICIAR (6), OTRO (7)
public enum ResultadoEntrevistaHogar {
	COMPLETA(1,"COMPLETA"),//ENTREVISTA
    INCOMPLETA(2,"INCOMPLETA"),//ENTREVISTA
    RECHAZADA(3,"RECHAZO"),//ENTREVISTA
    AUSENTE(4,"AUSENTE"),//HOGAR
    DESOCUPADO(5,"DESOCUPADA"),//HOGAR
    OTROS(7,"OTRO"),//Ejemplo: Vivienda destruida
    SIN_INICIAR(6,"NO SE INICIO");
    
    //SIN_RESULTADO es cuando es nulo
    
    private final int codigo;
    private final String nombre;
    
    private ResultadoEntrevistaHogar(int codigo, String nombre) {
    	this.codigo = codigo;
        this.nombre = nombre;    	
    }
    
    public String getCodigoNombre() {
		return codigo+": "+nombre;
	}
    
    public String getValorNombre() {
        for(int v=1; v<=7; v++) {
            ResultadoEntrevistaHogar e = ResultadoEntrevistaHogar.getEnum(v);
            if(this==e) {
                return "("+v+") "+e.name();
            }
        }
        return null;
    }
    
    public static ResultadoEntrevistaHogar getEnum(String valor) {
    	return valor!=null? getEnum(Integer.parseInt(valor)) : null; 
    }
    
    public static ResultadoEntrevistaHogar getEnum(Integer valor) {
        if(valor==null)
            return null;
        
        for(ResultadoEntrevistaHogar r : ResultadoEntrevistaHogar.values()) {
        	if(r.codigo==valor)
        		return r;
        }
        
        /*
        switch(valor) {
            case 1:
                return COMPLETA;
            case 2:
                return INCOMPLETA;
            case 3:
                return RECHAZADA;
            case 4:
                return AUSENTE;
            case 5:
                return DESOCUPADO;
            case 6:
                return SIN_INICIAR;
            case 7:
                return OTROS;
        }
        */
        
        return null;
    }

	public String getNombre() {
		return nombre;
	}

	public int getCodigo() {
		return codigo;
	}

	public String getCodigoString() {
		return String.valueOf(codigo);
	}
    
    
}

