package gob.inei.enaho.fragment.verificar;

import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.GridComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;

import util.form.CuestionarioContext;
import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;

public abstract class AbstractVerificacionFragment 
extends FragmentForm {
	
	private GridComponent grid1;
	private LabelComponent lblTitulo;
	
	private SpinnerField sODEI;
	private SpinnerField sMES;
	private SpinnerField sPERIODO;
	private SpinnerField sCONGLOMERADO;	
	
	private SegmentacionService segmentacionService;
	
	@Override
	protected final void buildFields() throws SQLException {
		lblTitulo = new LabelComponent(getActivity(),
				R.style.styleHeaderAzul_degradado).text(R.string.titulo_planruta)
				.size(75, MATCH_PARENT).centrar().textSize(24);
		construirListado();
		try {
			llenarListado();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	protected void construirListado() {		
	}	
	
	protected void llenarListado() throws SQLException {
		
	}

	public SegmentacionService getSegmentacionService() {
		if (segmentacionService == null) {
			//segmentacionService = SegmentacionService.getInstance(getActivity());
			segmentacionService = AppContext.getServices().getSegmentacionService();
		}
		return segmentacionService;
	}
	
	@Override
	protected final View createUI() {
		try {
			buildFields();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		LinearLayout qTitulo = createQuestionSection(lblTitulo);
		//LinearLayout q1 = createQuestionSection(grid1.component());
		//LinearLayout qCombos = createQuestionSection(q1);
		
		ScrollView contenedor = createForm();
		LinearLayout form = (LinearLayout) contenedor.getChildAt(0);
		
		/* Aca agregamos las preguntas a la pantalla */
		form.addView(qTitulo);
		//form.addView(qCombos);
		createUI(form);
		
		// /*Aca agregamos las preguntas a la pantalla*/
		return contenedor;
	}
	
	protected abstract void createUI(LinearLayout form);
	
	public CuestionarioContext getCuestionarioContext() {
		FragmentActivity a = this.getActivity();
		if(a instanceof CuestionarioContext) {
			return (CuestionarioContext) a;
		}
		return null;
	}
	
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
	}
	
	@Override
	public void onAttach(Activity activity) {
		this.parent = (MasterActivity)activity;
		super.onAttach(activity);
	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
		rootView = createUI();
		boolean existenComponentes = getClass().getDeclaredFields().length>0;
		if(existenComponentes) {
			initObjectsWithoutXML(this, rootView);
			enlazarCajas();
			listening();
		}
		return rootView;
	}
	
	@Override
	public boolean grabar() {
		return true;
	}

	public SpinnerField getSpnODEI() {
		return sODEI;
	}

	public void setSpnODEI(SpinnerField spnODEI) {
		this.sODEI = spnODEI;
	}

	public SpinnerField getSpnMES() {
		return sMES;
	}

	public void setSpnMES(SpinnerField spnMES) {
		this.sMES = spnMES;
	}

	public SpinnerField getSpnPERIODO() {
		return sPERIODO;
	}

	public void setSpnPERIODO(SpinnerField spnPERIODO) {
		this.sPERIODO = spnPERIODO;
	}

	public SpinnerField getSpnCONGLOMERADO() {
		return sCONGLOMERADO;
	}

	public void setSpnCONGLOMERADO(SpinnerField spnCONGLOMERADO) {
		this.sCONGLOMERADO = spnCONGLOMERADO;
	}

	public LabelComponent getLblTitulo() {
		return lblTitulo;
	}
	
	
}
