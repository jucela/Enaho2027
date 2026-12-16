package gob.inei.enaho.fragment.enaho04.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.GridComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho2027.R;

import java.util.ArrayList;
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

public class P50_001BDialog extends DialogFragmentComponentWithoutXML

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
	public DecimalField total;
	protected DecimalFieldInput intotal;
			
	protected Formulario f;
	
	public LabelComponent lbltotal;
	
	public ButtonComponent boton;
	
	GridComponent gridResultado;
	
	public List<Double> totales;
	
	public Input1 inExterno;
	
	//private final HogarService hogarService = AppContext.getServices().getHogarService();
		
	//protected final AbstractP20Aialog fragmento;

	
	public P50_001BDialog(Input1 inex) {
		this.inExterno = inex;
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

					if(invalor.getValor()!=null && !invalor.isVacio() && !invalor.getValor().equals(".") && incantidad.getValor() != null && !incantidad.isVacio() && !incantidad.getValor().equals(".")) {								
					
					double total = 0;	
				    double monto = Double.parseDouble(invalor.getValor());				    
				    double cant = Double.parseDouble(incantidad.getValor());
				    				  
				    total = monto * cant; 				   
				    				    
				    String val = String.valueOf((double)total);
				    intotal.setValor(val);
				   
				    //inE14GG.requestFocus();
				    }
					else {
						intotal.setValor("0");						
					}
			}
		};		
		
	
		
		cantidad = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 150).decimales(2);				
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
		
		
		valor = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 150).decimales(2);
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
		
	
		
		total = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 150).decimales(2);
		intotal = (DecimalFieldInput)new DecimalFieldInput(total);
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
				// TODO Auto-generated method stub
				LabelComponent lcan = new LabelComponent(getActivity()).size(altoComponente, 150);
				LabelComponent lval = new LabelComponent(getActivity()).size(altoComponente, 150);
				LabelComponent ltot = new LabelComponent(getActivity()).size(altoComponente, 150);
				
				ButtonComponent btnEli = new ButtonComponent(getActivity()).size(130, altoComponente);
				btnEli.setText("x");
				
				
				lcan.setText(incantidad.getValor());
				lval.setText(invalor.getValor());
				
				double total=0;
				try {
					total = Double.parseDouble(intotal.getValor());
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				ltot.setText(""+total);
				totales.add(total);
								
				gridResultado = gridComponent();
				gridResultado.addComponent(lval);
				gridResultado.addComponent(lcan);				
				gridResultado.addComponent(ltot);
				gridResultado.addComponent(btnEli);
				
				LinearLayout ll = linearLayout();
				
				btnEli.setOnClickListener(new OnClickListener() {
					
					@Override
					public void onClick(View v) {
						View v2 = (View)v.getParent().getParent().getParent().getParent();
						int indice=-1;
						for(int i = 0;i<lydetalle.getChildCount(); i++) {							
							if(lydetalle.getChildAt(i)==v2) {
								indice=i;
								break;
							}						
						}
						
						if(indice!=-1) {
							lydetalle.removeViewAt(indice);
							totales.remove(indice);
							calcularTotal();
						}
					}
				});
				
				ll.setOrientation(LinearLayout.VERTICAL);
				
				ll.setBackgroundColor(getResources().getColor(R.color.WhiteSmoke));
				ll.addView(createLy(LinearLayout.VERTICAL, Gravity.CENTER,gridResultado.component()));				
						
				lydetalle.addView(ll);
				
				try {
					limpiaCampos();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				calcularTotal();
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
			//((Cap20Fragment_001)getParent()).limpiarGrupoProgramas();
		
		int calculo = calcularTotal();		
		/*AbstractP20Aialog ad = (AbstractP20Aialog)fragmento;
		AbstractCap20FragmentA a20 =  (AbstractCap20FragmentA)ad.fragmento;*/
		P50_001Dialog d = (P50_001Dialog) getParent();
		
		String stotal = intotal.getValor();
		if(totales.size()==0 && (stotal.isEmpty())) {
			
			d.fragmCap50.getCuestionarioContext().mostrarMensaje("Debe de ingresar los valores requeridos");
			return false;
		}
		else if(totales.size()==0 && !stotal.isEmpty() && Double.parseDouble(stotal)==0.0) {
			
			d.fragmCap50.getCuestionarioContext().mostrarMensaje("El valor calculado no puede ser 0");
			return false;
		}
		else if(totales.size()>0 && calculo==0) {
			
			d.fragmCap50.getCuestionarioContext().mostrarMensaje("El valor calculado no puede ser 0");
			return false;
		}
		else if(totales.size()==0 && !intotal.getValor().isEmpty()) {
			int total = (int)Math.round(Double.parseDouble(intotal.getValor()));
			inExterno.setValor(""+total);
			return true;
		} 
			
		inExterno.setValor(""+calculo);
		return true;
	}
	
	public void limpiaCampos() throws Exception  {
		incantidad.setValor("");
		invalor.setValor("");
		intotal.setValor("0");
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((P50_001Dialog)getParent()).estadoVentana();
		//((AbstractP20Aialog)getParent()).cargarValor(""+calcularTotal());
		super.onCerrar();
	}
	
	public int calcularTotal() {
		double suma=0;
		
		for(Double a : totales) {
			suma += a;
		}
		lbltotal.setText(""+ (int)Math.round(suma));
		return (int)Math.round(suma);
	}
	
    @Override
	protected void cargarDatosOrThrow() throws Exception {		
		totales = new ArrayList<Double>();
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		lydetalle = new LinearLayout(getActivity());
		lydetalle.setOrientation(LinearLayout.VERTICAL);
		lydetalle.setGravity(Gravity.CENTER);
		
		lytotal = new LinearLayout(getActivity());
		lytotal.setOrientation(LinearLayout.VERTICAL);
		lytotal.setGravity(Gravity.CENTER);
		
		lbltotal = new LabelComponent(getActivity()).size(altoComponente, 150).centrar();
		LabelComponent ldesctotal = new LabelComponent(getActivity()).size(altoComponente, 200).alinearDerecha();
		ldesctotal.setText("Total :");
		lytotal.setBackgroundColor(getResources().getColor(R.color.WhiteSmoke));
		lytotal.addView(createLy(LinearLayout.HORIZONTAL, Gravity.CENTER,ldesctotal,lbltotal));		
		
		contenedor.addView(createQuestionSection(0, createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, cantidad, valor,total,boton),lydetalle,lytotal));
		//contenedor.addView(createQuestionSection(0, ));		
		//contenedor.addView(createQuestionSection(0, gridResultado.component()));		
		//lyprincipal = contenedor;
	}
	
	
}
