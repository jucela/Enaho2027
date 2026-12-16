package gob.inei.enaho.model.domain.reporte;

import java.util.List;

import android.content.Context;

public interface ReporteSubidosListener {

	Context getActivity();

	void abrirDialog(List<Archivo> lista);

}
