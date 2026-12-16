package gob.inei.enaho.model.entity;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class ProblemaPrincipal implements IDetailEntityComponent
{	
	public Integer id;
	public String problema;
	public String prioridad;
	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}
	@Override
	public void cleanEntity() {
		// TODO Auto-generated method stub
		
	}
		
}
