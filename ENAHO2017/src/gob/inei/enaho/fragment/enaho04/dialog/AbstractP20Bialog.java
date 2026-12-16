package gob.inei.enaho.fragment.enaho04.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.GridComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.fragment.enaho04.AbstractCap20FragmentA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho2027.R;

import java.util.List;

import util.StringUtil;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.Toast;

public abstract class AbstractP20Bialog<T extends DialogFragmentComponentWithoutXML>
extends DialogFragmentComponentWithoutXML
{
	LinearLayout lyprincipal;
	LinearLayout lydetalle;
	LinearLayout lytotal;
	
	@FieldAnnotation(orderIndex=1)
	public DecimalField cantidad;
	protected DecimalFieldInput incantidad;
	
	@FieldAnnotation(orderIndex=2)
	public DecimalField valor;
	protected DecimalFieldInput invalor;
	
	@FieldAnnotation(orderIndex=3)
	public SpinnerField frecuencia; 
	public SpinnerFieldInput infrecuencia;
	
	@FieldAnnotation(orderIndex=4)
	public DecimalField total;
	protected DecimalFieldInput intotal;
			
	protected Formulario f;
	
	public LabelComponent lbltotal;
	
	public ButtonComponent boton;
	
	GridComponent gridResultado;
	
	public List<Double> totales;
	
	public List<Double> totcantidad;
	public List<Double> totvalor;
	public List<String> totFrecuencia;
	
	public String modulo;
	
	public Input1 inExterno;
	public Input1 inExterno2;
	
	public String norden;
	
	public Cap200Entity miembro;
	public final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
		
	//protected final AbstractP20Aialog fragmento;
	protected final T fragmento;
	
	public AbstractP20Bialog(T fragmento,Input1 inex,Input1 inex2) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
		this.inExterno = inex;
		this.inExterno2 = inex2;
	}
	
	@Override
	protected void buildFields() throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
			
				
			}
		});	
		
		
		OnCambioValor1Listener listener = new OnCambioValor1Listener() {			
			@Override
			
			public void onCambioValor(String valor) throws Exception {
							
					if(invalor.getValor()!=null && !invalor.isVacio() && !invalor.getValor().equals(".") && infrecuencia.getValor() != null && !infrecuencia.isVacio() && incantidad.getValor() != null && !incantidad.isVacio() && !incantidad.getValor().equals(".")) {								
					
					double total = 0;	
				    double monto = Double.parseDouble(invalor.getValor());
				    double cantidad = Double.parseDouble(incantidad.getValor());
				    int ofre = Integer.parseInt(infrecuencia.getValor());
				    
				    double subtotal = monto*cantidad;
				    if(ofre == 2) {
				    	total = Math.round(subtotal * obtenerFactorFrecuencia(ofre)); 				    	
				    }				    
				    else if(ofre == 1 || ofre == 3 || ofre == 4) {
				    	total = subtotal * obtenerFactorFrecuencia(ofre); 
				    }				    
				    				 
				    String val = String.valueOf((double)total);
				    intotal.setValor(val);
				    //inE15GG.requestFocus();
				    }
					else {
						intotal.setValor("0");
					}
			}
		};	
		
		
		cantidad = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 120).decimales(2);				
		cantidad.setHint("Cantidad #");
		incantidad = new DecimalFieldInput(cantidad);
				
		incantidad.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int monto = StringUtil.StringtoInt(valor);
				
				if(!valor.isEmpty()) {										
					if(monto<=0) {
						return "El monto debe ser mayor a 0";
					}
				}								
				return null;
			}
		})
		.setOnCambioTextoListener(listener);
		f.agregar(incantidad);
		
		
		valor = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 120).decimales(2);
		valor.setHint("valor S/.");
		invalor = (DecimalFieldInput) new DecimalFieldInput(valor);		
		invalor
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int monto = StringUtil.StringtoInt(valor);
				
				if(!valor.isEmpty()) {										
					if(monto<=0) {
						return "El monto debe ser mayor a 0";
					}
				}								
				return null;
			}
		})
		.setOnCambioTextoListener(listener)
		//.setOnCambioValorListener(listener)
		;
		
		frecuencia = EnahoUtil.getSpinnerField(getActivity(), altoComponente,270);
		infrecuencia = new SpinnerFieldInput(frecuencia);
		infrecuencia
		.agregar("1", "Diario S/.")
		.agregar("2", "Semanal S/.")
		.agregar("3", "Quincenal S/.")
		.agregar("4", "Mensual S/.")
		.setOnCambioValorListener(listener)
		;		
		f.agregar(infrecuencia);
		
	
		
		total = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 120).decimales(2);
		intotal = (DecimalFieldInput)new DecimalFieldInput(total);
		intotal.setSoloLectura(true);
		
		boton = new ButtonComponent(getActivity());
		boton.setText("Agregar");
		boton.setSize(130, altoComponente);
		
		boton.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v)  {
				AbstractP20Aialog ad = (AbstractP20Aialog)fragmento;
				AbstractCap20FragmentA a20 =  (AbstractCap20FragmentA)ad.fragmento;
				
				System.out.println("GAEL1:"+incantidad.getValor());
				System.out.println("GAEL2:"+infrecuencia.getItemSeleccionado().toString());
				if(incantidad.getValor().isEmpty() || invalor.getValor().isEmpty() || infrecuencia.getItemSeleccionado().toString().isEmpty()) {	
					a20.getCuestionarioContext().mostrarMensaje("Debe de ingresar Cantidad,Valor y Frecuencia");
				   //Toast.makeText(a20.getCuestionarioContext(), "Debe ingresar todos los valores", 2000);	
				}
				else {
					String sCant = incantidad.getValor();
					String sUnidMedida = invalor.getValor();
					String sfrecuencia="";
					try {
						sfrecuencia = infrecuencia.getValor();
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					String sValTotal = intotal.getValor();
					
					agregarCalculo(sCant,sfrecuencia, sUnidMedida, sValTotal);
					
				}
			}
		});
		
	 f.setRequeridoInicial(true);
	}
	
	
	public GridComponent gridComponent() {
		return new GridComponent(this.getActivity(),5);
	}
	
	public LinearLayout linearLayout() {
		return new LinearLayout(this.getActivity());
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		System.out.println("GAEL:ACEPTAR");
		System.out.println("GAEL:ORDEN:"+norden);
			//((Cap20Fragment_001)getParent()).limpiarGrupoProgramas();
		int calculo = calcularTotal();		
		AbstractP20Aialog ad = (AbstractP20Aialog)fragmento;
		AbstractCap20FragmentA a20 =  (AbstractCap20FragmentA)ad.fragmento;
		String stotal = intotal.getValor();
		if(totales.size()==0 && (stotal.isEmpty())) {
			a20.getCuestionarioContext().mostrarMensaje("Debe de ingresar los valores requeridos");
			return false;
		}
		else if(totales.size()==0 && !stotal.isEmpty() && Double.parseDouble(stotal)==0.0) {
			
			a20.getCuestionarioContext().mostrarMensaje("El valor calculado no puede ser 0");
			return false;
		}
		else if(totales.size()>0 && calculo==0) {
			
			a20.getCuestionarioContext().mostrarMensaje("El valor calculado no puede ser 0");
			return false;
		}
		else if(totales.size()==0 && !intotal.getValor().isEmpty()) {
			int total = (int)Math.round(Double.parseDouble(intotal.getValor()));
			inExterno.setValor(""+total);
						
			return true;
		} 
		
		inExterno.setValor(""+calculo);
		inExterno2.setValor("4");
		inExterno2.setSoloLectura(true);
		
		Double stCant;
		Double stUnidMedida;
		enaho04Service.deleteCalculos(miembro,miembro.activ,modulo,Integer.parseInt(norden));
		
		for(int i = 0;i<lydetalle.getChildCount(); i++) {
			
			stCant =  totcantidad.get(i);
			double valor = totvalor.get(i);
			String frencuencia = totFrecuencia.get(i).toString();
			
			enaho04Service.insertarCalculos(miembro, miembro.activ,modulo,Integer.parseInt(norden),i+1, stCant,valor,frencuencia);
		}
		//
	/*	if (calcularCantidadTotal()!=0) {
			inExterno1.setValor(""+calcularCantidadTotal());
		}
		if (calcularValorTotal()!=0) {
			inExterno2.setValor(""+calcularValorTotal());
		} */
				
		
		return true;
	}
	

	
	public void limpiaCampos() throws Exception  {
		incantidad.setValor("");
		invalor.setValor("");
		intotal.setValor("0");
	}
	
//	@Override
//	protected void onCancelar() throws Exception {
//		// TODO Auto-generated method stub
//		super.onCancelar();
//		System.out.println("GAEL:XXXXXXXXXXXXuX");
//	}
	
	@Override
	protected void onCerrar() throws Exception {
		((AbstractP20Aialog)getParent()).estadoVentana();
		super.onCerrar();
		System.out.println("GAEL:CERRAR");
	}
	
	public int calcularTotal() {
		double suma=0;
		
		for(Double a : totales) {
			suma += a;
		}
		lbltotal.setText(""+ (int)Math.round(suma));
		return (int)Math.round(suma);
	}
	
	public double obtenerFactorFrecuencia(int frecuencia) {
		double val=0;
		switch(frecuencia) {
		case 1:
			val = 25;
			break;
		case 2:
			val = 4.33;
			break;
		case 3:
			val = 2;
			break;
		case 4:
			val = 1;
			break;	
		}		
		return val;	
	}
	
	public String frecuenciaTag(int ind) {
		String tag="";
		switch (ind) {
		case 1: tag="diario"; break;
		case 2: tag="semanal"; break;
		case 3: tag="quincenal"; break;
		case 4: tag="mensual"; break;
		}
		return tag;
	}

	public Cap200Entity getMiembro() {
		return miembro;
	}

	public void setMiembro(Cap200Entity miembro) {
		this.miembro = miembro;
	}

	public String getNorden() {
		return norden;
	}

	public void setNorden(String norden) {
		this.norden = norden;
	}

	public String getModulo() {
		return modulo;
	}

	public void setModulo(String modulo) {
		this.modulo = modulo;
	}
	
	
	public void agregarCalculo(String sCant, String sfrecuencia, String sValor,String sValtotal) {

		// TODO Auto-generated method stub
		LabelComponent lcan = new LabelComponent(getActivity()).size(altoComponente, 120);
		LabelComponent lval = new LabelComponent(getActivity()).size(altoComponente, 120);				
		LabelComponent ltot = new LabelComponent(getActivity()).size(altoComponente, 120);
		LabelComponent lfrec = new LabelComponent(getActivity()).size(altoComponente, 200);
		
		ButtonComponent btnEli = new ButtonComponent(getActivity()).size(130, altoComponente);
		lcan.setBackgroundResource(R.drawable.borde_tabla);
		lval.setBackgroundResource(R.drawable.borde_tabla);
		lfrec.setBackgroundResource(R.drawable.borde_tabla);
		ltot.setBackgroundResource(R.drawable.borde_tabla);
		btnEli.setBackgroundResource(R.drawable.borde_tabla);

		lcan.setGravity(Gravity.CENTER);
		lval.setGravity(Gravity.CENTER);
		lfrec.setGravity(Gravity.CENTER);
		ltot.setGravity(Gravity.CENTER);

		btnEli.setText("x");
						
		lcan.setText(sCant);
		
		totcantidad.add(Double.parseDouble(sCant));
		
		try {
			lfrec.setText(frecuenciaTag(Integer.parseInt(sfrecuencia)) );
		} catch (NumberFormatException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		lval.setText(sValor);
		
		totvalor.add(Double.parseDouble(sValor));
		
		double total=0;
		try {
			total =  Double.parseDouble(sValtotal);
			
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		ltot.setText(""+total);
		totales.add(total);
		
		try {
			totFrecuencia.add(sfrecuencia);
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
						
//		gridResultado = gridComponent();
//		gridResultado.addComponent(lcan);
//		gridResultado.addComponent(lval);
//		gridResultado.addComponent(lfrec);
//		gridResultado.addComponent(ltot);
//		gridResultado.addComponent(btnEli);
		
		final LinearLayout fila = new LinearLayout(getActivity());
		fila.setOrientation(LinearLayout.HORIZONTAL);
		fila.setWeightSum(100);
		fila.addView(lcan,new LinearLayout.LayoutParams(0,altoComponente,15));
		fila.addView(lval,new LinearLayout.LayoutParams(0,altoComponente,15));
		fila.addView(lfrec,new LinearLayout.LayoutParams(0,altoComponente,35));
		fila.addView(ltot,new LinearLayout.LayoutParams(0,altoComponente,20));
		fila.addView(btnEli,new LinearLayout.LayoutParams(0,altoComponente,15));
		
		LinearLayout ll = linearLayout();
		
		btnEli.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
//				View v2 = (View)v.getParent().getParent().getParent().getParent();
//				int indice=-1;
//				for(int i = 0;i<lydetalle.getChildCount(); i++) {							
//					if(lydetalle.getChildAt(i)==v2) {
//						indice=i;
//						break;
//					}						
//				}
				
//				if(indice!=-1) {
//					lydetalle.removeViewAt(indice);
//					totales.remove(indice);
//					totcantidad.remove(indice);
//					totFrecuencia.remove(indice);
//					totvalor.remove(indice);
//					calcularTotal();
//				}
				
				int indice = -1;

				for (int i = 0; i < lydetalle.getChildCount(); i++) {
				    LinearLayout ll = (LinearLayout) lydetalle.getChildAt(i);
				    if (ll.getChildAt(0) == fila) {
				        indice = i;
				        break;
				    }
				}
				
				if (indice != -1) {
				    lydetalle.removeViewAt(indice);
				    totales.remove(indice);
				    totcantidad.remove(indice);
				    totFrecuencia.remove(indice);
				    totvalor.remove(indice);
				    calcularTotal();
				}
				
			}
		});
		
		ll.setOrientation(LinearLayout.VERTICAL);
		
		ll.setBackgroundColor(getResources().getColor(R.color.WhiteSmoke));
		//ll.addView(createLy(LinearLayout.VERTICAL, Gravity.CENTER,gridResultado.component()));	
		ll.addView(fila);
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
			     LinearLayout.LayoutParams. MATCH_PARENT,
			     LinearLayout.LayoutParams.WRAP_CONTENT
				);
		lydetalle.setLayoutParams(params);		
		lydetalle.addView(ll);
		
		try {
			limpiaCampos();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		calcularTotal();
		incantidad.requestFocus();
	
		
		
	}
	
}
