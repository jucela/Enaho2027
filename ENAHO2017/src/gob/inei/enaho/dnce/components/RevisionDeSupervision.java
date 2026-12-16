package gob.inei.enaho.dnce.components;

import java.sql.SQLException;

import android.content.Context;
import android.support.v4.app.FragmentManager;
import android.view.View;
import android.widget.LinearLayout;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponent;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.interfaces.RespondibleDialog;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.Aplicacion;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.supervisor.dialog.RevisionEntrevistasDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.entity.CargoEntity;
import gob.inei.enaho.model.entity.DiccionarioItem;
import gob.inei.enaho.model.entity.VisitaSupervisorEntity;
import gob.inei.enaho.service.DiccionarioService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.PersonalService;

//Mejor usar otro objeto base de datos a supervision
public class RevisionDeSupervision 
extends LinearLayout
{

	public RevisionDeSupervision(final FragmentFormDNCE fragment, Hogar hogar, final String idItem) {
		super(fragment.getActivity());
		
		/*
		Aplicacion.getAplicacion().inicializar(SubsistemaSistemaEntrevistas.SUPERVISION);
		try {
			final DiccionarioService diccionarioService = AppContext.getServices().getDiccionarioService();
			final PersonalService personalService = AppContext.getServices().getPersonalService();
			final HogarService hogarService = AppContext.getServices().getHogarService();
			
			CargoEntity c = null;
			VisitaSupervisorEntity ultimaVisita = null;
			try {
				c = personalService.findCargoByDni(AppContext.getDniUsuarioLogueado());			
				if(c!=null && EnahoUtil.esCargoParaSupervision(c.cargo)) {
					ultimaVisita = hogarService.findUltimaSupervisionByHogar(hogar);
				}
			} catch (SQLException e1) {
				fragment.getCuestionarioContext().manejarExcepcion(e1);
			}		
			
			
			if(ultimaVisita!=null && ("2".equals(ultimaVisita.tarea) || "3".equals(ultimaVisita.tarea))) {			
				final DiccionarioItem di = diccionarioService.findDiccionarioItemById(idItem);
				
				Context context = fragment.getActivity();		
				ButtonComponent btn = new ButtonComponent(context);
				btn.setSize(200, FragmentForm.altoComponente);
				btn.setText("Revisión");
				btn.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {
						try {
							Aplicacion.getAplicacion().inicializar(SubsistemaSistemaEntrevistas.SUPERVISION);
							FragmentManager fm = fragment.getFragmentManager();						
							RevisionEntrevistasDialog dialogo = new RevisionEntrevistasDialog();							
							dialogo.idItem = idItem;
							//dialogo.setSubCodigo(it.getSubCodigo());
							
							dialogo.setTitulo(di.getNombreEtiqueta());
							//dialogo.setNombreItem(di.nombre);
							
		//					dialogo.setPregunta(it);
		//					dialogo.setItem(it.getItemDominio());
							
							dialogo.setResponsibleListener(new RespondibleDialog() {							
								@Override
								public void onCancel() {
									// TODO Auto-generated method stub
									
								}
								
								@Override
								public void onAccept() {
									// TODO Auto-generated method stub
									
								}
								
								@Override
								public void onCerrar() {
									Aplicacion.getAplicacion().inicializar(SubsistemaSistemaEntrevistas.CAMPO);
								}
							});
							dialogo.setParent(fragment);
							dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);		
							dialogo.show(fm, "dialogTag");
						} catch (Exception e) {
							fragment.getCuestionarioContext().manejarExcepcion(e);
							Aplicacion.getAplicacion().inicializar(SubsistemaSistemaEntrevistas.CAMPO);
						}
					}
				});
				
				addView(btn);
			}
			else {
				setVisibility(GONE);
			}
		}
		finally {
			Aplicacion.getAplicacion().inicializar(SubsistemaSistemaEntrevistas.CAMPO);
		}
		*/
	}

}
