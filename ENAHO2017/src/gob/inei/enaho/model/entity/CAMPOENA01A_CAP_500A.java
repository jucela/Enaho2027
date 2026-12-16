package gob.inei.enaho.model.entity; 
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.fragment.enaho01a.saltos.CuadroEncuestador;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.SQLException;

import org.json.JSONException;

import android.content.Context;
import util.StringUtil;
public class CAMPOENA01A_CAP_500A extends EntityWithoutID implements Serializable{ 
    private static final long serialVersionUID = 1L; 
    
    public String conglome=null; 
    public String vivienda=null; 
    public String hogar=null; 
    public String codperso=null; 
    public String p523=null; 
    public Integer p524a1=null; 
    public String p524a2=null; 
    public Integer p524b1=null; 
    public String p524b2=null; 
    public Integer p524c1=null; 
    public String p524c2=null; 
    public Integer p524d1=null; 
    public String p524d2=null; 
    public Integer p524e1=null; 
    public String p524e2=null; 
    public String p528=null; 
    public String p5291a=null; 
    public Integer p5291b=null; 
    public String p5291c=null; 
    public String p5292a=null; 
    public Integer p5292b=null; 
    public String p5292c=null; 
    public String p5293a=null; 
    public Integer p5293b=null; 
    public String p5293c=null; 
    public String p5294a=null; 
    public Integer p5294b=null; 
    public String p5294c=null; 
    public String p5295a=null; 
    public Integer p5295b=null; 
    public String p5295c=null; 
    public String p5296a=null; 
    public Integer p5296b=null; 
    public String p5296c=null; 
    public Integer p530a=null; 
    public String p530b=null; 
    public String p535=null; 
    public Integer p536=null; 
    public String p5371=null; 
    public String p5372=null; 
    public String p5373=null; 
    public String p5374=null; 
    public String p5375=null; 
    public String p5376=null; 
    public String p5377=null; 
    public String p5378=null; 
    public String p5379=null; 
    public String p53710=null; 
    public String p53711=null; 
    public String p53712=null; 
    public Integer p538a1=null; 
    public String p538a2=null; 
    public Integer p538b1=null; 
    public String p538b2=null; 
    public Integer p538c1=null; 
    public String p538c2=null; 
    public Integer p538d1=null; 
    public String p538d2=null; 
    public Integer p538e1=null; 
    public String p538e2=null; 
    public String p539=null; 
    public Integer p5401a=null; 
    public Integer p5401b=null; 
    public String p5401c=null; 
    public Integer p5402a=null; 
    public Integer p5402b=null; 
    public String p5402c=null; 
    public Integer p5403a=null; 
    public Integer p5403b=null; 
    public String p5403c=null; 
    public Integer p5404a=null; 
    public Integer p5404b=null; 
    public String p5404c=null; 
    public Integer p5405a=null; 
    public Integer p5405b=null; 
    public String p5405c=null; 
    public Integer p5406a=null; 
    public Integer p5406b=null; 
    public String p5406c=null; 
    public Integer p541a=null; 
    public String p541b=null; 
    public String p542=null; 
    public Integer p543=null; 
    public String p5441a=null; 
    public Integer p5441b=null; 
    public String p5442a=null; 
    public Integer p5442b=null; 
    public String p5443a=null; 
    public Integer p5443b=null; 
    public String p5444a=null; 
    public Integer p5444b=null; 
    public String p5445a=null; 
    public Integer p5445b=null; 
    public String p5446a=null; 
    public Integer p5446b=null; 
    public String p5447a=null; 
    public Integer p5447b=null; 
    public String p5448a=null; 
    public Integer p5448b=null;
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
	
    public CAMPOENA01A_CAP_500A() {}
    
	public boolean tieneP541_P543() {		    
		return p541a!=null
				|| p541b!=null
				|| p542!=null
				|| p543!=null
				;
	}

	public boolean tieneP538_P540() {	    
	    return 
	    		p538a1!=null || p538a2 !=null
	    		|| p538b1!=null || p538b2 !=null
	    		|| p538c1!=null || p538c2 !=null
	    		|| p538d1!=null || p538d2 !=null
	    		|| p538e1!=null || p538e2 !=null
	    		|| p539!=null
	    		|| p5401a!=null || p5401b !=null || p5401c !=null
	    		|| p5402a!=null || p5402b !=null || p5402c !=null
	    		|| p5403a!=null || p5403b !=null || p5403c !=null
	    		|| p5404a!=null || p5404b !=null || p5404c !=null
	    		|| p5405a!=null || p5405b !=null || p5405c !=null
	    		|| p5406a!=null || p5406b !=null || p5406c !=null
		;
	}

	public boolean tieneP537() {
		return p5371!=null 
				|| p5372 !=null
				|| p5373 !=null
				|| p5374 !=null
				|| p5375 !=null
				|| p5376 !=null
				|| p5377 !=null
				|| p5378 !=null
				|| p5379 !=null
				|| p53710 !=null
				|| p53711 !=null
				|| p53712 !=null
				;
	}
	
	public boolean tieneP530() {
		return p530a!=null 
				|| p530b !=null
				|| p535 !=null
				|| p536 !=null
				;
	} 
    
    public boolean paseF_desdeP528() {
    	return p528!=null && p528.equals("2"); 
    }
    
    public boolean paseF_desdeP535() {
    	return p535!=null && (p535.matches("[23]")); 
    }
    
    // VERFICAR CON CAP500_007 getPaginaSiguiente()
    public boolean pase537_a538(){
    	String c5371 =  p5371 == null ? "" : p5371,c5372 =  p5372 == null ? "" : p5372,c5373 =  p5373 == null ? "" : p5373,
     		   c5374 =  p5374 == null ? "" : p5374,c5375 =  p5375 == null ? "" : p5375,c5376 =  p5376 == null ? "" : p5376,
     		   c53711 =  p53711 == null ? "" : p53711;
    	
    	return (c5371.equals("1") || c5372.equals("2") || c5373.equals("3") || 
    			c5374.equals("4") || c5375.equals("5")) || (c5376.equals("6"))  || (c53711.equals("11")) ;
    }
    
    public boolean pase537_a539(){
    	String c53710 =  p53710 == null ? "" : p53710;
    	return pase537_a538() || c53710.equals("10") ; 
    }
 
    public boolean pase537_a541(){
    	String c5371 =  p5371 == null ? "" : p5371,c5372 =  p5372 == null ? "" : p5372,c5373 =  p5373 == null ? "" : p5373,
      		   c5374 =  p5374 == null ? "" : p5374,c5375 =  p5375 == null ? "" : p5375,c5376 =  p5376 == null ? "" : p5376,
      		   c5377 =  p5377 == null ? "" : p5377, c5378 =  p5378 == null ? "" : p5378, c5379 =  p5379 == null ? "" : p5379, c53710 =  p53710 == null ? "" : p53710,c53711 =  p53711 == null ? "" : p53711;
    	
    	return (c5377.equals("7") || c5378.equals("8")) && !c5371.equals("1") && !c5372.equals("2") && !c5373.equals("3") && !c5374.equals("4") && !c5375.equals("5") && !c5376.equals("6") && !c5379.equals("9") && !c53710.equals("10") && !c53711.equals("11")   ;
    }
    
    public boolean pase537_a544(){
    	String c5379 =  p5379 == null ? "" : p5379, c53712 =  p53712 == null ? "" : p53712;
    	return (c5379.equals("9") || c53712.equals("12"))  ;
    }
    
    public boolean pase537_a542(){
    	return pase537_a541() ;
    }
    
    public boolean pase537_a543(){
    	String c542 =  p542 == null ? "" : p542;
    	return pase537_a541() && c542.equals("1");
    }
    
    ///////////////////////////////////////////

	public boolean tieneP544() {
		return p5441a!=null 
				|| p5442a!=null
				|| p5443a!=null
				|| p5444a!=null
				|| p5445a!=null
				|| p5446a!=null
				|| p5447a!=null
				|| p5448a!=null
				;
	}
	
	public boolean correspondeP544(Context context, CAMPOENA01A_CAP_500 cap500) throws SQLException, JSONException {
		boolean ok = true;
		String c507 = cap500.p507 == null ? "" : cap500.p507; //507 CARGO EN OCUPACION PRINCIPAL
		String c517 = cap500.p517 == null ? "" : cap500.p517; //517 CARGO EN OCUPACION SECUNDARIA
		String c5117 = cap500.p5117 == null ? "" : cap500.p5117; //511-7 INGRESO POR NEGOCIO O SERVICIO
		String c5118 = cap500.p5118 == null ? "" : cap500.p5118; //511-8 INGRESO COMO AGROPECUARIO 
		
		int n517 = StringUtil.StringtoInt(c517);
		
		//INGRESO DE OCUPACION SECUNDARIA
		String c5371 = p5371 == null ? "" : p5371;   // SUELDO  
		String c5372 = p5372 == null ? "" : p5372;	 // SALARIO 
		String c5373 = p5373 == null ? "" : p5373;	 // COMISION 
		String c5374 = p5374 == null ? "" : p5374;	 // DESTAJO 
		String c5375 = p5375 == null ? "" : p5375;	 // SUBVENCION 
		String c5376 = p5376 == null ? "" : p5376;	 // HONORARIOS 
		String c5377 = p5377 == null ? "" : p5377;	 // INGRESO POR NEGOCIO O SERVICIO 
		String c5378 = p5378 == null ? "" : p5378;	 // INGRESO COMO AGROPECUARIO 
		String c5379 = p5379 == null ? "" : p5379;	 // PROPINA
		String c53710 = p53710 == null ? "" : p53710;// EN ESPECIE 
		String c53711 = p53711 == null ? "" : p53711;// OTRO 
		String c53712 = p53712 == null ? "" : p53712;// NO RECIBE 
		
		//En el PDA este codigo está en preguntas P542 y P543
		if(c517.equals("5") || StringUtil.esVacioONulo(c517) )
            if( !(c507.matches("[3467]") || (!c507.equals("5") && c517.matches("[346]"))) )
            	ok = false;

        if( (c5371.equals("1") || c5372.equals("2") || c5373.equals("3") || c5374.equals("4") || c5375.equals("5") || c53711.equals("11") ) && c5376.equals("0") && c5377.equals("0") && c5378.equals("0") && c53710.equals("00") && c53712.equals("00") )
            if(! (c507.matches("[3467]") || (!c507.equals("5") && c517.matches("[346]")) ) )
                ok = false;

        if(n517 > 2 && c5371.equals("0") && c5372.equals("0") && c5373.equals("0") && c5374.equals("0") && c5375.equals("0") && c5376.equals("0") && c5377.equals("0") && c5378.equals("0") && c5379.equals("0") && c53710.equals("10") && c53711.equals("00") && c53712.equals("0") )
            if(! (c507.matches("[3467]") || (!c507.equals("5") && c517.matches("[346]")) ) )
                ok = false;

        if(n517 > 2 && c5371.equals("1") && c5372.equals("0") && c5373.equals("0") && c5374.equals("0") && c5375.equals("0") && c5376.equals("0") && c5377.equals("0") && c5378.equals("0") && c5379.equals("0") && c53710.equals("10") && c53711.equals("00") && c53712.equals("00") )
            if(! (c507.matches("[3467]") || (!c507.equals("5") && c517.matches("[346]")) ) )
                ok = false;

        if(n517 > 2 && c5371.equals("0") && c5372.equals("2") && c5373.equals("0") && c5374.equals("0") && c5375.equals("0") && c5376.equals("0") && c5377.equals("0") && c5378.equals("0") && c5379.equals("0") && c53710.equals("10") && c53711.equals("00") && c53712.equals("00") )
            if(! (c507.matches("[3467]") || (!c507.equals("5") && c517.matches("[346]")) ) )
                ok = false;

        if(n517 > 2 && c5371.equals("0") && c5372.equals("0") && c5373.equals("0") && c5374.equals("4") && c5375.equals("0") && c5376.equals("0") && c5377.equals("0") && c5378.equals("0") && c5379.equals("0") && c53710.equals("10") && c53711.equals("00") && c53712.equals("00") )
            if(! (c507.matches("[3467]") || (!c507.equals("5") && c517.matches("[346]")) ) )
                ok = false;

        if(n517 > 2 && c5371.equals("0") && c5372.equals("0") && c5373.equals("0") && c5374.equals("0") && c5375.equals("0") && c5376.equals("6") && c5377.equals("0") && c5378.equals("0") && c5379.equals("0") && c53710.equals("00") && c53711.equals("00") && c53712.equals("00") )
            if(! (c507.matches("[3467]") || (!c507.equals("5") && c517.matches("[346]")) ) )
                ok = false;

        if(c5371.equals("0") && c5372.equals("0") && c5373.equals("0") && c5374.equals("0") && c5375.equals("0") && c5376.equals("0") && (c5377.equals("7") || c5378.equals("8") ) )
            if(! (c507.matches("[3467]") || (!c507.equals("5") && c517.matches("[346]")) ) )
                ok = false;
                
        /*
De: Yamile Patiño Saldaña 
Enviado el: martes, 16 de julio de 2019 10:39
Para: Ramon Delacruz Lazaro
CC: Agustin Beretta Enciso; Marisol Vargas Mulatillo; Lucia Gaslac Torres
Asunto: RE: Exporta vivienda selección 36

De: Marisol Vargas Mulatillo 
Enviado el: miércoles, 17 de julio de 2019 16:40
Para: Ramon Delacruz Lazaro
CC: Lucia Gaslac Torres; Yamile Patiño Saldaña; Agustin Beretta Enciso
Asunto: RE: Exporta vivienda selección 36 

         */
        
        //trabajo principal es independiente: c507.matches("[12]")
        //trabajo secundario es independiente: c517.matches("[12]")
                
        //NO se diligencia 544
        //if(c507.matches("[12]") && (c5117.equals("7") || c5118.equals("8")) && StringUtil.esVacioONulo(c517))
        if((c507.equals("1")|| c507.equals("2")) && (c5117.equals("7") || c5118.equals("8")) && StringUtil.esVacioONulo(c517))
        	ok = false;
        
        //if(c507.matches("[12]") && (c5117.equals("7") || c5118.equals("8")) && c517.matches("[12]") && (c5377.equals("7") || c5378.equals("8")) )
        if((c507.equals("1")||c507.equals("2")) && (c5117.equals("7") || c5118.equals("8")) && (c517.equals("1")||c517.equals("2")) && (c5377.equals("7") || c5378.equals("8")) )
        	ok = false;
        
        //SI se diligencia 544
        //if(c507.matches("[12]") && (c5117.equals("7") || c5118.equals("8")) && c517.matches("[346]") && !(c5377.equals("7") || c5378.equals("8")) )
        if((c507.equals("1")||c507.equals("2")) && (c5117.equals("7") || c5118.equals("8")) && c517.matches("[346]") && !(c5377.equals("7") || c5378.equals("8")) )
        	ok = true;
        
        if(c507.matches("[346]") && !(c5117.equals("7") || c5118.equals("8")) && StringUtil.esVacioONulo(c517) )
        	ok = true;
        
        if(c507.matches("[346]") && !(c5117.equals("7") || c5118.equals("8")) && (c517.equals("1")||c517.equals("2")) && (c5377.equals("7") || c5378.equals("8")) )
        	ok = true;
        
        if(c507.matches("[346]") && !(c5117.equals("7") || c5118.equals("8")) && c517.matches("[346]") && !(c5377.equals("7") || c5378.equals("8")) )
        	ok = true;
        
        //if(c507.matches("[12]") && (c5117.equals("7") || c5118.equals("8")) 
        //&& c517.matches("[12]") && (c5377.equals("7") || c5378.equals("8")) &&
        if((c507.equals("1")||c507.equals("2")) && (c5117.equals("7") || c5118.equals("8")) 
        		&& (c517.equals("1")||c517.equals("2")) && (c5377.equals("7") || c5378.equals("8")) &&
        		(c5371.equals("1") || c5372.equals("2") || c5373.equals("3") || c5374.equals("4") || c5375.equals("5") || c53711.equals("11") ) )
        	ok = true;
        
        if(EnahoUtil.aplicarCuestionarioCovidReducido(context, cap500.conglome, cap500.vivienda)) {
        	//if(c507.matches("[12]") && StringUtil.esVacioONulo(c517))
        	if((c507.equals("1")||c507.equals("2")) && StringUtil.esVacioONulo(c517))
            	ok = false;
            
        	//if(c507.matches("[12]") && c517.matches("[12]"))
            if((c507.equals("1")||c507.equals("2")) && (c517.equals("1")||c517.equals("2")))
            	ok = false;
            
            //SI se diligencia 544
            //if(c507.matches("[12]") && c517.matches("[346]") )
            if((c507.equals("1")||c507.equals("2")) && c517.matches("[346]") )
            	ok = true;
            
            if(c507.matches("[346]") && StringUtil.esVacioONulo(c517) )
            	ok = true;
            
            //if(c507.matches("[346]") && c517.matches("[12]") )
            if(c507.matches("[346]") && (c517.equals("1")||c517.equals("2")) )
            	ok = true;
            
            if(c507.matches("[346]") && c517.matches("[346]") )
            	ok = true;     
        }
        
        /*
         //V_FORMATO_Observaciones_Apurímac-Martes-03-nov.doc
        if( ( c507.equals("1") || c507.equals("2")) // 
        		&& (c5117.equals("7") || c5118.equals("8")) 
        		&& (c517.equals("1") || c517.equals("2")) //secundario como independiente
        		&& (c5377.equals("7") || c5378.equals("8"))  )
        		ok = false;
        	//Si en la pregunta 507 = 1,2 y 511=7 u 8 y en la pregunta 517=1,2 y 
    	//	en pregunta 537 = 7 u 8, no debe permitir ingresar a la pregunta 544.
        */
                
        
        return ok;
	}
	
	public CuadroEncuestador getCuadroEncuestador(String p517) {
		String c517 = StringUtil.StringOVacio(p517);
		String c53710 = StringUtil.StringOVacio(p53710);
		String c5376 = StringUtil.StringOVacio(p5376);
		
		if(c53710.equals("10")) {
			if(c517.matches("[3,4,6]"))
				return CuadroEncuestador.P539;
			if(c517.matches("[1,2]"))
				return CuadroEncuestador.P541;			
		}
		
		if(c5376.equals("6")) {
			if(c517.matches("[3,4]"))
				return CuadroEncuestador.P538;
			if(c517.matches("[1,2]"))
				return CuadroEncuestador.P541;			
		}
		
		return null;
	}
} 
