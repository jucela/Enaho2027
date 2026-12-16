package gob.inei.enaho.fragment.enaho01;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

public interface Cap700_800 
extends IDetailEntityComponent
{
	String getCodigo();
	String getCodigoPersona();
	String getCodigoGrupo();
	void setGrupo(String grupo);
	
	String getNombresApellidos();
	String getGrupo();	
	
}
