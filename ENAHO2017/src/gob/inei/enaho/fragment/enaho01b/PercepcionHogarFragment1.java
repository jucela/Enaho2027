package gob.inei.enaho.fragment.enaho01b;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import android.util.Log;
import android.view.Gravity;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.FechaCapituloInput;
import gob.inei.enaho.dnce.components.input.FechaReferenciaListener;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01BFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.CAMPOENA01B_B;
import gob.inei.enaho.model.entity.CAMPOENA01B_C;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.android.form.ContenedorGoneView;
import util.date.DateUtil;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class PercepcionHogarFragment1
	extends Enaho01BFragment {
	
	private static final String FRAGMENTO = "01B_PERC_HOG1";
	private RegistroImpl rlt;
	
	Formulario f;
	Formulario f1;
	public Hogar hogar;	
	//private ConglomeradoEntity conglomerado;
	//public Hogar hogarx;

	public SpinnerField spnP25;
	SpinnerFieldInput inP25;
	
	public CheckGroupOtherField cg026;
	CheckGroupOtherFieldInput inCg026;
	
	public CheckBoxField cbP0261;
	public CheckBoxField cbP0262;
	public CheckBoxField cbP0263;
	public CheckBoxField cbP0264;
	public CheckBoxField cbP0265;
	public CheckBoxField cbP0266;
	public CheckBoxField cbP0267;
	public CheckBoxField cbP0268;
	public CheckBoxField cbP0269;
	public CheckBoxField cbP02610;
	public CheckBoxField cbP02611;
	public CheckBoxField cbP02612;
	public CheckBoxField cbP02613;
	
	public CheckGroupOtherField cg027;
	CheckGroupOtherFieldInput inCg027;
	
	public CheckGroupOtherField cg030c;
	CheckGroupOtherFieldInput inCg030c;	

	
	public RadioGroupOtherField rgP0028;
	Input1 inP0028;
	
	public RadioGroupOtherField rgP0029_1;
	Input1 inP0029_1;
	
	public RadioGroupOtherField rgP0029_2;
	Input1 inP0029_2;
	
	public RadioGroupOtherField rgP0029_3;
	Input1 inP0029_3;
	
	public RadioGroupOtherField rgP0029_4;
	Input1 inP0029_4;
	
	public RadioGroupOtherField rgP0029_5;
	Input1 inP0029_5;
	
	public RadioGroupOtherField rgP0029_6;
	Input1 inP0029_6;
	
	TextView tvEntrevista;
	FechaCapituloInput inFechaCap;
	//DateTimeField dtEntrevista;
	//DateTimeInput inEntrevista;
	protected Cap200Entity miembro;	
	
//	@FieldAnnotation(orderIndex=1)
//	public RadioGroupOtherField rgP30a;
//	Input1 inP30a;
//	
//	@FieldAnnotation(orderIndex=2)
//	public RadioGroupOtherField rgP30b;
//	RadioGroupOtherFieldInput inP30b;
	
	
	
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgP0032;
	Input1 inP0032;
	
	@FieldAnnotation(orderIndex=2)
	public RadioGroupOtherField rgP0331;
	Input1 inP0331;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rgP0332;
	Input1 inP0332;
	
	@FieldAnnotation(orderIndex=4)
	public RadioGroupOtherField rgP0034;
	Input1 inP0034;
	
	public GrupoInputImpl g030;
	public CAMPOENA01B_C cap01BC;
	
//	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
//	public SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
	
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	//private int mes;
	
	@Override
	protected void buildFields() throws Exception {
		//hogarx = getActivityParent().getHogar();
		//conglomerado = segmentacionService.findConglomeradoEntity(hogarx.getVivienda().getConglomerado().getCodigo());
		//mes = Integer.parseInt(conglomerado.mes);
		
		f = new Formulario(getCuestionarioContext());		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("CODPERSO", cap01BC.codperso);
				reg.agregar("CODINFOR", cap01BC.codinfor);
				
				if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) {
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					reg.agregar("FECHA01B_B", DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
				
				enaho01BService.guardarCap1BB(reg);
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("CODINFOR", cap01BC.codinfor);				
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
		
		f1 = new Formulario(getCuestionarioContext());		
		f1.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("CODPERSO", cap01BC.codperso);
				reg.agregar("CODINFOR", cap01BC.codinfor);				
				enaho01BService.guardarCap1BC(reg);
			}
		});
		
		spnP25 = new SpinnerField(getActivity()).size(altoComponente+20, 600);
		inP25 = new SpinnerFieldInput(spnP25);
		f1.agregar("P25", inP25);
		
		cg026 = new CheckGroupOtherField(getActivity(), "0", altoComponente+15, 740);
		inCg026 = new CheckGroupOtherFieldInput(cg026);		
		inCg026
		.agregar("1", "¿Conciliación o arbitraje?", "P26_1")
		.agregar("2", "¿Líder de la comunidad?", "P26_2")
		.agregar("3", "¿Defensoría del Pueblo?", "P26_3")
		.agregar("4", "¿Municipalidad de su Distrito?", "P26_4")
		.agregar("5", "¿Subprefecto/Tnte. Gobernador?", "P26_5")
		.agregarOtro("6","Otro (especifique):","P26_6", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P26", "6");
			}			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P26", "6", valor);				
			}
		})
		.agregar("7", "¿Poder Judicial/Juez de paz?", "P26_7")
		.agregar("8", "¿Ministerio Público?", "P26_8")
		.agregar("9", "¿Policía Nacional?", "P26_9")
		.agregar("10", "¿Defensa Pública (MINJUS)?", "P26_10")
		.agregar("11", "¿Justicia Indigena?", "P26_11")
		.agregarOtro("12","Otra Autoridad de Justicia:","P26_12", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P26", "12");
			}			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P26", "12", valor);				
			}
		})
		.agregarExclusivo("13", "NO ACUDIÓ A NINGUNO", "P26_13")		
		;		
		
		cbP0261 = cg026.getCheckBoxField("1");
		cbP0262 = cg026.getCheckBoxField("2");
		cbP0263 = cg026.getCheckBoxField("3");
		cbP0264 = cg026.getCheckBoxField("4");
		cbP0265 = cg026.getCheckBoxField("5");
		cbP0266 = cg026.getCheckBoxField("6");
		cbP0267 = cg026.getCheckBoxField("7");
		cbP0268 = cg026.getCheckBoxField("8");
		cbP0269 = cg026.getCheckBoxField("9");
		cbP02610 = cg026.getCheckBoxField("10");
		cbP02611 = cg026.getCheckBoxField("11");
		cbP02612 = cg026.getCheckBoxField("12");
		cbP02613 = cg026.getCheckBoxField("13");
		
		cbP0261.setOnCheckedChangeListener(new OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean isChecked) {
            if(isChecked && (!cbP0267.isChecked() && !cbP0268.isChecked() && !cbP0269.isChecked() && !cbP02610.isChecked() && !cbP02611.isChecked() && !cbP02612.isChecked())){
            	inCg027.setRelevancia(true);
//				inP0028.setRelevancia(false);
//				inP0029_1.setRelevancia(false);
//				inP0029_2.setRelevancia(false);
//				inP0029_3.setRelevancia(false);
//				inP0029_4.setRelevancia(false);
//				inP0029_5.setRelevancia(false);
//				inP0029_6.setRelevancia(false);
              }				
			}
		});
		
		cbP0262.setOnCheckedChangeListener(new OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean isChecked) {
            if(isChecked && (!cbP0267.isChecked() && !cbP0268.isChecked() && !cbP0269.isChecked() && !cbP02610.isChecked() && !cbP02611.isChecked() && !cbP02612.isChecked())){
            	inCg027.setRelevancia(true);
//				inP0028.setRelevancia(false);
//				inP0029_1.setRelevancia(false);
//				inP0029_2.setRelevancia(false);
//				inP0029_3.setRelevancia(false);
//				inP0029_4.setRelevancia(false);
//				inP0029_5.setRelevancia(false);
//				inP0029_6.setRelevancia(false);
              }				
			}
		});

		cbP0263.setOnCheckedChangeListener(new OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean isChecked) {
            if(isChecked && (!cbP0267.isChecked() && !cbP0268.isChecked() && !cbP0269.isChecked() && !cbP02610.isChecked() && !cbP02611.isChecked() && !cbP02612.isChecked())){
            	inCg027.setRelevancia(true);
//				inP0028.setRelevancia(false);
//				inP0029_1.setRelevancia(false);
//				inP0029_2.setRelevancia(false);
//				inP0029_3.setRelevancia(false);
//				inP0029_4.setRelevancia(false);
//				inP0029_5.setRelevancia(false);
//				inP0029_6.setRelevancia(false);
              }				
			}
		});
		
		cbP0264.setOnCheckedChangeListener(new OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean isChecked) {
            if(isChecked && (!cbP0267.isChecked() && !cbP0268.isChecked() && !cbP0269.isChecked() && !cbP02610.isChecked() && !cbP02611.isChecked() && !cbP02612.isChecked())){
            	inCg027.setRelevancia(true);
//				inP0028.setRelevancia(false);
//				inP0029_1.setRelevancia(false);
//				inP0029_2.setRelevancia(false);
//				inP0029_3.setRelevancia(false);
//				inP0029_4.setRelevancia(false);
//				inP0029_5.setRelevancia(false);
//				inP0029_6.setRelevancia(false);
              }				
			}
		});
		
		cbP0265.setOnCheckedChangeListener(new OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean isChecked) {
            if(isChecked && (!cbP0267.isChecked() && !cbP0268.isChecked() && !cbP0269.isChecked() && !cbP02610.isChecked() && !cbP02611.isChecked() && !cbP02612.isChecked())){
            	inCg027.setRelevancia(true);
//				inP0028.setRelevancia(false);
//				inP0029_1.setRelevancia(false);
//				inP0029_2.setRelevancia(false);
//				inP0029_3.setRelevancia(false);
//				inP0029_4.setRelevancia(false);
//				inP0029_5.setRelevancia(false);
//				inP0029_6.setRelevancia(false);
              }				
			}
		});
		/*
		cbP0266.setOnCheckedChangeListener(new OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean isChecked) {
            if(isChecked && (!cbP0267.isChecked() && !cbP0268.isChecked() && !cbP0269.isChecked() && !cbP02610.isChecked() && !cbP02611.isChecked() && !cbP02612.isChecked())){
            	inCg027.setRelevancia(true);
				inP0028.setRelevancia(false);
				inP0029_1.setRelevancia(false);
				inP0029_2.setRelevancia(false);
				inP0029_3.setRelevancia(false);
				inP0029_4.setRelevancia(false);
				inP0029_5.setRelevancia(false);
				inP0029_6.setRelevancia(false);
              }				
			}
		});
		*/
		cbP0267.setOnCheckedChangeListener(new OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean isChecked) {

            if(isChecked){
            	inCg027.setRelevancia(false);
//				inP0028.setRelevancia(true);
//				inP0029_1.setRelevancia(true);
//				inP0029_2.setRelevancia(true);
//				inP0029_3.setRelevancia(true);
//				inP0029_4.setRelevancia(true);
//				inP0029_5.setRelevancia(true);
//				inP0029_6.setRelevancia(true);
              }
             else{
            	if (!cbP0268.isChecked() && !cbP0269.isChecked() && !cbP02610.isChecked() && !cbP02611.isChecked() && !cbP02612.isChecked()){ 	 
            	 	inCg027.setRelevancia(true);
//					inP0028.setRelevancia(false);
//					inP0029_1.setRelevancia(false);
//					inP0029_2.setRelevancia(false);
//					inP0029_3.setRelevancia(false);
//					inP0029_4.setRelevancia(false);
//					inP0029_5.setRelevancia(false);
//					inP0029_6.setRelevancia(false);
            	}
             }
				
			}
		});
		
		cbP0268.setOnCheckedChangeListener(new OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean isChecked) {

            if(isChecked){
            	inCg027.setRelevancia(false);
//				inP0028.setRelevancia(true);
//				inP0029_1.setRelevancia(true);
//				inP0029_2.setRelevancia(true);
//				inP0029_3.setRelevancia(true);
//				inP0029_4.setRelevancia(true);
//				inP0029_5.setRelevancia(true);
//				inP0029_6.setRelevancia(true);
              }
             else{
            	if (!cbP0267.isChecked() && !cbP0269.isChecked() && !cbP02610.isChecked() && !cbP02611.isChecked() && !cbP02612.isChecked()){ 	 
            	 	inCg027.setRelevancia(true);
//					inP0028.setRelevancia(false);
//					inP0029_1.setRelevancia(false);
//					inP0029_2.setRelevancia(false);
//					inP0029_3.setRelevancia(false);
//					inP0029_4.setRelevancia(false);
//					inP0029_5.setRelevancia(false);
//					inP0029_6.setRelevancia(false);
            	}
             }
				
			}
		});

		
		cbP0269.setOnCheckedChangeListener(new OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean isChecked) {

            if(isChecked){
            	inCg027.setRelevancia(false);
//				inP0028.setRelevancia(true);
//				inP0029_1.setRelevancia(true);
//				inP0029_2.setRelevancia(true);
//				inP0029_3.setRelevancia(true);
//				inP0029_4.setRelevancia(true);
//				inP0029_5.setRelevancia(true);
//				inP0029_6.setRelevancia(true);
              }
             else{
            	if (!cbP0267.isChecked() && !cbP0268.isChecked() && !cbP02610.isChecked() && !cbP02611.isChecked() && !cbP02612.isChecked()){ 	 
            	 	inCg027.setRelevancia(true);
//					inP0028.setRelevancia(false);
//					inP0029_1.setRelevancia(false);
//					inP0029_2.setRelevancia(false);
//					inP0029_3.setRelevancia(false);
//					inP0029_4.setRelevancia(false);
//					inP0029_5.setRelevancia(false);
//					inP0029_6.setRelevancia(false);
            	}
             }
				
			}
		});

		cbP02610.setOnCheckedChangeListener(new OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean isChecked) {

            if(isChecked){
            	inCg027.setRelevancia(false);
//				inP0028.setRelevancia(true);
//				inP0029_1.setRelevancia(true);
//				inP0029_2.setRelevancia(true);
//				inP0029_3.setRelevancia(true);
//				inP0029_4.setRelevancia(true);
//				inP0029_5.setRelevancia(true);
//				inP0029_6.setRelevancia(true);
              }
             else{
            	if (!cbP0267.isChecked() && !cbP0268.isChecked() && !cbP0269.isChecked() && !cbP02611.isChecked() && !cbP02612.isChecked()){ 	 
            	 	inCg027.setRelevancia(true);
//					inP0028.setRelevancia(false);
//					inP0029_1.setRelevancia(false);
//					inP0029_2.setRelevancia(false);
//					inP0029_3.setRelevancia(false);
//					inP0029_4.setRelevancia(false);
//					inP0029_5.setRelevancia(false);
//					inP0029_6.setRelevancia(false);
            	}
             }
				
			}
		});
		
		cbP02611.setOnCheckedChangeListener(new OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean isChecked) {

            if(isChecked){
            	inCg027.setRelevancia(false);
//				inP0028.setRelevancia(true);
//				inP0029_1.setRelevancia(true);
//				inP0029_2.setRelevancia(true);
//				inP0029_3.setRelevancia(true);
//				inP0029_4.setRelevancia(true);
//				inP0029_5.setRelevancia(true);
//				inP0029_6.setRelevancia(true);
              }
             else{
            	if (cbP0267.isChecked() && !cbP0268.isChecked() && !cbP0269.isChecked() && !cbP02610.isChecked() && !cbP02612.isChecked()){ 	 
            	 	inCg027.setRelevancia(true);
//					inP0028.setRelevancia(false);
//					inP0029_1.setRelevancia(false);
//					inP0029_2.setRelevancia(false);
//					inP0029_3.setRelevancia(false);
//					inP0029_4.setRelevancia(false);
//					inP0029_5.setRelevancia(false);
//					inP0029_6.setRelevancia(false);
            	}
             }
				
			}
		});
		
		cbP02613.setOnCheckedChangeListener(new OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean isChecked) {
            if(isChecked && (!cbP0267.isChecked() && !cbP0268.isChecked() && !cbP0269.isChecked() && !cbP02610.isChecked() && !cbP02611.isChecked() && !cbP02612.isChecked())){
            	inCg027.setRelevancia(true);
//				inP0028.setRelevancia(false);
//				inP0029_1.setRelevancia(false);
//				inP0029_2.setRelevancia(false);
//				inP0029_3.setRelevancia(false);
//				inP0029_4.setRelevancia(false);
//				inP0029_5.setRelevancia(false);
//				inP0029_6.setRelevancia(false);
              }				
			}
		});
		/*
		cbP02612.setOnCheckedChangeListener(new OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean isChecked) {

            if(isChecked){
            	inCg027.setRelevancia(false);
				inP0028.setRelevancia(true);
				inP0029_1.setRelevancia(true);
				inP0029_2.setRelevancia(true);
				inP0029_3.setRelevancia(true);
				inP0029_4.setRelevancia(true);
				inP0029_5.setRelevancia(true);
				inP0029_6.setRelevancia(true);
              }
             else{
            	if (cbP0267.isChecked() && !cbP0268.isChecked() && !cbP0269.isChecked() && !cbP02610.isChecked() && !cbP02611.isChecked()){ 	 
            	 	inCg027.setRelevancia(true);
					inP0028.setRelevancia(false);
					inP0029_1.setRelevancia(false);
					inP0029_2.setRelevancia(false);
					inP0029_3.setRelevancia(false);
					inP0029_4.setRelevancia(false);
					inP0029_5.setRelevancia(false);
					inP0029_6.setRelevancia(false);
            	}
             }
				
			}
		});
		*/
		inCg026.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if ((valor.equals("6") ) && (!cbP0267.isChecked() && !cbP0268.isChecked() && !cbP0269.isChecked() && !cbP02610.isChecked() && !cbP02611.isChecked() && !cbP02612.isChecked())) {
					    inCg027.setRelevancia(true);
//						inP0028.setRelevancia(false);
//						inP0029_1.setRelevancia(false);
//						inP0029_2.setRelevancia(false);
//						inP0029_3.setRelevancia(false);
//						inP0029_4.setRelevancia(false);
//						inP0029_5.setRelevancia(false);
//						inP0029_6.setRelevancia(false);
		              }
				
				if (valor.equals("12") ) {
					inCg027.setRelevancia(false);
//					inP0028.setRelevancia(true);
//					inP0029_1.setRelevancia(true);
//					inP0029_2.setRelevancia(true);
//					inP0029_3.setRelevancia(true);
//					inP0029_4.setRelevancia(true);
//					inP0029_5.setRelevancia(true);
//					inP0029_6.setRelevancia(true);
	              }
				
				
				}
		});

/*
		cbP02611.setOnCheckedChangeListener(new OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean isChecked) {

            if(isChecked){
            	inCg027.setRelevancia(false);
				inP0028.setRelevancia(true);
				inP0029_1.setRelevancia(true);
				inP0029_2.setRelevancia(true);
				inP0029_3.setRelevancia(true);
				inP0029_4.setRelevancia(true);
				inP0029_5.setRelevancia(true);
				inP0029_6.setRelevancia(true);
              }
             else{
            	if (!cbP0266.isChecked() && !cbP0267.isChecked() && !cbP0268.isChecked() && !cbP0269.isChecked() && !cbP02610.isChecked()){ 	 
            	 	inCg027.setRelevancia(true);
					inP0028.setRelevancia(false);
					inP0029_1.setRelevancia(false);
					inP0029_2.setRelevancia(false);
					inP0029_3.setRelevancia(false);
					inP0029_4.setRelevancia(false);
					inP0029_5.setRelevancia(false);
					inP0029_6.setRelevancia(false);
            	}
             }
				
			}
		}); 
		
	*/	
		f1.agregar(inCg026);
		
		/*
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
					@Override
					public void onCambioValor(String valor) throws Exception {
						if (valor.equals("6") || valor.equals("7") || valor.equals("8") || valor.equals("9") || valor.equals("10")){
							inCg027.setRelevancia(false);
							inP0028.setRelevancia(true);
							inP0029_1.setRelevancia(true);
							inP0029_2.setRelevancia(true);
							inP0029_3.setRelevancia(true);
							inP0029_4.setRelevancia(true);
							inP0029_5.setRelevancia(true);
							inP0029_6.setRelevancia(true);
						} else { 
							inCg027.setRelevancia(true);
							inP0028.setRelevancia(false);
							inP0029_1.setRelevancia(false);
							inP0029_2.setRelevancia(false);
							inP0029_3.setRelevancia(false);
							inP0029_4.setRelevancia(false);
							inP0029_5.setRelevancia(false);
							inP0029_6.setRelevancia(false);
						}
					}
					
		});
*/
		
		cg027 = new CheckGroupOtherField(getActivity(), "0", altoComponente+15, 740);
		inCg027 = new CheckGroupOtherFieldInput(cg027);
		inCg027
		.agregar("1", "Se encuentra lejos", "P27_1")
		.agregar("2", "Por maltrato del personal administrativo y/o autoridad de justicia", "P27_2")
		.agregar("3", "Falta de tiempo", "P27_3")
		.agregar("4", "No tenía pruebas", "P27_4")
		.agregar("5", "Hay corrupción", "P27_5")
		.agregar("6", "Elevado costo económico", "P27_6")
		.agregarOtro("7","Otro (especifique):","P27_7", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P27", "1");
			}			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P27", "1", valor);				
			}
		})
		;
		
		f1.agregar(inCg027);
		
		rgP0028 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		inP0028 = new RadioGroupOtherFieldInput(rgP0028)
//		.agregar("1", "Concluyó con decisión favorable?")
//		.agregar("2", "Concluyó con decisión desfavorable?")
//		.agregar("3", "Se encuentra en primera instancia?")
//		.agregar("4", "En la primera decisión judicial ha sido apelada?")
//		.agregar("5", "En la segunda decisión judicial ha sido impugnada?")
//		.agregar("6", "Fue abandonado?")		
//		.agregarOtro("7",getResources().getString(R.string.campoena01b_cap_10p4_7) ,new Input1Listener() {			
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P28", "1"); 
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01BService.guardarOtrosHogar(hogar, "P28", "1", valor); 
//			}
//		});		
//		f1.agregar("P28", inP0028);
		
		rgP0029_1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		inP0029_1 = new RadioGroupOtherFieldInput(rgP0029_1)
//		.agregar("1", "Nada?")
//		.agregar("2", "Poco?")
//		.agregar("3", "Suficiente?")
//		.agregar("4", "Bastante?")
//		.agregar("5", "No sabe");		
//		f1.agregar("P29_1", inP0029_1);
		
		rgP0029_2 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		inP0029_2 = new RadioGroupOtherFieldInput(rgP0029_2)
//		.agregar("1", "Nada?")
//		.agregar("2", "Poco?")
//		.agregar("3", "Suficiente?")
//		.agregar("4", "Bastante?")
//		.agregar("5", "No sabe");		
//		f1.agregar("P29_2", inP0029_2);
		
		rgP0029_3 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		inP0029_3 = new RadioGroupOtherFieldInput(rgP0029_3)
//		.agregar("1", "Nada?")
//		.agregar("2", "Poco?")
//		.agregar("3", "Suficiente?")
//		.agregar("4", "Bastante?")
//		.agregar("5", "No sabe");		
//		f1.agregar("P29_3", inP0029_3);
		
		rgP0029_4 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		inP0029_4 = new RadioGroupOtherFieldInput(rgP0029_4)
//		.agregar("1", "Nada?")
//		.agregar("2", "Poco?")
//		.agregar("3", "Suficiente?")
//		.agregar("4", "Bastante?")
//		.agregar("5", "No sabe");		
//		f1.agregar("P29_4", inP0029_4);
		
		rgP0029_5 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		inP0029_5 = new RadioGroupOtherFieldInput(rgP0029_5)
//		.agregar("1", "Nada?")
//		.agregar("2", "Poco?")
//		.agregar("3", "Suficiente?")
//		.agregar("4", "Bastante?")
//		.agregar("5", "No sabe");		
//		f1.agregar("P29_5", inP0029_5);
		
		rgP0029_6 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		inP0029_6 = new RadioGroupOtherFieldInput(rgP0029_6)
//		.agregar("1", "Nada?")
//		.agregar("2", "Poco?")
//		.agregar("3", "Suficiente?")
//		.agregar("4", "Bastante?")
//		.agregar("5", "No sabe");		
//		f1.agregar("P29_6", inP0029_6);
		
		f1.setRequeridoInicial(true);
		
		// MODULO SUSALUD
//		if(Configuracion.nANHO>=2026 && mes>=10){
//		rgP30a = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_30a_1,R.string.campoena01b_cap_30a_2).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
//		inP30a = new RadioGroupOtherFieldInput(rgP30a)
//		.setOnCambioValorListener(new OnCambioValor1Listener() {			
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				boolean r = valor.equals("2");
//				inP30b.setRelevancia(!r);
//				
//			}
//		})		;
//		f.agregar("P30A", inP30a);
//		
//		rgP30b = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		inP30b = new RadioGroupOtherFieldInput(rgP30b);		
//		inP30b.agregar("1", "Brindar atención de salud a las personas aseguradas");
//		inP30b.agregar("2", "Proteger los derechos de las personas que reciben servicios de salud");	
//		inP30b.agregar("3", "Sancionar a los médicos");	
//		inP30b.agregar("4", "Pagar o financiar las atenciones de salud");	
//		inP30b.agregarOtro("5", "Otro: Especificar", new Input1Listener() {			
//					@Override
//					public String onSetValor() throws Exception {
//						//return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558C1", "3");
//						return enaho01BService.findDescripcionOtrosHogarById(hogar, "P30B", "5");
//					}
//					
//					@Override
//					public void onGuardar(String valor) throws Exception {
//						//enaho01AService.guardarOtrosPersona(miembro, "P558C1", "3", valor);
//						enaho01BService.guardarOtrosHogar(hogar, "P30B", "5", valor);
//					}
//				});		
//		inP30b.agregar("6", "NO SABE");
//		f.agregar("P30B",inP30b);
//		
//		cg030c = new CheckGroupOtherField(getActivity(), "0", altoComponente+15, 800);
//		inCg030c = new CheckGroupOtherFieldInput(cg030c);		
//		inCg030c
//		.agregar("1", "Derecho al acceso a los servicios de salud.", "P30C_1")
//		.agregar("2", "Derecho al acceso a la información de salud.", "P30C_2")
//		.agregar("3", "Derecho a la Atención y Recuperación en Salud.", "P30C_3")
//		.agregar("4", "Derecho a que le expliquen y le pidan autorización antes que le hagan un procedimiento u operación.", "P30C_4")
//		.agregar("5", "¿Subprefecto/Tnte. Gobernador?", "P30C_5")
//		.agregarOtro("6","Otro (especifique)","P30C_6", new Input1Listener() {			
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P30C", "6");
//			}			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01BService.guardarOtrosHogar(hogar, "P30C", "6", valor);				
//			}
//		})
//		.agregarExclusivo("7", "NO SABE", "P30C_7")
//		.setEtiquetaCorta("P30C")
//		//.setRequerido(true)
//		;		
//		f.agregar(inCg030c);
//		}
		//PERCEPCION DEL HOGAR
		g030 = new GrupoInputImpl(null);
		rgP0032 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_30p32_1,R.string.campoena01b_cap_30p32_2,R.string.campoena01b_cap_30p32_3,R.string.campoena01b_cap_30p32_4).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP0032 = new RadioGroupOtherFieldInput(rgP0032);
		g030.agregar(inP0032);
		f.agregar("P32", inP0032);

		rgP0331 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_30p331,R.string.campoena01a_cap_30p332,R.string.campoena01a_cap_30p333).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP0331 = new RadioGroupOtherFieldInput(rgP0331);
		g030.agregar(inP0331);
		f.agregar("P33_1", inP0331);
		
		rgP0332 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_30p331,R.string.campoena01a_cap_30p332,R.string.campoena01a_cap_30p333).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP0332 = new RadioGroupOtherFieldInput(rgP0332)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if (!valor.equals("1")) inP0034.setRelevancia(false);
				else inP0034.setRelevancia(true);
			}
			
		})
		;
		
		g030.agregar(inP0332);
		f.agregar("P33_2", inP0332);		
				
		rgP0034 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP0034 = new RadioGroupOtherFieldInput(rgP0034)
		.agregar("1", getResources().getString(R.string.campoena01b_cap_30p34_1))
		.agregar("2", getResources().getString(R.string.campoena01b_cap_30p34_2))
		.agregar("3", getResources().getString(R.string.campoena01b_cap_30p34_3))
		.agregar("4", getResources().getString(R.string.campoena01b_cap_30p34_4))
		.agregar("5", getResources().getString(R.string.campoena01b_cap_30p34_5))
		.agregar("6", getResources().getString(R.string.campoena01b_cap_30p34_6))
		.agregar("7", getResources().getString(R.string.campoena01b_cap_30p34_7))
		.agregarOtro("8",getResources().getString(R.string.campoena01b_cap_30p34_8) ,new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P34", "1"); 
			}			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P34", "1", valor); 
			}
		})
		
		;
		f.agregar("P34", inP0034);
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,PercepcionHogarFragment1.this);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,PercepcionHogarFragment1.this);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);			
		} else {
			inFechaCap = new FechaCapituloInput(getActivity(),altoComponente);
			f.agregar("FECHA01B_B", inFechaCap);
		}
		
		
		
		/*
		dtEntrevista = new DateTimeField(getActivity(), TIPO_DIALOGO.FECHA).size(altoComponente, 300).readOnly();
		inEntrevista = new DateTimeFieldInput(dtEntrevista)
		.setNombreDia("DIA").setNombreMes("MES").setNombreAnho("AÑO")
		;
		f.agregar(inEntrevista);
		*/
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
				
		LinearLayout q25; 
		LinearLayout q26;
		LinearLayout q27;
		LinearLayout q28;
		LinearLayout q29;
		LinearLayout q29_1 = createQuestionSection(R.string.campoena01b_cap_20p29_1,Gravity.START|Gravity.CENTER_VERTICAL, rgP0029_1);
		LinearLayout q29_2 = createQuestionSection(R.string.campoena01b_cap_20p29_2,Gravity.START|Gravity.CENTER_VERTICAL, rgP0029_2);
		LinearLayout q29_3 = createQuestionSection(R.string.campoena01b_cap_20p29_3,Gravity.START|Gravity.CENTER_VERTICAL, rgP0029_3);
		LinearLayout q29_4 = createQuestionSection(R.string.campoena01b_cap_20p29_4,Gravity.START|Gravity.CENTER_VERTICAL, rgP0029_4);
		LinearLayout q29_5 = createQuestionSection(R.string.campoena01b_cap_20p29_5,Gravity.START|Gravity.CENTER_VERTICAL, rgP0029_5);		
		LinearLayout q29_6 = createQuestionSection(R.string.campoena01b_cap_20p29_6,Gravity.START|Gravity.CENTER_VERTICAL, rgP0029_6);
		LinearLayout lyAcceso;
		
		LabelComponent lblSubTitulo = EnahoUtil.getSubTituloCapitulo(this.getActivity(),R.string.campoena01b_acceso);		
		contenedor.addView((lyAcceso = createQuestionSection(lblSubTitulo)));		
		
		//ACCESO A JUSTICIA
		contenedor.addView(q25=createQuestionSection(R.string.campoena01b_cap_20p25,Gravity.START|Gravity.CENTER_VERTICAL, spnP25));
		contenedor.addView(q26=createQuestionSection(R.string.campoena01b_cap_20p26,Gravity.START|Gravity.CENTER_VERTICAL, cg026));
		contenedor.addView(q27=createQuestionSection(R.string.campoena01b_cap_20p27,Gravity.START|Gravity.CENTER_VERTICAL, cg027));
		//contenedor.addView(q28=createQuestionSection(R.string.campoena01b_cap_20p28,Gravity.START|Gravity.CENTER_VERTICAL, rgP0028));
		//contenedor.addView(q29=createQuestionSection(R.string.campoena01b_cap_20p29,Gravity.START|Gravity.CENTER_VERTICAL,q29_1,q29_2,q29_3,q29_4,q29_5,q29_6));
		//inP25.setContenedor(new ContenedorGoneView(lyAcceso,q25,q26,q27,q28,q29));
		inP25.setContenedor(new ContenedorGoneView(lyAcceso,q25,q26,q27));
		inCg027.setContenedor(new ContenedorGoneView(q27));
		//inP0028.setContenedor(new ContenedorGoneView(q28));
		//inP0029_1.setContenedor(new ContenedorGoneView(q29));
		
		
//		if(Configuracion.nANHO>=2026 && mes>=10){
//		//SUSALUD
//		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.campoena01b_cap_title_susalud));
//		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_30a,Gravity.START|Gravity.CENTER_VERTICAL, rgP30a));
//		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_30b,Gravity.START|Gravity.CENTER_VERTICAL, rgP30b));
//		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_30c,Gravity.START|Gravity.CENTER_VERTICAL, cg030c));
//		}
		
		//PERCEPCION DEL HOGAR
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.campoena01b_cap_30));
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.campoena01b_cap_30_hint));
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_30p32,Gravity.START|Gravity.CENTER_VERTICAL, rgP0032));
		LinearLayout q331 = createQuestionSection(R.string.campoena01b_cap_30p33_1,Gravity.START|Gravity.CENTER_VERTICAL,rgP0331); 
		LinearLayout q332 = createQuestionSection(R.string.campoena01b_cap_30p33_2,Gravity.START|Gravity.CENTER_VERTICAL,rgP0332);
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_30p33,
				Gravity.START|Gravity.CENTER_VERTICAL,q331,q332));
		LinearLayout lyp34;
		contenedor.addView(lyp34 = createQuestionSection(R.string.campoena01b_cap_30p34,Gravity.START|Gravity.CENTER_VERTICAL,rgP0034));
		inP0034.setContenedor(new ContenedorGoneView(lyp34));
		
		LinearLayout ly = new LinearLayout(getActivity());
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			contenedor.addView(ly = createQuestionSection(R.string.fecha_entrevista,gridFecha_HoraIni.component()));
			inFecha.setContenedor(new ContenedorGoneView(ly)); // Modo DIGITADOR.docx
		}
		
	}
	
//	@Override
//	public boolean preCargarDatos(boolean adelantar) throws Exception {		
//		if(adelantar) {		
//			hogar = this.getActivityParent().getHogar();
//			CAMPOENA01B_B e = enaho01BService.findCap01BBEntity(hogar);
//			if (e==null) e = new CAMPOENA01B_B();			
//			if (e==null || e.NoTieneFechaCap1B()) {
//				Calendar fecha = Calendar.getInstance();
//				e.año=String.valueOf(fecha.get(Calendar.YEAR));
//				e.mes=String.valueOf(fecha.get(Calendar.MONTH)+1);
//				e.dia=String.valueOf(fecha.get(Calendar.DAY_OF_MONTH));			
//			}		
//			cap01BC = enaho01BService.findCap01BCEntity(hogar);
//			entityToFormulario(e, f);
//		}
//		return true;
//	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		hogar = this.getActivityParent().getHogar();
		//conglomerado = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
		//mes = Integer.parseInt(conglomerado.mes);
		
		
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,hogar)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
		return super.preCargarDatos(adelantar);
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		CAMPOENA01B_B e = enaho01BService.findCap01BBEntity(hogar);
		CAMPOENA01B_C e1 = enaho01BService.findCap01BCEntity(hogar);
		if (e==null) e = new CAMPOENA01B_B();
		if (e1==null) e1 = new CAMPOENA01B_C();
		/*
		if (e==null || e.NoTieneFechaCap1B()) {
			Calendar fecha = Calendar.getInstance();
			e.año=String.valueOf(fecha.get(Calendar.YEAR));
			e.mes=String.valueOf(fecha.get(Calendar.MONTH)+1);
			e.dia=String.valueOf(fecha.get(Calendar.DAY_OF_MONTH));			
		}
		*/		
		cap01BC = enaho01BService.findCap01BCEntity(hogar);
		entityToFormulario(e, f);
		
		inP25.limpiarItems();
		
		if (e1.p24_1!=null && e1.p24_1.equals("1")) inP25.agregar("1","Pensión de Alimentos");
		if (e1.p24_2!=null && e1.p24_2.equals("1")) inP25.agregar("2","Tenencia de Menor (patria potestad)");
		if (e1.p24_3!=null && e1.p24_3.equals("1")) inP25.agregar("3","Régimen de Visitas");
		if (e1.p24_4!=null && e1.p24_4.equals("1")) inP25.agregar("4","Desalojo");
		if (e1.p24_5!=null && e1.p24_5.equals("1")) inP25.agregar("5","Indemnización");
		if (e1.p24_6!=null && e1.p24_6.equals("1")) inP25.agregar("6","División y partición de Bienes");
		if (e1.p24_7!=null && e1.p24_7.equals("1")) inP25.agregar("7","Violencia Familiar");
		if (e1.p24_8!=null && e1.p24_8.equals("1")) inP25.agregar("8","Robo, hurto");
		if (e1.p24_9!=null && e1.p24_9.equals("1")) inP25.agregar("9","Violación sexual");
		if (e1.p24_10!=null && e1.p24_10.equals("1")) inP25.agregar("10", enaho01BService.findDescripcionOtrosHogarById(hogar, "P24", "10"));
		if (e1.p24_11!=null && e1.p24_11.equals("1")) inP25.agregar("11", enaho01BService.findDescripcionOtrosHogarById(hogar, "P24", "11"));
		Log.d("inp25:",""+inP25.getTamanho());
		if (inP25.getTamanho() > 0 ) {
			entityToFormulario(e1, f1);
			inP25.setRelevancia(true);
			inCg026.setRelevancia(true);
		} else {
			inP25.setRelevancia(false);
			inCg026.setRelevancia(false);
			inCg027.setRelevancia(false);
//			inP0028.setRelevancia(false);
//			inP0029_1.setRelevancia(false);
//			inP0029_2.setRelevancia(false);
//			inP0029_3.setRelevancia(false);
//			inP0029_4.setRelevancia(false);
//			inP0029_5.setRelevancia(false);
//			inP0029_6.setRelevancia(false);
		}
				
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			inFecha.setRelevancia(true);
			if(e==null || e.fecha01b_b ==null || e.fecha01b_b.isEmpty()) {
				Date fecha2 = hogarService.findFechaEntrevista(hogar);
				String hora = hogarService.findHoraEntrevista(hogar);
				txtFecha.setValue(fecha2);
				inHora.setValor(hora);
			} else {
				Date fecha2 =DateUtil.StringToDate(e.fecha01b_b, Configuracion.PATRON_FECHA_CAPITULO);
				//Date fecha2 = hogarService.findFechaEntrevista(hogar);
				Calendar fechaTemp = Calendar.getInstance();
				fechaTemp.setTime(fecha2);
				txtFecha.setValue(fecha2);				
				inHora.setValor(fechaTemp.get(Calendar.HOUR_OF_DAY) + ":" + fechaTemp.get(Calendar.MINUTE));
			}			
		} else {
			inFecha = null; inHora=null;
			inFechaCap.actualizarValor(new FechaReferenciaListener() {				
				@Override
				public Date getFechaReferencia() throws Exception {					
					return hogarService.getFechaReferenciaParaRecuperaciones(getActivity(),hogar);
				}
			});
		} // Modo DIGITADOR.docx		
	
	}


	@Override
	public boolean grabarOrThrow() throws Exception {		
		return f.guardar() && f1.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar() && f1.guardarSinValidar() ;
	}
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - PERCEPCION DEL HOGAR";
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01B(miembro, "01B", "03", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}

}
