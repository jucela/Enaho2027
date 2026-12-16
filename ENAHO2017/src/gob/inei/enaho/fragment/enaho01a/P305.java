package gob.inei.enaho.fragment.enaho01a;

import util.StringUtil;
import util.form.pregunta.Restriccion1;

public class P305 
implements Restriccion1
{

	Cap300Fragment_002_P303 fragmento;
	Integer anoNac;
	
	public P305(Cap300Fragment_002_P303 fragmento, Integer anoNac) {
		this.fragmento = fragmento;
		this.anoNac = anoNac;
	}

	@Override
	public String validar(String valor) throws Exception {
		
		String c301a = fragmento.cap300.p301a;		 
		String c301b = fragmento.cap300.p301b;
		String c301c = fragmento.cap300.p301c;
		
		String c304a = fragmento.in304A.getValor();
		String c304b = fragmento.in304B.getValor();
		String c304c = fragmento.in304C.getValor();
		
		c301a = StringUtil.esVacioONulo(c301a) ? "" : Integer.parseInt(fragmento.cap300.p301a)+"";
		c304b = c304b == null ? "" : c304b;  
		c301b = c301b == null ? "" : c301b;
		c301c = c301c == null ? "" : c301c;
		c304c = c304c == null ? "" : c304c;
		
		String c305 = valor;
		
		if(c304a.equals("1") && !c305.matches("[3,4,5]"))
			return "Debe responder 3,4 ó 5 en la Pregunta 305, ya que el nivel indicado en la pregunta 304 es Inicial";
		
		if(!c304a.equals("1") && c305.matches("[5]"))
			return "No debe reponder 5, ya que el nivel indicado en la pregunta 304 no es inicial";
		
		if(c305.equals("1")) {
			
			if(c301a.equals("12") && c304a.equals("7")) {
			
					if(c301b.equals("1") && c304c.equals("1"))
						return null;						
					if(c301b.equals("2") && c304c.equals("2"))
						return null;						
					if(c301b.equals("3") && c304c.equals("3"))
						return null;						
					if(c301b.equals("4") && c304c.equals("4"))
						return null;
					if(c301b.equals("5") && c304c.equals("6"))
						return null;
					if(c301b.equals("5") && c304c.equals("6"))
						return null;
					
					
					if(c301c.equals("1") && c304c.equals("1"))
						return null;					
					if(c301c.equals("2") && c304c.equals("2"))
						return null;					
					if(c301c.equals("3") && c304c.equals("3"))
						return null;					
					if(c301c.equals("4") && c304c.equals("4"))
						return null;					
					if(c301c.equals("5") && c304c.equals("5"))
						return null;
					if(c301c.equals("6") && c304c.equals("6"))
						return null;
				}
			
			
			if(c301a.equals("3") && c304a.equals("2")) {
				if (anoNac<=1967) {
					if(c301b.equals("1") && c304b.equals("1"))
						return null;						
					if(c301b.equals("2") && c304b.equals("2"))
						return null;						
					if(c301b.equals("3") && c304b.equals("3"))
						return null;						
					if(c301b.equals("4") && c304b.equals("4"))
						return null;
					
					if(c301b.equals("1") && c304c.equals("1"))
						return null;						
					if(c301b.equals("2") && c304c.equals("2"))
						return null;						
					if(c301b.equals("3") && c304c.equals("3"))
						return null;						
					if(c301b.equals("4") && c304c.equals("4"))
						return null;
					////@Observacion obs2 Yamile 26-01-2016(D) 1
					if(c301c.equals("1") && c304c.equals("1"))
						return null;					
					if(c301c.equals("2") && c304c.equals("2"))
						return null;					
					if(c301c.equals("3") && c304c.equals("3"))
						return null;					
					if(c301c.equals("4") && c304c.equals("4"))
						return null;					
					if(c301c.equals("5") && c304c.equals("5"))
						return null;
				}else {
					if(c301b.equals("1") && c304b.equals("1"))
						return null;						
					if(c301b.equals("2") && c304b.equals("2"))
						return null;						
					if(c301b.equals("3") && c304b.equals("3"))
						return null;						
					if(c301b.equals("4") && c304b.equals("4"))
						return null;
					
					if(c301c.equals("1") && c304c.equals("1"))
						return null;					
					if(c301c.equals("2") && c304c.equals("2"))
						return null;					
					if(c301c.equals("3") && c304c.equals("3"))
						return null;					
					if(c301c.equals("4") && c304c.equals("4"))
						return null;					
					if(c301c.equals("5") && c304c.equals("5"))
						return null;
				}
			}
			
			if(c301a.equals("4") && c304a.equals("2")) {
				if(c301b.matches("[5,6]") && c304b.matches("[5,6]"))
					return null;
				if(c301c.matches("[5,6]") && c304c.matches("[5,6]"))
					return null;
				
				if(c301b.matches("[5,6]") && c304c.matches("[5,6]")) //@Observacion obs2 Yamile 26-01-2016(D) 1
					return null;
				
				if(c301c.equals("6") && c304b.equals("6")) //@Observacion obs2 Yamile 26-01-2016(D) 1
					return null;
			}
			
			if(c301a.equals("5") && c304a.equals("3")) {
				if(c301b.equals("1") && c304b.equals("1"))
					return null;
				
				if(c301b.equals("2") && c304b.equals("2"))
					return null;
				
				if(c301b.equals("3") && c304b.equals("3"))
					return null;
				
				if(c301b.equals("4") && c304b.equals("4"))
					return null;
			}

			if(c301a.equals("6") && c304a.equals("3")) {
				if(c301b.equals("5") && c304b.equals("5"))
					return null;

			}
			
			if(c301a.equals("7") && c304a.equals("4")) {
				if(c301b.equals("1") && c304b.equals("1"))
					return null;						
				if(c301b.equals("2") && c304b.equals("2"))
					return null;						
				if(c301b.equals("3") && c304b.equals("3"))
					return null;						
				if(c301b.equals("4") && c304b.equals("4"))
					return null;						
			}
			
			if(c301a.equals("8") && c304a.equals("4")) {
				if(c301b.matches("[3-5]") && c304b.matches("[1-5]"))
					return null;						
			}
			
			if(c301a.equals("8") && c304a.equals("5")) {
				if(c301b.matches("[3-5]") && c304b.equals("[1-7]"))
					return null;						
			}
			
			if(c301a.equals("8") && c304a.equals("5")) {
				if(c301b.matches("[3-5]") && c304b.equals("[1-2]"))
					return null;						
			}
			
			if(c301a.equals("9") && c304a.equals("3")) {
				if(c301b.matches("[3]"))
					return null;						
			}
			
			if(c301a.equals("9") && c304a.equals("5")) {
				if(c301b.equals("1") && c304b.equals("1"))
					return null;						
				if(c301b.equals("2") && c304b.equals("2"))
					return null;						
				if(c301b.equals("3") && c304b.equals("3"))
					return null;						
				if(c301b.equals("4") && c304b.equals("4"))
					return null;						
				if(c301b.equals("5") && c304b.equals("5"))
					return null;						
				if(c301b.equals("6") && c304b.equals("6"))
					return null;						
			}		
			
			if(c301a.equals("10") && c304a.equals("4")) {
				if(c301b.matches("[4-7]") && c304b.matches("[1-5]"))
					return null;												
			}
			
			if(c301a.equals("10") && c304a.equals("5")) {
				if(c301b.matches("[4-7]") && c304b.matches("[1-7]"))
					return null;												
			}
			
			//if(c301a.equals("10") && c304a.equals("6")) {
			if(c301a.equals("10") && (c304a.equals("8")||c304a.equals("9"))) {
				if(c301b.matches("[4-7]") && c304b.matches("[1-2-3]"))
					return null;												
			}
			
			//if(c301a.equals("11") && c304a.equals("4")) {
			if((c301a.equals("13") || c301a.equals("14")) && c304a.equals("4")) {
				if(c301b.matches("[1-2-3]") && c304b.matches("[1-5]"))
					return null;												
			}
			
			//if(c301a.equals("11") && c304a.equals("5")) {
			if((c301a.equals("13") || c301a.equals("14")) && c304a.equals("5")) {
				if(c301b.matches("[1-2-3]") && c304b.matches("[1-7]"))
					return null;				
			}
			//if(c301a.equals("11") && c304a.equals("6")) {
			if((c301a.equals("13") || c301a.equals("14")) && (c304a.equals("8")||c304a.equals("9"))) {
				if( (c301b.equals("1") && c304b.equals("1")) || (c301b.equals("2") && c304b.equals("2"))|| (c301b.equals("3") && c304b.equals("3")))
					return null;				
			}
			
			
			return "Si es aprobado, el nivel educativo indicado en la P301 y P304 debe ser el mismo";

		}
		
		if(c305.equals("2")) {
			
			if(c301a.equals("1") && c304a.equals("1")) {
				return null;				
			}
			
			if(c301a.equals("1") && c304a.equals("2")) {
				if(c304b.equals("1"))
					return null;				
				if(c304c.equals("1"))
					return null;				
			}
			
			if(c301a.equals("2") && c304a.equals("2")) {
				if(c301b.matches("[1-4]") && c304c.matches("[0-1]"))
					return null;
			}
			
			if(c301a.equals("3") && c304a.equals("2")) {
				//if(c301b.matches("[1-4]") && c304b.matches("[1-4]"))
				//	return null;
				if (anoNac<=1967) {
					
					if(c301c.equals("1") && c304c.equals("2"))
						return null;						
					if(c301c.equals("2") && c304c.equals("3"))
						return null;						
					if(c301c.equals("3") && c304c.equals("4"))
						return null;
					if(c301c.equals("4") && c304c.equals("5"))
						return null;
					if(c301c.equals("5") && c304c.equals("6"))
						return null;
					
					if(c301b.equals("1") && c304b.equals("2"))
						return null;						
					if(c301b.equals("2") && c304b.equals("3"))
						return null;						
					if(c301b.equals("3") && c304b.equals("4"))
						return null;						
					if(c301b.equals("4") && c304b.equals("5"))
						return null;
					
					if(c301b.equals("1") && c304c.equals("2"))
						return null;						
					if(c301b.equals("2") && c304c.equals("3"))
						return null;						
					if(c301b.equals("3") && c304c.equals("4"))
						return null;						
					if(c301b.equals("4") && c304c.equals("5"))
						return null;
				}else {
					c301b=c301b==""?"0":c301b;
					c304b=c304b==""?"0":c304b;
					int n301b = Integer.parseInt(c301b);
					int n304b = Integer.parseInt(c304b);

					if(n301b < n304b)
						return null;
					
					if(c301c.equals("1") && c304c.equals("2"))
						return null;						
					if(c301c.equals("2") && c304c.equals("3"))
						return null;						
					if(c301c.equals("3") && c304c.equals("4"))
						return null;
					if(c301c.equals("4") && c304c.equals("5"))
						return null;
					if(c301c.equals("5") && c304c.equals("6"))
						return null;
					
					if(c301b.equals("1") && c304b.equals("2"))
						return null;						
					if(c301b.equals("2") && c304b.equals("3"))
						return null;						
					if(c301b.equals("3") && c304b.equals("4"))
						return null;						
					if(c301b.equals("4") && c304b.equals("5"))
						return null;
				}
						
			}
			
			if(c301a.equals("12") && c304a.equals("7")) {
					
					if(c301c.equals("1") && c304c.equals("2"))
						return null;						
					if(c301c.equals("2") && c304c.equals("3"))
						return null;						
					if(c301c.equals("3") && c304c.equals("4"))
						return null;
					if(c301c.equals("4") && c304c.equals("5"))
						return null;
					if(c301c.equals("5") && c304c.equals("6"))
						return null;
					
					if(c301b.equals("1") && c304c.equals("2"))
						return null;						
					if(c301b.equals("2") && c304c.equals("3"))
						return null;						
					if(c301b.equals("3") && c304c.equals("4"))
						return null;						
					if(c301b.equals("4") && c304c.equals("5"))
						return null;
					if(c301b.equals("5") && c304c.equals("6"))
						return null;
			}
			
			if(c301a.equals("4") && c304a.equals("3")) {
				if(c301b.matches("[5-6]") && c304b.equals("1"))
					return null;												
				if(c301c.equals("6") && c304b.equals("1"))
					return null;												
			}
			
			if(c301a.equals("5") && c304a.equals("3")) {
				if(c301b.equals("1") && c304b.equals("2"))
					return null;						
				if(c301b.equals("2") && c304b.equals("3"))
					return null;						
				if(c301b.equals("3") && c304b.equals("4"))
					return null;						
				if(c301b.equals("4") && c304b.equals("5"))
					return null;						
			}
		            
			if(c301a.equals("6") && c304a.matches("[4-5]")) {
				if(c301b.equals("5") && c304b.matches("[0-1]"))
					return null;
			}
			
			if(c301a.equals("7") && c304a.equals("4")) {
				if(c301b.equals("1") && c304b.equals("2"))
					return null;
				if(c301b.equals("2") && c304b.equals("3"))
					return null;
				if(c301b.equals("3") && c304b.equals("4"))
					return null;
				if(c301b.equals("4") && c304b.equals("5"))
					return null;
			}
			
			if(c301a.equals("7") && (c304a.equals("4") || c304a.equals("5"))) {
				if(c301b.equals("2") && (c304b.equals("0") || c304b.equals("1")))
					return null;
				if(c301b.equals("3") && (c304b.equals("0") || c304b.equals("1")))
					return null;
			}
			
			if(c301a.equals("8") && c304a.equals("4")) {
				if(c301b.matches("[3-5]") && c304b.matches("[1-5]") )
					return null;						
			}
			
			if(c301a.equals("8") && c304a.equals("5")) {
				if(c301b.matches("[3-5]") && c304b.matches("[1-7]") )
					return null;						
			}
			
			//if(c301a.equals("8") && c304a.equals("6")) {
			if(c301a.equals("8") && (c304a.equals("8") || c304a.equals("9"))) {
				if(c301b.matches("[3-5]") && c304b.matches("[1-2]") )
					return null;						
			}
			
			if(c301a.equals("9") && c304a.equals("4")) {
				if(c301b.matches("[3]"))
					return null;				
			}
			
			if(c301a.equals("9") && c304a.equals("5")) {
				if(c301b.equals("1") && c304b.equals("2"))
					return null;
				if(c301b.equals("2") && c304b.equals("3"))
					return null;
				if(c301b.equals("3") && c304b.equals("4"))
					return null;
				if(c301b.equals("4") && c304b.equals("5"))
					return null;
				if(c301b.equals("5") && c304b.equals("6"))
					return null;
				if(c301b.equals("6") && c304b.equals("7"))
					return null;
			}
			
			if(c301a.equals("9") && c304a.matches("[4-5]")) {
				if(c301b.matches("[1-6]") && c304b.matches("[0-1]"))
					return null;
			}
			
			if(c301a.equals("8") && c304a.equals("5")) {
				if(c301b.matches("[3-5]") && c304b.matches("[1-7]"))
					return null;
			}
			
			if(c301a.equals("10") && c304a.equals("4")) {
				if(c301b.matches("[4-7]") && c304b.matches("[1-5]"))
					return null;
			}
			
			if(c301a.equals("10") && c304a.equals("5")) {
				if(c301b.matches("[4-7]") && c304b.matches("[1-7]"))
					return null;
			}
			
			//if(c301a.equals("10") && c304a.equals("6")) {
			if(c301a.equals("10") && (c304a.equals("8") || c304a.equals("9"))) {
				if(c301b.matches("[4-7]") && c304b.matches("[1-2]"))
					return null;
			}
			
			//if(c301a.equals("11") && c304a.equals("4")) {
			if((c301a.equals("13") || c301a.equals("14")) && c304a.equals("4")) {
				if(c301b.matches("[1-2-3]") && c304b.matches("[1-5]"))
					return null;
			}
		           					
			//if(c301a.equals("11") && c304a.equals("6")) {
			if((c301a.equals("13") || c301a.equals("14")) && (c304a.equals("8") || c304a.equals("9"))) {
				if(c301b.equals("1") && c304b.equals("2"))
					return null;
			}
			
			return "Si	no es aprobado, el nivel educativo de la P301 y P304 debe ser diferente";								            
		}
		
		if(c305.equals("3") || c305.equals("4")) {
			if(c301a.equals("1") && c304a.equals("1"))
				return null;
			
			if(c301a.equals("1") && c304a.equals("2")) {
				if(c304b.equals("1") || c304c.equals("1"))
					return null;
			}
			
			if(c301a.equals("2") && c304a.equals("1")) {
				if(c301b.equals("0") && c304b.equals("1"))
					return null;
				if(c301b.equals("1") && c304b.equals("2"))
					return null;
				if(c301b.equals("2") && c304b.equals("3"))
					return null;
			}
			
			if(c301a.equals("2") && c304a.equals("2")) {
				return null;
			}
			
			if(c301a.equals("3") && c304a.equals("2")) {
				if(c301c.equals("1") && c304c.equals("2"))
					return null;
				if(c301c.equals("2") && c304c.equals("3"))
					return null;
				if(c301c.equals("3") && c304c.equals("4"))
					return null;
				if(c301c.equals("4") && c304c.equals("5"))
					return null;
				if(c301c.equals("5") && c304c.equals("6"))
					return null;
				
				if(c301b.equals("1") && c304b.equals("2"))
					return null;
				if(c301b.equals("2") && c304b.equals("3"))
					return null;
				if(c301b.equals("3") && c304b.equals("4"))
					return null;
				if(c301b.equals("4") && c304b.equals("5"))
					return null;
			}
			
			if(c301a.equals("4") && c304a.equals("3")) {
				if(c301b.matches("[5-6]") && c304b.equals("1"))
					return null;
				if(c301c.equals("6") && c304b.equals("1"))
					return null;
			}
			
			if(c301a.equals("5") && c304a.equals("3")) {
				if(c301b.equals("1") && c304b.equals("2"))
					return null;
				if(c301b.equals("2") && c304b.equals("3"))
					return null;
				if(c301b.equals("3") && c304b.equals("4"))
					return null;
				if(c301b.equals("4") && c304b.equals("5"))
					return null;
			}
			
			if(c301a.equals("6") && c304a.matches("[4-5]")) {
				if(c301b.equals("5") && c304b.matches("[0-1]"))
					return null;
			}
			
			if(c301a.equals("7") && c304a.equals("4")) {
				if(c301b.equals("1") && c304b.equals("2"))
					return null;
				if(c301b.equals("2") && c304b.equals("3"))
					return null;
				if(c301b.equals("3") && c304b.equals("4"))
					return null;
				if(c301b.equals("4") && c304b.equals("5"))
					return null;
			}
			
			if(c301a.equals("7") && c304a.matches("[4-5]")) {
				if(c301b.equals("2") && c304b.matches("[0-1]"))
					return null;
				if(c301b.equals("3") && c304b.matches("[0-1]"))
					return null;
			}
			
			if(c301a.equals("8") && c304a.equals("4")) {
				if(c301b.matches("[3-5]") && c304b.matches("[1-5]"))
					return null;
			}
			
			if(c301a.equals("8") && c304a.equals("5")) {
				if(c301b.matches("[3-5]") && c304b.matches("[1-7]"))
					return null;
			}
			
			if(c301a.equals("9") && c304a.equals("4")) {
				return null;
			}

			if(c301a.equals("9") && c304a.equals("5")) {
				if(c301b.equals("1") && c304b.equals("2"))
					return null;
				if(c301b.equals("2") && c304b.equals("3"))
					return null;
				if(c301b.equals("3") && c304b.equals("4"))
					return null;
				if(c301b.equals("4") && c304b.equals("5"))
					return null;
				if(c301b.equals("5") && c304b.equals("6"))
					return null;
				if(c301b.equals("6") && c304b.equals("7"))
					return null;
			}
			
			if(c301a.equals("9") && c304a.matches("[4-5]")) {
				if(c301b.equals("1") && c304b.matches("[0-1]"))
					return null;
				if(c301b.equals("2") && c304b.matches("[0-1]"))
					return null;
				if(c301b.equals("3") && c304b.matches("[0-1]"))
					return null;
				if(c301b.equals("4") && c304b.matches("[0-1]"))
					return null;
				if(c301b.equals("5") && c304b.matches("[0-1]"))
					return null;
				if(c301b.equals("6") && c304b.matches("[0-1]"))
					return null;
			}
           
			if(c301a.equals("10")) {
				if(c304a.equals("4")) {
					if(c301b.matches("[4-7]") && c304b.matches("[1-5]")) {
						return null;
					}
				}
				if(c304a.equals("5")) {
					if(c301b.matches("[4-7]") && c304b.matches("[1-7]"))
						return null;
				}
				//if(c304a.equals("6")) {
				if(c304a.equals("8") || c304a.equals("9")) {
					if(c301b.matches("[4-7]") && c304b.matches("[1-2-3]"))
						return null;
				}
			}
			
			//if(c301a.equals("11") && c304a.equals("4")) {
			if((c301a.equals("13") || c301a.equals("14")) && c304a.equals("4")) {
				if(c301b.matches("[1-2-3]") && c304b.matches("[1-5]"))
					return null;
			}
			
			//if(c301a.equals("11") && c304a.equals("5")) {
			if((c301a.equals("13") || c301a.equals("14")) && c304a.equals("5")) {
				if(c301b.matches("[1-2-3]") && c304b.matches("[1-7]"))
					return null;
			}
			
			//if(c301a.equals("11") && c304a.equals("6")) {
			if((c301a.equals("13") || c301a.equals("14")) && (c304a.equals("8") || c304a.equals("9"))) {
				if(c301b.matches("[1-2-3]") && c304b.matches("[1-7]"))
					return null;
			}
			return "Si	no es aprobado, el nivel educativo de la P301 y P304 debe ser diferente";

		}
		
		if(c305.equals("5")) {
			if(c301a.equals("2") && c304a.equals("1")) {
				if(c301b.equals("0") && c304b.equals("0"))
					return null;
				if(c301b.equals("1") && c304b.equals("1"))
					return null;
				if(c301b.equals("2") && c304b.equals("2"))
					return null;
				if(c301b.equals("3") && c304b.equals("3"))
					return null;
			}
			
			if(c301a.equals("2") && c304a.equals("2")) {
				if(c304c.equals("1"))
					return null;
			}
			
			return "Si	no es aprobado, el nivel educativo de la P301 y P304 debe ser diferente";
		}
		
		if(c305.equals("6")) {
			return null;
		}
		
		return null;
	}

}
