package gob.inei.enaho.fragment.supervisor.dialog;

import android.widget.LinearLayout;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.SupervisionRevisionItemHogar;
import gob.inei.enaho.model.entity.VisitaSupervisorEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SupervisionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion0;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class RevisionEntrevistasDialog
extends DialogFragmentComponentItem
{
	Formulario f;
	private Hogar hogar;
//	private Cap200Entity miembro;
	private VisitaSupervisorEntity ultimaVisita;
	private final SupervisionService supervisionService = AppContext.getServices().getSupervisionService();
//	private final DiccionarioService diccionarioService = AppContext.getServices().getDiccionarioService();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
//	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
//	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
//	private ObservacionEntrevistasPadre parent;	
		
	public CheckGroupOtherField cgTipoErrores;
	public CheckGroupOtherFieldInput inTipoErrores;
	
	public TextAreaField txtObs;
	public Input1 inObs;
	public String idItem;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {
		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
//		parent = (ObservacionEntrevistasPadre)getParent();
		f = new Formulario(cc);				
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());				
				reg.agregar("ITEM", idItem);
				
				reg.agregar("VISITA", ultimaVisita.visita+"");
				
				if(StringUtil.esVacioONulo(reg.getValorString("OBSERVACIONES"))) {
					reg.eliminar("OBSERVACIONES");
				}
				
				
				supervisionService.guardarRevisionItemHogar(reg);
			}
		});
			
						
		cgTipoErrores = new CheckGroupOtherField(this.getActivity(),"0",altoComponente,WRAP_CONTENT);
		inTipoErrores = (CheckGroupOtherFieldInput) new CheckGroupOtherFieldInput(cgTipoErrores)
		.agregar("1", "Omision","TIPO_ERROR1")
		.agregar("2", "Inconsistencia","TIPO_ERROR2")
		.agregar("3", "Concepto","TIPO_ERROR3")
		.agregar("4", "Diligenciamiento","TIPO_ERROR4")
		.setValorPorDefecto("0")
		;
		f.agregar(inTipoErrores);		
			
				
		txtObs = new TextAreaField(getActivity()).size(altoComponente*3, 400).maxLength(250).soloTexto();
		inObs = new TextAreaFieldInput(txtObs);		
		f.agregar("OBSERVACIONES",inObs);		
		
		f.addRestriccion(new Restriccion0() {			
			@Override
			public String validar() throws Exception {
				if(ultimaVisita.isCerrada())
					return "Debe abrir una visita para poder grabar.";			
				
				return null;
			}
		});
		
		f.setRequeridoInicial(true);
		inObs.setRequerido(false);
	}
		
		
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		LinearLayout ly;
		contenedor.addView(createQuestionLabel(getTitulo()));
		contenedor.addView(ly=createQuestionSection(R.string.P_sup_tipo_error,cgTipoErrores));
		inTipoErrores.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(R.string.P_sup_obs_tipo_error,txtObs));
		inObs.setContenedor(new ContenedorGoneView(ly));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {		
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		//parent = (ObservacionEntrevistasPadre)getParent();
		ultimaVisita = hogarService.findUltimaSupervisionByHogar(hogar);
//		ultimaVisita = parent.ultimaVisita;		
//		DiccionarioItem it;	
		
		SupervisionRevisionItemHogar cap1 = supervisionService.findRevisionItemHogarByID(hogar, idItem);
		UtilDNCE.entityToFormulario(cap1, f);		
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		boolean b = f.guardar();
//		if(b) {
//			parent.onDespuesGuardarSubdialogoItems(getCodigo());
//		}
		return b;
	}
	
}
