package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.GridComponent;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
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

public abstract class AbstractCap2100P2SumaDialog  <T extends DialogFragmentComponentWithoutXML>
extends DialogFragmentComponentWithoutXML
{
	LinearLayout lyprincipal;
	LinearLayout lydetalle1;
	LinearLayout lytotal1;
	
	LinearLayout lyprincipa2;
	LinearLayout lydetalle2;
	LinearLayout lytotal2;

	@FieldAnnotation(orderIndex=1)
	public DecimalField cantidad;
	protected DecimalFieldInput incantidad;

	@FieldAnnotation(orderIndex=2)
	public DecimalField valor;
	protected DecimalFieldInput invalor;

	@FieldAnnotation(orderIndex=3)
	public IntegerField total;
	protected Input1 intotal;
	
	protected Formulario f;
	public LabelComponent lbltotal1;
	public LabelComponent lbltotal2;
	
	public ButtonComponent boton;

	GridComponent gridResultado;
	
	public List<Double> totalesCantidad;
	public List<Double> totalesValor;
	public Input1 inExterno1;
	public Input1 inExterno2;
	public Input1 inExterno3;
	public Integer pregunta;
	public String codProd;
	
	protected final T fragmento;
	protected Cap200Entity miembro;
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	public AbstractCap2100P2SumaDialog(T fragmento, Cap200Entity miembro, String codProd, Integer pregunta, Input1 inex1, Input1 inex2, Input1 inex3) {
		
		this.fragmento = fragmento;
		this.setParent(fragmento);
		this.miembro   = miembro;
		this.codProd   = codProd;
		this.pregunta = pregunta; 
		this.inExterno1 = inex1;
		this.inExterno2 = inex2;
		this.inExterno3 = inex3;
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

					if(invalor.getValor()!=null && !invalor.isVacio() && incantidad.getValor() != null && !incantidad.isVacio()) {
					
						double total = 0;	
					    double monto = Double.parseDouble(invalor.getValor());
					    double cant = Double.parseDouble(incantidad.getValor());
					    				  
					    total = monto * cant;
					    total = Math.round(total);
					   				    				    
					    String val = String.valueOf((int)total);
					    intotal.setValor(val);
				    }
					else {
						intotal.setValor("0");
						
					}
			}
		};
		
		

		cantidad = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 150).decimales(2);
		cantidad.setHint("Cantidad #");
		incantidad = (DecimalFieldInput) new DecimalFieldInput(cantidad);

		incantidad.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int montoValor = StringUtil.StringtoInt(valor);

				if(!valor.isEmpty()) {
					if(montoValor<=0) {
						return "El monto debe ser mayor a 0";
					}
				}
				return null;
			}
		})
		.setOnCambioTextoListener(listener);
		f.agregar(incantidad);

		valor = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 150).decimales(2);
		valor.setHint("valor S/.");
		invalor = (DecimalFieldInput) new DecimalFieldInput(valor);
		invalor
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int montoValor = StringUtil.StringtoInt(valor);

				if(!valor.isEmpty()) {
					if(montoValor<=0) {
						return "El monto debe ser mayor a 0";
					}
				}
				return null;
			}
		})
		.setOnCambioTextoListener(listener)
		;
		
		total = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 150);
		intotal = (IntegerFieldInput)new IntegerFieldInput(total);
		intotal.setSoloLectura(true);
		
		

		boton = new ButtonComponent(getActivity());
		boton.setText("Agregar");
		boton.setSize(180, altoComponente);

		boton.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v)  {
				if(incantidad.getValor().isEmpty() || invalor.getValor().isEmpty()) {
				Toast.makeText(getActivity(), "Debe ingresar todos los valores", 2000);	
				}
				else {
					try {
						String sCant = incantidad.getValor();
						String sUnidMedida = invalor.getValor();
						String sValTotal = intotal.getValor();
						
						agregarCalculo(sCant, sUnidMedida, sValTotal);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
			}
			}
		});
		
	 f.setRequeridoInicial(true);
	}

	public GridComponent gridComponent() {
		return new GridComponent(this.getActivity(),4);
	}
	
	public LinearLayout linearLayout() {
		return new LinearLayout(this.getActivity());
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		//Adicional	
		Double stCant;
		Double stUnidMedida;
		enaho02Service.deleteCalculos(miembro, "2100", codProd, pregunta);
		
		for(int i = 0;i<lydetalle1.getChildCount(); i++) {
			
			stCant = totalesCantidad.get(i);
			stUnidMedida = totalesValor.get(i) / (double) totalesCantidad.get(i);
			
			enaho02Service.insertarCalculos(miembro, "2100", codProd, pregunta, i+1, stCant, stUnidMedida);
		}
		
		if (calcularCantidadTotal()!=0 && calcularValorTotal()!=0) {
			
			inExterno1.setValor(""+calcularCantidadTotal());
			inExterno3.setValor(""+calcularValorTotal());
			
			Double precioUnitario = calcularValorTotal() / (Double) calcularCantidadTotal();
			String valPrecioUbitario = String.valueOf(precioUnitario);
			inExterno2.setValor(valPrecioUbitario);
		}
		
		return true;
	}
	
	public void limpiaCampos() throws Exception  {
		incantidad.setValor("");
		invalor.setValor("");
	}
	
	@Override
	protected void onCerrar() throws Exception {
		
		super.onCerrar();
	}

	public double calcularCantidadTotal() {

		double sumaCantidad=0;
		
		for(Double a : totalesCantidad) {
			sumaCantidad += a;
		}
		// Adicional
		sumaCantidad = ((int) Math.round(sumaCantidad*100)) / (double) 100;

		lbltotal1.setText(""+sumaCantidad);

		return sumaCantidad;	
	}
	public int calcularValorTotal() {

		int sumavalor=0;
		
		for(Double a : totalesValor) {
			sumavalor += a;
		}
		lbltotal2.setText(""+sumavalor);

		return sumavalor;	
	}
	public void agregarCalculo(String sCant, String sUnidMedida, String sValTotal) throws Exception {

		LabelComponent lcan = new LabelComponent(getActivity()).size(altoComponente, 150);
		LabelComponent lval = new LabelComponent(getActivity()).size(altoComponente, 150);
		LabelComponent ltot = new LabelComponent(getActivity()).size(altoComponente, 150);
		
		ButtonComponent btnEli = new ButtonComponent(getActivity()).size(130, altoComponente);
		lcan.setBackgroundResource(R.drawable.borde_tabla);
		lval.setBackgroundResource(R.drawable.borde_tabla);
		ltot.setBackgroundResource(R.drawable.borde_tabla);
		btnEli.setBackgroundResource(R.drawable.borde_tabla);

		lcan.setGravity(Gravity.CENTER);
		lval.setGravity(Gravity.CENTER);
		ltot.setGravity(Gravity.CENTER);
		
		btnEli.setText("x");

		lcan.setText(sCant);
		lval.setText(sUnidMedida);
		
		int total=0;
		double totalCantidad=0;
		double totalValor=0;
		try {
			totalCantidad = Double.parseDouble(sCant);
			totalValor    = Double.parseDouble(sValTotal);
			total         = Integer.parseInt(sValTotal);
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ltot.setText(""+total);

		totalesCantidad.add(totalCantidad);
		totalesValor.add(totalValor);
		
//		gridResultado = gridComponent();
//		gridResultado.addComponent(lcan);
//		gridResultado.addComponent(lval);
//		gridResultado.addComponent(ltot);
//		gridResultado.addComponent(btnEli);
		
		
		final LinearLayout fila = new LinearLayout(getActivity());
		fila.setOrientation(LinearLayout.HORIZONTAL);
		fila.setWeightSum(100);
		fila.addView(lcan,new LinearLayout.LayoutParams(0,altoComponente,15));
		fila.addView(lval,new LinearLayout.LayoutParams(0,altoComponente,15));
		fila.addView(ltot,new LinearLayout.LayoutParams(0,altoComponente,20));
		fila.addView(btnEli,new LinearLayout.LayoutParams(0,altoComponente,15));

		LinearLayout ll = linearLayout();
		btnEli.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
//				View v2 = (View)v.getParent().getParent().getParent().getParent();
//				int indice=-1;
//				for(int i = 0;i<lydetalle1.getChildCount(); i++) {
//					if(lydetalle1.getChildAt(i)==v2) {
//						indice=i;
//						break;
//					}						
//				}
//				if(indice!=-1) {
//					lydetalle1.removeViewAt(indice);
//					totalesCantidad.remove(indice);
//					totalesValor.remove(indice);
//					calcularCantidadTotal();
//					calcularValorTotal();
//				}
				int indice = -1;

				for (int i = 0; i < lydetalle1.getChildCount(); i++) {
				    LinearLayout ll = (LinearLayout) lydetalle1.getChildAt(i);
				    if (ll.getChildAt(0) == fila) {
				        indice = i;
				        break;
				    }
				}
				
				if (indice != -1) {
				    lydetalle1.removeViewAt(indice);
				    totalesCantidad.remove(indice);
				    totalesValor.remove(indice);
				    calcularCantidadTotal();
				    calcularValorTotal();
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
		lydetalle1.setLayoutParams(params);		
		lydetalle1.addView(ll);

		try {
			limpiaCampos();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		calcularCantidadTotal();
		calcularValorTotal();
	}
}