package gob.inei.enaho.dnce.components.input;

import gob.inei.enaho.dnce.components.widgets.UbigeoComponent;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Input;

/**
 * 
 * @author Rdelacruz
 *
 */
public class UbigeoComponentInput 
extends TextFieldInput
{

	private final UbigeoComponent ubigeoComponent;
	
	public UbigeoComponentInput(UbigeoComponent ubComponent) {
		super(ubComponent.getTxtUBIGEO());
		
		this.ubigeoComponent = ubComponent;
		
		//this.setOnSetRelevanciaListener(this);
		this.setMissing(Input.MISSING_6);
		//this.setEtiquetaCorta("Ubigeo");
		this.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(ubigeoComponent.isBuscandoDistrito()) {
					//if(valor==null || valor.isEmpty() || valor.length()!=6)
					if(valor.length()!=6)
						return "Ubigeo incompleto";					
				}
				else {
					if(valor.length()!=4)
						return "Ubigeo incompleto";					
				}
				return null;
			}
		});		
	}

	@Override
	protected final void soloLectura(boolean soloLectura) {
		super.soloLectura(soloLectura);
		ubigeoComponent.lockView(soloLectura);
	}
	
	
	@Override
	protected void soloSetValor(String valor) throws Exception {
		ubigeoComponent.setValor(valor);
		super.soloSetValor(valor);
	}

	@Override
	protected void onSetRelevancia(boolean relevancia) {				
		ubigeoComponent.lockView(!relevancia);		
	}

	public UbigeoComponent getUbigeoComponent() {
		return ubigeoComponent;
	}

	@Override
	protected void soloLimpiar() throws Exception {
		ubigeoComponent.setValor("");
		//super.soloLimpiar();		
	}
	
	
}
