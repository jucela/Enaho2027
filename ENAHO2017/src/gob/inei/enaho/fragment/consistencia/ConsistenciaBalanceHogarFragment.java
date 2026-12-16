package gob.inei.enaho.fragment.consistencia;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.List;

import android.content.SharedPreferences;
import android.support.v4.app.FragmentManager;
import android.view.Gravity;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DialogFragmentComponent;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.GridComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.ObservacionesDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.domain.ubicacion.Vivienda;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.Enaho01ObservacionesEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho2027.R;

public class ConsistenciaBalanceHogarFragment 
extends AbstractConsistenciaBalance {
	
	GridComponent gfBalance;
	GridComponent gfBalance2;
	LinearLayout lyBalance;
	LinearLayout qListado;
	public String titulo;
	private LabelComponent lblTitulo;
	
	public LabelComponent lblIng01;
	public LabelComponent lblIng02;
	public LabelComponent lblIng03;
	public LabelComponent lblIng04;
	public LabelComponent lblIng05;
	public LabelComponent lblIng06;
	public LabelComponent lblIng07;
	public LabelComponent lblIng08;
	public LabelComponent lblIng09;
	public LabelComponent lblIng10;
	
	public LabelComponent lblGas01;
	public LabelComponent lblGas02;
	public LabelComponent lblGas03;
	public LabelComponent lblGas04;
	public LabelComponent lblGas05;
	public LabelComponent lblGas06;
	public LabelComponent lblGas07;
	public LabelComponent lblGas08;
	public LabelComponent lblGas09;
	public LabelComponent lblGas10;
	public LabelComponent lblGas11;
	
	public LabelComponent lblRelIng01;
	public LabelComponent lblRelIng06;
	public LabelComponent lblRelIng07;
	public LabelComponent lblRelIng08;
	public LabelComponent lblRelIng09;
	
	public LabelComponent lblRelGas01;	
	public LabelComponent lblRelGas05;
	public LabelComponent lblRelGas06;
	public LabelComponent lblRelGas07;
	public LabelComponent lblRelGas08;
	public LabelComponent lblRelGas09;
	public LabelComponent lblRelGas10;
	public LabelComponent lblRelGas11;
	
	public LabelComponent lblTotalGastoMensual;
	public LabelComponent lblTotalGananciaNeta;
	public LabelComponent lblTotalMiembros;
	public LabelComponent lblTotalGastos;
	public LabelComponent lblTotalIngresos;
	public LabelComponent lblTotalSaldo;
	public LabelComponent lblTotalRelSaldo;
	public LabelComponent lblResultadoEntrevista;
	
	private UbigeoService ubigeoService;
	private MarcoService service;
	private MarcoService marcoService = AppContext.getServices().getMarcoService();	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	@FieldAnnotation(orderIndex = 1)
	public SpinnerField spnODEI;
	@FieldAnnotation(orderIndex = 2)
	public SpinnerField spnMES;
	@FieldAnnotation(orderIndex = 3)
	public SpinnerField spnPERIODO;
	@FieldAnnotation(orderIndex = 4)	
	public SpinnerField spnCONGLOMERADO;
	@FieldAnnotation(orderIndex = 5)
	public SpinnerField spnVIVIENDA;
	@FieldAnnotation(orderIndex = 6)	
	public SpinnerField spnHOGAR;
	
	public ConsistenciaBalanceHogarFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}

	public final void onConglomeradoChangeValue(FieldComponent component) throws SQLException {
		super.onConglomeradoChangeValue(component);
	}
	
	public final void onViviendaChangeValue(FieldComponent component) throws SQLException {
		super.onViviendaChangeValue(component);
	}
	
	public final void onHogarChangeValue(FieldComponent component) throws SQLException {
		super.onHogarChangeValue(component);
	}
	
	public final void onComboChangeValue(FieldComponent component) throws SQLException {
		super.onComboChangeValue(component);
		generarBalance("000000", "000", "0");
	}
	
	@Override
	protected final void limpiarListado() throws SQLException {
		generarBalance("000000", "000", "0");
	}
	
	
	protected void construirListado() {
		spnODEI = this.getSpnODEI();
		spnMES = this.getSpnMES();
		spnPERIODO = this.getSpnPERIODO();
		spnCONGLOMERADO = this.getSpnCONGLOMERADO();
		spnVIVIENDA = this.getSpnVIVIENDA();
		spnHOGAR = this.getSpnHOGAR();
		titulo = this.getTitulo();
		lblTitulo = this.getLblTitulo();
		
		gfBalance = new GridComponent(getActivity(), 8);
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("INGRESOS").colorFondo(R.color.light_plono).size(altoComponente+8, 270).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("Sub-Total  (S/.)").colorFondo(R.color.light_plono).size(altoComponente+8, 120).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("Monto    (S/.)").colorFondo(R.color.light_plono).size(altoComponente+8, 120).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("Relativo (%)").colorFondo(R.color.celeste_claro).size(altoComponente+8, 90).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("GASTOS").colorFondo(R.color.light_plono).size(altoComponente+8, 270).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("Sub-Total (S/.)").colorFondo(R.color.light_plono).size(altoComponente+8, 120).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("Monto    (S/.)").colorFondo(R.color.light_plono).size(altoComponente+8, 120).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("Relativo (%)").colorFondo(R.color.celeste_claro).size(altoComponente+8, 90).centrar().negrita());
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("1. POR TRABAJO").size(altoComponente+10, 270).alinearIzquierda().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha());
		lblIng01 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblIng01);		
		lblRelIng01 = new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar();
		gfBalance.addComponent(lblRelIng01);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("1. ALIMENTOS Y BEBIDAS").size(altoComponente, 270).alinearIzquierda().negrita());
		lblGas01 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha());
		gfBalance.addComponent(lblGas01);		
		lblRelGas01 = new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar();
		gfBalance.addComponent(lblRelGas01);
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("     Ing. trab. dependiente").size(altoComponente+10, 270).alinearIzquierda().negrita());		
		lblIng02 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblIng02);		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar() );
		gfBalance.addComponent(new LabelComponent(getActivity()).text("     Al. dentro del hogar").size(altoComponente, 270).alinearIzquierda().negrita());
		lblGas02 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblGas02);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar() );		
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("     Ing. trab. independiente").size(altoComponente+10, 270).alinearIzquierda().negrita());
		lblIng03 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblIng03);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar() );
		gfBalance.addComponent(new LabelComponent(getActivity()).text("     Al. fuera del hogar").size(altoComponente, 270).alinearIzquierda().negrita());
		lblGas03 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblGas03);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar() );
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("     Ing. ENAHO 02").size(altoComponente+10, 270).alinearIzquierda().negrita());
		lblIng04 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblIng04);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar() );
		gfBalance.addComponent(new LabelComponent(getActivity()).text("     Al. Inst. Benéficas").size(altoComponente, 270).alinearIzquierda().negrita());
		lblGas04 =new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha(); 
		gfBalance.addComponent(lblGas04);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar() );
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("     Ing. ENAHO 04").size(altoComponente+10, 270).alinearIzquierda().negrita());
		lblIng05 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblIng05);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar() );
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 270).alinearIzquierda().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 120).alinearDerecha());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 120).alinearDerecha());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 90).centrar() );
		
		 
		gfBalance.addComponent(new LabelComponent(getActivity()).text("2. ING. EXTRAORD. POR TRAB. DEPENDIENTE").size(altoComponente+10, 270).alinearIzquierda().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha());
		lblIng06 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblIng06);
		lblRelIng06 = new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar();
		gfBalance.addComponent(lblRelIng06);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("2. VESTIDO Y CALZADO").size(altoComponente, 270).alinearIzquierda().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha());
		lblGas05 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblGas05);
		lblRelGas05 = new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar();
		gfBalance.addComponent(lblRelGas05);
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("3. TRANSFERENCIAS CORRIENTES").size(altoComponente+10, 270).alinearIzquierda().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha());
		lblIng07 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblIng07);
		lblRelIng07 = new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar();
		gfBalance.addComponent(lblRelIng07);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("3. ALQ. VIVIENDA, COMBUST, ELECR.").size(altoComponente, 270).alinearIzquierda().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha() );
		lblGas06 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblGas06);
		lblRelGas06 = new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar(); 
		gfBalance.addComponent(lblRelGas06);
				
		gfBalance.addComponent(new LabelComponent(getActivity()).text("4. RENTAS DE LA PROPIEDAD").size(altoComponente+10, 270).alinearIzquierda().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha());
		lblIng08 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblIng08);
		lblRelIng08 = new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar();
		gfBalance.addComponent(lblRelIng08);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("4. MUEBLES Y ENSERES Y MANT. VIV.").size(altoComponente, 270).alinearIzquierda().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha() );
		lblGas07 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblGas07);
		lblRelGas07 = new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar();
		gfBalance.addComponent(lblRelGas07);		
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("5. OTROS INGRESOS EXTRAORDINARIOS").size(altoComponente+10, 270).alinearIzquierda().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha());
		lblIng09 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblIng09);
		lblRelIng09 = new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar();
		gfBalance.addComponent(lblRelIng09);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("5. CUIDADO Y CONSERV. SALUD").size(altoComponente, 270).alinearIzquierda().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha() );
		lblGas08 =new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblGas08);
		lblRelGas08 = new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar();
		gfBalance.addComponent(lblRelGas08);
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente+10, 270).alinearIzquierda().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 120).alinearDerecha());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 120).alinearDerecha());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 90).centrar());		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("6. TRANSPORTES Y COMUNICACIONES").size(altoComponente, 270).alinearIzquierda().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha() );
		lblGas09 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblGas09);
		lblRelGas09 = new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar();
		gfBalance.addComponent(lblRelGas09);
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("ALQUILER IMPUTADO").size(altoComponente+10, 270).centrar().negrita());
		lblIng10 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblIng10);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 120).alinearDerecha());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 90).centrar());		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("7. ESPARCIMIENTO, SERV. CULTURA").size(altoComponente, 270).alinearIzquierda().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha() );
		lblGas10 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblGas10);
		lblRelGas10 = new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar();
		gfBalance.addComponent(lblRelGas10);
		
		//gfBalance.addComponent(new LabelComponent(getActivity()).text("Total Miembros").size(altoComponente, 270).centrar().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 270));
		lblTotalMiembros = new LabelComponent(getActivity()).text("").size(altoComponente-20, 320).alinearDerecha().centrar().negrita();
		lblResultadoEntrevista = new LabelComponent(getActivity()).text("").size(altoComponente-20, 320).alinearDerecha().centrar().negrita();
		//gfBalance.addComponent(lblTotalMiembros);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente+10, 120));
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 120).alinearDerecha());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 90).centrar());				
		gfBalance.addComponent(new LabelComponent(getActivity()).text("8. OTROS: Bienes, Serv., Transf.").size(altoComponente, 270).alinearIzquierda().negrita());
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha() );
		lblGas11 = new LabelComponent(getActivity()).text("").size(altoComponente, 120).alinearDerecha();
		gfBalance.addComponent(lblGas11);
		lblRelGas11 =new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar(); 
		gfBalance.addComponent(lblRelGas11);		
		
		gfBalance.addComponent(new LabelComponent(getActivity()).text("TOTAL INGRESOS").size(altoComponente, 270).colorFondo(R.color.azulaceroclaro).alinearIzquierda().negrita(),2);		
		lblTotalIngresos =new LabelComponent(getActivity()).text("").size(altoComponente, 90).alinearDerecha().colorFondo(R.color.azulaceroclaro).negrita();
		gfBalance.addComponent(lblTotalIngresos);
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 90).centrar());				
		gfBalance.addComponent(new LabelComponent(getActivity()).text("TOTAL EGRESOS").size(altoComponente, 270).colorFondo(R.color.azulaceroclaro).alinearIzquierda().negrita(),2);
		lblTotalGastos =new LabelComponent(getActivity()).text("").size(altoComponente, 90).colorFondo(R.color.azulaceroclaro).alinearDerecha().negrita();
		gfBalance.addComponent(lblTotalGastos);			 
		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 90).centrar() );
		
		lblTotalSaldo =new LabelComponent(getActivity()).text("").size(altoComponente, 90).centrar().negrita();
		gfBalance.addComponent(lblTotalSaldo,4);
//		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 270).alinearIzquierda().negrita());
//		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 120).alinearDerecha());
//		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 120).alinearDerecha());
//		gfBalance.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.grisaceoclaro).size(altoComponente, 90).centrar());				
//		
		//gfBalance.addComponent(new LabelComponent(getActivity()).text("SALDO").size(altoComponente, 270).alinearIzquierda().negrita(),2);
		 
		lblTotalRelSaldo = new LabelComponent(getActivity()).text("").colorFondo(R.color.celeste_claro).size(altoComponente, 90).centrar().negrita();
		gfBalance.addComponent(lblTotalRelSaldo,4);	
		titulo="Balance de Ingresos y Gastos";		
		lblTitulo.text(titulo);
				
	}
	
	@Override	
	protected void createUI(LinearLayout form) {
		//LinearLayout qTitulo = createQuestionSection(lblTitulo);		
		//LinearLayout combos = createQuestionSection(0,grid1.component());
		//contenedor.addView(qTitulo);
		//form.addView(combos);
		//contenedor.addView(combos);
		LinearLayout lyLeyenda = new LinearLayout(getActivity());
		lyLeyenda.setGravity(Gravity.RIGHT);
		lyLeyenda.addView(lblResultadoEntrevista);	
		lyLeyenda.addView(lblTotalMiembros);
		qListado = createQuestionSection(lyLeyenda, gfBalance.component());
		form.addView(qListado);
	}
	
	@Override
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
		PeriodoEntity periodo, ConglomeradoEntity conglomerado, ViviendaEntity vivienda, HogarEntity hogar) throws SQLException {				
		generarBalance(conglomerado.conglome, vivienda.vivienda, hogar.hogar);//Amalia de Ucayali reportó que no podia visualizar el reporte del hogar para 2018-009707-090
	}

	@Override
	public void cargarDatos() {
//		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
//		sVivienda.setSelectionKey(sp.getString(Preferencias.VIVIENDA, null));
//		generarBalance(sp.getString(Preferencias.CONGLOMERADO, null), sp.getString(Preferencias.VIVIENDA, null), (String)sHogar.getSelectedItemKey());
		
	}
	
	public void generarBalance(String conglomerado, String vivienda, String hogar) {
		try { 
			List<Integer> ingresos = marcoService.ingresos02_10(getActivity(),conglomerado, vivienda, hogar);
			List<Integer> gastos = marcoService.gastos01_25(conglomerado, vivienda, hogar);
			List<Cap200Entity> miembros = marcoService.getMiembrosHogar(conglomerado, vivienda, hogar);
			List<ConglomeradoEntity> conglomeradoSel = marcoService.getDepConglomerado(conglomerado);
			Integer enaho02 = marcoService.enaho02(conglomerado, vivienda, hogar);
			Integer enaho04 = marcoService.enaho04(conglomerado, vivienda, hogar);
			Integer ingreso11 = marcoService.ingresos11(conglomerado, vivienda, hogar);
			Integer ingreso12 = marcoService.ingresos12(conglomerado, vivienda, hogar);
			Integer ingreso13 = marcoService.ingresos13(conglomerado, vivienda, hogar);
			
			Integer ingresosTrabajadorDependiente = ingresos.get(0)+ingresos.get(1)+ingresos.get(4)+ingresos.get(5);
			Integer ingresosTrabajadorIndependiente = ingresos.get(2)+ingresos.get(3)+ingresos.get(6)+ingresos.get(7);
			if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(),conglomerado,vivienda)) {
				ingresosTrabajadorIndependiente += ingresos.get(10);
				ingresosTrabajadorDependiente += ingresos.get(11) + ingresos.get(12);				
			}
			Integer subTotalIngresos = ingresosTrabajadorDependiente + ingresosTrabajadorIndependiente +enaho02+enaho04;
			
			Integer totalIngresos = subTotalIngresos+ingresos.get(8)+ingreso11+ingreso12+ingreso13;
			Integer totalGastos = gastos.get(11)+gastos.get(9)+gastos.get(12)+
					gastos.get(18)+
					gastos.get(0)+gastos.get(2)+
					gastos.get(1)+gastos.get(13)+gastos.get(15)+gastos.get(20)+
					gastos.get(6)+gastos.get(7)+gastos.get(8)+
					gastos.get(3)+gastos.get(10)+gastos.get(14)+
					gastos.get(4)+gastos.get(5)+gastos.get(16)+
					gastos.get(19)+gastos.get(21)+gastos.get(17)+gastos.get(22);
			lblIng01.setText(""+subTotalIngresos);//Por trabajo
			lblIng02.setText(""+ingresosTrabajadorDependiente);
			lblIng03.setText(""+ingresosTrabajadorIndependiente);
			lblIng04.setText(""+enaho02);
			lblIng05.setText(""+enaho04);		
			lblIng06.setText(""+ingresos.get(8));
			lblIng07.setText(""+ingreso11);
			lblIng08.setText(""+ingreso12);
			lblIng09.setText(""+ingreso13);
			lblIng10.setText(""+ingresos.get(9));
			lblGas01.setText(""+(gastos.get(11)+gastos.get(9)+gastos.get(12)));
			lblGas02.setText(""+gastos.get(11));
			lblGas03.setText(""+gastos.get(9));
			lblGas04.setText(""+gastos.get(12));
			lblGas05.setText(""+gastos.get(18));
			lblGas06.setText(""+(gastos.get(0)+gastos.get(2)));
			lblGas07.setText(""+(gastos.get(1)+gastos.get(13)+gastos.get(15)+gastos.get(20)));
			lblGas08.setText(""+(gastos.get(6)+gastos.get(7)+gastos.get(8)));
			lblGas09.setText(""+(gastos.get(3)+gastos.get(10)+gastos.get(14)));
			lblGas10.setText(""+(gastos.get(4)+gastos.get(5)+gastos.get(16)));
			lblGas11.setText(""+(gastos.get(19)+gastos.get(21)+gastos.get(17)+gastos.get(22)));
			if (totalIngresos == 0) {
				lblRelIng01.setText("");
				lblRelIng06.setText("");
				lblRelIng07.setText("");
				lblRelIng08.setText("");
				lblRelIng09.setText("");
				lblTotalRelSaldo.setText("");
			}
			else {
				lblRelIng01.setText(""+ round((subTotalIngresos)*100/(double)totalIngresos,1));
				lblRelIng06.setText(""+ round((ingresos.get(8))*100/(double)totalIngresos,1));
				lblRelIng07.setText(""+ round((ingreso11)*100/(double)totalIngresos,1));
				lblRelIng08.setText(""+ round((ingreso12)*100/(double)totalIngresos,1));
				lblRelIng09.setText(""+ round((ingreso13)*100/(double)totalIngresos,1));
				String rango = "";
				String temp = conglomeradoSel.get(0).dpto;
				if (!conglomeradoSel.isEmpty())
					if ((temp.equals("01") || temp.equals("03") || temp.equals("05") || temp.equals("06") || temp.equals("07")
						|| temp.equals("08") || temp.equals("09") || temp.equals("10") || temp.equals("12") || temp.equals("19")))
					rango = "15";
					else rango = "20";					
				if (Integer.valueOf(rango)>round(100-(totalGastos)*100/(double)totalIngresos,1))
					lblTotalRelSaldo.setText(""+ round(100-(totalGastos)*100/(double)totalIngresos,1)+"%");
				else
					lblTotalRelSaldo.setText(""+ round(100-(totalGastos)*100/(double)totalIngresos,1)+"%");
			}
			
			if (totalGastos == 0) {
				lblRelGas01.setText("");
				lblRelGas05.setText("");
				lblRelGas06.setText("");
				lblRelGas07.setText("");
				lblRelGas08.setText("");
				lblRelGas09.setText("");
				lblRelGas10.setText("");
				lblRelGas11.setText("");
			} else
			{
				lblRelGas01.setText(""+ round(((gastos.get(11)+gastos.get(9)+gastos.get(12))*100/(double)totalGastos),1));
				lblRelGas05.setText(""+ round(((gastos.get(18))*100/(double)totalGastos),1));
				lblRelGas06.setText(""+ round(((gastos.get(0)+gastos.get(2))*100/(double)totalGastos),1));
				lblRelGas07.setText(""+ round(((gastos.get(1)+gastos.get(13)+gastos.get(15)+gastos.get(20))*100/(double)totalGastos),1));
				lblRelGas08.setText(""+ round(((gastos.get(6)+gastos.get(7)+gastos.get(8))*100/(double)totalGastos),1));
				lblRelGas09.setText(""+ round(((gastos.get(3)+gastos.get(10)+gastos.get(14))*100/(double)totalGastos),1));
				lblRelGas10.setText(""+ round(((gastos.get(4)+gastos.get(5)+gastos.get(16))*100/(double)totalGastos),1));
				lblRelGas11.setText(""+ round(((gastos.get(19)+gastos.get(21)+gastos.get(17)+gastos.get(22))*100/(double)totalGastos),1));
			}			
						
			lblTotalMiembros.setText("Total Miembros: " + miembros.size());			
			lblResultadoEntrevista.setText("Resultado de la Entrevista: " + hogarService.getResultadoFinalHogarCalculado(getActivity(),conglomerado, vivienda, hogar));
			lblTotalIngresos.setText("" + totalIngresos);
			lblTotalGastos.setText("" + totalGastos);
			lblTotalSaldo.setText("TOTAL INGRESOS - EGRESOS  =  " + (totalIngresos - totalGastos));
			
		} catch (Exception e) {	 
			e.printStackTrace();
		}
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
	public void abrirObservaciones() {
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());		
		Hogar hogarTemp = new Hogar();
		hogarTemp.setCodigo((String)sHogar.getSelectedItemKey());
		Vivienda v = new Vivienda();
		v.setCodigo(sp.getString(Preferencias.VIVIENDA, null));
		Conglomerado c = new Conglomerado();
		c.setCodigo(sp.getString(Preferencias.CONGLOMERADO, null));
		v.setConglomerado(c);
		hogarTemp.setVivienda(v);		
		abrirObservacionesEnaho01(hogarTemp, "Balance", "1", this);
	}
	
	public void abrirObservacionesEnaho01(final Hogar hogar, final String modulo, final String ocurrencia, FragmentForm fragmento) {
		ObservacionesDialog dialogo = new ObservacionesDialog() {
			
			@Override
			protected boolean onAceptar() throws Exception {	
				Enaho01ObservacionesEntity e = new Enaho01ObservacionesEntity();				
				e.conglome = hogar.getVivienda().getConglomerado().getCodigo();
				e.vivienda = hogar.getVivienda().getCodigo();
				e.hogar = hogar.getCodigoString();
				e.modulo = modulo;
				e.ocurrencia = ocurrencia;
				e.descripcion = getTxtDescripcion().getText().toString(); 
				enaho01Service.guardarObservaciones(e);
				return true;
			}
			
			@Override
			protected void cargarDatosOrThrow() throws Exception {
				Enaho01ObservacionesEntity e = new Enaho01ObservacionesEntity();				
				e.conglome = hogar.getVivienda().getConglomerado().getCodigo();
				e.vivienda = hogar.getVivienda().getCodigo();
				e.hogar = hogar.getCodigoString();
				e.modulo = modulo;
				e.ocurrencia = ocurrencia;
				
				Enaho01ObservacionesEntity bean = enaho01Service.findObservacionesEntityById(e);
				if(bean!=null)
					getTxtDescripcion().setText(bean.descripcion);				
			}
		};
		//dialogo.setKey(key);
		dialogo.setTitulo("Módulo "+modulo);
		dialogo.setParent(fragmento);
		dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);	
		
		FragmentManager fm = fragmento.getFragmentManager();
		dialogo.show(fm, "dialogTag");
	}


	
	
}
