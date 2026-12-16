/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package gob.inei.enaho.model.domain.ubicacion;


import gob.inei.enaho.model.domain.comun.CategoriaSinNombre;
import gob.inei.enaho.model.domain.tiempo.Mes;
import gob.inei.enaho.model.domain.tiempo.Periodo;
import gob.inei.enaho.model.domain.tiempo.Quincena;

import java.util.List;

import util.StringUtil;

/**
 *
 * @author Rdelacruz
 */
public class Conglomerado 
extends CategoriaSinNombre
{
    private Odei odei;
    private String anho;
    private Mes mes;
    private Quincena quincena;
    private Periodo periodo;
    //private Encuestador encuestador;//va en el hogar
    //private Departamento departamento;
    //private Provincia provincia;
    private Distrito distrito;
    
    private String tipoSeleccion;  
    private AreaGeografica areaGeografica;//columna sede
    
    private List<CentroPoblado> centrosPoblados;
    
    private String zona;
    private String aerInicial;
    private String aerFinal;
    
    private String estrato;
    
    @Override
    public void setCodigo(String codigo) {//Para debug
    	super.setCodigo(codigo);
    }
    
    public CentroPoblado getPrimerCentroPoblado() {
        return centrosPoblados!=null && !centrosPoblados.isEmpty() ? centrosPoblados.get(0) : null;
    }
    
    public AreaGeografica getAreaGeograficaCalculada() {
    	if(areaGeografica!=null)
    		return areaGeografica;
    	
    	if(estrato!=null) {
    		if(estrato.matches("[1-5]"))
    			return AreaGeografica.URBANO;
    		if(estrato.matches("[6-8]"))
    			return AreaGeografica.RURAL;
    	}
    	
    	return null;
    }
    
    public String getEtiqueta() {
        if(isPanel())
            return this.getCodigo() + " (PANEL)";
        return this.getCodigo();
    }
    
    public String getNombreAreaGeograficaParaEncuestador() {
    	if(tipoSeleccion!=null) {
    		int ts = Integer.parseInt(tipoSeleccion);
    		switch(ts) {
    		case 1:
    		case 2:
    			return "URBANO";
    		case 3:
    			
    			if(!StringUtil.esVacioONulo(estrato) && estrato.equals("6"))
    	    		return "SEMI-RURAL";
    	    	
    	    	if(isAreaUrbana())
    	    		return "URBANO";
    	    	else
    	    		return "RURAL";
    	    	
    		case 4:
    			return "SEMI-RURAL";
    		case 5:
    			return "RURAL";
    		}
    	}
    	
    	return "";  		
    }
    
    public String getEtiquetaAreaPanel() {
    	String s = this.getCodigo()+" ---> "+ getNombreAreaGeograficaParaEncuestador();
    	if(tipoSeleccion!=null) {
	        if(isPanel())
	            return s + " PANEL";
	        else
	        	return s + " NO PANEL";
    	}
    	return s + " SIN TIPO SELECCION";
    }
    
    public boolean isPanel() {
        return tipoSeleccion!=null && tipoSeleccion.equals("3");
    }             

    public String getTipoSeleccion() {
        return tipoSeleccion;
    }

    public void setTipoSeleccion(String tipoSeleccion) {
        this.tipoSeleccion = tipoSeleccion;
    }

    public Mes getMes() {
        return mes;
    }

    public void setMes(Mes mes) {
        this.mes = mes;
    }

    public Periodo getPeriodo() {
        return periodo;
    }

    public void setPeriodo(Periodo periodo) {
        this.periodo = periodo;
    }   

    public Odei getOdei() {
        return odei;
    }

    public void setOdei(Odei odei) {
        this.odei = odei;
    }

    public Distrito getDistrito() {
        return distrito;
    }

    public void setDistrito(Distrito distrito) {
        this.distrito = distrito;
    }

    public String getAnho() {
        return anho;
    }

    public void setAnho(String anho) {
        this.anho = anho;
    }

    public List<CentroPoblado> getCentrosPoblados() {
        return centrosPoblados;
    }

    public void setCentrosPoblados(List<CentroPoblado> centrosPoblados) {
        this.centrosPoblados = centrosPoblados;
    }

    public Quincena getQuincena() {
        return quincena;
    }

    public void setQuincena(Quincena quincena) {
        this.quincena = quincena;
    }    

    public AreaGeografica getAreaGeografica() {
        return areaGeografica;
    }

    public void setAreaGeografica(AreaGeografica areaGeografica) {
        this.areaGeografica = areaGeografica;
    }

	public String getZona() {
		return zona;
	}

	public void setZona(String zona) {
		this.zona = zona;
	}

	public String getAerInicial() {
		return aerInicial;
	}

	public void setAerInicial(String aerInicial) {
		this.aerInicial = aerInicial;
	}

	public String getAerFinal() {
		return aerFinal;
	}

	public void setAerFinal(String aerFinal) {
		this.aerFinal = aerFinal;
	}

	public String getEstrato() {
		return estrato;
	}

	public void setEstrato(String estrato) {
		this.estrato = estrato;
	}

	public boolean isAreaUrbana() {
		switch (getAreaGeograficaCalculada()) {
			case URBANO:
			case RESTO_URBANO:
				return true;
			case RURAL:	
		}
		return false;
	}

	public boolean isAreaRural() {
		return getAreaGeograficaCalculada()==AreaGeografica.RURAL;
	}
    
}
