package gob.inei.enaho.fragment.consistencia;

import gob.inei.dnce.components.GridComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.model.domain.reporte.IngresosHogarEntity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.List;

import android.content.SharedPreferences;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;

public class ConsistenciaBalanceIngresosFragment 
extends AbstractConsistenciaFragment {
	
	//GridComponent gfBalance;
	LinearLayout lyBalance;
	LinearLayout qListado;
	
	public LabelComponent lblPro01;
	public LabelComponent lblPro02;
	public LabelComponent lblPro03;
	
	public LabelComponent lblVen01;
	public LabelComponent lblVen02;
	public LabelComponent lblVen03;
	
	public LabelComponent lblCon01;
	public LabelComponent lblCon02;
	public LabelComponent lblCon03;	
	
	public LabelComponent lblCost01;
	public LabelComponent lblCost02;
	public LabelComponent lblCost03;
	
	public LabelComponent lblGast01;
	public LabelComponent lblGast02;
	public LabelComponent lblGast03;		
	
	public LabelComponent lblOtro01;
	public LabelComponent lblOtro02;
	public LabelComponent lblOtro03;	
	
	public LabelComponent lblGan01;
	public LabelComponent lblGan02;
	public LabelComponent lblGan03;
	
	public LabelComponent lblVal01;
	public LabelComponent lblVal02;
	public LabelComponent lblVal03;		
	
	public LabelComponent lblRem01;
	public LabelComponent lblRem02;
	public LabelComponent lblRem03;
	
	public LabelComponent lblTotalGastoMensual;
	public LabelComponent lblTotalGananciaNeta;
	public LabelComponent lblTotalMiembros;
	public LabelComponent lblTotalGastos;
	public LabelComponent lblTotalIngresos;
	public LabelComponent lblTotalSaldo;
	public LabelComponent lblTotalRelSaldo;
	
	private UbigeoService ubigeoService;
	private MarcoService service;
	private MarcoService marcoService = AppContext.getServices().getMarcoService();	
	
	public ConsistenciaBalanceIngresosFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}	

	public void onConglomeradoChangeValue(FieldComponent component) throws SQLException {
		super.onConglomeradoChangeValue(component);
	}
	
	public void onViviendaChangeValue(FieldComponent component) throws SQLException {
		super.onViviendaChangeValue(component);
	}
	
	public void onHogarChangeValue(FieldComponent component) throws SQLException {
		super.onHogarChangeValue(component);
	}
	
	public void onComboChangeValue(FieldComponent component) throws SQLException {
		super.onComboChangeValue(component);
		generarIngresos("000000", "000", "0");
	}
	
	@Override
	protected void buildFields() {
		super.buildFields();
		titulo="Balance de Ingresos del Trabajador Independiente";
		lblTitulo.text(titulo);
		qListado = createQuestionSection(0);		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		LinearLayout qTitulo = createQuestionSection(lblTitulo);		
		LinearLayout combos = createQuestionSection(0,grid1.component());
		contenedor.addView(qTitulo);
		contenedor.addView(combos);
		qListado = createQuestionSection(0);
		contenedor.addView(qListado);
	}
	
	@Override
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
		PeriodoEntity periodo, ConglomeradoEntity conglomerado, ViviendaEntity vivienda, HogarEntity hogar) throws SQLException {		
		generarIngresos(conglomerado.conglome, vivienda.vivienda, hogar.hogar_orden);
	}
	
	@Override
	protected void limpiarListado() throws SQLException {
		if(qListado!=null)
			qListado.removeAllViewsInLayout();
	}
	
	

	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(Configuracion.FUNCIONALIDAD_REPORTES_INGRESOS)
			return super.preCargarDatos(adelantar);
		else {
			getActivityParent().nextFragment(FragmentoEnaho.FIN.ordinal());
			return false;
		}
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		try {
			SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
			sVivienda.setSelectionKey(sp.getString(Preferencias.VIVIENDA, null));
			generarIngresos(sp.getString(Preferencias.CONGLOMERADO, null), sp.getString(Preferencias.VIVIENDA, null), (String)sHogar.getSelectedItemKey());
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	 public void generarIngresos(String conglomerado, String vivienda, String hogar) throws SQLException {
		qListado.removeAllViewsInLayout();
		List<IngresosHogarEntity> lista = marcoService.findIngresosbyHogar(conglomerado, vivienda, hogar);		
		for (IngresosHogarEntity item : lista) {
			//generarGrid(item);
			
			View grid = generarGrid(item);
			grid.setLayoutParams(new LinearLayout.LayoutParams(
				WRAP_CONTENT,
				WRAP_CONTENT
				));
			LinearLayout ll = new LinearLayout(this.getActivity());
			//ll.addView(createLy(LinearLayout.VERTICAL, Gravity.CENTER,new LabelComponent(this.getActivity()).negrita().text("PERSONA: "+item.getCodigo()+" , ACTIVIDAD: "+
			//item.getActividad()+" , p510a: "+item.getP510a()+" , p510b: "+item.getP510b()+" , p517b:"+item.getP517b()+" , p517c:"+item.getP517c()), 
			//gfBalance.component(),new LabelComponent(this.getActivity()).text("p505T: "+item.getP505()+" - p505b: "+item.getP505b()+" - p506T: "+item.getP506()+" - p516T: "+item.getP516())));		
			ll.addView(createLy(LinearLayout.VERTICAL, Gravity.CENTER,
					new LabelComponent(this.getActivity()).negrita().text(
				    "PERSONA:"+item.getCodigo()+" | "+
					"ACTIVIDAD:"+item.getActividad()+" | "+
					"P510A:"+item.getP510a()+" | "+
					"P510B:"+item.getP510b()+" | "+
					"P517B:"+item.getP517b()+" | "+
					"P517C:"+item.getP517c()), 
					grid,new LabelComponent(this.getActivity()).text(
					"* P505T: "+item.getP505()+".\n"+
					"* P505B: "+item.getP505b()+".\n"+
					"* P506T: "+item.getP506()+".\n"+
					"* P516T: "+convertVacios(item.getP516())
					).size(200, MATCH_PARENT)));
			qListado.addView(ll);
		}
	}
	 
	 public String convertVacios(String item) {
		 if(item.equals("") || item ==null) {
			 return "-";
		 }
		 	return ""+item;
	 }
	
	public View generarGrid(IngresosHogarEntity ingreso) {
		GridComponent gfBalance = new GridComponent(getActivity(), 9);			
		gfBalance.addComponent(new LabelComponent(getActivity()).text("PRODUCCION").colorFondo(R.color.light_plono).size(altoComponente+10, 200).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("Sub-Total S/.").colorFondo(R.color.light_plono).size(altoComponente+10, 100).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("Monto    (S/.)").colorFondo(R.color.light_plono).size(altoComponente+10, 100).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("COMERCIO").colorFondo(R.color.light_plono).size(altoComponente+10, 200).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("Sub-Total S/.").colorFondo(R.color.light_plono).size(altoComponente+10, 100).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("Monto    (S/.)").colorFondo(R.color.light_plono).size(altoComponente+10, 100).centrar().negrita());		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("SERVICIOS").colorFondo(R.color.light_plono).size(altoComponente+10, 200).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("Sub-Total S/.").colorFondo(R.color.light_plono).size(altoComponente+10, 100).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("Monto    (S/.)").colorFondo(R.color.light_plono).size(altoComponente+10, 100).centrar().negrita());
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("I. Produc. o Ingreso").size(altoComponente, 200).alinearIzquierda().negrita().colorFondo(R.color.celeste_claro),2);
		lblPro01 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblPro01);		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("I. Produc. o Ingreso").size(altoComponente, 200).alinearIzquierda().negrita().colorFondo(R.color.celeste_claro),2);
		lblPro02 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblPro02);		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("I. Produc. o Ingreso").size(altoComponente, 200).alinearIzquierda().negrita().colorFondo(R.color.celeste_claro),2);		
		lblPro03 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblPro03);		 
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("A. Ventas").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblVen01 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblVen01);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		gfBalance.addComponent(new LabelComponent(getActivity()).text("A. Ventas").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblVen02 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblVen02);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		gfBalance.addComponent(new LabelComponent(getActivity()).text("A. Ingresos Tot.").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblVen03 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblVen03);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("B. AutoConsumo").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblCon01 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblCon01);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		gfBalance.addComponent(new LabelComponent(getActivity()).text("B. AutoConsumo").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblCon02 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblCon02);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		gfBalance.addComponent(new LabelComponent(getActivity()).text("B. AutoSuministros").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblCon03 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblCon03);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("II. Costos").size(altoComponente, 200).alinearIzquierda().negrita().colorFondo(R.color.celeste_claro),2);
		lblCost01 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblCost01);		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("II. Costos").size(altoComponente, 200).alinearIzquierda().negrita().colorFondo(R.color.celeste_claro),2);
		lblCost02 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblCost02);		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("II. Costos").size(altoComponente, 200).alinearIzquierda().negrita().colorFondo(R.color.celeste_claro),2);
		lblCost03 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblCost03);		 
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("C. Gastos Mat.Pr.").size(altoComponente+10, 200).alinearIzquierda().negrita());
		lblGast01 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblGast01);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		gfBalance.addComponent(new LabelComponent(getActivity()).text("C. Compra Mercad.").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblGast02 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblGast02);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		gfBalance.addComponent(new LabelComponent(getActivity()).text("C. Gastos").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblGast03 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblGast03);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("D. Otros Gastos").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblOtro01 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblOtro01);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		gfBalance.addComponent(new LabelComponent(getActivity()).text("D. Otros Gastos").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblOtro02 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblOtro02);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		gfBalance.addComponent(new LabelComponent(getActivity()).text("D. Otros Gastos").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblOtro03 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblOtro03);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("III. Ganancia Neta").size(altoComponente, 200).alinearIzquierda().negrita().colorFondo(R.color.celeste_claro),2);
		lblGan01 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblGan01);		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("III. Ganancia Neta").size(altoComponente, 200).alinearIzquierda().negrita().colorFondo(R.color.celeste_claro),2);
		lblGan02 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblGan02);		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("III. Ganancia Neta").size(altoComponente, 200).alinearIzquierda().negrita().colorFondo(R.color.celeste_claro),2);
		lblGan03 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblGan03);		 
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("E. Valor Agregado").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblVal01 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblVal01);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		gfBalance.addComponent(new LabelComponent(getActivity()).text("E. Valor Agregado").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblVal02 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblVal02);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		gfBalance.addComponent(new LabelComponent(getActivity()).text("E. Valor Agregado").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblVal03 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblVal03);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("F. Remuneraciones").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblRem01 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblRem01);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		gfBalance.addComponent(new LabelComponent(getActivity()).text("F. Remuneraciones").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblRem02 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblRem02);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		gfBalance.addComponent(new LabelComponent(getActivity()).text("F. Remuneraciones").size(altoComponente+10, 200).alinearIzquierda().negrita());		
		lblRem03 = new LabelComponent(getActivity()).text("").size(altoComponente, 100).alinearDerecha();
		gfBalance.addComponent(lblRem03);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 100).centrar().negrita().colorFondo(R.color.grisaceoclaro));
		
		Integer vi = 0, vi1 = 0, vi2 = 0, vii = 0, vii1 = 0, vii2 = 0, viii = 0, viii1 = 0, viii2 = 0;
		Integer si = 0, si1 = 0, si2 = 0, sii = 0, sii1 = 0, sii2 = 0, siii = 0, siii1 = 0, siii2 = 0;
		Integer ci = 0, ci1 = 0, ci2 = 0, cii = 0, cii1 = 0, cii2 = 0, ciii = 0, ciii1 = 0, ciii2 = 0;
		
		if (ingreso.getE13a() == 1) {
			vi = ingreso.getWtot14()+ingreso.getWtot15();
			vi1 = ingreso.getWtot14();
			vi2 = ingreso.getWtot15();
			vii = ingreso.getWtot16()+ingreso.getWtot23();
			vii1 = ingreso.getWtot16();
			vii2 = ingreso.getWtot23();
			viii = vi - vii - ingreso.getWtot09();
			viii1 = vi - vii;
			viii2 = ingreso.getWtot09();
		}
		
		if (ingreso.getE13b() == 2) {
			ci = ingreso.getWtot17()+ingreso.getWtot18();
			ci1 = ingreso.getWtot17();
			ci2 = ingreso.getWtot18();
			cii = ingreso.getWtot19()+ingreso.getWtot23();
			cii1 = ingreso.getWtot19();
			cii2 = ingreso.getWtot23();
			ciii = ci - cii - ingreso.getWtot09();
			ciii1 = ci - cii;
			ciii2 = ingreso.getWtot09();
		}
		
		if (ingreso.getE13c() == 3) {
			si = ingreso.getWtot20()+ingreso.getWtot21();
			si1 = ingreso.getWtot20();
			si2 = ingreso.getWtot21();
			sii = ingreso.getWtot22()+ingreso.getWtot23();
			sii1 = ingreso.getWtot22();
			sii2 = ingreso.getWtot23();
			siii = si - sii - ingreso.getWtot09();
			siii1 = si - sii;
			siii2 = ingreso.getWtot09();
		}
		
		if (vi==0 && ci>=si	&& (ci > 0 && si > 0)) {
			ingreso.setWtot09(0);
			ingreso.setWtot23(0);
			sii = ingreso.getWtot22()+ingreso.getWtot23();
			sii1 = ingreso.getWtot22();
			sii2 = ingreso.getWtot23();
			siii = si - sii - ingreso.getWtot09();
			siii1 = si - sii;
			siii2 = ingreso.getWtot09();
		}
		
		if (vi==0 && ci<si	&& (ci > 0 && si > 0)) {
			ingreso.setWtot09(0);
			ingreso.setWtot23(0);
			cii = ingreso.getWtot19()+ingreso.getWtot23();
			cii1 = ingreso.getWtot19();
			cii2 = ingreso.getWtot23();
			ciii = ci - cii - ingreso.getWtot09();
			ciii1 = ci - cii;
			ciii2 = ingreso.getWtot09();			
		}
		
		if (ci==0 && vi>=si	&& (vi > 0 && si > 0)) {
			ingreso.setWtot09(0);
			ingreso.setWtot23(0);
			sii = ingreso.getWtot22()+ingreso.getWtot23();
			sii1 = ingreso.getWtot22();
			sii2 = ingreso.getWtot23();
			siii = si - sii - ingreso.getWtot09();
			siii1 = si - sii;
			siii2 = ingreso.getWtot09();
		}
		
		if (ci==0 && vi<si	&& (vi > 0 && si > 0)) {
			ingreso.setWtot09(0);
			ingreso.setWtot23(0);
			vii = ingreso.getWtot19()+ingreso.getWtot23();
			vii1 = ingreso.getWtot19();
			vii2 = ingreso.getWtot23();
			viii = vi - vii - ingreso.getWtot09();
			viii1 = vi - vii;
			viii2 = ingreso.getWtot09();			
		}
		
		if (si==0 && vi>=ci	&& (vi > 0 && ci > 0)) {
			ingreso.setWtot09(0);
			ingreso.setWtot23(0);
			cii = ingreso.getWtot22()+ingreso.getWtot23();
			cii1 = ingreso.getWtot22();
			cii2 = ingreso.getWtot23();
			ciii = ci - cii - ingreso.getWtot09();
			ciii1 = ci - cii;
			ciii2 = ingreso.getWtot09();
		}
		
		if (si==0 && vi<ci	&& (vi > 0 && ci > 0)) {
			ingreso.setWtot09(0);
			ingreso.setWtot23(0);
			vii = ingreso.getWtot19()+ingreso.getWtot23();
			vii1 = ingreso.getWtot19();
			vii2 = ingreso.getWtot23();
			viii = vi - vii - ingreso.getWtot09();
			viii1 = vi - vii;
			viii2 = ingreso.getWtot09();			
		}
		
		lblPro01.setText(""+vi);
		lblPro02.setText(""+ci);
		lblPro03.setText(""+si);
		lblVen01.setText(""+vi1);
		lblVen02.setText(""+ci1);
		lblVen03.setText(""+si1);
		lblCon01.setText(""+vi2);
		lblCon02.setText(""+ci2);
		lblCon03.setText(""+si2);
		
		lblCost01.setText(""+vii);
		lblCost02.setText(""+cii);
		lblCost03.setText(""+sii);
		lblGast01.setText(""+vii1);
		lblGast02.setText(""+cii1);
		lblGast03.setText(""+sii1);
		lblOtro01.setText(""+vii2);
		lblOtro02.setText(""+cii2);
		lblOtro03.setText(""+sii2);
		
		lblGan01.setText(""+viii);
		lblGan02.setText(""+ciii);
		lblGan03.setText(""+siii);
		lblVal01.setText(""+viii1);
		lblVal02.setText(""+ciii1);
		lblVal03.setText(""+siii1);
		lblRem01.setText(""+viii2);
		lblRem02.setText(""+ciii2);
		lblRem03.setText(""+siii2);
		
		return gfBalance.component();
		
	}
	
	public MarcoService getService() {
		if (service == null) {
			service = AppContext.getServices().getMarcoService();
		}
		return service;
	}

	public UbigeoService getUbigeoService() {
		if (ubigeoService == null) {
			ubigeoService = AppContext.getServices().getUbigeoService();
		}
		return ubigeoService;
	}
	
	public static double round(double value, int places) {
	    if (places < 0) throw new IllegalArgumentException();
	    BigDecimal bd = new BigDecimal(value);
	    bd = bd.setScale(places, RoundingMode.HALF_UP);
	    return bd.doubleValue();
	}
	
	@Override
	public Integer getPaginaSiguiente() throws Exception {
		return null;
	}
	
	@Override
	public Integer getPaginaAnterior() throws Exception {
		return FragmentoEnaho.BALANCEHOGAR_CARATULA.ordinal();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return true;
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return true;
	}
}
