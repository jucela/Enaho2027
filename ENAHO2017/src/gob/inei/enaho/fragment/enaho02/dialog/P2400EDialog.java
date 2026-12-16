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
import gob.inei.enaho.fragment.enaho02.Cap2400Fragment_001;
import gob.inei.enaho.model.entity.CAMPOENA02_DETALLECALCULO;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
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

public class P2400EDialog
extends DialogFragmentComponentWithoutXML
{
	LinearLayout lyprincipal;
	LinearLayout lydetalle;
	LinearLayout lytotal;
	
	@FieldAnnotation(orderIndex=1)
	public IntegerField ntrab;
	protected IntegerFieldInput inntrab;
	
	@FieldAnnotation(orderIndex=2)
	public IntegerField ndias;
	protected IntegerFieldInput inndias;
	
	@FieldAnnotation(orderIndex=3)
	public IntegerField dias;
	protected IntegerFieldInput inDias;
	
	@FieldAnnotation(orderIndex=4)
	public DecimalField especies;
	public DecimalFieldInput inEspecies;
	
	@FieldAnnotation(orderIndex=5)
	public IntegerField total;
	protected Input1 intotal;
			
	protected Formulario f;
	
	public LabelComponent lbltotal;
	
	public ButtonComponent boton;
	
	GridComponent gridResultado;
	
	public List<Integer> totales;
	
	public List<Integer> totalestrab;
	public List<Integer> totalesDia;
	public List<Integer> totalesPDia;
	public List<Double> totalesPEspecie;
	
	public Input1 inExterno;
	
	protected final Cap2400Fragment_001 fragmento;
	protected Cap200Entity miembro;
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	public P2400EDialog(Cap2400Fragment_001 fragmento,Cap200Entity miembro,Input1 inex) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
		this.miembro=miembro;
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

					if(inntrab.getValor()!=null && !inntrab.isVacio() 
							&& inndias.getValor() != null && !inndias.isVacio()
							&& inDias.getValor() != null && !inDias.isVacio()
							&& inEspecies.getValor() != null && !inEspecies.isVacio()) {								
					
					double total = 0;	
				    int ntrabajadores = Integer.parseInt(inntrab.getValor());				    
				    int numdias = Integer.parseInt(inndias.getValor());
				    int pagodias = Integer.parseInt(inDias.getValor());				    
				    //int pagoespecie = Integer.parseInt(inEspecies.getValor());
				    Double pagoespecie = Double.parseDouble(inEspecies.getValor());//@observacion Revisión V 1 5 7-ENAHO 01-A-ENAHO 02 (26-01-2016)(E,D) 3
				    double total_especies= 0;
				    total_especies = ntrabajadores * numdias*pagoespecie;
				    total = ntrabajadores * numdias*pagodias + total_especies;
				    				    
				    String val = String.valueOf((int)total);
				    intotal.setValor(val);
				   
				    }
					else {
						intotal.setValor("0");
						
					}
			}
		};		
		
	
		
		ndias = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 130);				
		ndias.setHint("# días");
		inndias = new IntegerFieldInput(ndias);
				
		inndias.addRestriccion(new Restriccion1() {			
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
		f.agregar(inndias);
		
		
		ntrab = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 130);
		ntrab.setHint("# trab.");
		inntrab = (IntegerFieldInput) new IntegerFieldInput(ntrab);		
		inntrab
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
		.setOnCambioTextoListener(listener);
		
		dias = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 130);				
		dias.setHint("pago x día");
		inDias = new IntegerFieldInput(dias);
				
		inDias.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int monto = StringUtil.StringtoInt(valor);
				
				if(!valor.isEmpty()) {										
					if(monto<=0) {
						return "Los días deben ser mayores a 0";
					}
				}								
				return null;
			}
		})
		.setOnCambioTextoListener(listener);
		
		especies = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2); //@observacion Revisión V 1 5 7-ENAHO 01-A-ENAHO 02 (26-01-2016)(E,D) 3
		especies.setHint("p. especies");
		inEspecies = new DecimalFieldInput(especies);
		inEspecies
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int monto = StringUtil.StringtoInt(valor);
				
				if(!valor.isEmpty()) {										
					if(monto<=0) {
						return "Los pagos en especies deben ser mayores a 0";
					}
				}								
				return null;
			}
		})
		.setOnCambioTextoListener(listener);
		
		total = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 140);
		intotal = (IntegerFieldInput)new IntegerFieldInput(total);
		intotal.setSoloLectura(true);
		
		boton = new ButtonComponent(getActivity());
		boton.setText("Agregar");
		boton.setSize(180, altoComponente);
		
		boton.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v)  {
				if(inndias.getValor().isEmpty() || inntrab.getValor().isEmpty() || inDias.getValor().isEmpty() || inEspecies.getValor().isEmpty()) {					
				Toast.makeText(getActivity(), "Debe ingresar todos los valores", 2000);	
				}
				else {
					try {
						String strab = inntrab.getValor();
						String sdia = inndias.getValor();
						String spdia = inDias.getValor();
						String spespecie = inEspecies.getValor();
						String sValTotal = intotal.getValor();
						
						agregarCalculo(strab, sdia, spdia, spespecie, sValTotal);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
			}
			}
		});
		
	 f.setRequeridoInicial(true);			
	}	
	
public void agregarCalculo(String strab, String sdia, String spdia, String spespecie, String sValTotal) throws Exception {
		
		LabelComponent lcan = new LabelComponent(getActivity()).size(altoComponente, 130);
		LabelComponent lval = new LabelComponent(getActivity()).size(altoComponente, 130);
		LabelComponent lpag = new LabelComponent(getActivity()).size(altoComponente, 130);
		LabelComponent lesp = new LabelComponent(getActivity()).size(altoComponente, 130);
		LabelComponent ltot = new LabelComponent(getActivity()).size(altoComponente, 160);
		
		ButtonComponent btnEli = new ButtonComponent(getActivity()).size(60, altoComponente);
		lcan.setBackgroundResource(R.drawable.borde_tabla);
		lval.setBackgroundResource(R.drawable.borde_tabla);
		lpag.setBackgroundResource(R.drawable.borde_tabla);
		lesp.setBackgroundResource(R.drawable.borde_tabla);
		ltot.setBackgroundResource(R.drawable.borde_tabla);
		btnEli.setBackgroundResource(R.drawable.borde_tabla);

		lcan.setGravity(Gravity.CENTER);
		lval.setGravity(Gravity.CENTER);
		lpag.setGravity(Gravity.CENTER);
		lesp.setGravity(Gravity.CENTER);
		ltot.setGravity(Gravity.CENTER);
		btnEli.setText("x");

		lcan.setText(strab); //inntrab.getValor()
		lval.setText(sdia); //inndias.getValor()
		lpag.setText(spdia); //inDias.getValor()
		lesp.setText(spespecie); //inEspecies.getValor()
		
		
		int total=0,itrab=0,idia=0,ipagodia=0;
		Double dpagoespecie= 0.0;
		try {
			total = Integer.parseInt(sValTotal);//intotal.getValor());
			itrab = Integer.parseInt(strab);
			idia = Integer.parseInt(sdia);
			ipagodia = Integer.parseInt(spdia);
			dpagoespecie = Double.parseDouble(spespecie);
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		ltot.setText(""+total);
		totales.add(total);
		
		totalestrab.add(itrab);
		totalesDia.add(idia);
		totalesPDia.add(ipagodia);
		totalesPEspecie.add(dpagoespecie);
						
//		gridResultado = gridComponent();
//		gridResultado.addComponent(lcan);
//		gridResultado.addComponent(lval);
//		gridResultado.addComponent(lpag);
//		gridResultado.addComponent(lesp);
//		gridResultado.addComponent(ltot);
//		gridResultado.addComponent(btnEli);
		final LinearLayout fila = new LinearLayout(getActivity());
		fila.setOrientation(LinearLayout.HORIZONTAL);
		fila.setWeightSum(100);
		fila.addView(lcan,new LinearLayout.LayoutParams(0,altoComponente,15));
		fila.addView(lval,new LinearLayout.LayoutParams(0,altoComponente,15));
		fila.addView(lpag,new LinearLayout.LayoutParams(0,altoComponente,15));
		fila.addView(lesp,new LinearLayout.LayoutParams(0,altoComponente,15));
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
//				
//				if(indice!=-1) {
//					lydetalle.removeViewAt(indice);
//					totales.remove(indice);
//					
//					totalestrab.remove(indice);
//					totalesDia.remove(indice);
//					totalesPDia.remove(indice);
//					totalesPEspecie.remove(indice);
//					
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
					totalestrab.remove(indice);
					totalesDia.remove(indice);
					totalesPDia.remove(indice);
					totalesPEspecie.remove(indice);					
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
	}

	@Override
	protected void cargarDatosOrThrow() throws Exception {
		totales = new ArrayList<Integer>();
		totalestrab = new ArrayList<Integer>();
		totalesDia = new ArrayList<Integer>();
		totalesPDia = new ArrayList<Integer>();
		totalesPEspecie = new ArrayList<Double>();
		
		List<CAMPOENA02_DETALLECALCULO> lista = enaho02Service.findDetalleCalculo(miembro, "2400", "1", 9);
		

		Integer itrab, iDia, ipagoDia, valorTotalCalculo;
		Double dPagoEspecie;
		String sTrab, sDia, sPagoDia, sPagoEspecie, sTotal;
		
		for (CAMPOENA02_DETALLECALCULO detalleCalculo : lista) {
			
			sTrab        = detalleCalculo.getTrabajador()==null?"":detalleCalculo.getTrabajador().toString();
			sDia         = detalleCalculo.getDia()==null?"":detalleCalculo.getDia().toString();
			sPagoDia     = detalleCalculo.getPagoxdia()==null?"":detalleCalculo.getPagoxdia().toString();
			sPagoEspecie = detalleCalculo.getPespecie()==null?"":detalleCalculo.getPespecie().toString();
			
			
			itrab    = sTrab.equals("")?Integer.parseInt("0"):Integer.parseInt(sTrab);
			iDia     = sDia.equals("")?Integer.parseInt("0"):Integer.parseInt(sDia);
			ipagoDia = sPagoDia.equals("")?Integer.parseInt("0"):Integer.parseInt(sPagoDia);
			dPagoEspecie = sPagoEspecie.equals("")?Double.parseDouble("0.0"):Double.parseDouble(sPagoEspecie);
			
			if (itrab>=0 && iDia>=0 && ipagoDia>=0 && dPagoEspecie>=0 ) {
				valorTotalCalculo = (int) ( Math.round(itrab*iDia*(ipagoDia+dPagoEspecie)));
				agregarCalculo(sTrab, sDia, sPagoDia, sPagoEspecie, valorTotalCalculo.toString());
			}
		}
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
		
		contenedor.addView(createQuestionSection(0, createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, ntrab,ndias,dias, especies,total,boton),lydetalle,lytotal));
	}

	public GridComponent gridComponent() {
		return new GridComponent(this.getActivity(),6);
	}
	
	public LinearLayout linearLayout() {
		return new LinearLayout(this.getActivity());
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		
		Integer strab,sdia,spdia;
		Double dpespecie;
		enaho02Service.deleteCalculos(miembro, "2400", "1", 9);
		
		for(int i = 0;i<lydetalle.getChildCount(); i++) {
			
			strab = totalestrab.get(i);
			sdia  = totalesDia.get(i);
			spdia = totalesPDia.get(i);
			dpespecie = totalesPEspecie.get(i);
			
			enaho02Service.insertarCalculos(miembro, "2400", "1", 9, i+1, strab, sdia, spdia, dpespecie);
		}
		if (calcularTotal()!=0) {
			inExterno.setValor(""+calcularTotal());
		}
		return true;
	}
	
	public void limpiaCampos() throws Exception  {
		inndias.setValor("");
		inntrab.setValor("");
		inDias.setValor("");
		inEspecies.setValor("");
		intotal.setValor("0");
	}
	
	@Override
	protected void onCerrar() throws Exception {		
	}
	
	public int calcularTotal() {
		int suma=0;
		
		for(Integer a : totales) {
			suma += a;
		}
		lbltotal.setText(""+suma);
		return suma;
	}	
}