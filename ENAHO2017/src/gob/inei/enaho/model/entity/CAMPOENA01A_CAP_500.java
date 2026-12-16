package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.FechaCapituloUtil;
import gob.inei.enaho.fragment.enaho01a.saltos.CuadroE;
import gob.inei.enaho.fragment.enaho01a.saltos.CuadroG;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;

import org.json.JSONException;

import android.content.Context;
import util.StringUtil;

public class CAMPOENA01A_CAP_500 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;
	
	
	public String conglome;
	public String vivienda;
	public String hogar;
	public String codperso;
	public String codinfor;
	public String p500a;
	public String p500b;
	public String p500b1;
	public String p500c;
	public String p500d;
	public String p500d1;
	public String p501;
	public String p501a;
	public String p502;
	public String p503;
	public String p504;
	public String p5041;
	public String p5042;
	public String p5043;
	public String p5044;
	public String p5045;
	public String p5046;
	public String p5047;
	public String p5048;
	public String p5049;
	public String p50410;
	public String p50411;
	public String p50412;
	public String p504a1;
	public String p504b1;
	public String p504c;
	public String p505;
	public String p505b;
	public String p506;
	public String p506a;
	public String p506r3;
	public String p506r4;
//	public String p506cod;
	public String p507;
	public String p508;
	public String p509;
	public String p509a;
	public String p510;
	public String p510a;
	public String p510b;
	public String p5111;
	public String p5112;
	public String p5113;
	public String p5114;
	public String p5115;
	public String p5116;
	public String p5117;
	public String p5118;
	public String p5119;
	public String p51110;
	public String p51111;
	public String p51112;
	public String p511a;
	public String p511a1;
	public String p511b1;
	public String p511b2;
	public String p512a;
	public String p512b;
	public String p513;
	public String p513a;
	public String p513b;
	public String p513c;
	public String p513d;
	public String p513e;
	public String p513f;
	public String p513g;
	public String p513t;
	public String p513a1;
	public String p513a2;
	public String p514;
	public String p5151;
	public String p5152;
	public String p5153;
	public String p5154;
	public String p5155;
	public String p5156;
	public String p5157;
	public String p5158;
	public String p5159;
	public String p51510;
	public String p51511;
	public String p51512;
	public String p516;
//	public String p516cod;
	public String p516r3;
	public String p516r4;	
	public String p517;
	public String p517a;
	public String p517b;
	public String p517c;
	public String p517d1;
	public String p517d2;
	public String p518;
	public String p519;
	public String p520;
	public String p520a;
	public String p521;
	public String p521a;
//	public String p521b1;
//	public String p521b2;
	public String p521c;
	public String p521d;
	public String p599;
	public String fecha500;
	public String completo;
    public String usuariodig;
	public String fechadig;
	public String usuariomod;	 
	public String fechamod;
//	public String usucre;
//	public String feccre;
//	public String usureg;
//	public String fecreg;
//	public String fecenv;
	public BigDecimal visita;
	
//	@FieldEntity(ignoreField=true, saveField=false)
//	public static String PATRON_FECHA_CAP500 = "dd/MM/yyyy hh:mm:ss a";
	
	@Override
	public void cleanEntity() {
		
	}

	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}
	
	public String getInicioPeriodoReferencia() {
		return p500a+"/"+p500b+"/"+p500b1;
	}
	
	public String getFinPeriodoReferencia() {
		return p500c+"/"+p500d+"/"+p500d1;
	}
	
	public boolean saltoA545() {
//		String cadenas[] = new String[]{p5041,p5042,p5043,p5044,p5045,p5046,p5047,p5048,p5049,p50410,p50411};
//		for(String p : cadenas)
//			if(!(p!=null && p.equals("2")))
//				return false;			
//		return true;
		return p504Solotiene();
	}
	
	public boolean p504Solotiene(int ... nItem) {
		String cadenas[] = new String[]{p5041,p5042,p5043,p5044,p5045,p5046,p5047,p5048,p5049,p50410,p50411,p50412};
		System.out.println("JUCE0:"+cadenas.length);
			
		int si=0;
		if(nItem!=null) {
			for(int n : nItem) {
				System.out.println("JUCE1:"+n);
				if(!"1".equals(cadenas[n-1])) {
					return false;
				}
				si++;
			}
		}
		
		int no = 0;
		for(String p : cadenas) {
			System.out.println("JUCE2:"+p);
			if("2".equals(p))
				{no++;}	}
		boolean x = cadenas.length == (si+no);
		System.out.println("JUCE3:"+x);
		return cadenas.length == (si+no);
		
	}

	public boolean corresponde505OcupacionPrincipal() {
		return p501!=null && !saltoA545();
	}

	public boolean corresponde503OcupacionSecundaria() {
		return p513a1!=null && p513a2!=null;
	}

	public int getTotalHorasTrabajadas() {	
		return getTotalHoras513() 
				+ StringUtil.StringtoIntExcepto2oMasNueves(p518);
	}

	public boolean informacionEsDirecta() {
		return codperso.equals(codinfor);
	}

	public boolean recuadroD1paseG() {
		//String s507 =  p507 == null ? "" : p507;	
		//return s507.equals("5") || s507.equals("7");
		String s507 =  p507 == null ? "" : p507;	
		return s507.equals("8") || s507.equals("9") || s507.equals("12") || s507.equals("13");
	}

	public int getTotalHoras513() {
		return StringUtil.StringtoIntExcepto2oMasNueves(p513t);
	}

	public boolean tieneP516_P518() {
		return p516!=null 
				|| p517!=null
				|| p517a!=null
				|| p517b!=null
				|| p517c!=null
				|| p517d1!=null
				|| p517d2!=null
				|| p518!=null
			;
	}
	
	public boolean completoBusquedaOtroEmpleo() {
		return ("1".equals(p521c) && !StringUtil.esVacioONulo(p521d)) || ("2".equals(p521c));
	}

	public CuadroE getCuadroE(Context context) throws SQLException, JSONException {
		
		if(completoBusquedaOtroEmpleo() || EnahoUtil.aplicarCuestionarioCovidReducido(context, conglome,vivienda)) {
			
			String c507 = p507 == null ? "" : p507;		
			
			//if(c507.matches("[12]")) {
			if(c507.equals("1") || c507.equals("2") ) {
				return CuadroE.P530;
			}
			//else if(c507.matches("[346]")) {
			else if(c507.equals("3") || c507.equals("4") || c507.equals("6") || c507.equals("11")) {
				String c5111  = p5111  == null ? "" : p5111;
				String c5112  = p5112  == null ? "" : p5112;
				String c5113  = p5113  == null ? "" : p5113;
				String c5114  = p5114  == null ? "" : p5114;
				String c5115  = p5115  == null ? "" : p5115;
				String c5116  = p5116  == null ? "" : p5116;
				String c5117  = p5117  == null ? "" : p5117;
				String c5118  = p5118  == null ? "" : p5118;
				String c5119  = p5119  == null ? "" : p5119;
				String c51110 = p51110 == null ? "" : p51110;
				String c51111 = p51111 == null ? "" : p51111;
				String c51112 = p51112 == null ? "" : p51112;
				
				if(
					c5111.equals("0") &&
					c5112.equals("0") &&
					c5113.equals("0") && 
					c5114.equals("0") && 
					c5115.equals("0") && 
					c5116.equals("0") && 
					c5117.equals("0") && 
					c5118.equals("0") && 
					c5119.equals("0") && 
					c51110.equals("10") && 
					c51111.equals("00") && 
					c51112.equals("00")
					){
					
					return CuadroE.P528;
				}
				else if(c51112.equals("12")){
					return CuadroE.P556;
				}
				
				//Si es 10 y/o alguna otra alternativa --> continue con 523
				//No es necesario poner esta implementacion
				
				return CuadroE.P523;
			}
			
		}
		
		return null;
	}
	
	public CuadroG getCuadroGx() {
		boolean pase556 = false;
		String c507  = p507  == null ? "" : p507;
		String c506a = p506a == null ? "" : p506a;
		//if(c507.matches("[5,7]")) {
		if(c507.equals("8") || c507.equals("9") || c507.equals("12") || c507.equals("13")) {
			int horas513 = getTotalHoras513();
			if(horas513>=15) {
				if(c506a.equals("3")) {
					pase556 = true;
				}
				//pase556 = true;				
			}
			//pase556 = false;
		}
		else {
			pase556 = true;
		}
		
		if(pase556) {
			return CuadroG.P556;
		}
		else {
			return CuadroG.P545;
		}
	}
	
	public CuadroG getCuadroG() {
		boolean pase556 = false;
		String c507   = p507   == null ? "" : p507;
		String c504b1 = p504b1 == null ? "" : p504b1;
		
		if(c507.equals("1") || c507.equals("2") || c507.equals("3") || c507.equals("4") || 
		   c507.equals("6") || c507.equals("10") || c507.equals("11")) {//=1,2,3,4,6,10,11			
			if(c504b1.equals("1") || c504b1==null || c504b1=="") {
				pase556 = true;
			}else {
				pase556 = false;		
			}
		}
		else {//=8,9,12,13
			pase556 = false;
		}
		
		if(pase556) {           //->556
			return CuadroG.P556;
		}else  {    //->545A
		    return CuadroG.P545;
		}
	}
	
	public Date getFechaEntrevistaCapitulo() throws ParseException {
		return FechaCapituloUtil.getFecha(fecha500);
	}

	public boolean isDependiente() {
		return p517!=null && p517.matches("[3,4,6]");
	}
	
	public int mesesTrabajadosOcupacionPrincipal() {		
		int n513a1 = Integer.parseInt(p513a1);
		int n513a2 = Integer.parseInt(p513a2);
		
		int meses = 0;		
		if(n513a1!=99)
			meses += n513a1*12;
		if(n513a2!=99)
			meses += n513a2;
		
		return meses;
	}
	
}
