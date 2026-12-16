package gob.inei.enaho.model.entity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ControlRespuestaInseguridad {

		private String respuesta;
	    private String fechaCreacion;
	    private String fechaCambio;

	    public void actualizar(String nuevaRespuesta) {

	        // Evitar valores nulos o vacíos
	        if (nuevaRespuesta == null || nuevaRespuesta.trim().isEmpty()) {
	            return;
	        }

	        String fechaActual = getFechaNow();

	        // PRIMERA VEZ (RadioGroup seleccionado por primera vez)
	        if (respuesta == null) {
	            respuesta = nuevaRespuesta;
	            fechaCreacion = fechaActual;
	            return;
	        }

	        // CAMBIO REAL (segunda vez o más)
	        if (!respuesta.equals(nuevaRespuesta)) {
	            respuesta = nuevaRespuesta;
	            fechaCambio = fechaActual;
	        }

	        // Si selecciona lo mismo entonces no hace nada
	    }
	    
	    public void actualizarInicio() {
	        String fechaActual = getFechaNow();

	        if (fechaCreacion == null || fechaCreacion.trim().isEmpty()) {
	            // Primera vez
	            fechaCreacion = fechaActual;
	            respuesta = "IN";
	        } else {
	            // Segunda vez o más
	            fechaCambio = fechaActual;
	        }
	    }
	    
	    public void actualizarFin() {
	        String fechaActual = getFechaNow();

	        if (fechaCreacion == null || fechaCreacion.trim().isEmpty()) {
	            // Primera vez
	            fechaCreacion = fechaActual;
	            respuesta = "FI";
	        } else {
	            // Segunda vez o más
	            fechaCambio = fechaActual;
	        }
	    }

	    private String getFechaNow() {
	        return new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault())
	                .format(new Date());
	    }
	    
	    public boolean tieneRespuesta() {
	        return respuesta != null && !respuesta.trim().isEmpty();
	    }

	    // Getters
	    public String getRespuesta() { return respuesta; }
	    public String getFechaCreacion() { return fechaCreacion; }
	    public String getFechaCambio() { return fechaCambio; }

	    //  Para cargar desde BD
	    public void setInicial(String respuesta, String fechaCreacion, String fechaCambio) {
	        this.respuesta     = respuesta;
	        this.fechaCreacion = fechaCreacion;
	        this.fechaCambio   = fechaCambio;
	    }
}
