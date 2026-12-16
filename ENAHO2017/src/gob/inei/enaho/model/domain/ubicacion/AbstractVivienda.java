package gob.inei.enaho.model.domain.ubicacion;

import gob.inei.dnce.annotations.FieldEntity;
import util.StringUtil;


/**
 *
 * @author Rdelacruz
 */
//NOTA: Aqui se pone lo que es comun a Campo_Vivienda y Campo_Vivienda_Marco
public abstract class AbstractVivienda 
{   
	private Integer correlativo;//En BD: Campo "NroVivienda"
	
    private Conglomerado conglomerado;
        
    private String codigo;//Es el numero de seleccion de la vivienda. En BD: "vivienda"

    private CoordenadaGeografica coordenadaGPS; 

    private CentroPoblado centroPoblado;
    
    private String categoriaVia;
    private String nombreVia;
    
    private String puerta;
    
    private String interior;
    
    private String block;
    
    private String piso;
    
    private String manzana;
    
    private String lote;
    
    private String kilometro;
    
    private String manzanaMuestral;
    
    private String tipoVivienda;
    
    @FieldEntity(ignoreField=true, saveField=false)
	private String esviviendamarco;	
    
    public boolean tieneCodigo() {
        //return codigo!=null && !codigo.equals("");
        return codigo!=null && !codigo.isEmpty();
    }   
        
    //@Override
    public String getKey() {
        return conglomerado.getCodigo()+"|"+codigo;
    }
    
    public String getCorrelativoString() {
		return correlativo != null ? correlativo+"" : null;
	}
    
    public String getDireccion() {
    	StringBuilder st = new StringBuilder();
		if (nombreVia!=null && !nombreVia.replaceAll("\\s","").isEmpty()) st.append(StringUtil.trim(nombreVia));
		if (puerta!=null && !puerta.replaceAll("\\s","").isEmpty()) st.append(", Nº "+this.puerta);
		if (piso!=null && !piso.replaceAll("\\s","").isEmpty()) st.append(", Piso "+piso);
		if (lote!=null && !lote.replaceAll("\\s","").isEmpty()) st.append(", Lt. "+lote);
		if (manzana!=null && !manzana.replaceAll("\\s","").isEmpty()) st.append(", Mz. "+manzana);    
    	//return StringUtil.trim(nombreVia)+", Nº "+this.puerta+", Piso "+piso+", Lt. "+lote+", Mz. "+manzana;
		return st.toString();
	}
    
    //Cuando el conglomerado es Panel no tiene viviendas de reemplazo
    public boolean isReemplazo() {
    	return tipoVivienda!=null && tipoVivienda.matches("[2,3]"); 
    }
    
    //////////////////////////////////////////////////////
    
    public Integer getCorrelativo() {
        return correlativo;
    }

    public void setCorrelativo(Integer correlativo) {
        this.correlativo = correlativo;
    } 
    
    public CentroPoblado getCentroPoblado() {
        return centroPoblado;
    }

    public void setCentroPoblado(CentroPoblado centroPoblado) {
        this.centroPoblado = centroPoblado;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Conglomerado getConglomerado() {
        return conglomerado;
    }

    public void setConglomerado(Conglomerado conglomerado) {
        this.conglomerado = conglomerado;
    }
    
    public CoordenadaGeografica getCoordenadaGPS() {
        return coordenadaGPS;
    }

    public void setCoordenadaGPS(CoordenadaGeografica coordenadaGPS) {
        this.coordenadaGPS = coordenadaGPS;
    }

	public String getNombreVia() {
		return nombreVia;
	}

	public void setNombreVia(String nombreVia) {
		this.nombreVia = nombreVia;
	}

	public String getPuerta() {
		return puerta;
	}

	public void setPuerta(String puerta) {
		this.puerta = puerta;
	}

	public String getInterior() {
		return interior;
	}

	public void setInterior(String interior) {
		this.interior = interior;
	}

	public String getPiso() {
		return piso;
	}

	public void setPiso(String piso) {
		this.piso = piso;
	}

	public String getManzana() {
		return manzana;
	}

	public void setManzana(String manzana) {
		this.manzana = manzana;
	}

	public String getLote() {
		return lote;
	}

	public void setLote(String lote) {
		this.lote = lote;
	}

	public String getKilometro() {
		return kilometro;
	}

	public void setKilometro(String kilometro) {
		this.kilometro = kilometro;
	}
	
	public String getManzanaMuestral() {
		return manzanaMuestral;
	}

	public void setManzanaMuestral(String manzanaMuestral) {
		this.manzanaMuestral = manzanaMuestral;
	}

	public String getCategoriaVia() {
		return categoriaVia;
	}

	public void setCategoriaVia(String categoriaVia) {
		this.categoriaVia = categoriaVia;
	}

	public String getBlock() {
		return block;
	}

	public void setBlock(String block) {
		this.block = block;
	}

	public String getTipoVivienda() {
		return tipoVivienda;
	}

	public void setTipoVivienda(String tipoVivienda) {
		this.tipoVivienda = tipoVivienda;
	}

	public String getEsviviendamarco() {
		return esviviendamarco;
	}

	public void setEsviviendamarco(String esviviendamarco) {
		this.esviviendamarco = esviviendamarco;
	}
    
	
}
