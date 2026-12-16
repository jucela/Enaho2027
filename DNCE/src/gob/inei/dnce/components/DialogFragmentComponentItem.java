package gob.inei.dnce.components;

import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import android.widget.LinearLayout;

/**
 * 
 * @author Rdelacruz
 * @since 27/02/2015
 * @version 07/10/2015 
 */
public abstract class DialogFragmentComponentItem 
extends DialogFragmentComponentWithoutXML
{
	
	private String codigo;
	private String subCodigo;
	private String nombreItem;
	
	private Item item;//objeto de la base de datos
	private Pregunta pregunta;//objeto de la vista

	protected abstract void buildFields(String codigo) throws Exception;
	protected abstract void cargarDatosOrThrow(String codigo) throws Exception;
	protected abstract void addComponents(LinearLayout contenedor, String codigo) throws Exception;
	
	@Override
	protected final void buildFields() throws Exception {
		buildFields(codigo);
	}
	
	protected final void cargarDatosOrThrow() throws Exception {
		cargarDatosOrThrow(codigo);	
	}
	
	@Override
	protected final void addComponents(LinearLayout contenedor) throws Exception {
		addComponents(contenedor,codigo);
	}
	
	protected final void setCodigo(String codigo) {
		this.codigo = codigo;
	}
			
	public final String getCodigo() {
		return codigo;
	}	
	
	public Item getItem() {
		return item;
	}	
	protected final void setItem(Item item) {
		this.item = item;
	}
	public Pregunta getPregunta() {
		return pregunta;
	}	
	protected final void setPregunta(Pregunta pregunta) {
		this.pregunta = pregunta;
	}
	public String getNombreItem() {
		return nombreItem;
	}
	protected final void setNombreItem(String nombreItem) {
		this.nombreItem = nombreItem;
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		// TODO Auto-generated method stub
		return false;
	}
//	@Override
//	public void onStart() {
//		// TODO Auto-generated method stub
//		super.onStart();
//	}
//	@Override
//	public void onResume() {
//		// TODO Auto-generated method stub
//		super.onResume();
//	}
	public String getSubCodigo() {
		return subCodigo;
	}
	public void setSubCodigo(String subCodigo) {
		this.subCodigo = subCodigo;
	}
	
}
