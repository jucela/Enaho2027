package gob.inei.enaho.http;

import java.util.List;

import gob.inei.enaho.model.domain.reporte.Archivo;

public interface ConsultaSubidosListener {
	
    void onSuccess(List<Archivo> lista);
    void onFailure(Exception e);
}
