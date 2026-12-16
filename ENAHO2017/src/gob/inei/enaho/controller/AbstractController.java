package gob.inei.enaho.controller;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.ScrollView;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.enaho.common.MyUtil;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.widgets.QuestionSection;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;

//CAP 200
public abstract class AbstractController<D> {
	
	private final FragmentForm fragmento;
	private final CuestionarioContext cuestionarioContext;	
	private final TableComponentEnaho1 tabla;	
	LinearLayout lytabla;
	
	public AbstractController(FragmentForm fragmento, 
			CuestionarioContext cuestionarioContext) {
		this.fragmento = fragmento;
		this.cuestionarioContext = cuestionarioContext;		
		this.tabla = inicializar();
	}
	
	protected final TableComponentEnaho1 inicializar() {
		try {
			return crearTabla();
		}
		catch(Exception ex) {
			cuestionarioContext.manejarExcepcion(ex);
		}
		return null;
	}
	
	protected abstract TableComponentEnaho1 crearTabla() throws Exception;
	protected abstract void verNuevo();
	protected abstract String getNombre(D bean);
	protected abstract void eliminar(D bean) throws Exception;
	protected abstract void insertar(D bean) throws Exception;

	public final LinearLayout crearVista(int etiquetaID) {				
		ButtonComponent btnNuevo = new ButtonComponent(fragmento.getActivity(),
				gob.inei.dnce.R.style.btnStyleButtonGreen).text(
				R.string.nuevo).size(200, 60);				
				
		btnNuevo.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				try {
					//CuestionarioEnahoFragmentActivity a = ((CuestionarioEnahoFragmentActivity)fragmento.getActivity());
					//Hogar hogar = a.getHogar();
					
					verNuevo();
				}
				catch(Exception e) {
					cuestionarioContext.manejarExcepcion(e);
				}
			}
		});
				
		
		QuestionSection lyBotones = 
				new QuestionSection(fragmento.getActivity(),0, Gravity.CENTER, LinearLayout.HORIZONTAL,
				btnNuevo);
		
		adicionarBotones(lyBotones);
		
		Point size = MyUtil.getDimensionPantallaMayorMenor(fragmento.getActivity());
		
		int a = (int)(size.y*0.67);
		LayoutParams paramslandscape = new LayoutParams(LayoutParams.MATCH_PARENT,a);//horizontal lenovo
		int b = (int)(size.x*0.68);
		LayoutParams paramsportrait = new LayoutParams(LayoutParams.MATCH_PARENT,b);//vertical lenovo
		//Samsung a=500 b=900
		//Lenovo a=700 b=1300		
		
		lytabla = new LinearLayout(fragmento.getActivity());
	
		ScrollView scroll = new ScrollView(fragmento.getActivity());
		
		
		((CuestionarioFragmentActivity) fragmento.getActivity()).setLyexterno(scroll);
		((CuestionarioFragmentActivity) fragmento.getActivity()).setLyparamsLandscape(paramslandscape);
		((CuestionarioFragmentActivity) fragmento.getActivity()).setLyparamsPortrait(paramsportrait);
		
		//Configuration configuration = resources.getConfiguration(); 
		Configuration config = ((CuestionarioFragmentActivity) fragmento.getActivity()).getResources().getConfiguration();
		if(config.orientation == Configuration.ORIENTATION_LANDSCAPE)
			scroll.setLayoutParams(paramslandscape);
		else	
			scroll.setLayoutParams(paramsportrait);
		lytabla.addView(tabla.getTableView());
		
		scroll.addView(lytabla);
		
		return new QuestionSection(getContext(),etiquetaID,scroll,lyBotones);
	}
	
	
	
	

	protected void adicionarBotones(QuestionSection lyBotones) {
		
	}

	public TableComponentEnaho1 getTabla() {
		return tabla;
	}

	public FragmentForm getFragmento() {
		return fragmento;
	}
	
	public Context getContext() {
		return fragmento.getActivity();
	}
	
	public final void verEliminar(final D bean) {
		AceptarCancelarDialogEnaho diag = new AceptarCancelarDialogEnaho(fragmento.getActivity(),cuestionarioContext);
		diag.setTitle("¿Esta seguro que desea eliminar: "+getNombre(bean)+"?");
		diag.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {

			@Override
			public void onCerrar() throws Exception {
				
			}
			
			@Override
			public void onCancelar() throws Exception {
				
			}
			
			@Override
			public boolean onAceptar() throws Exception {				
				eliminar(bean);
				return true;
			}
		});
		diag.show();
	}
	
	public final void verInsertar(final D bean, Integer orden) {
		AceptarCancelarDialogEnaho diag = new AceptarCancelarDialogEnaho(fragmento.getActivity(),cuestionarioContext);
		diag.setTitle("¿Esta seguro que desea Insertar la fila N° "+orden+" ?");
		diag.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
			
			@Override
			public void onCerrar() throws Exception {
				
			}
			
			@Override
			public void onCancelar() throws Exception {
				
			}
			
			@Override
			public boolean onAceptar() throws Exception {				
				insertar(bean);
				return true;
			}
		});
		diag.show();
	}
	
	public CuestionarioContext getCuestionarioContext() {
		return cuestionarioContext;
	}

	public LinearLayout getLytabla() {
		return lytabla;
	}

	public void setLytabla(LinearLayout lytabla) {
		this.lytabla = lytabla;
	}
	
	
	
	
}
