package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.GridComponent;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho2027.R;

import java.util.List;

import util.StringUtil;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.Toast;

public abstract class AbstractCap2200P1SumaDialog <T extends DialogFragmentComponentWithoutXML>
extends DialogFragmentComponentWithoutXML
{
	LinearLayout lyprincipal;
	LinearLayout lydetalle;
	LinearLayout lytotal;

	@FieldAnnotation(orderIndex=1)
	public IntegerField cantidad;
	protected IntegerFieldInput incantidad;

	protected Formulario f;
	public LabelComponent lbltotal;
	public ButtonComponent boton;

	GridComponent gridResultado;
	
	public List<Integer> totales;
	public Input1 inExterno;
	protected final T fragmento;
	
	public AbstractCap2200P1SumaDialog(T fragmento,Input1 inex) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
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

		cantidad = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 150);				
		cantidad.setHint("Cantidad #");
		incantidad = new IntegerFieldInput(cantidad);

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
		});
		f.agregar(incantidad);

		boton = new ButtonComponent(getActivity());
		boton.setText("Agregar");
		boton.setSize(180, altoComponente);
		boton.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v)  {
				if(incantidad.getValor().isEmpty()) {			
					Toast.makeText(getActivity(), "Debe ingresar todos los valores", 2000);
				}
				else {
				// TODO Auto-generated method stub
				LabelComponent lcan = new LabelComponent(getActivity()).size(altoComponente, 150);
				LabelComponent ltot = new LabelComponent(getActivity()).size(altoComponente, 150);
				
				ButtonComponent btnEli = new ButtonComponent(getActivity()).size(130, altoComponente);
				
				btnEli.setText("x");
				lcan.setText(incantidad.getValor());

				int total=0;
				try {
					total = Integer.parseInt(incantidad.getValor());  //intotal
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
		inExterno.setValor(""+calcularTotal());
		return true;
	}
	
	public void limpiaCampos() throws Exception  {
		incantidad.setValor("");
	}
	
	@Override
	protected void onCerrar() throws Exception {
		
		super.onCerrar();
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