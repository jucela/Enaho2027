package gob.inei.enaho.fragment.enaho04;

import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.android.form.ContenedorGoneView;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

import java.util.HashMap;
import java.util.Map;

import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;

public class Cap30Fragment_002 extends AbstractCap20FragmentB {

	private static final String FRAGMENTO = "04_30_2";
	private RegistroImpl rlt;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 30";
	}
	
	@Override
	protected void buildFields() throws Exception {
		super.buildFields();
		hogar = getActivityParent().getHogar();
		modulo = "18";
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("E18GG", montoTotal);
				//getCuestionarioContext().mostrarMensaje(JsonUtil.toJSON(f));				
				enaho04Service.guardarCap10(reg);
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("ACTIVID", inE10A.getValor());
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
		
		f.agregar("ACTIVID",inE10A);					

		// TODO INICIALIZAR COMPONENTES AQUI
		//lblTitulo=new LabelComponent(this.getActivity()).size(MATCH_PARENT, MATCH_PARENT).text(R.string.campoena01a_cap_300).textSize(21).centrar().negrita().colorFondo(R.color.griscabece);
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena04_cap_30);
		
		
		rgE15A=new RadioGroupOtherField(this.getActivity(),R.string.campoena04_cap_10e18A_1,R.string.campoena04_cap_10e18A_2).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE15A = new RadioGroupOtherFieldInput(rgE15A)
		.setRequerido(true)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
												
				if(!valor.isEmpty()) {
					boolean val = valor.equals("2");
				
					inE15C.setRelevancia(!val);
					inE15G.setRelevancia(!val);
					inE15GG.setRelevancia(!val);
					
				}
			}
		})
		;
		;
		f.agregar("E18",inE15A);
		g15.agregar(inE15A);
	
		
		
		grid15 = new GridComponentEnaho(this.getActivity(),3);		
		grid15.agregarLabelComponent(R.string.campoena04_cap_10e15A_valor, altoComponente, 200);
		grid15.addComponent(txtE15G);
		grid15.addComponent(boton);
		grid15.agregarLabelComponent(R.string.campoena04_cap_10e15A_frecuencia, altoComponente, 200);
		grid15.addComponent(2,spE15C);
		grid15.agregarLabelComponent(R.string.campoena04_cap_10e15A_mensual, altoComponente, 200);
		grid15.addComponent(2,txtE15GG);
		
		/*
		grid15 = new GridComponentEnaho(this.getActivity(),2);		
		grid15.agregarLabelComponent(R.string.campoena04_cap_10e18A_valor, altoComponente, 200);
		grid15.addComponent(txtE15G);
		grid15.agregarLabelComponent(R.string.campoena04_cap_10e18A_frecuencia, altoComponente, 200);
		grid15.addComponent(spE15C);
		grid15.agregarLabelComponent(R.string.campoena04_cap_10e18A_mensual, altoComponente, 200);
		grid15.addComponent(txtE15GG); */
		
					
		//f.setRequeridoInicial(true);
	}
	
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		
		contenedor.addView(createQuestionSection(lblTitulo));
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena04_cap_30_B);
		contenedor.addView(lblTitulo); 
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e10ac,Gravity.CENTER_HORIZONTAL|Gravity.CENTER_VERTICAL,rgE10A));
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT);
		params.gravity = Gravity.CENTER;

		LinearLayout lyact = new LinearLayout(getActivity());
		lyact.setBackgroundColor(getResources().getColor(R.color.amarillo));
		lyact.addView(tvact);
		lyact.setLayoutParams(params);
		tvact.setLayoutParams(params);
		contenedor.addView(lyact);
		
		
		LinearLayout ly = new LinearLayout(getActivity());
		ly.setBackgroundColor(getResources().getColor(R.color.amarillo));
		ly.addView(tv1b);
		ly.setLayoutParams(params);
		tv1b.setLayoutParams(params);
		contenedor.addView(ly);
		
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e18A,Gravity.CENTER_HORIZONTAL|Gravity.CENTER_VERTICAL,rgE15A));
		contenedor.addView(ly15 = createQuestionSection(R.string.campoena04_cap_10e18A_valor_soles,grid15.component()));
		inE15G.setContenedor(new ContenedorGoneView(ly15));
		inE15C.setContenedor(new ContenedorGoneView(ly15));
		inE15GG.setContenedor(new ContenedorGoneView(ly15));
	}
	
	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		
		super.cargarDatosOrThrow();
		
		if(cap1.activid.equals("1")) {
			String p506 = cap500.p506 == null || cap500.p506.isEmpty() ? "" :  cap500.p506;
			
			tvact.setText("506: "+ p506);
			//irCapitulosSiguientes();
			}	
			else if(cap1.activid.equals("2")) {
				
				CAMPOENA01A_CAP_500A cap500a = enaho01AService.findCap500AEntity(miembro);	
				
				String s5377 = cap500a.p5377 == null ? "":cap500a.p5377;
				String s5378 = cap500a.p5378 == null ? "":cap500a.p5378;
				
				String p516 = cap500.p516 == null || cap500.p516.isEmpty() ? "" :  cap500.p516;
				
				if(!(s5377.equals("7") && s5378.equals("8"))) {			
					tvact.setVisibility(View.VISIBLE);
					tvact.setText("516: "+ p516);				
				}
				else {
					tvact.setVisibility(View.GONE);
				}
				
			}
		
		irCapitulosSiguientes();
	}
		
	public void irCapitulosSiguientes() {
		
		if(!cap1.e13b.equals("2")) {
			if(cap1.e13c.equals("3")) {
				getActivityParent().nextFragment(FragmentoEnaho.CAP40_1.ordinal());				
			}			
			else {
				getActivityParent().nextFragment(FragmentoEnaho.CAP50_1.ordinal());				
			}			
			
		}		
	}

}
