package gob.inei.enaho.fragment.enaho01;

import gob.inei.dnce.components.DialogComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.DialogComponent.TIPO_DIALOGO;
import gob.inei.dnce.components.DialogComponent.TIPO_ICONO;
import gob.inei.dnce.interfaces.Respondible;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.controller.Cap200Controller;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.IntercambioPersonasDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap100PanelEntity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;
import util.android.window.OnAceptarCancelarListener;

import java.sql.SQLException;
import java.util.List;

import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class Cap200Fragment 
extends Enaho01Fragment {
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	//TableComponentEnaho tblHogares;
	public Hogar hogar;
	public Cap100PanelEntity cap100panel;
	
	public Cap200Controller cap200Controller;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 200";
	}
	
	@Override
	protected void buildFields() throws Exception {
		hogar = this.getActivityParent().getHogar();
		
		cap200Controller = new Cap200Controller(this,this.getCuestionarioContext());		
		//tblHogares = miembroHogarController.getTabla();
		cap100panel = enaho01Service.findCap100PanelByHogar(hogar, (Configuracion.nANHO-1)+"");

	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c200));
		//contenedor.addView(cap200Controller.crearVista(R.string.tit_miembros));
		contenedor.addView(cap200Controller.crearVista(0));
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {	
		cap200Controller.buscar();
	}	

	@Override
	public boolean grabarOrThrow() throws Exception {
				
		List<Cap200Entity> lista = enaho01Service.findCap200ByHogar(hogar);
		List<PersonaPanelEntity> listaPanel = hogarService.findPersonasPanel(hogar.getVivienda().getConglomerado().getCodigo(), hogar.getVivienda().getCodigo());
		
		if(lista.isEmpty())
			return false;
		
		for(Cap200Entity c : lista) {
			if(!(c.completo!=null && c.completo.matches("[0,1]"))) {
				
				if(!StringUtil.esVacioONulo(c.p217))//Si ya no vive en el hogar
					continue;
				if("0".equals(c.p212) && "0".equals(c.p213) && "0".equals(c.p214))//Si ya no vive en el hogar
					continue;
				
				getCuestionarioContext().mostrarMensaje("Falta completar los datos del miembro del hogar Nº"+c.p201_orden);
				return false;
			}
			
			if((c.p203!=null && c.p203.equals("0"))) {
				getCuestionarioContext().mostrarMensaje("Falta completar la relacion de parentesco del miembro del hogar Nº"+c.p201_orden+", 203=0");
				return false;
			}
			
		}
		
		Cap200Entity inf = enaho01Service.getInformanteCap200(hogar);
		if(inf==null) {
			getCuestionarioContext().mostrarMensaje("Falta indicar el informante del cap. 200");
			return false;
		}		

		//PREGUNTA: P205  ¿SE ENCUENTRA AUSENTE DEL HOGAR 30 DIAS O MAS? 
		//VERIFICACION: 	Si P201=N & P205(N) = 1  --> ERROR
		boolean ok = false;
		for(Cap200Entity c :lista) {
			if(c.p205!=null && c.p205.equals("2")) {
				//Halle un miembro del hogar presente
				ok = true;
				break;
			}
		}
		
		if(!ok) {
			getCuestionarioContext().mostrarMensaje("P205: Por lo menos uno de los miembros del hogar debe estar presente");
			return false;
		}
				
		cap200Controller.validarAntesIrCap200B();	
		
		enaho01Service.completarCap200(hogar);
		
		
		if(lista.size()<listaPanel.size() && (cap100panel.alert==null || cap100panel.alert=="")) {
			mostrarDialog("VIVIENDA PANEL: Verificar la cantidad de miembros, El año actual tiene un número menor al año anterior");
			//return false;
		}

		return true;
	}
	
	public final void mostrarDialogo(String mensaje, OnAceptarCancelarListener listener) {
		AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(this.getActivity(),this.getActivityParent());
		d.setTitle("Advertencia:::");
		d.setMensaje(mensaje);
		d.setOnAceptarCancelarListener(listener);
		d.show();
	}
	
	private void mostrarDialog(String mensaje) {
		Respondible r = new Respondible() {
			@Override
			public void onCancel() {
				
			}
			
			@Override
			public void onAccept() {
				try {
					hogarService.saveOrUpdateAlert(hogar.getVivienda().getConglomerado().getCodigo(), hogar.getVivienda().getCodigo());
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
		}; 
		
		DialogComponent dialog= new DialogComponent(this.getActivity(), r,
                TIPO_DIALOGO.NEUTRAL, getResources().getString(R.string.app_name),
                mensaje, TIPO_ICONO.ALERT);  
        //dialog.put("marco", vivienda);  
  		dialog.showDialog();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return true;
	}
	
	
	@Override
	public Integer getPaginaSiguiente() {
		return FragmentoEnaho.CAP600.ordinal();
		//return FragmentoEnaho.CAP109_2SEG_ALIM.ordinal();
	}

	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		
		try {
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;			
			if (view.equals(cap200Controller.getTabla().getListView())) {
				Cap200Entity c = (Cap200Entity) info.targetView.getTag();				
				menu.setHeaderTitle("Miembro del hogar Nro "+c.p201_orden);
				menu.add(0, 0, 1, "Modificar");
				menu.add(0, 1, 1, "Ir al Capítulo 200.B.");				
				if (!(c.p212==null) && c.p212.equals("1")) menu.add(0, 2, 1, "Ir al Capítulo 300");				
				if (!(c.p213==null) && c.p213.equals("1")) menu.add(0, 3, 1, "Ir al Capítulo 400");				
				if (!(c.p214==null) && c.p214.equals("1")) menu.add(0, 4, 1, "Ir al Capítulo 500");
				menu.add(0, 5, 1, "Eliminar");
				menu.add(0, 6, 1, "Insertar");
				menu.add(0, 7, 1, "Intercambiar");
			}
		} catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
	}

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())//para evitar que se ejecute  al seleccionar otro MenuItem de otro menu contextual
				return false;
					
			if (item.getGroupId() == 0) {
				
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item
						.getMenuInfo();
				Cap200Entity c = (Cap200Entity) info.targetView.getTag();
				
				//CuestionarioEnahoFragmentActivity a = ((CuestionarioEnahoFragmentActivity)this.getActivity());
	
				switch (item.getItemId()) {
				case 0:
					cap200Controller.verCap200A(c);
					break;
				case 1:
					cap200Controller.verCap200B(c);
					break;			
				case 2:
					getActivityParent().setMiembro(c);
					((CuestionarioFragmentActivity) getActivity()).nextFragment(FragmentoEnaho.CAP300_1.ordinal());						
					break;
				case 3:
					getActivityParent().setMiembro(c);
					((CuestionarioFragmentActivity) getActivity()).nextFragment(FragmentoEnaho.CAP400_1.ordinal());
					break;
				case 4:	
					getActivityParent().setMiembro(c);
					((CuestionarioFragmentActivity) getActivity()).nextFragment(FragmentoEnaho.CAP500_1.ordinal());
					break;
				case 5:
					Integer codINforCap300 = enaho01Service.findCodInforCap300(c);
					if (codINforCap300>0) {
						getCuestionarioContext().mostrarMensaje("No se puede eliminar porque es informante del Cap. 300");
					}else {
						Integer codINforCap300A = enaho01Service.findCodInforCap300A(c);
						if (codINforCap300A>0) {
							getCuestionarioContext().mostrarMensaje("No se puede eliminar porque es informante del Cap. 300A");
						}else {
							Integer codINforCap400 = enaho01Service.findCodInforCap400(c);
							if (codINforCap400>0) {
								getCuestionarioContext().mostrarMensaje("No se puede eliminar porque es informante del Cap. 400");
							}else {
								Integer codINforCap500 = enaho01Service.findCodInforCap500(c);
								if (codINforCap500>0) {
									getCuestionarioContext().mostrarMensaje("No se puede eliminar porque es informante del Cap. 500");
								}else {
									Integer codINforEnaho01B_A = enaho01Service.findCodInforEnaho01B_A(c);
									if (codINforEnaho01B_A>0) {
										getCuestionarioContext().mostrarMensaje("No se puede eliminar porque es informante del Enaho 01B");
									}else {
										Integer codINforEnaho01B_B = enaho01Service.findCodInforEnaho01B_B(c);
										if (codINforEnaho01B_B>0) {
											getCuestionarioContext().mostrarMensaje("No se puede eliminar porque es informante del Enaho 01B");
										} else {
											Integer codINforEnaho01B_C = enaho01Service.findCodInforEnaho01B_C(c);
											if (codINforEnaho01B_C>0) {
												getCuestionarioContext().mostrarMensaje("No se puede eliminar porque es informante del Enaho 01B");
											}else {
												Integer codINforCap100B = enaho01Service.findCodInforCap100B(c);
												if (codINforCap100B>0) {
													getCuestionarioContext().mostrarMensaje("No se puede eliminar porque es informante del Cap. 100B");
												} else {
													Integer codINforCap700A = enaho01Service.findCodInforCap700A(c);
													if (codINforCap700A>0) {
														getCuestionarioContext().mostrarMensaje("No se puede eliminar porque es informante del Cap. 700");
													} else {
														Integer codINforCap700C = enaho01Service.findCodInforCap700C(c);
														if (codINforCap700C>0) {
															getCuestionarioContext().mostrarMensaje("No se puede eliminar porque es informante del Cap. 700A");
														} else {
															Integer codINforEnaho02 = enaho01Service.findCodInforEnaho02(c);
															if (codINforEnaho02>0) {
																getCuestionarioContext().mostrarMensaje("No se puede eliminar porque es informante del Enaho 02");
															} else {
																cap200Controller.verEliminar(c);
															}
														}
													}
												}
											}

										}
									}
								}
							}
						}
					}
					//cap200Controller.verEliminar(c);
					break;
				case 6:
					cap200Controller.verInsertar(c, Integer.valueOf(c.p201_orden));
					break;
				case 7:
					verIntercambio(c);
					break;
				}

			}
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}
	
	protected void verIntercambio(Cap200Entity c) {
		FragmentManager fm = getFragmentManager();
		DialogFragmentComponentWithoutXML dialogo = crearDialog(c);
		dialogo.setParent(this);
		dialogo.setTitulo("Intercambio de Personas");
		dialogo.show(fm, "dialogTag");
	}
	
//	protected void validateNumeroPersonas() {
//		FragmentManager fm = getFragmentManager();
//		DialogFragmentComponentWithoutXML dialogo = crearDialog(c);
//		dialogo.setParent(this);
//		dialogo.setTitulo("Advertencia");
//		dialogo.show(fm, "dialogTag");
//	}
	
	
	protected DialogFragmentComponentWithoutXML crearDialog(Cap200Entity c) {
		IntercambioPersonasDialog d = new IntercambioPersonasDialog(Cap200Fragment.this);	
		d.setPersona(c.getNombresApellidos());
		d.setActual(c.p201_orden);
		return d;
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "200", "0", this);
	}
}
