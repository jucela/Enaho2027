package gob.inei.enaho.model.domain.reporte;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.interfaces.IFormComponent;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho2027.R;

import java.util.List;

import util.android.window.ScrollDialog;
import android.content.Context;
import android.view.View;

public class ReporteSubidosDialog 
extends ScrollDialog 
implements IFormComponent
{

	public ReporteSubidosDialog(Context context, List<Archivo> lista) {
		super(context);
		
		TableComponentEnaho1 listaSubidos = (TableComponentEnaho1) ( new TableComponentEnaho1(context,this,false).size(500, 800)
				.dataColumHeight(45).headerHeight(70).headerTextSize(16));			
		listaSubidos.addHeader(R.string.r_archivo, 0.40f, ALIGN.LEFT);
		listaSubidos.addHeader(R.string.r_usuario, 0.3f, ALIGN.LEFT);		
		listaSubidos.addHeader(R.string.r_fecha, 0.3f, ALIGN.LEFT);						
		listaSubidos.addHeader(R.string.r_hora, 0.2f, ALIGN.LEFT);
		listaSubidos.setData(lista, "getNombre","getUsuario", "getFecha","getHora");
		
		getLayout().addView(listaSubidos.getTableView());		
		
		ButtonComponent btnCancelar = new ButtonComponent(context, R.style.btnStyleButtonGreen);
		btnCancelar.size(200,54);
		btnCancelar.setText("Salir");
		btnCancelar.setOnClickListener(new View.OnClickListener() {					
			@Override
			public void onClick(View v) {			
				try {
					dismiss();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
		
		getLayout().addView(btnCancelar);
	}
		
}

