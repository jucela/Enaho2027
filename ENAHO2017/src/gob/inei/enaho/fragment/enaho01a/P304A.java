package gob.inei.enaho.fragment.enaho01a;

import util.StringUtil;
import util.form.pregunta.Restriccion1;

public class P304A 
implements Restriccion1
{

	Cap300Fragment_002_P303 fragmento;
	Integer anoNac;
	
	public P304A(Cap300Fragment_002_P303 fragmento, Integer anoNac) {
		this.fragmento = fragmento;
		this.anoNac = anoNac;
	}

	@Override
	public String validar(String valor) throws Exception {
		//CAMPOENA01A_CAP_300 cap = enaho01AService.findCap300Entity(miembro);
		String c301a = StringUtil.StringtoInt(fragmento.cap300.p301a)+"";
		String c301b = fragmento.cap300.p301b;
		String c301c = fragmento.cap300.p301c;
		
		String c304a = valor;
		String c304b = fragmento.in304B.getValor(); 
		String c304c = fragmento.in304C.getValor();
		c304b = c304b == null ? "" : c304b;  
		c301b = c301b == null ? "" : c301b;
		c301c = c301c == null ? "" : c301c;
		c304c = c304c == null ? "" : c304c;
		if(c301a.equals("1") && (c304a.equals("1") || c304a.equals("2"))) {
			return null;				
		}
		
		if(c301a.equals("2") && c304a.equals("1") ) {
			if(c301b.equals("0") && c304b.equals("0")) {
				return null;
			}					
			if(c301b.equals("1") && c304b.equals("1")) {
				return null;
			}					
			if(c301b.equals("2") && c304b.equals("2")) {
				return null;
			}					
			if(c301b.equals("3") && c304b.equals("3")) {
				return null;
			}					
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
				
				
				if(c301b.equals("1") && c304c.equals("1"))
					return null;
				if(c301b.equals("2") && c304c.equals("2"))
					return null;
				if(c301b.equals("3") && c304c.equals("3"))
					return null;
				if(c301b.equals("4") && c304c.equals("4"))
					return null;
				
				if(c304c.equals("5") || c304c.equals("6"))
					return null;
				
				
			}else {
				if(c301b.equals("1") && c304b.equals("1")) {
					return null;
				}
				
				if(c301b.equals("2") && c304b.equals("2")) {
					return null;
				}
				
				if(c301b.equals("3") && c304b.equals("3")) {
					return null;
				}
				
				if(c301b.equals("4") && c304b.equals("4")) {
					return null;
				}
				
				
				if(c301c.equals("1") && c304c.equals("1")) {
					return null;
				}
				
				if(c301c.equals("2") && c304c.equals("2")) {
					return null;
				}
				
				if(c301c.equals("3") && c304c.equals("3")) {
					return null;
				}
				
				if(c301c.equals("4") && c304c.equals("4")) {
					return null;
				}
				
				if(c301c.equals("5") && c304c.equals("5")) {
					return null;
				}
			}

		}
		
		if(c301a.equals("4") && c304a.equals("2")) {
			
			if((c301b.equals("5") || c301b.equals("6")) && (c304b.equals("5") || c304b.equals("6")) ) {
				return null;
			}
			
			if(c301c.equals("6") && c304c.equals("6")) {
				return null;
			}
			//@Observacion obs2 Yamile 26-01-2016(D) 1
			if(c301b.equals("6") && c304c.equals("6")) {
				return null;
			}
			
			if(c301b.equals("5") && c304c.equals("5")) {
				return null;
			}
			
			if(c301b.equals("5") && c304c.equals("6")) {
				return null;
			}

		}
		
		if(c301a.equals("5") && c304a.equals("3")) {
			if(c301b.equals("1") && c304b.equals("1")) {
				return null;
			}	
			if(c301b.equals("2") && c304b.equals("2")) {
				return null;
			}
			if(c301b.equals("3") && c304b.equals("3")) {
				return null;
			}
			if(c301b.equals("4") && c304b.equals("4")) {
				return null;
			}
		}
		
		if(c301a.equals("6") && c304a.equals("3") ) {
			if(c301b.equals("5") && c304b.equals("5"))  {
				return null;
			}
		}
		
		if(c301a.equals("7") && c304a.equals("4") ) {
			if(c301b.equals("1") && c304b.equals("1"))  {
				return null;
			}
			if(c301b.equals("2") && c304b.equals("2"))  {
				return null;
			}
			if(c301b.equals("3") && c304b.equals("3"))  {
				return null;
			}
			if(c301b.equals("4") && c304b.equals("4"))  {
				return null;
			}
		}
		
		if(c301a.equals("8") && c304a.equals("4") ) {
			if(c301b.matches("[3-5]") && c304b.matches("[1-5]"))  {
				return null;
			}
		}
		
		if(c301a.equals("8") && c304a.equals("5") ) {
			if(c301b.matches("[3-5]") && c304b.matches("[1-7]"))  {
				return null;
			}
		}
		
		//if(c301a.equals("8") && c304a.equals("6") ) {
		if(c301a.equals("8") && (c304a.equals("8") || c304a.equals("9")) ) {
			if(c301b.matches("[3-5]") && c304b.matches("[1-2-3]"))  {
				return null;
			}
		}
		
		if(c301a.equals("9") && c304a.equals("5")) {
			if(c301b.equals("1") && c304b.equals("1")) {
				return null;
			}
			if(c301b.equals("2") && c304b.equals("2")) {
				return null;
			}
			if(c301b.equals("3") && c304b.equals("3")) {
				return null;
			}
			if(c301b.equals("4") && c304b.equals("4")) {
				return null;
			}
			if(c301b.equals("5") && c304b.equals("5")) {
				return null;
			}
			if(c301b.equals("6") && c304b.equals("6")) {
				return null;
			}
		}
		
		if(c301a.equals("9") && c304a.equals("4")) {
			if(c301b.equals("3") && c304b.matches("[1-3]")) {
				return null;
			}
			if(c301b.equals("4")) {
				return null;
			}
		}
						
		if(c301a.equals("10")) {
			if(c304a.equals("4")) {
				if(c301b.matches("[4-7]") && c304b.matches("[1-5]")) {
					return null;
				}
			}
			if(c304a.equals("5")) {
				if(c301b.matches("[4-7]") && c304b.matches("[1-7]")) {
					return null;
				}
			}
			//if(c304a.equals("6")) {
			if(c304a.equals("8") || c304a.equals("9") ) {
				if(c301b.matches("[4-7]") && c304b.matches("[1-2-3]")) {
					return null;
				}
			}
		}
		
		//if(c301a.equals("11")) {
		if(c301a.equals("13") || c301a.equals("14")) {
			if(c304a.equals("4")) {
				if(c301b.matches("[1-2-3]") && c304b.matches("[1-5]")) {
					return null;
				}
			}
			if(c304a.equals("5")) {
				if(c301b.matches("[1-2-3]") && c304b.matches("[1-7]")) {
					return null;
				}
			}
			//if(c304a.equals("6")) {
			if(c304a.equals("8") || c304a.equals("9")) {
				if(c301b.matches("[1-2-3]") && c304b.matches("[1-2-3]")) {
					return null;
				}
			}
		}
		
		if(c301a.equals("1") && c304a.equals("1")) {
			return null;
		}
		if(c301a.equals("1") && c304a.equals("2")) {
			if(c304c.isEmpty())
				return null;
			if(c304b.equals("0") && c304c.matches("[1-5]"))
				return null;
		}
		
		if(c301a.equals("2") && c304a.equals("1")) {
			if(c301b.equals("0") && c304b.matches("1"))
				return null;
			if(c301b.equals("1") && c304b.matches("2"))
				return null;
			if(c301b.equals("2") && c304b.matches("3"))
				return null;
		}
		
		if(c301a.equals("2") && c304a.equals("2")) {
			if((c301b.equals("3") && c304c.equals("1")) || c304c.equals("1")) {
				return null;
			}
		}
		
		if(c301a.equals("3") && c304a.equals("2")) {
			if (anoNac<=1967) {
				if(c301b.equals("1") && c304b.equals("2"))
					return null;
				if(c301b.equals("2") && c304b.equals("3"))
					return null;
				if(c301b.equals("3") && c304b.equals("4"))
					return null;
				if(c301b.equals("4") && c304b.equals("5"))
					return null;
					
				if(c301c.equals("1") && c304b.equals("1"))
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
				
				if(c301b.equals("1") && c304c.equals("2"))
					return null;
				if(c301b.equals("2") && c304c.equals("3"))
					return null;
				if(c301b.equals("3") && c304c.equals("4"))
					return null;
				if(c301b.equals("4") && c304c.equals("5"))
					return null;
				if (c304c.equals("6"))
					return null;
				
			}else {
				if(c301b.equals("1") && c304b.equals("2"))
					return null;
				if(c301b.equals("2") && c304b.equals("3"))
					return null;
				if(c301b.equals("3") && c304b.equals("4"))
					return null;
				if(c301b.equals("4") && c304b.equals("5"))
					return null;
					
				if(c301c.equals("1") && c304b.equals("1"))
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
			}
		}
		
		if(c301a.equals("4") && c304a.equals("3")) {
			if((c301b.equals("5") || c301b.equals("6")) && c304b.equals("1")) {
				return null;
			}
			if(c301c.equals("6") && c304b.equals("1")) {
				return null;
			}					
		}
		
		if(c301a.equals("5") && c304a.equals("3")) {
			if(c301b.equals("1") && c304b.equals("2")) {
				return null;
			}
			if(c301b.equals("2") && c304b.equals("3")) {
				return null;
			}
			if(c301b.equals("3") && c304b.equals("4")) {
				return null;
			}
			if(c301b.equals("4") && c304b.equals("5")) {
				return null;
			}
		}
		
		if(c301a.equals("6") && (c304a.equals("4") || c304a.equals("5"))) {
			if(c301b.equals("5") && (c304b.equals("0") || c304b.equals("1"))) {
				return null;
			}
		}
		
		if(c301a.equals("7") && c304a.equals("4")) {
			if(c301b.equals("1") && c304b.equals("2")) {
				return null;
			}
			if(c301b.equals("2") && c304b.equals("3")) {
				return null;
			}
			if(c301b.equals("3") && c304b.equals("4")) {
				return null;
			}
			if(c301b.equals("4") && c304b.equals("5")) {
				return null;
			}
		}
        
		if(c301a.equals("7") && (c304a.equals("4") || c304a.equals("5")) ) {
			if( (c301b.equals("2") || c301b.equals("3")) && (c304b.equals("0") || c304b.equals("1")) ) {
				return null;
			}					
		}
		
		if(c301a.equals("8")) {
			if(c304a.equals("4")) {
				if(c301b.matches("[3-5]") && c304b.matches("[0-5]") ) {
					return null;
				}		
			}
			if(c304a.equals("5")) {
				if(c301b.matches("[3-5]") && c304b.matches("[0-7]") ) {
					return null;
				}		
			}
		}
		
		if(c301a.equals("9") && c304a.matches("[4-5]")) {
			if(c301b.matches("[1-6]") && c304b.matches("[0-1]")) {
				return null;
			}
		}
		
		if(c301a.equals("9") && c304a.matches("[4]")) {
			if(c301b.matches("[3]") && c304b.matches("[1-3]")) {
				return null;
			}
		}
		
		if(c301a.equals("9") && c304a.matches("[5]")) {
			if(c301b.matches("[1]") && c304b.matches("[2]")) {
				return null;
			}
			if(c301b.matches("[2]") && c304b.matches("[3]")) {
				return null;
			}
			if(c301b.matches("[3]") && c304b.matches("[4]")) {
				return null;
			}
			if(c301b.matches("[4]") && c304b.matches("[5]")) {
				return null;
			}
			if(c301b.matches("[5]") && c304b.matches("[6]")) {
				return null;
			}
			if(c301b.matches("[6]") && c304b.matches("[7]")) {
				return null;
			}
		}

		if(c301a.equals("10") && c304a.equals("4")) {
			if(c301b.matches("[4-7]") && c304b.matches("[1-5]")) {
				return null;
			}					
		}
		
		if(c301a.equals("10") && c304a.equals("5")) {
			if(c301b.matches("[4-7]") && c304b.matches("[1-7]")) {
				return null;
			}
		}
		//if(c301a.equals("10") && c304a.equals("6")) {
		if(c301a.equals("10") && (c304a.equals("8") || c304a.equals("9"))) {
			if(c301b.matches("[4-7]") && c304b.matches("[1-2-3]")) {
				return null;
			}
		}
		//if(c301a.equals("11") && c304a.equals("4")) {
		if((c301a.equals("13")||c301a.equals("14")) && c304a.equals("4")) {
			if(c301b.matches("[1-2-3]") && c304b.matches("[1-5]")) {
				return null;
			}
		}
		//if(c301a.equals("11") && c304a.equals("5")) {
		if((c301a.equals("13")||c301a.equals("14")) && c304a.equals("5")) {
			if(c301b.matches("[1-2-3]") && c304b.matches("[1-7]")) {
				return null;
			}
		}
		//if(c301a.equals("11") && c304a.equals("6")) {
		if((c301a.equals("13")||c301a.equals("14")) && (c304a.equals("8")||c304a.equals("9"))) {		
			if(c301b.matches("[1-2-3]") && c304b.matches("[1-2-3]")) {
				return null;
			}
		}
		
		if(c301a.equals("12") && c304a.equals("7")) {
			return null;
		}

		return "Revise las relaciones entre las preguntas 301 y 304..";
		
		
	}

}
