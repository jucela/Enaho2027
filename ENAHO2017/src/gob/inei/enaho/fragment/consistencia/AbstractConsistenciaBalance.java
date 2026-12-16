package gob.inei.enaho.fragment.consistencia;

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
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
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

public abstract class AbstractConsistenciaBalance 
extends FragmentForm {
	
	protected GridComponent grid1;
	private LabelComponent lblTitulo;
	public String titulo;
	
	private SpinnerField sODEI;
	private SpinnerField sMES;
	private SpinnerField sPERIODO;
	private SpinnerField sCONGLOMERADO;
	public SpinnerField sVivienda;
	public SpinnerField sHogar;
	
	private SegmentacionService segmentacionService;
	
	@Override
	protected final void buildFields() {
		lblTitulo = new LabelComponent(getActivity(),
				R.style.styleHeaderAzul_degradado).text(titulo)
				.size(75, MATCH_PARENT).centrar().textSize(24);
		
		sODEI = new SpinnerField(getActivity())
		.size(altoComponente + 15, 350).callback("onComboChangeValue");
	
		sMES = new SpinnerField(getActivity())
			.size(altoComponente + 15, 200).callback("onComboChangeValue");
		sPERIODO = new SpinnerField(getActivity()).size(altoComponente + 15,
				200).callback("onComboChangeValue");
		
		sCONGLOMERADO = new SpinnerField(getActivity())
				.size(altoComponente + 15, 350).callback("onConglomeradoChangeValue");
		
		sVivienda = new SpinnerField(getActivity())
		.size(altoComponente + 15, 200).callback("onViviendaChangeValue");		
		
		sHogar = new SpinnerField(getActivity())
		.size(altoComponente + 15, 200).callback("onHogarChangeValue");
		
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
		
		MyUtil.llenarOdeis(getActivity(), getSegmentacionService(), sODEI, "");
		sODEI.setSelectionKey(sp.getString(Preferencias.ODEI, null));
		
		MyUtil.llenarMeses(getActivity(), getSegmentacionService(), sMES);
		sMES.setSelectionKey(sp.getString(Preferencias.MES, null));
		
		MyUtil.llenarPeriodo(getActivity(), getSegmentacionService(), sPERIODO);
		sPERIODO.setSelectionKey(sp.getString(Preferencias.PERIODO, null));
		String vivienda = sp.getString(Preferencias.VIVIENDA, null);
		String conglomerado = sp.getString(Preferencias.CONGLOMERADO, null);
		construirListado();
		
		try {
			llenarConglomerados(sp.getString(Preferencias.CONGLOMERADO, null));
			llenarViviendas(conglomerado, vivienda);
			llenarHogares(conglomerado, vivienda);
		} catch (SQLException e) {
			AndroidUtil.mostrarExcepcionEnToast(getActivity(), e);
		}
		
		grid1 = new GridComponent(getActivity(), 3);	
		grid1.addComponent(sODEI);		
		grid1.addComponent(sMES);
		grid1.addComponent(sPERIODO);
		grid1.addComponent(sCONGLOMERADO);
		grid1.addComponent(sVivienda);
		grid1.addComponent(sHogar);
		
	}
	
	protected void construirListado() {
		
	}

	
	private void guardarConfiguracion() {
		SharedPreferences sharedPref = Preferencias.leerPreferencias(this.getActivity());
		SharedPreferences.Editor editor = sharedPref.edit();
		
		editor.putString(Preferencias.CONGLOMERADO,(String)sCONGLOMERADO.getSelectedItemKey());
		editor.putString(Preferencias.ODEI,(String)sODEI.getSelectedItemKey());
		editor.putString(Preferencias.MES,(String)sMES.getSelectedItemKey());
		editor.putString(Preferencias.PERIODO,(String)sPERIODO.getSelectedItemKey());
		String tempVivienda = (String)sVivienda.getSelectedItemKey();
		if (tempVivienda == null) tempVivienda = "";
			editor.putString(Preferencias.VIVIENDA,tempVivienda);
		editor.commit();		
	}
	
	private void llenarConglomerados(String conglomerado) throws SQLException {
		OdeiEntity odei = (OdeiEntity) sODEI.getValue();
		MesEntity mes = (MesEntity) sMES.getValue();
		PeriodoEntity periodo = (PeriodoEntity) sPERIODO.getValue();
		MyUtil.llenarConglomerado(getActivity(), getSegmentacionService(), sCONGLOMERADO, odei.cododei, mes.codigo, periodo.periodo);
		sCONGLOMERADO.setSelectionKey(conglomerado);		
		//llenarListado();	
	}
	
	private void llenarViviendas(String conglomerado, String vivienda) throws SQLException {		
		MyUtil.llenarViviendas(getActivity(), getSegmentacionService(), sVivienda, conglomerado);
		sVivienda.setSelectionKey(vivienda);
		//llenarListado();	
	}
	
	private void llenarHogares(String conglomerado, String vivienda) throws SQLException {		
		MyUtil.llenarHogares(getActivity(), getSegmentacionService(), sHogar, conglomerado, vivienda);
		if (vivienda == null) sHogar.setSelectionKey(null);
		llenarListado();
	}
	
	public void onConglomeradoChangeValue(FieldComponent component) throws SQLException {
		String tempConglome = (String)sCONGLOMERADO.getSelectedItemKey(); 
		String tempVivienda = (String)sVivienda.getSelectedItemKey();
		llenarViviendas(tempConglome, tempVivienda);			
		llenarHogares(tempConglome, tempVivienda);	
		llenarListado();
	}
	
	public void onViviendaChangeValue(FieldComponent component) throws SQLException {
		llenarHogares((String)sCONGLOMERADO.getSelectedItemKey(), (String)sVivienda.getSelectedItemKey());
		llenarListado();
	}
	
	public void onHogarChangeValue(FieldComponent component) throws SQLException {		
		llenarListado();
	}
	
	
	public void onComboChangeValue(FieldComponent component) throws SQLException {
		llenarConglomerados(null);
		llenarViviendas(null, null);
		llenarHogares(null, null);				
	}

	
	private void llenarListado() {
		try {
			
			OdeiEntity odei = (OdeiEntity) sODEI.getValue();
			MesEntity mes = (MesEntity) sMES.getValue();
			PeriodoEntity periodo = (PeriodoEntity) sPERIODO.getValue();
			ConglomeradoEntity conglomerado = (ConglomeradoEntity) sCONGLOMERADO.getValue();
			ViviendaEntity vivienda = (ViviendaEntity) sVivienda.getValue();
			HogarEntity hogar = (HogarEntity) sHogar.getValue();			
			if (vivienda == null || hogar == null) limpiarListado();
				else llenarListado(odei,mes,periodo,conglomerado, vivienda, hogar);
						
			guardarConfiguracion();
			
		} catch (SQLException e) {
			getCuestionarioContext().manejarExcepcion(e);
		}
	}
	
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
			PeriodoEntity periodo, ConglomeradoEntity conglomerado, ViviendaEntity vivienda, HogarEntity hogar) throws SQLException {
		
	}	
	
	protected void limpiarListado() throws SQLException {		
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
	
	public SpinnerField getSpnVIVIENDA() {
		return sVivienda;
	}

	public void setSpnVIVIENDA(SpinnerField spnVIVIENDA) {
		this.sVivienda = spnVIVIENDA;
	}
	
	public SpinnerField getSpnHOGAR() {
		return sHogar;
	}

	public void setSpnHOGAR(SpinnerField spnHOGAR) {
		this.sHogar = spnHOGAR;
	}

	public LabelComponent getLblTitulo() {
		return lblTitulo;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	
}
