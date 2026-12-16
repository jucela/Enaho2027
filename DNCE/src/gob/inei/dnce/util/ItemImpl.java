package gob.inei.dnce.util;

import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.interfaces.Respuesta;
import android.view.View;

/**
 * 
 * @author Rdelacruz
 *
 */
public final class ItemImpl 
implements Pregunta, Item
{	
	private String codigo;//codigo interno
	private String subCodigo;
	private String codigoExterno;
	private String nombre;
	
	private boolean requerido = false;
	private boolean relevancia = true;
	private boolean omitible = false;
	private boolean otro = false;
	private boolean concatenarCodigo = true;
//	private boolean eliminarOtro = false;
	private boolean especifiqueSoloLectura = false;
	
	private LabelComponent lblEtiqueta;
	private TextField txtEspecifiqueLectura;
	private TextField txtEspecifiqueEtiqueta;
	private TextField txtEspecifiqueSi;
		
	private Respuesta respuesta;
	
	private Item itemDominio;//Item de la base de datos
	
	private boolean advertenciaAceptada = false;
	
	private boolean mostrarDialogo = true;
	private Class<? extends DialogFragmentComponentItem> claseDialogo;
	
//	private ItemImpl() {
//		
//	}
	
	@Override
	public String getCodigo() {
		return codigo;
	}
			
	@Override
	public String getNombre() {
		StringBuilder sb = new StringBuilder();

		if(nombre!=null) {
			sb.append(nombre); 
			sb.append(" "); 
		}
		
		if(txtEspecifiqueEtiqueta!=null)
			sb.append(getEspecifique());
		
		return sb.toString();
	}
	
	public void habilitarEspecifique(boolean habilitar) {
		if(txtEspecifiqueEtiqueta!=null)
			if(!especifiqueSoloLectura || (especifiqueSoloLectura && !habilitar))
				Util.lockView(txtEspecifiqueEtiqueta.getContext(), !habilitar, txtEspecifiqueEtiqueta);
	}
	
	@Override
	public String getEspecifique() {
		//if(isRelevante())
			return txtEspecifiqueEtiqueta!=null ? txtEspecifiqueEtiqueta.getText().toString() : null;
		//return null;
	}
	
	@Override
	public final boolean isEspecifique() {
		return txtEspecifiqueEtiqueta!=null;
	}
	
	@Override
	public String toString() {
		if(!concatenarCodigo || (codigoExterno==null || codigoExterno.isEmpty()))
			return getNombre();
		return codigoExterno+". "+getNombre();
	}
	
	public boolean isRequerido() {
		return requerido;
	}
	public void setRequerido(boolean requerido) {
		this.requerido = requerido;
	}

	public void setSiRequerido(boolean siRequerido) {
		if(respuesta instanceof RespuestaRadioGroup) {
			((RespuestaRadioGroup)respuesta).setSiRequerido(siRequerido);
		}
	}

	@Override
	public boolean isRelevante() {
		return relevancia;
	}

	public void setRelevancia(boolean relevancia) {
		this.relevancia = relevancia;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
		
	public void setCodigoExterno(String codigoExterno) {
		this.codigoExterno = codigoExterno;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Respuesta getRespuesta() {
		return respuesta;
	}

	public void setRespuesta(Respuesta respuesta) {
		((RespuestaImpl) respuesta).setPregunta(this);
		this.respuesta = respuesta;
	}

	public RadioGroupOtherField getRadioGroup() {
		if(respuesta instanceof RespuestaRadioGroup)
			return (RadioGroupOtherField)respuesta.getView();
		return null;
	}

	public TextField getTxtEspecifiqueEtiqueta() {
		return txtEspecifiqueEtiqueta;
	}

	public void setTxtEspecifiqueEtiqueta(TextField txtEspecifiqueEtiqueta) {
		this.txtEspecifiqueEtiqueta = txtEspecifiqueEtiqueta;
	}

	public TextField getTxtEspecifiqueSi() {
		return txtEspecifiqueSi;
	}

	public void setTxtEspecifiqueSi(TextField txtEspecifiqueSi) {
		this.txtEspecifiqueSi = txtEspecifiqueSi;
	}
	
	public boolean isOtro() {
		return otro;
	}

	public void setOtro(boolean otro) {
		this.otro = otro;
	}

	public void requestFocus() {
		View v = null; 
		if(isEspecifique())
			v = getTxtEspecifiqueEtiqueta();
		else if(txtEspecifiqueSi!=null)
			txtEspecifiqueSi.requestFocus();
		else
			v = getRespuesta().getView();
		
		v.clearFocus();
		v.requestFocus();
	}

	@Override
	public String getValor() {
		return respuesta.getValor();
	}

	@Override
	public boolean isOmitible() {
		return omitible;
	}

	public void setOmitible(boolean omitible) {
		this.omitible = omitible;
	}
	
	public boolean isConcatenarCodigo() {
		return concatenarCodigo;
	}

	public void setConcatenarCodigo(boolean concatenarCodigo) {
		this.concatenarCodigo = concatenarCodigo;
	}

	public void desactivarNo() {
		if(respuesta instanceof RespuestaRadioGroup) {
			((RespuestaRadioGroup) respuesta).desactivarNo();
		}
	}
	
	@Override
	public boolean isNoDesactivado() {
		if(respuesta instanceof RespuestaRadioGroup) {
			return ((RespuestaRadioGroup) respuesta).isNoDesactivado();
		}
		return false;
	}

	public void activarNo() {
		if(respuesta instanceof RespuestaRadioGroup) {
			((RespuestaRadioGroup) respuesta).activarNo();
		}
	}
	
	public boolean isAdvertenciaAceptada() {
		return advertenciaAceptada;
	}

	public void setAdvertenciaAceptada(boolean advertenciaAceptada) {
		this.advertenciaAceptada = advertenciaAceptada;
	}

	public LabelComponent getLblEtiqueta() {
		return lblEtiqueta;
	}

	public void setLblEtiqueta(LabelComponent lblEtiqueta) {
		this.lblEtiqueta = lblEtiqueta;
	}

	@Override
	public String getSubCodigo() {
		return subCodigo;
	}

	public void setSubCodigo(String subcodigo) {
		this.subCodigo = subcodigo;
	}

	public boolean isEspecifiqueSoloLectura() {
		return especifiqueSoloLectura;
	}

	public void setSoloLecturaEspecifique(boolean especifiqueSoloLectura) {
		this.especifiqueSoloLectura = especifiqueSoloLectura;
		habilitarEspecifique(false);		
	}

	public Item getItemDominio() {
		return itemDominio;
	}

	public void setItemDominio(Item itemDominio) {
		this.itemDominio = itemDominio;
	}



	public TextField getTxtEspecifiqueLectura() {
		return txtEspecifiqueLectura;
	}



	public void setTxtEspecifiqueLectura(TextField txtEspecifiqueLectura) {
		this.txtEspecifiqueLectura = txtEspecifiqueLectura;
	}



	public Class<? extends DialogFragmentComponentItem> getClaseDialogo() {
		return claseDialogo;
	}



	public void setClaseDialogo(
			Class<? extends DialogFragmentComponentItem> claseDialogo) {
		this.claseDialogo = claseDialogo;
	}


	@Override
	public boolean isMostrarDialogo() {
		return mostrarDialogo;
	}



	public void setMostrarDialogo(boolean mostrarDialogo) {
		this.mostrarDialogo = mostrarDialogo;
	}



	


}
