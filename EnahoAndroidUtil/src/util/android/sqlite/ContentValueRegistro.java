package util.android.sqlite;

import java.sql.SQLException;
import java.util.Map.Entry;
import java.util.Set;

import android.content.ContentValues;

import util.form.respuesta.Registro;
import util.form.respuesta.ValorListener;
import util.form.respuesta.ValorObject;
import util.www.sql.InsertUpdateSql;

public class ContentValueRegistro 
implements Registro
{
	private final ContentValues content;
	
	public ContentValueRegistro(ContentValues content) {
		this.content = content;
	}
	
	@Override
	public void agregarValoresSQL(InsertUpdateSql iuSql) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public ValorObject getValor(String columna) {
		Object obj = content.get(columna);		
		ValorObject v = new ValorObject();
		//if(obj!=null) {			
			v.setClaseValor(String.class);
			v.setObjeto(obj);
		//}
		return v;
	}
	
	@Override
	public String getValorString(String columna) {
		ValorObject v = getValor(columna);
		return v!=null? v.toString() : null;
	}

	@Override
	public void agregar(String columna, String valor) {
		content.put(columna, valor);
	}

	@Override
	public void iterar(ValorListener listener) throws Exception {
		for(Entry<String,Object> e: content.valueSet()) {
			listener.onIterarValor(e.getKey(), e.getValue()==null ? null : e.getValue().toString() );
		}		
	}


}
