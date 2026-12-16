package gob.inei.enaho.fragment.enaho01a;

import util.StringUtil;
import util.form.pregunta.Restriccion1;

public class P308A 
implements Restriccion1
{

	Cap300Fragment_002_P303 fragmento;
	
	public P308A(Cap300Fragment_002_P303 fragmento) {
		this.fragmento = fragmento;
	}

	@Override
	public String validar(String valor) throws Exception {
		String c301a = StringUtil.StringtoInt(fragmento.cap300.p301a)+"";		 
		String c301b = fragmento.cap300.p301b; c301b=c301b==null?"":c301b;
		String c301c = fragmento.cap300.p301c; c301c=c301c==null?"":c301c;
		String c303 = fragmento.in303.getValor();
		String c304a = fragmento.in304A.getValor();				
		String c304b = fragmento.in304B.getValor(); c304b=c304b==null?"":c304b;				
		String c304c = fragmento.in304C.getValor(); c304c=c304c==null?"":c304c;				
		String c305 = fragmento.in305.getValor();				
		String c308a = valor;
		String c308b = fragmento.in308B.getValor(); c308b=c308b==null?"":c308b;
		String c308c = fragmento.in308C.getValor(); c308c=c308c==null?"":c308c;
		
		if(c301a.equals("1") && (!c308a.equals("1") && !c308a.equals("2")))
			return "El nivel educativo debe ser 1 Educación inicial ó 2 Primaria";
		
		
		//'El año pasado estuvo matriculado, aprobó y asiste a algún centro'
		if(c303.equals("1") && c305.equals("1")) {
			
			if(c304a.equals("2") && c308a.equals("2")) {
				
				if(c304c.equals("1") && c308c.equals("2"))
					return null;
				if(c304c.equals("2") && c308c.equals("3"))
					return null;
				if(c304c.equals("3") && c308c.equals("4"))
					return null;
				if(c304c.equals("4") && c308c.equals("5"))
					return null;
				if(c304c.equals("5") && c308c.equals("6"))
					return null;
				
				if(c304b.equals("1") && c308b.equals("2"))
					return null;
				if(c304b.equals("2") && c308b.equals("3"))
					return null;
				if(c304b.equals("3") && c308b.equals("4"))
					return null;
				if(c304b.equals("4") && c308b.equals("5"))
					return null;
			}
			
			if(c304a.equals("7") && c308a.equals("7")) {
				
				if(c304c.equals("1") && c308c.equals("2"))
					return null;
				if(c304c.equals("2") && c308c.equals("3"))
					return null;
				if(c304c.equals("3") && c308c.equals("4"))
					return null;
				if(c304c.equals("4") && c308c.equals("5"))
					return null;
				if(c304c.equals("5") && c308c.equals("6"))
					return null;
				
				if(c304b.equals("1") && c308b.equals("2"))
					return null;
				if(c304b.equals("2") && c308b.equals("3"))
					return null;
				if(c304b.equals("3") && c308b.equals("4"))
					return null;
				if(c304b.equals("4") && c308b.equals("5"))
					return null;
				if(c304b.equals("5") && c308b.equals("6"))
					return null;
			}
			
			if(c304a.equals("2") && c308a.equals("3")) {
				if(c304c.equals("6") && c308b.equals("1"))
					return null;
				if(c304b.matches("[5-6]") && c304c.equals("6") && c308b.equals("1"))
					return null;
				
			}
			
			if(c304a.equals("3") && c308a.equals("3")) {
				if(c304b.equals("1") && c308b.equals("2"))
					return null;						
				if(c304b.equals("2") && c308b.equals("3"))
					return null;						
				if(c304b.equals("3") && c308b.equals("4"))
					return null;						
				if(c304b.equals("4") && c308b.equals("5"))
					return null;						
				if(c304b.equals("9") && c308b.equals("9"))
					return null;						
			}
			
			if(c304a.equals("3") && c308a.matches("[4-5]")) {
				if(c304b.equals("5") && c308b.matches("[0-1]"))
					return null;
			}
			
			if(c304a.equals("4") && c308a.equals("4")) {
				if(c304b.equals("1") && c308b.equals("2"))
					return null;
				if(c304b.equals("2") && c308b.equals("3"))
					return null;
				if(c304b.equals("3") && c308b.equals("4"))
					return null;
				if(c304b.equals("4") && c308b.equals("5"))
					return null;
			}
                	              
			if(c304a.equals("4") && c308a.matches("[4-5]")) {
				if(c304b.matches("[2-5]") && c308b.matches("[0-1]"))
					return null;
				if(c304b.equals("9") && c308b.equals("9"))
					return null;
			}
			
			if(c304a.equals("5") && c308a.equals("5")) {
				if(c304b.equals("1") && c308b.equals("2"))
					return null;
				if(c304b.equals("2") && c308b.equals("3"))
					return null;
				if(c304b.equals("3") && c308b.equals("4"))
					return null;
				if(c304b.equals("4") && c308b.equals("5"))
					return null;
				if(c304b.equals("5") && c308b.equals("6"))
					return null;
				if(c304b.equals("6") && c308b.equals("7"))
					return null;
			}
            
			if(c304a.equals("5") && c304b.matches("[1-6]") && c308a.matches("[4-5]") && c308b.matches("[0-1]") ) {
				return null;
			}
			
			//if(c304a.equals("5") && c304b.matches("[4-7]") && c308a.matches("[4-6]") && c308b.matches("[0-1]") ) {
			if(c304a.equals("5") && c304b.matches("[4-7]") && (c308a.equals("4") || c308a.equals("5") || c308a.equals("8") || c308a.equals("9")) && c308b.matches("[0-1]") ) {
				return null;
			}
			
			//if(c304a.equals("6") && c304b.equals("1") && c308a.equals("6") && c308b.equals("2") ) {
			//if((c304a.equals("8") || c304a.equals("9")) && c304b.equals("1") && c308a.equals("6") && c308b.equals("2") ) {
			if((c304a.equals("8") || c304a.equals("9")) && c304b.equals("1") && (c308a.equals("8") || c308a.equals("9")) && c308b.equals("2") ) {
				return null;
			}
			
			//if(c304a.equals("6") && c304b.equals("2") && c308a.matches("[4-6]") && c308b.matches("[0-1]") ) {
			//if((c304a.equals("8") || c304a.equals("9")) && c304b.equals("2") && c308a.matches("[4-6]") && c308b.matches("[0-1]") ) {
			if((c304a.equals("8") || c304a.equals("9")) && c304b.equals("2") && (c308a.equals("4") || c308a.equals("5") || c308a.equals("8") || c308a.equals("9")) && c308b.matches("[0-1]") ) {
				return null;
			}

			return "Revise las	preguntas P304 y P308 cuando aprueba.";               
		}
		
		
		//'El año pasado estuvo matriculado, desaprobó, se retiró u otro, y asiste a algún centro'
		if(c303.equals("1") && c305.equals("2")) {
			
			if(c304a.equals("2") && c308a.equals("2")) {
				if(c304c.equals("1") && c308c.equals("1"))
					return null;
				if(c304c.equals("2") && c308c.equals("2"))
					return null;
				if(c304c.equals("3") && c308c.equals("3"))
					return null;
				if(c304c.equals("4") && c308c.equals("4"))
					return null;
				if(c304c.equals("5") && c308c.equals("5"))
					return null;
				if(c304c.equals("6") && c308c.equals("6"))
					return null;
				
				if(c304b.equals("1") && c308b.equals("1"))
					return null;
				if(c304b.equals("2") && c308b.equals("2"))
					return null;
				if(c304b.equals("3") && c308b.equals("3"))
					return null;
				if(c304b.equals("4") && c308b.equals("4"))
					return null;
				if(c304b.matches("[5-6]") && c308b.matches("[5-6]"))
					return null;
			}
			
			if(c304a.equals("3") && c308a.equals("3")) {
				if(c304b.equals("1") && c308b.equals("1"))
					return null;
				if(c304b.equals("2") && c308b.equals("2"))
					return null;
				if(c304b.equals("3") && c308b.equals("3"))
					return null;
				if(c304b.equals("4") && c308b.equals("4"))
					return null;
				if(c304b.equals("5") && c308b.equals("5"))
					return null;
				if(c304b.equals("9") && c308b.equals("9"))
					return null;
			}
			
			if(c304a.equals("4") && c308a.equals("4")) {
				if(c304b.equals("1") && c308a.equals("1"))
					return null;
				if(c304b.equals("2") && c308a.equals("2"))
					return null;
				if(c304b.equals("3") && c308a.equals("3"))
					return null;
				if(c304b.equals("4") && c308a.equals("4"))
					return null;
				if(c304b.matches("[3-5]") && c308a.matches("[3-5]"))
					return null;
				if(c304b.equals("9") && c308a.equals("9"))
					return null;
			}
			
			if(c304a.equals("5") && c308a.equals("5")) {
				if(c304b.equals("1") && c308b.equals("1"))
					return null;
				if(c304b.equals("2") && c308b.equals("2"))
					return null;
				if(c304b.equals("3") && c308b.equals("3"))
					return null;
				if(c304b.equals("4") && c308b.equals("4"))
					return null;
				if(c304b.equals("5") && c308b.equals("5"))
					return null;
				if(c304b.equals("6") && c308b.equals("6"))
					return null;
				if(c304b.matches("[4-7]") && c308b.matches("[4-7]"))
					return null;
			}
			
			//if(c304a.equals("6") && c308a.equals("6")) {
			if((c304a.equals("8") || c304a.equals("9")) && (c308a.equals("8") || c308a.equals("9"))) {
				if(c304b.equals("1") && c308b.equals("1"))
					return null;
				if(c304b.equals("2") && c308b.equals("2"))
					return null;
			}
			
			return "Revise las	relaciones en las preguntas P304 y P308";
		}
		
		
		//'El año pasado estuvo matriculado, desaprobó, se retiró u otro, y asiste a algún centro'
		if(c303.equals("1") && (c305.equals("3") || c305.equals("4"))) {
			
			if(c304a.equals("1") && c308a.equals("1")) {
				if(c304b.equals("0") && c308b.equals("0"))
					return null;
				if(c304b.equals("1") && c308b.equals("1"))
					return null;
				if(c304b.equals("2") && c308b.equals("2"))
					return null;
				if(c304b.equals("3") && c308b.equals("3"))
					return null;
			}
			
			if(c304a.equals("1") && c308a.equals("2") && c308c.equals("1")) {
				return null;
			}
			
			if(c304a.equals("2") && c308a.equals("2")) {
				if(c304c.equals("1") && c308c.equals("1"))
					return null;
				if(c304c.equals("2") && c308c.equals("2"))
					return null;
				if(c304c.equals("3") && c308c.equals("3"))
					return null;
				if(c304c.equals("4") && c308c.equals("4"))
					return null;
				if(c304c.equals("5") && c308c.equals("5"))
					return null;
				if(c304c.equals("6") && c308c.equals("6"))
					return null;
				
				if(c304b.equals("1") && c308b.equals("1"))
					return null;
				if(c304b.equals("2") && c308b.equals("2"))
					return null;
				if(c304b.equals("3") && c308b.equals("3"))
					return null;
				if(c304b.equals("4") && c308b.equals("4"))
					return null;
				if(c304b.matches("[5-6]") && c308b.matches("[5-6]"))
					return null;
			}
			
			if(c304a.equals("3") && c308a.equals("3")) {
				if(c304b.equals("1") && c308b.equals("1"))
					return null;
				if(c304b.equals("2") && c308b.equals("2"))
					return null;
				if(c304b.equals("3") && c308b.equals("3"))
					return null;
				if(c304b.equals("4") && c308b.equals("4"))
					return null;
				if(c304b.equals("5") && c308b.equals("5"))
					return null;
				if(c304b.equals("9") && c308b.equals("9"))
					return null;
			}
			
			if(c304a.equals("4") && c308a.equals("4")) {
				if(c304b.equals("1") && c308b.equals("1"))
					return null;
				if(c304b.equals("2") && c308b.equals("2"))
					return null;
				if(c304b.equals("3") && c308b.equals("3"))
					return null;
				if(c304b.equals("4") && c308b.equals("4"))
					return null;
				if(c304b.matches("[3-5]") && c308b.matches("[3-5]"))
					return null;
				if(c304b.equals("9") && c308b.equals("9"))
					return null;
			}
			
			if(c304a.equals("5") && c308a.equals("5")) {
				if(c304b.equals("1") && c308b.equals("1"))
					return null;
				if(c304b.equals("2") && c308b.equals("2"))
					return null;
				if(c304b.equals("3") && c308b.equals("3"))
					return null;
				if(c304b.equals("4") && c308b.equals("4"))
					return null;
				if(c304b.equals("5") && c308b.equals("5"))
					return null;
				if(c304b.equals("6") && c308b.equals("6"))
					return null;
				if(c304b.matches("[4-7]") && c308b.matches("[4-7]"))
					return null;
			}
			
			//if(c304a.equals("6") && c308a.equals("6")) {
			//if((c304a.equals("8")|| c304a.equals("9")) && c308a.equals("6")) {(c308a.equals("8") || c308a.equals("9"))
			if((c304a.equals("8")|| c304a.equals("9")) && (c308a.equals("8") || c308a.equals("9")) ) {
				if(c304b.equals("1") && c308b.equals("1"))
					return null;
				if(c304b.equals("2") && c308b.equals("2"))
					return null;
			}
			
			return "Revise las	relaciones en las preguntas P304 y P308";
		}
		
		
		//'Si está en Inicial - Se agregó para el 2008'
		if(c303.equals("1") && c305.equals("5")) {
			
			if(c304a.equals("1") && c308a.equals("1")) {
				if(c304b.equals("0") && c308b.equals("1"))
					return null;
				if(c304b.equals("1") && c308b.equals("2"))
					return null;
				if(c304b.equals("2") && c308b.equals("3"))
					return null;
			}
			
			if(c304a.equals("1") && c308a.equals("2") && c308c.equals("1")) {
				return null;
			}
			
			return "Revise las	relaciones en las preguntas P304 y P308";
		}
		

        //'El año pasado no estuvo matriculado'
		if(c303.equals("2")) {
			if(c301a.equals("1") && c308a.equals("1") && c308b.matches("[0-1]"))
				return null;
			if(c301a.equals("1") && c308a.equals("2") && c308c.equals("1"))
				return null;
			
			if(c301a.equals("2") && c308a.equals("1")) {						
				if(c301b.equals("0") && c308b.equals("1"))
					return null;
				if(c301b.equals("1") && c308b.equals("2"))
					return null;
				if(c301b.equals("2") && c308b.equals("3"))
					return null;
			}
			
			if(c301a.equals("2") && c308a.equals("2")) {						
				return null;
			}
			
			if(c301a.equals("3") && c308a.equals("2")) {
				if(c301c.equals("1") && c308c.equals("2"))
					return null;
				if(c301c.equals("2") && c308c.equals("3"))
					return null;
				if(c301c.equals("3") && c308c.equals("4"))
					return null;
				if(c301c.equals("4") && c308c.equals("5"))
					return null;
				if(c301c.equals("5") && c308c.equals("6"))
					return null;
				
				if(c301b.equals("1") && c308b.equals("2"))
					return null;
				if(c301b.equals("2") && c308b.equals("3"))
					return null;
				if(c301b.equals("3") && c308b.equals("4"))
					return null;
				if(c301b.equals("4") && c308b.equals("5"))
					return null;
			}
			
			if(c301a.equals("12") && c308a.equals("7")) {
				if(c301c.equals("1") && c308c.equals("2"))
					return null;
				if(c301c.equals("2") && c308c.equals("3"))
					return null;
				if(c301c.equals("3") && c308c.equals("4"))
					return null;
				if(c301c.equals("4") && c308c.equals("5"))
					return null;
				if(c301c.equals("5") && c308c.equals("6"))
					return null;
				
				if(c301b.equals("1") && c308b.equals("2"))
					return null;
				if(c301b.equals("2") && c308b.equals("3"))
					return null;
				if(c301b.equals("3") && c308b.equals("4"))
					return null;
				if(c301b.equals("4") && c308b.equals("5"))
					return null;
				if(c301b.equals("5") && c308b.equals("6"))
					return null;
			}
			
			if(c301a.equals("4") && c308a.equals("3")) {						
				if(c301b.matches("[5-6]") && c308b.equals("1"))
					return null;
				if(c301c.equals("6") && c308b.equals("1"))
					return null;
				if(c301c.equals("9") && c308b.equals("9"))
					return null;
			}
			
			if(c301a.equals("5") && c308a.equals("3")) {						
				if(c301b.equals("1") && c308b.equals("2"))
					return null;
				if(c301b.equals("2") && c308b.equals("3"))
					return null;
				if(c301b.equals("3") && c308b.equals("4"))
					return null;
				if(c301b.equals("3") && c308b.equals("4"))
					return null;
				if(c301b.equals("4") && c308b.equals("5"))
					return null;
			}
				
			if(c301a.equals("6") && c308a.matches("[4-5]")) {
				if(c301b.equals("5") && c308b.matches("[0-1]"))
					return null;
				if(c301b.equals("9") && c308b.equals("9"))
					return null;
			}
			
			if(c301a.equals("7") && c308a.equals("4")) {
				if(c301b.equals("1") && c308b.equals("2"))
					return null;
				if(c301b.equals("2") && c308b.equals("3"))
					return null;
				if(c301b.equals("3") && c308b.equals("4"))
					return null;
				if(c301b.equals("4") && c308b.equals("5"))
					return null;
			}
			
			if(c301a.equals("7") && c308a.matches("[4-5]")) {
				if(c301b.matches("[2-3]") && c308b.matches("[0-1]"))
					return null;
			}
			
			if(c301a.equals("8") && c308a.matches("[4-5]")) {
				if(c301b.matches("[3-5]") && c308b.matches("[0-1]"))
					return null;
			}
			
			if(c301a.equals("9") && c308a.equals("4")) {
				if(c301a.equals("3"))//me parece erroneo, pero asi estaba en el PDA
					return null;
			}
			
			if(c301a.equals("9") && c301b.matches("[1-6]") && c308a.matches("[4-5]") && c308b.matches("[0-1]")) {
				return null;
			}
								
			if(c301a.equals("9") && c308a.equals("5")) {
				if(c301b.equals("1") && c308b.equals("2"))
					return null;
				if(c301b.equals("2") && c308b.equals("3"))
					return null;
				if(c301b.equals("3") && c308b.equals("4"))
					return null;
				if(c301b.equals("4") && c308b.equals("5"))
					return null;
				if(c301b.equals("5") && c308b.equals("6"))
					return null;
				if(c301b.equals("6") && c308b.equals("7"))
					return null;						
			}
			
			//if(c301a.equals("10") && c301b.matches("[4-7]") && c308a.matches("[4-6]") && c308b.matches("[0-1]")) {
			if(c301a.equals("10") && c301b.matches("[4-7]") && (c308a.equals("4") || c308a.equals("5") || c308a.equals("8") || c308a.equals("9")) && c308b.matches("[0-1]")) {
				return null;
			}
			
			//if(c301a.equals("11") && c301b.equals("1") && c308a.equals("6") && c308b.equals("2")) {
			//if((c301a.equals("13") || c301a.equals("14")) && c301b.equals("1") && c308a.equals("6") && c308b.equals("2")) {
			if((c301a.equals("13") || c301a.equals("14")) && c301b.equals("1") && (c308a.equals("8") || c308a.equals("9")) && c308b.equals("2")) {
				return null;
			}
			
			//if(c301a.equals("11") && c301b.equals("2") && c308a.matches("[4-6]") && c308b.matches("[0-1]")) {
			//if((c301a.equals("13") || c301a.equals("14")) && c301b.equals("2") && c308a.matches("[4-6]") && c308b.matches("[0-1]")) {
			if((c301a.equals("13") || c301a.equals("14")) && c301b.equals("2") && (c308a.equals("4") || c308a.equals("5") || c308a.equals("8") || c308a.equals("9")) && c308b.matches("[0-1]")) {
				return null;
			}
			
			return "Revise las relaciones de la pregunta P301 y P308";
			/*
			Dim Resp As Long = MsgBox("Revise las relaciones de la pregunta P301 y P308. Para continuar con la siguiente pregunta seleccione SI, Para revisar las preguntas 301 y 308 seleccione NO", MsgBoxStyle.YesNo)
            If Resp = vbYes Then
                F_Valida = True
                Exit Function
            End If
            */
		}
					
		return null;
	}

}
