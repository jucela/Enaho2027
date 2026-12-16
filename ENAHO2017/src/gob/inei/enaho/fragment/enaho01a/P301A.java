package gob.inei.enaho.fragment.enaho01a;

import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import util.StringUtil;
import util.android.window.OnAceptarCancelarListener;
import util.form.pregunta.Restriccion1;

public class P301A 
implements Restriccion1
{

	Cap300Fragment_001_P300A fragmento;
	
	boolean correctoP301;
	
	public P301A(Cap300Fragment_001_P300A fragmento) {
		this.fragmento = fragmento;
	}

	@Override
	public String validar(String valor) throws Exception {
		int vEdad = Integer.parseInt(fragmento.miembro.p208a);
		String s301a = valor;
		int v301a = Integer.parseInt(s301a);
		if(!nivel_edad(vEdad,v301a))
			return "El Nivel Educativo=" + v301a + " no se relaciona con la Edad=" + vEdad;
		
		String s301b = fragmento.inP301B.getValorRelevante();
		int v301b = StringUtil.StringtoInt(s301b);
		String s301c = fragmento.inP301C.getValorRelevante();
		int v301c = StringUtil.StringtoInt(s301c);
		
		switch (v301a) {
		case 2:
			if(v301b>5)
            	return "En el nivel inicial, no se pueden exceder los 6 años";
   			break;
		case 3:
			if(v301b>5)
				return "Si es primaria incompleta, no se pueden exceder los 5 años";
			if(v301c>5)
				return "Si es primaria incompleta, no se pueden exceder los 5 grados";
			break;
		case 4:
			if(v301b!=0 && v301b!=5 && v301b!=6)
            	return "Si es primaria completa, solo pueden ser 5 ó 6 años";
			if(v301c!=0 && v301c!=6)
				return "Si es primaria completa, solo pueden ser 6 grados";
			break;
		case 5:
			if(s301b!=null && !s301b.matches("[12345]"))
				return "Si es Secundaria incompleta, solo pueden ser de 1 a 5 años";
			break;
		case 6:
			if(s301b!=null && !s301b.matches("[56]"))
				return "Si es Secundaria incompleta, solo pueden ser de 1 a 5 años";
			break;
		case 7:
			if(s301b!=null && !s301b.matches("[1234]"))
				return "Si es Superior no universitaria incompleta, solo puede ser de 1 a 4 años";
			break;
		case 8:
			if(s301b!=null && !s301b.matches("[345]"))
				return "Si es Superior no universitaria completa, solo puede ser de 3 a 5 años";
			break;
		case 9:
			if(s301b!=null && !s301b.matches("[1-6]"))
				return "Si es Superior universitaria incompleta, solo puede ser de 1 a 6 años";
			break;
		case 10:
			if(s301b!=null && !s301b.matches("[4-7]"))
				return "Si es Superior universitaria completa, solo puede ser de 4 a 7 años";
			break;
//		case 11:
//			if(s301b!=null && !s301b.matches("[123]"))
//				return "Si es Postgrado, solo puede ser de 1 a 3 años";
//			break;
		case 13:
			if(s301b!=null && !s301b.matches("[123]"))
				return "Si es Postgrado, solo puede ser de 1 a 3 años";
			break;
		case 14:
			if(s301b!=null && !s301b.matches("[123]"))
				return "Si es Postgrado, solo puede ser de 1 a 3 años";
			break;
		default:
			break;
		}
		
		if(!correctoP301) {
			if(v301a==2 && (v301b == 4 || v301b ==5)) {
				AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(fragmento.getActivity(),fragmento.getCuestionarioContext());
				d.setTitle("¿Es correcto " + v301b + " años de inicial?");
				d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {							
					@Override
					public void onCerrar() throws Exception {
						
					}
					
					@Override
					public void onCancelar() throws Exception {
						
					}
					
					@Override
					public boolean onAceptar() throws Exception {
						correctoP301 = true;
						return true;
					}
				});
				return "";
			}
		}
		
		//if(s301a.matches("[1,2,3,4,5,6,7,8,9,10,11]") && s301b.matches("[1-6]"))
		if(s301a.matches("[1,2,3,4,5,6,7,8,9,10,13,14]") && s301b.matches("[1-6]"))
			if(!F_Edad_Grado(vEdad, v301a, v301b))
            	return "El Nivel Educativo=" + s301a + " no se relaciona con la Edad=" + vEdad;
		
		return null;
	}

	protected boolean F_Edad_Grado(int edad, int nivel, int anho) {
		boolean ok = false;		
		int nivel_grado = nivel*10 + anho;
		
		 if((edad >= 3 && edad <= 98) && (nivel_grado == 10 || (nivel_grado >= 20 && nivel_grado <= 25)))
         	ok=true;
	
	     if((edad >= 5 && edad <= 98) && nivel_grado == 30 && !ok)
	         ok=true;
	
	     if((edad >= 6 && edad <= 98) && nivel_grado == 31 && !ok)
	         ok=true;
	     
	     if((edad >= 7 && edad <= 98) && nivel_grado == 32 && !ok)
	         ok=true;
	
	     if((edad >= 8 && edad <= 98) && nivel_grado == 33 && !ok)
	         ok=true;
	
	     if((edad >= 9 && edad <= 98) && (nivel_grado == 34 || nivel_grado == 40) && !ok)
	         ok=true;
	
	     if((edad >= 10 && edad <= 98) && (nivel_grado == 45 || nivel_grado == 46) && !ok)
	         ok=true;
	
	     if((edad >= 11 && edad <= 98) && nivel_grado == 51 && !ok)
	         ok=true;
	
	     if((edad >= 12 && edad <= 98) && nivel_grado == 52 && !ok)
	         ok=true;
	
	     if((edad >= 13 && edad <= 98) && nivel_grado == 53 && !ok)
	         ok=true;
	
	     if((edad >= 14 && edad <= 98) && nivel_grado == 54 && !ok)
	         ok=true;
	
	     if((edad >= 15 && edad <= 98) && (nivel_grado == 65 || nivel_grado == 66) && !ok)
	         ok=true;
	
	     if((edad >= 16 && edad <= 98) && nivel_grado == 71 && !ok)
	         ok=true;
	
	     if((edad >= 17 && edad <= 98) && nivel_grado == 72 && !ok)
	         ok=true;
	
	     if((edad >= 18 && edad <= 98) && nivel_grado == 73 && !ok)
	         ok=true;
	
	     if((edad >= 19 && edad <= 98) && nivel_grado == 74 && !ok)
	         ok=true;
	
	     if((edad >= 18 && edad <= 98) && nivel_grado == 83 && !ok)
	         ok=true;
	
	     if((edad >= 19 && edad <= 98) && nivel_grado == 84 && !ok)
	         ok=true;
	
	     if((edad >= 20 && edad <= 98) && nivel_grado == 85 && !ok)
	         ok=true;
	
	     if((edad >= 16 && edad <= 98) && nivel_grado == 91 && !ok)
	         ok=true;
	
	     if((edad >= 17 && edad <= 98) && nivel_grado == 92 && !ok)
	         ok=true;
	
	     if((edad >= 18 && edad <= 98) && nivel_grado == 93 && !ok)
	         ok=true;
	
	     if((edad >= 19 && edad <= 98) && nivel_grado == 94 && !ok)
	         ok=true;
	
	     if((edad >= 20 && edad <= 98) && nivel_grado == 95 && !ok)
	         ok=true;
	
	     if((edad >= 21 && edad <= 98) && nivel_grado == 96 && !ok)
	         ok=true;
	
	     if((edad >= 19 && edad <= 98) && nivel_grado == 104 && !ok)
	         ok=true;
	
	     if((edad >= 20 && edad <= 98) && nivel_grado == 105 && !ok)
	         ok=true;
	
	     if((edad >= 21 && edad <= 98) && nivel_grado == 106 && !ok)
	         ok=true;
	
	     if((edad >= 22 && edad <= 98) && nivel_grado == 107 && !ok)
	         ok=true;
	
	     if((edad >= 20 && edad <= 98) && (nivel_grado>=110 && nivel_grado<=102) && !ok)
	         ok=true;	     
	     	     
		return ok;
	}
	
	protected boolean nivel_edad(int vEdad, int n301a) {
        if((n301a == 1 || n301a == 2) && vEdad >= 3)
            return true;

        if(n301a == 3 && vEdad >= 5)
            return true;

        if(n301a == 4 && vEdad >= 10)
            return true;

        if(n301a == 5 && vEdad >= 11)
            return true;

        if(n301a == 6 && vEdad >= 15)
            return true;

        if(n301a == 7 && vEdad >= 16)
            return true;

        if(n301a == 8 && vEdad >= 18)
            return true;

        if(n301a == 9 && vEdad >= 16)
            return true;
            
        if(n301a == 10 && vEdad >= 19)
            return true;

        //if(n301a == 11 && vEdad >= 20)
        if((n301a == 13 || n301a == 14 )&& vEdad >= 20)
            return true;
        
        if(n301a == 12 && vEdad >= 5)
            return true;
        
		return false;
	}
}
