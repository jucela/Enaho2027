package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.EspecifiqueDinamicoListener;
import gob.inei.dnce.listeners.OnMostrarCodigo;
import gob.inei.dnce.util.EspecifiqueDinamico;
import gob.inei.dnce.util.RespuestaRadioGroup;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01AContext;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500C;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.List;

import util.form.CuestionarioContext;
import android.widget.LinearLayout;

@Deprecated
//Se pensó usar para ENAHO2019, pero no se está usando
public class P559ItemsDialog
extends DialogFragmentComponentItem
implements Enaho01AContext
{
	
//	Formulario f;
//	private CAMPOENA01A_CAP_500C cap;
	private Cap200Entity miembro;
//	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	GridFormComponent gf559;
	private LinearLayout ly559;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
			
		gf559 = new GridFormComponent(this, altoComponente, 550, P559Dialog.class);
		
		/*
		gf559.setListener(new GridFormComponentListener() {			
			
			@Override
			public void onTodosNo() throws Exception {
				
			}
			
			@Override
			public void onCambioValor(String codigo, boolean si) throws Exception {
//				System.out.println("V="+codigo+" si="+si);	
				if(codigo.equals("4") && si) {						
					if(isCargaInicial()) {

					}
					else {
						if(!agregarOtros.getValor())
							if(gf559.getOnClickAgregarOtros()!=null) {			
								agregarOtros.setValor(true);
								gf559.getOnClickAgregarOtros().onClick(null);								
							}
					}
					
				}
			}
		});
		
		
		agregarOtros.setListener(new BooleanoListener() {			
			@Override
			public void onCambioValor(boolean valor) {
				if(gf559.getLyAgregarOtros()!=null) {
					if(valor)
						gf559.getLyAgregarOtros().setVisibility(View.VISIBLE);
					else
						gf559.getLyAgregarOtros().setVisibility(View.GONE);
				}
			}
		});
		*/
				
		gf559.setRequerido(true);
		gf559.setOmitible(false);
		
		final int N = CAMPOENA01A_CAP_500C.P509N_PRIMER_OTRO;
		gf559.setOnMostrarCodigo(new OnMostrarCodigo() {		
			@Override
			public String getCodigo(String codigo, String subcodigo) {
				int n = Integer.parseInt(codigo);
				if(n>=N) {					
					return "4."+(n-N+1);
				}
				return codigo;
			}
		});
						
		//gf559.agregarEspecifique(new EspecifiqueDinamico(TipoOpciones.DIALOG, null, new EspecifiqueDinamicoListener() {
		int n = gf559.agregarEspecifique(new EspecifiqueDinamico(new EspecifiqueDinamicoListener() {
			@Override
			public String onGenerarCodigo(int nFila, String codigoAnterior) {
				return nFila+"";
			}

			@Override
			public List<CAMPOENA01A_CAP_500C> onGetItemsIniciales(Pregunta itemPadre) throws SQLException {
				List<CAMPOENA01A_CAP_500C> lista = enaho01AService.findCap500CEntity( ((Enaho01AContext) P559ItemsDialog.this.getParent()).getMiembro(), true); 
				return lista;
			}

			@Override
			public void onRespuestaRadioGroupCreado(RespuestaRadioGroup r) {
				// TODO Auto-generated method stub
				
			}
		}).setAceptarComasEnDescripcion(true));
		
//		agregarOtros.setValor(n>0);
		
	}
	
	@Override
	protected void addComponents( LinearLayout contenedor, String codigo) {		
		contenedor.addView(ly559 = createQuestionSection(R.string.campoena01a_cap_500p559, gf559.component()));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		miembro = ((Enaho01AContext) this.getParent()).getMiembro();
//		cap = enaho01AService.findCap500CEntity(miembro,codigo);
		
		
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}

//	@Override
//	protected boolean onAceptar() throws Exception {		
//		return f.guardar();
//	}
	
	
	
}
