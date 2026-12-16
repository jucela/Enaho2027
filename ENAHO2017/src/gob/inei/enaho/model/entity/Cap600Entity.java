package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;

import java.math.BigDecimal;

public class Cap600Entity 
extends EntityWithoutID
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public BigDecimal visita;
	public String conglome;
	public String vivienda;
	public String hogar;
	public String informante_mod600;
	public String fecha600;
	//public String dia_mod600;
	//public String mes_mod600;
	//public String ano_mod600;
	public String usuariodig; 
	public String fechadig; 
	public String usuariomod; 
	public String fechamod;
	public String movil;
	public String horainidig;
	public String horafindig;
	public String completo;
	public String p601_r1;
	public String p601_r1a;
	public String p602oc;
	//public String p602e9;
	public String p602e9_1;
	public String p602e9_2;
	public String p602e9_3;
	public String p602e9_4;
	public String p602e9_5;
	
	
	//public boolean NoTieneFechaCap600() {
		//return StringUtil.esVacioONulo(dia_mod600) || StringUtil.esVacioONulo(mes_mod600) || StringUtil.esVacioONulo(ano_mod600);
	//	return StringUtil.esVacioONulo(fecha600);
	//}
}
