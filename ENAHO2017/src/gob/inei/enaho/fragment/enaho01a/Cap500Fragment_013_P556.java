package gob.inei.enaho.fragment.enaho01a;


import java.util.Date;
import java.util.List;

import android.widget.LinearLayout;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.GridFormComponent.Valor;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.GridFormComponentRestriccion;
import gob.inei.dnce.listeners.OnGuardarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P556Dialog;
import gob.inei.enaho.fragment.enaho01a.dialog.P556Item8Dialog;
import gob.inei.enaho.fragment.enaho01a.saltos.CuadroE;
import gob.inei.enaho.fragment.enaho01a.saltos.CuadroG;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500B;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap700CEntity;
import gob.inei.enaho.model.entity.Cap700DEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap500Fragment_013_P556 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_13";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	private GridFormComponent gridP556;
	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500B cap;
	
	private LinearLayout ly556;
	
//	private Data p556_8 = null;
//	
//	private final int OCURRENCIA_MINIMA_556_8 = 10;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
	}
	
	@Override
	protected void buildFields() throws Exception {
		
		miembro = getActivityParent().getMiembro();
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);				
				reg.agregar("COMPLETO", "1");				
				enaho01AService.guardarCap500B(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
			
		// TODO Inicializar componentes aquí
//		TipoCuestionario t = EnahoUtil.aplicarCuestionario(getActivity(), miembro);
		
		gridP556 = new GridFormComponent(this, altoComponente, 800,  P556Dialog.class);
				
		boolean mostrarDialogo;
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			mostrarDialogo = false;
		}
		else {
			mostrarDialogo = true;
		}
		gridP556.agregar("1", R.string.campoena01a_cap_500p556_1, new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));
		gridP556.agregar("2", R.string.campoena01a_cap_500p556_2, new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));
		gridP556.agregar("3", R.string.campoena01a_cap_500p556_3, new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));
		gridP556.agregar("4", R.string.campoena01a_cap_500p556_4, new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));
		gridP556.agregar("5", R.string.campoena01a_cap_500p556_5, new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));
		
		gridP556.agregar("6", R.string.campoena01a_cap_500p556_6, new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));	
		gridP556.agregar("7", R.string.campoena01a_cap_500p556_7, new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));
		
		gridP556.agregar("8", R.string.campoena01a_cap_500p556_8, new OpcionesGridForm().setClaseDialogo(P556Item8Dialog.class));
		
//		p556_8 = gridP556.agregarEspecifique("8", R.string.campoena01a_cap_500p556_8, 
//				new OpcionesGridForm().setBoton(crearBotonSondeoSeleccionar("556", "08",null)).setAgregarEspecifiqueLectura(true) 
//				);
			
		/*
		final String texto556_8 =  "8. "+getResources().getString(R.string.campoena01a_cap_500p556_8);
		LabelComponent lbl = new LabelComponent(this.getActivity())
		.size(2*altoComponente, LinearLayout.LayoutParams.MATCH_PARENT)
		.textSize(20)		
		.centrar().negrita().colorFondo(R.color.griscabece)
		.text(texto556_8)
		;
		gridP556.addComponent(lbl);
		ButtonComponent btn = new ButtonComponent(getActivity());
		btn.setText("Abrir");
		btn.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View arg0) {
				P556Item8Dialog d = new P556Item8Dialog(miembro,Cap500Fragment_013_P556.this.getCuestionarioContext(),Cap500Fragment_013_P556.this);
				d.setTitulo(texto556_8);
				FragmentManager fm = getFragmentManager();
				d.show(fm, "dialog");
			}
		});
		gridP556.addComponent(btn);
		*/
		
		if(!EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			gridP556.agregarEspecifique("9", R.string.campoena01a_cap_500p556_9);
		}
						
		gridP556.setRequerido(true);
		
		gridP556.setOnGuardar(new OnGuardarPregunta() {
			@Override
			public void onGuardar(Pregunta pregunta, boolean limpiar) throws Exception {
				
				String codigo = pregunta.getCodigo();
				String valor = pregunta.getRespuesta().getValor();
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);				
				reg.agregar("COMPLETO", "1");
				reg.agregar("P556"+codigo+"A", valor);
				
				String especifique = pregunta.getEspecifique();				
				if(limpiar) {
					reg.agregar("P556"+codigo+"B", (String) null);
					reg.agregar("P556"+codigo+"C", (String) null);
					
					if (codigo.equals("3")) {
						reg.agregar("P556"+codigo+"C1", (String) null);
					}
					
					reg.agregar("P556"+codigo+"D", (String) null);
					reg.agregar("P556"+codigo+"E", (String) null);
					
					if (codigo.equals("3")) {
						reg.agregar("P556"+codigo+"F", (String) null);
						reg.agregar("P556"+codigo+"G", (String) null);
					}
					
					if(codigo.equals("8")) {
						for(int i=10;i<=15;i++) {
							reg.agregar("P556"+i+"A", (String) null);
							reg.agregar("P556"+i+"B", (String) null);
							reg.agregar("P556"+i+"C", (String) null);
							reg.agregar("P556"+i+"D", (String) null);
							reg.agregar("P556"+i+"E", (String) null);
						}
						enaho01AService.guardarOtrosPersona(miembro, "P556", "15", null);
						
						if(EnahoUtil.aplicarCuestionarioCovid(getActivity(), miembro)) {	
							for(int i=16;i<=P556Item8Dialog.getUltimoItem556_8(miembro.conglome);i++) {
								enaho01AService.guardarOtrosPersona(miembro,"P556"+i+"A", "0", (String) null);
								enaho01AService.guardarOtrosPersona(miembro,"P556"+i+"B", "0", (String) null);
								enaho01AService.guardarOtrosPersona(miembro,"P556"+i+"C", "0", (String) null);								
								enaho01AService.guardarOtrosPersona(miembro,"P556"+i+"D", "0", (String) null);
								enaho01AService.guardarOtrosPersona(miembro,"P556"+i+"E", "0", (String) null);
							}
						}
					}
					
					especifique = null;
				}
				
				if(pregunta.isEspecifique()) {
					
//					if(codigo.equals("8")) {
//						if(p556_8!=null) {
//							String cod = p556_8.textFieldLectura.getText().toString();
//							if(!StringUtil.esVacioONulo(cod))
//								codigo = cod; 
//							enaho01AService.eliminarOtrosPersona(miembro, "P556",OCURRENCIA_MINIMA_556_8);
//						}
//					}
					
					enaho01AService.guardarOtrosPersona(miembro, "P556", codigo, especifique);
				}
				enaho01AService.guardarCap500B(reg);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				return null;
			}

			@Override
			public void onEliminarOtroDinamico(Pregunta pregunta)
					throws Exception {
				// TODO Auto-generated method stub
				
			}
		});
		
		
		
		gridP556.setRestriccionInmediata(new GridFormComponentRestriccion() {
			
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				// TODO Auto-generated method stub
				
				if(codigo.equals("7") && valor == Valor.SI ) {
					int edad = StringUtil.StringtoInt(miembro.p208a);					
					if(edad < 50) {
							return "Por la edad no le corresponde";
						}						
				}
				
				return null;
			}
		});
		
		gridP556.setAdvertenciaInmediata(new GridFormComponentRestriccion() {			
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				
				Cap700CEntity c700c = enaho01Service.findCap700CEntity(
						miembro.conglome,
						miembro.vivienda,
						miembro.hogar
						);
				
				String c711 = miembro.p201;
				
				
				
				String mensaje = "“Verificar P556, si declaro en P710 haber recibido Ayuda de Programas Sociales No Alimentarios”.";
				
				if(c700c!=null) {
					
					Cap700DEntity p700A_04 = enaho01Service.findCap700APersonaEntity(
							miembro.conglome,
							miembro.vivienda,
							miembro.hogar,
							c711,
							"04"
							);
					
					if("4".equals(c700c.p7104) 
							&& p700A_04!=null && p700A_04.p713e.equals("1")
							&& codigo.equals("6") && valor == Valor.NO ) {
						return mensaje;						
					}
					
					
					Cap700DEntity p700A_05 = enaho01Service.findCap700APersonaEntity(
							miembro.conglome,
							miembro.vivienda,
							miembro.hogar,
							c711,
							"05"
							);					
					if("5".equals(c700c.p7105) 
							&& p700A_05!=null && p700A_05.p713e.equals("1")
							&& codigo.equals("7") && valor == Valor.NO ) {
						return mensaje;						
					}
					
					//PROBAR para 5568 = 10 y 11
					
					Cap700DEntity p700A_10 = enaho01Service.findCap700APersonaEntity(
							miembro.conglome,
							miembro.vivienda,
							miembro.hogar,
							c711,
							"10"
							);					
					if("10".equals(c700c.p71010) 
							&& p700A_10!=null && p700A_10.p713e.equals("1")
							&& codigo.equals("8") && valor == Valor.NO ) {//Especificamente subcodigo 10
						return mensaje;						
					}
					
					
					
					Cap700DEntity p700A_15 = enaho01Service.findCap700APersonaEntity(
							miembro.conglome,
							miembro.vivienda,
							miembro.hogar,
							c711,
							"15"
							);					
					if("15".equals(c700c.p71015) 
							&& p700A_15!=null && p700A_15.p713e.equals("1")
							&& codigo.equals("8") && valor == Valor.NO ) {//Especificamente subcodigo 11
						return mensaje;						
					}
					
				}
				
				return null;
			}
		});
		
		f.setRequeridoInicial(true);
		
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p556_tit));
		contenedor.addView(ly556=createQuestionSection(R.string.campoena01a_cap_500p556, gridP556.component()));
						
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();		
		
		cap = enaho01AService.findCap500BEntity(miembro);
		entityToFormulario(cap, f);
		
		//Date fecha = hogarService.getFechaEntrevista(miembro);
		Date fecha = enaho01AService.findFecha500(miembro);
		Periodo p6 = DateUtil.getUltimosMeses(6, fecha) ;
		
		replaceText(ly556, Util.getListHashMap("$",p6.getInicioFinStringNombreMes_Anho()));
		
		gridP556.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {				
				if(cap!=null)
					return cap.getValorString("P556"+it.getCodigo()+"A");
				return null;
			}
			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P556", it.getCodigo());
			}
		});
		
//		CAMPOENA01A_OTROS_PERSONA otros = enaho01AService.findOcurrenciaDesde(miembro, "P556",OCURRENCIA_MINIMA_556_8);
//		if(otros!=null) {
//			if(p556_8!=null) {
//				p556_8.textFieldLectura.setText(otros.ocurrencia);
//				p556_8.textField.setText(otros.descripcion);
//			}
//		}
		
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return gridP556.guardar();// && f.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}

	@Override
	public Integer getPaginaAnterior() throws Exception {
		CAMPOENA01A_CAP_500 cap500 = enaho01AService.findCap500Entity(miembro);		
		CuadroE e = cap500.getCuadroE(getActivity()); 
		if(e==CuadroE.P556)
			return FragmentoEnaho.CAP500_E.ordinal();
		
		CuadroG g = cap500.getCuadroG();		
		if(g==CuadroG.P556)
			return FragmentoEnaho.CAP500_G.ordinal();
		
		return super.getPaginaAnterior();
	}
	
}
