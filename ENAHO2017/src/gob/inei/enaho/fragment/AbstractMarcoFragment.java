package gob.inei.enaho.fragment;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;

import org.apache.commons.net.ftp.FTPClient;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.GridComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.MyUtil;
import gob.inei.enaho.common.OnConectarFTPListener;
import gob.inei.enaho.context.Aplicacion;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.model.entity.PersonalEntity;
import gob.inei.enaho.model.entity.ViviendaMarcoEntity;
import gob.inei.enaho.service.PersonalService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.android.AndroidUtil;
import util.form.CuestionarioContext;

public abstract class AbstractMarcoFragment 
extends FragmentForm {
	
	private GridComponent grid1;
	private LabelComponent lblTitulo;
	
	private SpinnerField sODEI;
	private SpinnerField sMES;
	private SpinnerField sPERIODO;
	private SpinnerField sCONGLOMERADO;	
	
	private CheckBoxField cbViviendaMarcoActivo;
	private ButtonComponent btnDescargarMuestra;
	private ButtonComponent btnSubsistema;
	
	private SegmentacionService segmentacionService;
	private PersonalService personalService = AppContext.getServices().getPersonalService();
	
	@Override
	protected final void buildFields() {
		lblTitulo = new LabelComponent(getActivity(),R.style.styleHeaderAzul_degradado).text(R.string.titulo_marco).size(75, MATCH_PARENT).centrar().textSize(24);
		
		sODEI         = new SpinnerField(getActivity()).size(altoComponente + 15,250).callback("onComboChangeValue");
		sMES          = new SpinnerField(getActivity()).size(altoComponente + 15,300).callback("onComboChangeValue");
		sPERIODO      = new SpinnerField(getActivity()).size(altoComponente + 15,250).callback("onComboChangeValue");
		sCONGLOMERADO = new SpinnerField(getActivity()).size(altoComponente + 15,300).callback("onConglomeradoChangeValue");
		
		cbViviendaMarcoActivo = new CheckBoxField(this.getActivity()).size(altoComponente, 150);
		cbViviendaMarcoActivo.setText("Solo Activos");
		cbViviendaMarcoActivo.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {			
			@Override
			public void onCheckedChanged(CompoundButton arg0, boolean arg1) {
				llenarListado();		
			}
		});
		
		btnDescargarMuestra = new ButtonComponent(getActivity()).size(145, altoComponente+20)		
		;
		btnDescargarMuestra.setText("Descargar Muestra");
		btnDescargarMuestra.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				try {
					descargarMuestra();
				} catch (Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
			}
		});
		
		btnSubsistema = new ButtonComponent(getActivity()).size(155, altoComponente+20);	
		
		if(Preferencias.getSubsistema(getActivity())==SubsistemaSistemaEntrevistas.SUPERVISION) {
			btnSubsistema.setText("Campo");
		}
		else {
			btnSubsistema.setText("Supervisión");
		}
		
		btnSubsistema.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				try {
					if(Preferencias.getSubsistema(getActivity())==SubsistemaSistemaEntrevistas.SUPERVISION) {
						Aplicacion.getAplicacion().inicializar(SubsistemaSistemaEntrevistas.CAMPO);
					}
					else {
						Aplicacion.getAplicacion().inicializar(SubsistemaSistemaEntrevistas.SUPERVISION);
					}
					
					getActivity().finish();
					getActivity().startActivity(getActivity().getIntent());
				} catch (Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
			}
		});
		
		String usuario = AppContext.getNombreUsuarioLogueado();		
		PersonalEntity p = personalService.findByUsuario(usuario);
		
		if(Preferencias.getSubsistema(getActivity())==SubsistemaSistemaEntrevistas.REENTREVISTA 
				|| (p!=null && !Configuracion.CARGOS_SUBSISTEMA_SUPERVISION.contains(p.cargo))) {
			btnSubsistema.setVisibility(View.GONE);
		}
		
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
		
		MyUtil.llenarOdeis(getActivity(), getSegmentacionService(), sODEI, "");
		sODEI.setSelectionKey(sp.getString(Preferencias.ODEI, null));
		
		MyUtil.llenarMeses(getActivity(), getSegmentacionService(), sMES);
		sMES.setSelectionKey(sp.getString(Preferencias.MES, null));
		
		MyUtil.llenarPeriodo(getActivity(), getSegmentacionService(), sPERIODO);
		sPERIODO.setSelectionKey(sp.getString(Preferencias.PERIODO, null));
		
		boolean bViviendaMarcoActivo = sp.getBoolean(Preferencias.SOLO_ACTIVOS, true);//verdadero por defecto
				
		construirListado();
						
		try {
			llenarConglomerados(sp.getString(Preferencias.CONGLOMERADO, null));
		} catch (SQLException e) {
			AndroidUtil.mostrarExcepcionEnToast(getActivity(), e);
		}
		
		
		cbViviendaMarcoActivo.setChecked(bViviendaMarcoActivo);
		
		grid1 = new GridComponent(getActivity(), 4);		
		grid1.addComponent(sODEI);		
		grid1.addComponent(sMES);
		grid1.addComponent(cbViviendaMarcoActivo);
		grid1.addComponent(btnSubsistema);
		grid1.addComponent(sPERIODO);
		grid1.addComponent(sCONGLOMERADO);
		grid1.addComponent(btnDescargarMuestra);
		
		//NOTA: La primera vez no se llama a cargarDatos(), por eso se hace este llamado explicitamente
		actualizarTitulo();
	}
	
	protected void construirListado() {
		
	}

	protected abstract void actualizarTitulo();
	
	private void guardarConfiguracion() {
		SharedPreferences sharedPref = Preferencias.leerPreferencias(this.getActivity());
		SharedPreferences.Editor editor = sharedPref.edit();
		
		editor.putString(Preferencias.CONGLOMERADO,(String)sCONGLOMERADO.getSelectedItemKey());
		editor.putString(Preferencias.ODEI,(String)sODEI.getSelectedItemKey());
		//editor.putString(Preferencias.ANHO,f.findValor("anho"));
		editor.putString(Preferencias.MES,(String)sMES.getSelectedItemKey());
		editor.putString(Preferencias.PERIODO,(String)sPERIODO.getSelectedItemKey());
		editor.putBoolean(Preferencias.SOLO_ACTIVOS,cbViviendaMarcoActivo.isChecked());
		
		editor.commit();		
	}
	
	public void llenarConglomerados(final String conglomerado) throws SQLException {
		OdeiEntity odei = (OdeiEntity) sODEI.getValue();
		MesEntity mes = (MesEntity) sMES.getValue();
		PeriodoEntity periodo = (PeriodoEntity) sPERIODO.getValue();
		MyUtil.llenarConglomerado(getActivity(), getSegmentacionService(), sCONGLOMERADO, odei.cododei, mes.codigo, periodo.periodo);
		sCONGLOMERADO.setSelectionKey(conglomerado);		
		//llenarListado();
	    if(conglomerado != null) {
	        new android.os.Handler(android.os.Looper.getMainLooper())
	                .postDelayed(new Runnable() {
	                    @Override
	                    public void run() {
	                        sCONGLOMERADO.setSelectionKey(conglomerado);
	                        llenarListado();
	                    }
	                }, 500);
	    } else {
	        llenarListado();
	    }		
	}
	
	public void onConglomeradoChangeValue(FieldComponent component) {
		llenarListado();
	}
	
	public void onComboChangeValue(FieldComponent component) throws SQLException {
		llenarConglomerados(null);		
	}
	
	public final void recargar(boolean recargarComboConglomerado) throws SQLException {
		if(recargarComboConglomerado)
			llenarConglomerados(null);
		else
			llenarListado();
		
		/*
		OdeiEntity odei = (OdeiEntity) spnODEI.getValue();
		spnODEI.setSelection(0);
		spnODEI.setSelectionKey(odei.cododei);
		*/
	}
	
	private void llenarListado() {
		if(!isAdded() || getActivity() == null) return;
		try {
			
			OdeiEntity odei = (OdeiEntity) sODEI.getValue();
			MesEntity mes = (MesEntity) sMES.getValue();
			PeriodoEntity periodo = (PeriodoEntity) sPERIODO.getValue();
			ConglomeradoEntity conglomerado = (ConglomeradoEntity) sCONGLOMERADO.getValue();
						
			ViviendaMarcoEntity viviendaMarcoEntity = new ViviendaMarcoEntity();
			if(cbViviendaMarcoActivo.isChecked())
				viviendaMarcoEntity.activo = 1;
			
			llenarListado(odei,mes,periodo,conglomerado,viviendaMarcoEntity);
						
			guardarConfiguracion();
			
		} catch (SQLException e) {
			getCuestionarioContext().manejarExcepcion(e);
		}
	}
	
	public AlertDialog dialogoMarco(String titulo,String mensaje) {
		AlertDialog alertDialog = new AlertDialog.Builder(getActivity()).create();
    	alertDialog.setTitle(titulo);
    	alertDialog.setMessage(mensaje);
    	alertDialog.setButton(AlertDialog.BUTTON_NEUTRAL, "OK",
    	    new DialogInterface.OnClickListener() {
    	        public void onClick(DialogInterface dialog, int which) {
    	            dialog.dismiss();
    	        }
    	    });
    	return alertDialog;
	}
	
	private void descargarMuestra() throws Exception {	
			final OdeiEntity odei = (OdeiEntity) sODEI.getValue();
			//odei.cododei
			final MesEntity mes = (MesEntity) sMES.getValue();		
			
			AlertDialog dialogoMarco;
			if (odei.cododei == null || mes.codigo == null )  {
				dialogoMarco = dialogoMarco("aviso","Debe seleccionar la ODEI y el MES");
				dialogoMarco.show();
			} else {
			
				EnahoUtil.ftpLectura(new OnConectarFTPListener() {					
					@Override
					public void onConectar(FTPClient ftp) throws IOException {
						String ruta = Configuracion.RUTA_BASE;
					    OutputStream outputStream = null;
					    boolean success = false;
					    String anho = Configuracion.nANHO+"";
					    try {				    	
					    	String archivoMuestra = "Enaho"+anho+"_Muestra_Odei_"+odei.cododei+"_Mes_"+mes.codigo+".zip";
					        outputStream = new BufferedOutputStream(new FileOutputStream(ruta+"config/"+archivoMuestra));
					        String urlFtp = "DescargasEnaho"+anho+"/Muestra/"+mes.codigo+"_"+mes.nombre.substring(0, 3)+"/"+archivoMuestra;
					        success = ftp.retrieveFile(urlFtp, outputStream);
					    } finally {
					        if (outputStream != null) {
					            outputStream.close();
					        }
					    }
					    
//					    try {
//					    	String archivo = "Personal_"+anho+"_Tablet-2018-01-01.zip";
//					        outputStream = new BufferedOutputStream(new FileOutputStream(ruta+"config/"+archivo));
//					        ftp.retrieveFile("DescargasEnaho"+anho+"/Personal/"+archivo, outputStream);
//					    } finally {
//					        if (outputStream != null) {
//					            outputStream.close();
//					        }
//					    }
					    
					    AlertDialog dialogoMarco;
					    if (success) 
					    	dialogoMarco = dialogoMarco("aviso","Se realizo la descarga de la Muestra");
					    else 
					    	dialogoMarco = dialogoMarco("aviso","Hubo un problema al descargar la muestra");
					    dialogoMarco.show();
					}
				});				

			}
		
	}
	
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
			PeriodoEntity periodo, ConglomeradoEntity conglomerado, 
			ViviendaMarcoEntity viviendaMarcoEntity) throws SQLException {
		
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
	public final View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
		rootView = createUI();
		initObjectsWithoutXML(this, rootView);
		enlazarCajas();
		listening();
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

	public LabelComponent getLblTitulo() {
		return lblTitulo;
	}
	
	
}
