package gob.inei.enaho.model.entity;


import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
//import gob.inei.dnce.annotations.FieldEntity;

public class ViviendaReemplazoEntity 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;

	public String conglome;
	public String vivienda;
	public String mzn  ;
	public String tipvia ;
	public String nomvia ;
	public String ptanro ;
	public String nroblock ;
	public String nropiso ;
	public String intnro ;
	public String intalf ;
	public String nromza ;
	public String nrolote ;
	public String nrokm ;
	public String ocupada;
	public String orden ;
	public String ordenviv ;
	public String seleccion ;
	public String contiguasel ;
	public String reemplazo  ;
	public String contiguaree ;
	public String seleccionant ;
	public String anhoant  ;
	public String mesant ;
	public String dpto ;
	public String odei ;
	public String usolocal ;
	public String jefehogar;
	public String reemplazocampo ;
	public String grupo ;
	public String nomccpp;
	public String aerini ;
	public String aerfin ;
	public String codccpp;
	public String latitud;
	public String longitud;
	
	@FieldEntity(ignoreField=true, saveField=false)
	public String estado;
	
	@FieldEntity(ignoreField=true, saveField=false)
	public String nroreemplazo;
	
	public String getEstado() {
			
		if(seleccion!=null && seleccion.equals("1"))
			estado= "Selecc.";
		else if(reemplazo!= null && reemplazo.equals("2"))
			estado= "Reemp.";
		else if(contiguasel!=null && contiguasel.equals("1"))
			estado= "Con.Sel.";
		else if(contiguaree!=null && contiguaree.equals("1"))
			estado= "Con.Ree.";
		else if(reemplazocampo!=null && reemplazocampo.equals("1"))
			estado= "Ree.Cam.";
		else estado ="";
		return estado;
	}
	
	public void setEstado(String estado) {
		this.estado = estado;  
	}
	
	public String getConglome() {
		return conglome;
	}
	public void setConglome(String conglome) {
		this.conglome = conglome;
	}
	public String getVivienda() {
		return vivienda;
	}
	public void setVivienda(String vivienda) {
		this.vivienda = vivienda;
	}
	public String getMzn() {
		return mzn;
	}
	public void setMzn(String mzn) {
		this.mzn = mzn;
	}
	public String getTipvia() {
		return tipvia;
	}
	public void setTipvia(String tipvia) {
		this.tipvia = tipvia;
	}
	public String getNomvia() {
		return nomvia;
	}
	public void setNomvia(String nomvia) {
		this.nomvia = nomvia;
	}
	public String getPtanro() {
		return ptanro;
	}
	public void setPtanro(String ptanro) {
		this.ptanro = ptanro;
	}
	public String getNroblock() {
		return nroblock;
	}
	public void setNroblock(String nroblock) {
		this.nroblock = nroblock;
	}
	public String getNropiso() {
		return nropiso;
	}
	public void setNropiso(String nropiso) {
		this.nropiso = nropiso;
	}
	public String getIntnro() {
		return intnro;
	}
	public void setIntnro(String intnro) {
		this.intnro = intnro;
	}
	public String getIntalf() {
		return intalf;
	}
	public void setIntalf(String intalf) {
		this.intalf = intalf;
	}
	public String getNromza() {
		return nromza;
	}
	public void setNromza(String nromza) {
		this.nromza = nromza;
	}
	public String getNrolote() {
		return nrolote;
	}
	public void setNrolote(String nrolote) {
		this.nrolote = nrolote;
	}
	public String getNrokm() {
		return nrokm;
	}
	public void setNrokm(String nrokm) {
		this.nrokm = nrokm;
	}
	public String getOcupada() {
		return ocupada;
	}
	public void setOcupada(String ocupada) {
		this.ocupada = ocupada;
	}
	public String getOrden() {
		return orden.equals("0") ? "" : orden ;
	}
	public void setOrden(String orden) {
		this.orden = orden;
	}
	public String getOrdenviv() {
		return ordenviv;
	}
	public void setOrdenviv(String ordenviv) {
		this.ordenviv = ordenviv;
	}
	public String getSeleccion() {
		return seleccion;
	}
	public void setSeleccion(String seleccion) {
		this.seleccion = seleccion;
	}
	public String getContiguasel() {
		return contiguasel;
	}
	public void setContiguasel(String contiguasel) {
		this.contiguasel = contiguasel;
	}
	public String getReemplazo() {
		return reemplazo;
	}
	public void setReemplazo(String reemplazo) {
		this.reemplazo = reemplazo;
	}
	public String getContiguaree() {
		return contiguaree;
	}
	public void setContiguaree(String contiguaree) {
		this.contiguaree = contiguaree;
	}
	public String getSeleccionant() {
		return seleccionant;
	}
	public void setSeleccionant(String seleccionant) {
		this.seleccionant = seleccionant;
	}
	public String getAnhoant() {
		return anhoant;
	}
	public void setAnhoant(String anhoant) {
		this.anhoant = anhoant;
	}
	public String getMesant() {
		return mesant;
	}
	public void setMesant(String mesant) {
		this.mesant = mesant;
	}
	public String getDpto() {
		return dpto;
	}
	public void setDpto(String dpto) {
		this.dpto = dpto;
	}
	public String getOdei() {
		return odei;
	}
	public void setOdei(String odei) {
		this.odei = odei;
	}
	public String getUsolocal() {
		return usolocal;
	}
	public void setUsolocal(String usolocal) {
		this.usolocal = usolocal;
	}
	public String getJefehogar() {
		return jefehogar;
	}
	public void setJefehogar(String jefehogar) {
		this.jefehogar = jefehogar;
	}
	public String getReemplazocampo() {
		return reemplazocampo;
	}
	public void setReemplazocampo(String reemplazocampo) {
		this.reemplazocampo = reemplazocampo;
	}
	public String getGrupo() {
		return grupo;
	}
	public void setGrupo(String grupo) {
		this.grupo = grupo;
	}
	public String getNomccpp() {
		return nomccpp;
	}
	public void setNomccpp(String nomccpp) {
		this.nomccpp = nomccpp;
	}
	public String getAerini() {
		return aerini;
	}
	public void setAerini(String aerini) {
		this.aerini = aerini;
	}
	public String getAerfin() {
		return aerfin;
	}
	public void setAerfin(String aerfin) {
		this.aerfin = aerfin;
	}
	public String getCodccpp() {
		return codccpp;
	}
	public void setCodccpp(String codccpp) {
		this.codccpp = codccpp;
	}
	public String getLatitud() {
		return latitud;
	}
	public void setLatitud(String latitud) {
		this.latitud = latitud;
	}
	public String getLongitud() {
		return longitud;
	}
	public void setLongitud(String longitud) {
		this.longitud = longitud;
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

	public String getNroreemplazo() {
		return nroreemplazo;
	}

	public void setNroreemplazo(String nroreemplazo) {
		this.nroreemplazo = nroreemplazo;
	}
	
	/*@FieldEntity(ignoreField=true, saveField=false)
	private Vivienda viviendaBean;
	
	public static void setear(Cursor cursor, Vivienda v, String prefijo) {
		v.setCodigo(SQLiteUtil.getString(cursor, prefijo+"VIVIENDA"));		
		v.setCorrelativo(SQLiteUtil.getInt(cursor, prefijo+"NROVIVIENDA"));
		v.setTipoVivienda(SQLiteUtil.getString(cursor, prefijo+"TIPOVIVIENDA"));
		v.setEsReemplazo(SQLiteUtil.getString(cursor, prefijo+"ESREEMPLAZO"));
		
		Vivienda viviendaReemplazada = new Vivienda();
		viviendaReemplazada.setCodigo(SQLiteUtil.getString(cursor, prefijo+"NROREEMPLAZO"));
		v.setViviendaReemplazada(viviendaReemplazada);
		
		setearDireccion(cursor,v,prefijo);
	}
	
	public static void setearDireccion(Cursor cursor, AbstractVivienda v, String prefijo) {
		v.setCategoriaVia(SQLiteUtil.getString(cursor, prefijo+"CATVIA"));
		
		v.setNombreVia(SQLiteUtil.getString(cursor, prefijo+"NOMBREVIA"));
		
		v.setPuerta(SQLiteUtil.getString(cursor, prefijo+"PUERTA"));//Nº
		
		v.setBlock(SQLiteUtil.getString(cursor, prefijo+"NROBLOCK"));//Nº
		
		v.setInterior(SQLiteUtil.getString(cursor, prefijo+"INTERIOR"));
		
		v.setPiso(SQLiteUtil.getString(cursor, prefijo+"PISO"));
		
		v.setManzana(SQLiteUtil.getString(cursor, prefijo+"MZ"));
		
		v.setLote(SQLiteUtil.getString(cursor, prefijo+"LOTE"));
		
		v.setKilometro(SQLiteUtil.getString(cursor, prefijo+"KM"));
	}
	
	public static void setearDireccion(ViviendaReemplazoEntity ve, AbstractVivienda v) {
		v.setCategoriaVia(ve.catvia);
		
		v.setNombreVia(ve.nombrevia);
		
		v.setPuerta(ve.puerta);//Nº
		
		v.setBlock(ve.nroblock);//Nº
		
		v.setInterior(ve.interior);
		
		v.setPiso(ve.piso);
		
		v.setManzana(ve.mz);
		
		v.setLote(ve.lote);
		
		v.setKilometro(ve.km);
	}

	public Vivienda getViviendaBean() {
		return viviendaBean;
	}

	public void setViviendaBean(Vivienda viviendaBean) {
		this.viviendaBean = viviendaBean;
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
    */
	
}
