package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class PersonaPanelEntity 
extends EntityWithoutID
implements IDetailEntityComponent
{

	private static final long serialVersionUID = -2695652003508149223L;

	public String conglome;
	public String vivienda;
	public String codpanel;
	public String p201;
	public String p202a;
	public String p202b;
	public String p202c;
	public String p203;
	public String p204;
	public String p207;
	public String p208a;
	public String p301a;
	public String p301b;
	public String p401;
	public String p401h1;
	public String p401h2;
	public String p401h3;
	public String p401h4;
	public String p401h5;
	public String p401h6;
	public String p558a1;
	public String p558a2;
	public String p558a3;
	public String p558a4;
	public String p558a5;
	public String p558a6;
	public String p558c;
	public String p558c_especifique;
	
	//public String sexo;
	
	@Override
	public String toString() {	
		if(p201==null)
			return p202a;
		String parentesco = "";
		if (p203!=null) {
		switch (Integer.valueOf(p203)) {
		case 1: parentesco = "Jefe/Jefa"; break;
		case 2: parentesco = "Esposa(o)"; break;
		case 3: parentesco = "Hijo(a)"; break;
		case 4: parentesco = "Yerno/Nuera"; break;
		case 5: parentesco = "Nieto"; break;
		case 6: parentesco = "Padres/Suegros"; break;
		case 7: parentesco = "Otros parientes"; break;
		case 8: parentesco = "Trabaj. Hogar"; break;
		case 9: parentesco = "Pensionista"; break;
		case 10: parentesco = "Otros no Parientes"; break;
		default: break;
		}
		}
		String sexo = "";
		if ((p207!=null) && (p207.equals("1"))) 
			sexo="Hombre"; 
		else if ((p207!=null) && (p207.equals("2"))) 
			sexo="Mujer";
		String informacion = p208a!=null ? " ("+p208a+", "+parentesco+","+sexo+")" : "";		
		return p201.trim()+" "+p202a.trim()+" "+p202b.trim() +informacion;
	}
	
	
	public String getSexo() {
		String sexo="";
		if (p207!=null) 
			if (p207.equals("1")) 
				sexo="Hombre"; 
			else if (p207.equals("2")) 
				sexo="Mujer";		
		return sexo;
	}
	
	public String getNombre() {
		String nombre="";
		if (p202a!=null) 
			nombre = p202a.trim(); 		
		return nombre;
	}

	public String getParentesco() {
		String parentesco="";		
		if (p203!=null) {
			switch (Integer.valueOf(p203)) {
			case 1: parentesco = "Jefe/Jefa"; break;
			case 2: parentesco = "Esposa(o)"; break;
			case 3: parentesco = "Hijo(a)"; break;
			case 4: parentesco = "Yerno/Nuera"; break;
			case 5: parentesco = "Nieto"; break;
			case 6: parentesco = "Padres/Suegros"; break;
			case 7: parentesco = "Otros parientes"; break;
			case 8: parentesco = "Trabaj. Hogar"; break;
			case 9: parentesco = "Pensionista"; break;
			case 10: parentesco = "Otros no Parientes"; break;
			default: break;
			}
		}		
		return parentesco;
	}
	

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
