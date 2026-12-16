package gob.inei.enaho.fragment.enaho01a.dialog;

import java.sql.SQLException;
import java.util.List;

import android.os.Bundle;
import android.widget.LinearLayout;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_013_P556;
import gob.inei.enaho.model.entity.AnexoEntity;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500B;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import util.Contador;
import util.StringUtil;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion0;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class P556Item8Dialog
extends DialogFragmentComponentItem
{	

	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private GridFormComponent gridP556;	
	private Formulario f;
	
	private Cap200Entity miembro;	
	private CAMPOENA01A_CAP_500B cap;
	
	//private static final int ULTIMO_ITEM_556_8 = 28;
	
	@SuppressWarnings("unused")
	public static int getUltimoItem556_8(String conglome) throws SQLException {
		/*
		SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
		ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(conglome);
		int mes = Integer.parseInt(c.mes);
		int periodo = Integer.parseInt(c.periodo);
		*/
		if(Configuracion.nANHO<2024) {
			return 25;
		}
		else if(Configuracion.nANHO==2024) {
			return 28;
		}
		else {
			return 28;
		}
	}
		
	public P556Item8Dialog() {
		
	}

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
	}
	
	@Override
	protected void buildFields(String codigo) throws Exception {
		miembro = ((Enaho01AFragment) this.getParent()).getMiembro();
		
		CuestionarioContext context = ((Cap500Fragment_013_P556)getParent()).getCuestionarioContext();
		f = new Formulario(context);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				enaho01AService.guardarCap500B(reg);
			}
		});
		
		gridP556 = new GridFormComponent(this.getParent(), altoComponente, 600,  P556Dialog.class);
		
		boolean reducir = EnahoUtil.aplicarCuestionarioCovid(getActivity(), miembro);
		List<AnexoEntity> lista = enaho01Service.findByAnexosByCategoriaOrderByOrden("556", "08");
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			lista.clear();
		}
		
		if(reducir) {
			AnexoEntity a;
			
			/*
			a= new AnexoEntity();
			a.pregunta = "556";
			a.grupo = "08";
			a.orden = "16";
			a.descripcion = "Bono Yo Me Quedo en Casa (MIDIS)";
			lista.add(a);
			
			a= new AnexoEntity();
			a.pregunta = "556";
			a.grupo = "08";
			a.orden = "17";
			a.descripcion = "Bono Independiente (Ministerio de Trabajo)";
			lista.add(a);
			
			a= new AnexoEntity();
			a.pregunta = "556";
			a.grupo = "08";
			a.orden = "18";
			a.descripcion = "Bono Rural";
			lista.add(a);
			
			a= new AnexoEntity();
			a.pregunta = "556";
			a.grupo = "08";
			a.orden = "19";
			a.descripcion = "Bono Familiar Universal";
			lista.add(a);
			*/
			
//			a= new AnexoEntity();
//			a.pregunta = "556";
//			a.grupo = "08";
//			a.orden = "20";
//			a.descripcion = "Bono Electricidad";
//			lista.add(a);
//			
//			a= new AnexoEntity();
//			a.pregunta = "556";
//			a.grupo = "08";
//			a.orden = "21";
//			a.descripcion = "Bono Niño";
//			lista.add(a);
			
			a= new AnexoEntity();
			a.pregunta = "556";
			a.grupo = "08";
			a.orden = "22";
			a.descripcion = "Bono ONP para jubilados";
			lista.add(a);
			
			a= new AnexoEntity();
			a.pregunta = "556";
			a.grupo = "08";
			a.orden = "23";
			a.descripcion = "Programa Social Contigo";
			lista.add(a);
			
//			a= new AnexoEntity();
//			a.pregunta = "556";
//			a.grupo = "08";
//			a.orden = "24";
//			a.descripcion = "Bono Yanapay";
//			lista.add(a);
			
			a= new AnexoEntity();
			a.pregunta = "556";
			a.grupo = "08";
			a.orden = "25";
			a.descripcion = "Asistencia económica por orfandad";
			lista.add(a);
		}
		
		boolean mostrarDialogo;
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			mostrarDialogo = false;
		}
		else {
			mostrarDialogo = true;
		}
		
		for(AnexoEntity a : lista) {
			gridP556.agregar(a.getCodigo(), a.getNombre(), new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));
		}		
		
		gridP556.agregarEspecifique("15", R.string.campoena01a_cap_500p556_8, new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));
		if(getUltimoItem556_8(miembro.conglome)>25) {
			gridP556.agregarEspecifique("26", R.string.campoena01a_cap_500p556_8, new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));
			gridP556.agregarEspecifique("27", R.string.campoena01a_cap_500p556_8, new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));
			gridP556.agregarEspecifique("28", R.string.campoena01a_cap_500p556_8, new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));
		}
		
//		gridP556.setRequerido(true);
		
		final Contador c = new Contador();
		
		gridP556.setOnGuardar(new OnGuardarPregunta() {
			@Override
			public void onGuardar(Pregunta pregunta, boolean limpiar) throws Exception {									
				String codigo = pregunta.getCodigo();
				String valor = pregunta.getRespuesta().getValor();
				String especifique = pregunta.getEspecifique();
				
				if("1".equals(valor)) {
					c.n++;
				}
				
				if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity()))
					limpiar = false;
				
				if(EnahoUtil.aplicarCuestionarioCovid(getActivity(), miembro)) {
					int c = StringUtil.StringtoInt(codigo);
					if(c>15) {
						enaho01AService.guardarOtrosPersona(miembro, "P556"+codigo+"A", "0", valor);
						if(limpiar) {
							enaho01AService.guardarOtrosPersona(miembro,"P556"+codigo+"B", "0", (String) null);
							enaho01AService.guardarOtrosPersona(miembro,"P556"+codigo+"C", "0", (String) null);
							
							enaho01AService.guardarOtrosPersona(miembro,"P556"+codigo+"D", "0", (String) null);
							enaho01AService.guardarOtrosPersona(miembro,"P556"+codigo+"E", "0", (String) null);
						}
						
						if(pregunta.isEspecifique()) {
							enaho01AService.guardarOtrosPersona(miembro, "P556", codigo, especifique);
						}
						
						return ;
					}
				}
				
				f.agregar("P556"+codigo+"A", valor);				
							
				if(limpiar) {
					RegistroImpl reg = new RegistroImpl();
					reg.agregar("CONGLOME", miembro.conglome);
					reg.agregar("VIVIENDA", miembro.vivienda);
					reg.agregar("HOGAR", miembro.hogar);
					reg.agregar("CODPERSO", miembro.p201);
					reg.agregar("P556"+codigo+"B", (String) null);
					reg.agregar("P556"+codigo+"C", (String) null);						
				
					reg.agregar("P556"+codigo+"D", (String) null);
					reg.agregar("P556"+codigo+"E", (String) null);
					enaho01AService.guardarCap500B(reg);
					
					especifique = null;
				}
				
				if(pregunta.isEspecifique()) {												
					enaho01AService.guardarOtrosPersona(miembro, "P556", codigo, especifique);
				}				
				
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				c.n = 0;
				return null;
			}
	
			@Override
			public void onEliminarOtroDinamico(Pregunta pregunta)
					throws Exception {
				
			}			
		});
		
		f.addRestriccion(new Restriccion0() {			
			@Override
			public String validar() throws Exception {
				if(!EnahoUtil.aplicarCuestionarioCovid(getActivity(), miembro)) {
					if(c.n==0)
						return "No se marcó ninguna alternativa como SI";
				}
				return null;
			}
		});
	}	
		
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		LabelComponent lbl = EnahoUtil.getAviso(getActivity(), R.string.campoena01a_cap_500p556_8_nota);
		contenedor.addView(lbl);
		contenedor.addView(createQuestionSection(gridP556.component()));		
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		miembro = ((Enaho01AFragment) this.getParent()).getMiembro();

		cap = enaho01AService.findCap500BEntity(miembro);
		((Cap500Fragment_013_P556)getParent()).entityToFormulario(cap, f);
		
		gridP556.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {
				if(EnahoUtil.aplicarCuestionarioCovid(getActivity(), miembro)) {
					String codigo = it.getCodigo();
					int c = StringUtil.StringtoInt(codigo);
					if(c>15) {
						return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P556"+codigo+"A", "0");
					}
				}
				
				return cap!=null ? cap.getValorString("P556"+it.getCodigo()+"A") : null;
			}
			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P556", it.getCodigo());
			}
		});
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return gridP556.guardar() && f.guardar();
	}	
}
