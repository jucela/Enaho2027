package gob.inei.enaho.fragment.enaho01;


import java.sql.SQLException;
import java.util.List;

import android.view.View;
import android.widget.LinearLayout;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.P117Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap100AEntity;
import gob.inei.enaho.model.entity.Cap100Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.form.respuesta.RegistroImpl;

public class Cap100_4Fragment_P117 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "100_4";
	private RegistroImpl rlt;
	
	private GridFormComponent grid117;
	public  LabelComponent[] lbltotPagado;
	public  LabelComponent[] lbltotRegalado;
	public  LabelComponent[] lbltotAutoconsumo;
	
	
	public TextField txt117Otro;
	Hogar hogar;
	
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
		
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 100";
	}
	
	public void inciarLabel() {
		lbltotPagado      = new LabelComponent[17];
		lbltotRegalado    = new LabelComponent[17];
		lbltotAutoconsumo = new LabelComponent[17];
		for(int i=0; i<lbltotPagado.length; i++) {
			lbltotPagado[i] = new LabelComponent(getActivity());
			configuraLabel(lbltotPagado[i]);
		}
		for(int i=0; i<lbltotRegalado.length; i++) {
			lbltotRegalado[i] = new LabelComponent(getActivity());
			configuraLabel(lbltotRegalado[i]);
		}
		for(int i=0; i<lbltotAutoconsumo.length; i++) {
			lbltotAutoconsumo[i] = new LabelComponent(getActivity());
			configuraLabel(lbltotAutoconsumo[i]);
		}
	}
	
	@Override
	protected void buildFields() throws Exception {
		hogar = getActivityParent().getHogar();
							
		//////////////////////////////////////////////
		inciarLabel();
		grid117 = new GridFormComponent(this, altoComponente, 300, P117Dialog.class, false, 3);
		grid117.setOnGuardar(new OnGuardarLimpiarPregunta() {
			@Override
			public void onLimpiar(Pregunta item) throws Exception {
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P117", item.getCodigo());
				if(item.isNoDesactivado())
					reg.agregar("P117_1", "0");
				else
					reg.agregar("P117_1", "2");
				reg.agregar("P117_2", null);
				reg.agregar("P117_3", null);
				reg.agregar("P117_4", null);
				reg.agregar("P117_5", null);
				reg.agregar("COMPLETO", "1");
				enaho01Service.guardarCap100A(reg);
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {
				
			}

			@Override
			public List<Item> onAntesGuardar() throws Exception {
				return null;
			}

			@Override
			public void onDespuesGuardar() throws Exception {
			}
		});

		//grid117.setIncluirKey(true);
		grid117.addComponent(new LabelComponent(getActivity()).text("Descripción").colorFondo(R.color.gris));
		grid117.addComponent(new LabelComponent(getActivity()).text("").colorFondo(R.color.gris) );
		
		grid117.addComponent(new LabelComponent(getActivity()).text("Monto S/ Pagado").colorFondo(R.color.gris));
		grid117.addComponent(new LabelComponent(getActivity()).text("Monto S/ Regalado").colorFondo(R.color.gris));
		grid117.addComponent(new LabelComponent(getActivity()).text("Monto S/ Autoconsumo").colorFondo(R.color.gris));
		
		grid117.agregar("1", "Agua");
		grid117.addComponent(lbltotPagado[0]);
		grid117.addComponent(lbltotRegalado[0]);
		grid117.addComponent(lbltotAutoconsumo[0]);
		
		grid117.agregar("2", "Electricidad");
		grid117.addComponent(lbltotPagado[1]);
		grid117.addComponent(lbltotRegalado[1]);
		grid117.addComponent(lbltotAutoconsumo[1]);
		
		/*
		grid117.agregar("3", "Kerosene");
		grid117.addComponent(lbltotPagado[2]);
		grid117.addComponent(lbltotRegalado[2]);
		grid117.addComponent(lbltotAutoconsumo[2]);
		*/
		//Version2017
		grid117.agregar("4", "Gas (GLP)");
		grid117.addComponent(lbltotPagado[3]);
		grid117.addComponent(lbltotRegalado[3]);
		grid117.addComponent(lbltotAutoconsumo[3]);
		
		grid117.agregar("5", "Gas Natural");
		grid117.addComponent(lbltotPagado[4]);
		grid117.addComponent(lbltotRegalado[4]);
		grid117.addComponent(lbltotAutoconsumo[4]);
		
		grid117.agregar("6", "Vela");
		grid117.addComponent(lbltotPagado[5]);
		grid117.addComponent(lbltotRegalado[5]);
		grid117.addComponent(lbltotAutoconsumo[5]);
		
		grid117.agregar("7", "Carbón");
		grid117.addComponent(lbltotPagado[6]);
		grid117.addComponent(lbltotRegalado[6]);
		grid117.addComponent(lbltotAutoconsumo[6]);
		
		grid117.agregar("8", "Leña");
		grid117.addComponent(lbltotPagado[7]);
		grid117.addComponent(lbltotRegalado[7]);
		grid117.addComponent(lbltotAutoconsumo[7]);
		
		grid117.agregar("9", "Petróleo");
		grid117.addComponent(lbltotPagado[8]);
		grid117.addComponent(lbltotRegalado[8]);
		grid117.addComponent(lbltotAutoconsumo[8]);
		
		grid117.agregar("10", "Gasolina");
		grid117.addComponent(lbltotPagado[9]);
		grid117.addComponent(lbltotRegalado[9]);
		grid117.addComponent(lbltotAutoconsumo[9]);
		
		grid117.agregar("11", "Teléfono fijo");
		grid117.addComponent(lbltotPagado[10]);
		grid117.addComponent(lbltotRegalado[10]);
		grid117.addComponent(lbltotAutoconsumo[10]);
		
		grid117.agregar("12", "Celular");
		grid117.addComponent(lbltotPagado[11]);
		grid117.addComponent(lbltotRegalado[11]);
		grid117.addComponent(lbltotAutoconsumo[11]);
		
		grid117.agregar("13", "TV cable o satelital");
		grid117.addComponent(lbltotPagado[12]);
		grid117.addComponent(lbltotRegalado[12]);
		grid117.addComponent(lbltotAutoconsumo[12]);
		
		grid117.agregar("14", "Internet");
		grid117.addComponent(lbltotPagado[13]);
		grid117.addComponent(lbltotRegalado[13]);
		grid117.addComponent(lbltotAutoconsumo[13]);
		
		grid117.agregar("17", "Internet (Portátil)");
		grid117.addComponent(lbltotPagado[16]);
		grid117.addComponent(lbltotRegalado[16]);
		grid117.addComponent(lbltotAutoconsumo[16]);
		
		//txt117Otro = grid117.agregarEspecifiqueSI("15", "Otro").textField;//ANTIGUA IMPLEMENTACION
		txt117Otro = grid117.agregarEspecifique("15", "Otro").textField.readOnly();
		
		txt117Otro.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				ToastMessage.msgBox(getActivity(), "Para modificar este literal debe ir a la ventana anterior y cambiar los literales de otros en las preg. 112 y 113",
						ToastMessage.MESSAGE_INFO,
						ToastMessage.DURATION_SHORT);
			}
		});
		grid117.addComponent(lbltotPagado[14]);
		grid117.addComponent(lbltotRegalado[14]);
		grid117.addComponent(lbltotAutoconsumo[14]);
		
		
		grid117.agregar("16", "Bosta, estiercol");
		grid117.addComponent(lbltotPagado[15]);
		grid117.addComponent(lbltotRegalado[15]);
		grid117.addComponent(lbltotAutoconsumo[15]);
		
		grid117.setDesactivarNo();
		grid117.setActivarNo("17");
		
		grid117.setRequerido(true);
		//grid117.setSiRequerido(true);		
		//grid117.setSiRequerido("17",false);		
				
		//////////////////////////////////////////////////
		
//		grid117.setRestriccionInmediata(new GridFormComponentRestriccion() {			
//			@Override
//			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
//				if("14".equals(codigo)) {
//					if(Valor.SI!=valor) {
//						return "Si corresponde porque P114B=1";
//					}
//				}
//				return null;
//			}
//		});
	}
			
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		LabelComponent lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.datos_hogar);		
		contenedor.addView(lblTitulo);		
		contenedor.addView(createQuestionSection(R.string.p117,grid117.component()));
	}

	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
		
		return true;
	}
	
	@Override
	public void cargarDatosOrThrow() throws Exception {
		
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		
		Cap100Entity c = enaho01Service.findCap100EntityByHogar(getActivityParent().getHogar());
	
		final String c110 = c.p110==null?"":c.p110;		
		final String c112_1 = c.p112_1==null?"":c.p112_1;
//		final String c112_2 = c.p112_2;
		final String c112_3 = c.p112_3==null?"":c.p112_3;
		final String c112_4 = c.p112_4==null?"":c.p112_4;
		final String c112_5 = c.p112_5==null?"":c.p112_5;
		final String c112_6 = c.p112_6==null?"":c.p112_6;
		
		final String c113_1 = c.p113_1;
		final String c113_2 = c.p113_2;
		final String c113_3 = c.p113_3;
//		final String c113_4 = c.p113_4;
		final String c113_5 = c.p113_5;
		final String c113_6 = c.p113_6;
		final String c113_7 = c.p113_7;
		final String c113_9 = c.p113_9;
		
		final String c114_1 = c.p114_1;
		final String c114_2 = c.p114_2;
		final String c114_3 = c.p114_3;
		final String c114_4 = c.p114_4;
		
		final String c114b_1 = c.p114b_1;
		final String c114b_2 = c.p114b_2;
		final String c114b_3 = c.p114b_3;
				
		//PREGUNTA: P117  EL ULTIMO GASTO MENSUAL POR CONSUMO DE…… FUE:
		//PDA: Pregunta_117_1.vb - Function Valida_Respuesta()
		grid117.setRelevancia("1",c110.matches("[1-7]"));
		grid117.setRelevancia("2",c112_1.equals("1") || c113_1.equals("1"));
		//grid117.setRelevancia("3",c112_2.equals("2") || c113_4.equals("4"));
		//Version2017
		grid117.setRelevancia("4",c113_2.equals("2"));
		grid117.setRelevancia("5",c113_3.equals("3"));
		grid117.setRelevancia("6",c112_4.equals("4"));
		grid117.setRelevancia("7",c113_5.equals("5"));
		grid117.setRelevancia("8",c113_6.equals("6"));
		grid117.setRelevancia("9",c112_3.equals("3"));//|| c112_5.equals("5")
		grid117.setRelevancia("10",c112_5.equals("5"));
		grid117.setRelevancia("11",c114_1.equals("1"));
		grid117.setRelevancia("12",c114_2.equals("2"));
		grid117.setRelevancia("13",c114_3.equals("3"));
		grid117.setRelevancia("14",
				(c114_4.equals("4") && ("1".equals(c114b_1) || "2".equals(c114b_2))) ||
				(c114_2.equals("2") && ("2".equals(c114b_2) || "3".equals(c114b_3)))
				);
		
		boolean r15 = c112_6.equals("6") || c113_7.equals("7");
		grid117.setRelevancia("15",r15);		
		if(!r15) {
			txt117Otro.setVisibility(View.GONE);
		} else 
			txt117Otro.setVisibility(View.VISIBLE);
		
		grid117.setRelevancia("16",c113_9.equals("9"));
		grid117.setRelevancia("17","2".equals(c114b_2) || "3".equals(c114b_3));
				
		grid117.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta item) throws Exception {
				String v = enaho01Service.findValorCap100AByColumna(getActivityParent().getHogar(), item.getCodigo(),"P117_1");		
				if(item.isNoDesactivado()) {
					return v!=null && v.equals("1") ? "1" : null;
				}
				else {
					return v;
				}
			}

			@Override
			public String getEspecifique(Pregunta item) {
				return null;
			}
		});
				
		String otro1 = enaho01Service.findDescripcionOtrosHogarById(hogar, "P112", "1");
		String otro2 = enaho01Service.findDescripcionOtrosHogarById(hogar, "P113", "1");
		if (otro1 == null) otro1=""; else otro1=otro1+" ";
		if (otro2 == null) otro2="";
		
		String result = otro1.concat(otro2);
		txt117Otro.setValue(result);
		txt117Otro.readOnly();
		
		cargarMontos();
		
		//NO APLICA, porque no hay P107AT, P107BT, P107CT
		//PREGUNTA: P117   EL ULTIMO GASTO MENSUAL POR CONSUMO DE…… FUE:
		//VERIFICACION: Si P117A (1:15) = N --> Suma(P107AT) = P117A(1:15)
				
	}
	
	public void cargarMontos() throws SQLException {
		List<Cap100AEntity> lista = enaho01Service.findCap100AByHogar(getActivityParent().getHogar());
		String montoPagado;
		String montoRegalado;
		String montoAutoconsumo;
		if(!lista.isEmpty()) {
			for(Cap100AEntity cap100A:lista) {
				montoPagado = cap100A.p117_2 == null ? "" : cap100A.p117_2.toString();
//				if (!montoPagado.equals("")) {
					setlbltotPagado(Integer.parseInt(cap100A.p117)-1,montoPagado);
//				}
				montoRegalado = cap100A.p117_3 == null ? "" : cap100A.p117_3.toString();
//				if (!montoRegalado.equals("")) {
					setlbltotRegalado(Integer.parseInt(cap100A.p117)-1,montoRegalado);
//				}
				montoAutoconsumo = cap100A.p117_4 == null ? "" : cap100A.p117_4.toString();
//				if (!montoAutoconsumo.equals("")) {
					setlbltotAutoconsumo(Integer.parseInt(cap100A.p117)-1,montoAutoconsumo);
//				}
			}
		}
	}
	
	public void configuraLabel(LabelComponent lblc) {
		lblc.textSize(16)	
		.size(54, 110)		
		.alinearDerecha().negrita().colorFondo(R.color.griscabece);	
		
	}
	
	public String getlbltotPagado(int i) {
		return lbltotPagado[i].getText().toString();
	}

	public void setlbltotPagado(int i,String value) {
		this.lbltotPagado[i].setText(value) ;
	}
	
	
	public String getlbltotRegalado(int i) {
		return lbltotRegalado[i].getText().toString();
	}

	public void setlbltotRegalado(int i,String value) {
		this.lbltotRegalado[i].setText(value) ;
	}
	
	
	public String getlbltotAutoconsumo(int i) {
		return lbltotAutoconsumo[i].getText().toString();
	}

	public void setlbltotAutoconsumo(int i,String value) {
		this.lbltotAutoconsumo[i].setText(value) ;
	}
	
		
	@Override
	public boolean grabarOrThrow() throws Exception {
		enaho01Service.guardarOtrosHogar(hogar, "P117", "1", txt117Otro.getText().toString());
		
		if(grid117.guardar()) {
			Hogar hogar = getActivityParent().getHogar();
			RegistroImpl reg = new RegistroImpl();
			reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
			reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
			reg.agregar("HOGAR", hogar.getCodigoString());
			reg.agregar("COMPLETO", "1");
			enaho01Service.guardarCap100(reg);
			hogarService.guadarLogTiempo(rlt);
			return true;
		}
		else {
			return false;
		}		
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return grid117.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "100", "1", this);
	}
	
}
