package gob.inei.enaho.fragment.cobertura;

import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.GridComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.common.MyUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;

import util.android.AndroidUtil;
import util.form.CuestionarioContext;
import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;

public abstract class AbstractCoberturaFragment 
extends FragmentForm {
	
	private GridComponent grid1;
	private LabelComponent lblTitulo;
	
	private SpinnerField sODEI;
	private SpinnerField sMES;
	private SpinnerField sPERIODO;
	private SpinnerField sCONGLOMERADO;	
	
	private SegmentacionService segmentacionService;
	
	@Override
	protected final void buildFields() {
		lblTitulo = new LabelComponent(getActivity(),
				R.style.styleHeaderAzul_degradado).text(R.string.titulo_cobertura)				
				.size(75, MATCH_PARENT).centrar().textSize(24);
		
		sODEI = new SpinnerField(getActivity())
		.size(altoComponente + 15, 250).callback("onComboChangeValue");
	
		sMES = new SpinnerField(getActivity())
			.size(altoComponente + 15, 500).callback("onComboChangeValue");
		sPERIODO = new SpinnerField(getActivity()).size(altoComponente + 15,
				250).callback("onComboChangeValue");
		
		sCONGLOMERADO = new SpinnerField(getActivity())
				.size(altoComponente + 15, 500).callback("onConglomeradoChangeValue");
		
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
		
		MyUtil.llenarOdeis(getActivity(), getSegmentacionService(), sODEI, "");
		sODEI.setSelectionKey(sp.getString(Preferencias.ODEI, null));
		
		MyUtil.llenarMeses(getActivity(), getSegmentacionService(), sMES);
		sMES.setSelectionKey(sp.getString(Preferencias.MES, null));
		
		MyUtil.llenarPeriodo(getActivity(), getSegmentacionService(), sPERIODO);
		sPERIODO.setSelectionKey(sp.getString(Preferencias.PERIODO, null));
		
		construirListado();
		
		try {
			llenarConglomerados(sp.getString(Preferencias.CONGLOMERADO, null));
		} catch (SQLException e) {
			AndroidUtil.mostrarExcepcionEnToast(getActivity(), e);
		}
		
		grid1 = new GridComponent(getActivity(), 2);		
		grid1.addComponent(sODEI);		
		grid1.addComponent(sMES);
		grid1.addComponent(sPERIODO);
		grid1.addComponent(sCONGLOMERADO);
		
	}
	
	protected void construirListado() {
		
	}

	
	private void guardarConfiguracion() {
		SharedPreferences sharedPref = Preferencias.leerPreferencias(this.getActivity());
		SharedPreferences.Editor editor = sharedPref.edit();
		
		editor.putString(Preferencias.CONGLOMERADO,(String)sCONGLOMERADO.getSelectedItemKey());
		editor.putString(Preferencias.ODEI,(String)sODEI.getSelectedItemKey());
		//editor.putString(Preferencias.ANHO,f.findValor("anho"));
		editor.putString(Preferencias.MES,(String)sMES.getSelectedItemKey());
		editor.putString(Preferencias.PERIODO,(String)sPERIODO.getSelectedItemKey());
		
		editor.commit();		
	}
	
	private void llenarConglomerados(final String conglomerado) throws SQLException {
		OdeiEntity odei = (OdeiEntity) sODEI.getValue();
		MesEntity mes = (MesEntity) sMES.getValue();
		PeriodoEntity periodo = (PeriodoEntity) sPERIODO.getValue();
		MyUtil.llenarConglomerado(getActivity(), getSegmentacionService(), sCONGLOMERADO, odei.cododei, mes.codigo, periodo.periodo);
		sCONGLOMERADO.setSelectionKey(conglomerado);		
		//llenarListado();
	    if(conglomerado != null) {
	        new android.os.Handler(android.os.Looper.getMainLooper())
	                .postDelayed(new Runnable() {
	                    @Override
	                    public void run() {
	                        sCONGLOMERADO.setSelectionKey(conglomerado);
	                        llenarListado();
	                    }
	                }, 500);
	    } else {
	        llenarListado();
	    }
	}
	
	public void onConglomeradoChangeValue(FieldComponent component) {
		llenarListado();
	}
	
	public void onComboChangeValue(FieldComponent component) throws SQLException {
		llenarConglomerados(null);		
	}
	
	private void llenarListado() {
		try {
			
			OdeiEntity odei = (OdeiEntity) sODEI.getValue();
			MesEntity mes = (MesEntity) sMES.getValue();
			PeriodoEntity periodo = (PeriodoEntity) sPERIODO.getValue();
			ConglomeradoEntity conglomerado = (ConglomeradoEntity) sCONGLOMERADO.getValue();
			
			llenarListado(odei,mes,periodo,conglomerado);
						
			guardarConfiguracion();
			
		} catch (SQLException e) {
			getCuestionarioContext().manejarExcepcion(e);
		}
	}
	
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
			PeriodoEntity periodo, ConglomeradoEntity conglomerado) throws SQLException {
		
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
		buildFields();
		
		LinearLayout qTitulo = createQuestionSection(lblTitulo);
		LinearLayout q1 = createQuestionSection(grid1.component());
		LinearLayout qCombos = createQuestionSection(q1);
		
		ScrollView contenedor = createForm();
		LinearLayout form = (LinearLayout) contenedor.getChildAt(0);
		
		/* Aca agregamos las preguntas a la pantalla */
		form.addView(qTitulo);
		form.addView(qCombos);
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
