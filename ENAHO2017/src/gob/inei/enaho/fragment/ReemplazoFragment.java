package gob.inei.enaho.fragment;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.model.entity.ViviendaMarcoEntity;
import gob.inei.enaho.model.entity.ViviendaReemplazoEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import util.StringUtil;
import util.android.AndroidUtil;
import util.android.window.OnAceptarCancelarListener;
import util.form.respuesta.RegistroImpl;
import android.app.ActionBar.LayoutParams;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

import com.commonsware.cwac.merge.BuildConfig;

public class ReemplazoFragment 
extends AbstractReemplazoFragment {
	
	@FieldAnnotation(orderIndex = 1)
	public SpinnerField spnODEI;
	@FieldAnnotation(orderIndex = 2)
	public SpinnerField spnMES;
	@FieldAnnotation(orderIndex = 3)
	public SpinnerField spnPERIODO;
	@FieldAnnotation(orderIndex = 4)	
	public SpinnerField spnCONGLOMERADO;
	
	private LabelComponent lbEstrato;
	private LabelComponent lbTipoSeleccion;
	private LabelComponent lbSeleccionadasReemplazo;

	private TableComponentEnaho1 tcMarco;	
	private UbigeoService ubigeoService;
	private MarcoService service;	
	private HogarService hogarService = AppContext.getServices().getHogarService();
	private ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	private MarcoService marcoService = AppContext.getServices().getMarcoService();
	
	//private HogarEntity hogarSeleccionado;
	
	private static final int COLOR_VIVIENDA_AGRUPADA1 = R.color.blanco;
	private static final int COLOR_VIVIENDA_AGRUPADA2 = R.color.celeste_claro;
	
	private static final int COLOR_VIVIENDA_SELECCIONADA = R.color.blue;
	
	private static final int COLOR_VIVIENDA_REEMPLAZO = R.color.red;
	
	
	public ReemplazoFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	


	protected void construirListado() {
		getLblTitulo().text("Reemplazo de VIVIENDAS");
		
		spnODEI = this.getSpnODEI();
		spnMES = this.getSpnMES();
		spnPERIODO = this.getSpnPERIODO();
		spnCONGLOMERADO = this.getSpnCONGLOMERADO();
		
		lbEstrato = new LabelComponent(this.getActivity())
		.negrita().textSize(17);
		
		lbTipoSeleccion = new LabelComponent(this.getActivity())
		.negrita().textSize(17);
		
		lbSeleccionadasReemplazo = new LabelComponent(this.getActivity())
		.negrita().textSize(17);
		
		tcMarco = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 1250)
				.dataColumHeight(65).headerHeight(65).headerTextSize(19));
		
		tcMarco.addHeader(R.string.m_conglomerado, 0.18f);
		tcMarco.addHeader(R.string.m_nrovivienda, 0.1f);
		tcMarco.addHeader(R.string.m_vivienda, 0.1f);
		tcMarco.addHeader(R.string.m_estado, 0.16f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_reemplazo, 0.1f);
		tcMarco.addHeader(R.string.m_direccion, 0.6f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_puerta, 0.15f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_interior, 0.17f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_piso, 0.12f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_mz, 0.1f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_lt, 0.15f, ALIGN.LEFT);		
	}

	//Debe estar para que lo reconozca el CALLBACK
	public final void onConglomeradoChangeValue(FieldComponent component) {
		super.onConglomeradoChangeValue(component);
	}
	
	//Debe estar para que lo reconozca el CALLBACK
	public final void onComboChangeValue(FieldComponent component) throws SQLException {
		super.onComboChangeValue(component);		
	}
	
	@Override
	protected void createUI(LinearLayout form) {

		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);		
		LinearLayout lyLeyenda = new LinearLayout(getActivity());
		

		lyLeyenda.addView(lbEstrato);
		lyLeyenda.addView(new LabelComponent(this.getActivity()).text(""));
		lyLeyenda.addView(lbTipoSeleccion);
		lyLeyenda.addView(new LabelComponent(this.getActivity()).text(""));
		lyLeyenda.addView(lbSeleccionadasReemplazo);
		lyLeyenda.setLayoutParams(params);

		LinearLayout qListado = createQuestionSection(lyLeyenda, tcMarco.getTableView());
		form.addView(qListado);
	}
	
	@Override
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
			PeriodoEntity periodo, ConglomeradoEntity conglomerado) throws SQLException {
		
		if(conglomerado!=null) {			
			lbEstrato.text("ESTRATO: "+ (conglomerado.estrato!=null?conglomerado.estrato:"") );
			lbTipoSeleccion.text("TIPO SELECCION: "+ (conglomerado.tiposeleccion!=null?conglomerado.tiposeleccion:""));
		}
		
		if(odei!=null && odei.cododei!=null && mes!=null && mes.codigo!=null && periodo!=null && periodo.periodo!=null && conglomerado!=null && conglomerado.conglome!=null) {
			//SETEANDO DATA
			List<ViviendaReemplazoEntity> lista = hogarService.findReporteReemplazo(odei.cododei,mes.codigo,periodo.periodo,conglomerado.conglome);
			
			tcMarco.setData(lista, "getConglome","getOrden", "getVivienda","getEstado","getNroreemplazo","getNomvia","getPtanro","getIntnro","getNropiso","getNromza","getNrolote");
			
			//CAMBIANDO COLOR
			//tcMarco.setColorCondition("getEsReemplazo", Util.getHMObject(String.valueOf(2), R.color.azul_oscuro));			
			String viv_anterior = null;
			int i=0;
			int coloresCelda[] = new int[]{COLOR_VIVIENDA_AGRUPADA1 , COLOR_VIVIENDA_AGRUPADA2};
			int iColorCelda = 0;
			int colorCelda = coloresCelda[iColorCelda];
			
			int vSeleccionadas = 0;
			int vDeReemplazo = 0;
			int colorTexto = COLOR_VIVIENDA_SELECCIONADA;
			
			/*
			for(ViviendaReemplazoEntity he : lista) {
				//String esReemp = he.getEsReemplazo();
				String viv = he.getVivienda();
				
				if(viv!=null && !viv.equals(viv_anterior)) {
					iColorCelda = 1 - iColorCelda;
					colorCelda = coloresCelda[iColorCelda];
					
					if(he.reemplazo.equals("1")) {
						colorTexto = COLOR_VIVIENDA_REEMPLAZO;
						vDeReemplazo++;
					}
					else {
						colorTexto = COLOR_VIVIENDA_SELECCIONADA;
						vSeleccionadas++;
					}
					
				}
			
						
				tcMarco.setCellColor(i++, -1, colorCelda, true, 16, colorTexto);
				
				viv_anterior = he.getVivienda();
			} 
			*/
			lbSeleccionadasReemplazo.setText("("+vSeleccionadas+" seleccionadas, "+vDeReemplazo+" de reemplazo)");
			
			//Activa el menu que sale al mantener un click prolongado una fila
			registerForContextMenu(tcMarco.getListView());		
		}
		else {
			List<ViviendaReemplazoEntity> lista2=new ArrayList<ViviendaReemplazoEntity>();
			tcMarco.setData(lista2, "getConglome","getOrden", "getVivienda","getEstado","getNroreemplazo","getNomvia","getPtanro","getIntnro","getNropiso","getNromza","getNrolote");
		}
		
		
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		
		try {
			if (view.equals(tcMarco.getListView())) {
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				ConglomeradoEntity cong = (ConglomeradoEntity)spnCONGLOMERADO.getSelectedItem();
				
				ViviendaReemplazoEntity vr = (ViviendaReemplazoEntity) info.targetView.getTag();	
				
				String viv = vr.vivienda;
				
				int iestrato = StringUtil.StringtoInt(cong.estrato);
				
				boolean error=false;
				String mensaje="";
				if(iestrato>=1 && iestrato <=6) {
					
					//getViviendaMarco
				//getCuestionarioContext().mostrarMensaje("A esta persona no le corresponde Actividad Principal");	
					ViviendaMarcoEntity viviendaMarcoEntity;
					
					String sv007="",sv008="",sv009="";
					String sviviendas="";
					List<ViviendaMarcoEntity> lista = new ArrayList<ViviendaMarcoEntity>();
					lista = viviendaService.findViviendasSinReemplazo(cong.conglome);
					
					if(lista.size()>0) {
						for(ViviendaMarcoEntity v : lista) {
							sviviendas =sviviendas+v.vivienda+", "; 
							error=true;					
						}						
						sviviendas = sviviendas.substring(0, sviviendas.length()-2);					
					}
																	
					
					if(error) {
						if(AppContext.getSubsistema(getActivity())==SubsistemaSistemaEntrevistas.CAMPO) {
							mensaje = "Falta tomar como reemplazo la(s) vivienda(s) " + sviviendas + " en la opción Apertura de Viviendas";
							getCuestionarioContext().mostrarMensaje(mensaje);	
							return;
						}
					}
					
					error = false;					
					int nroVivienda = vr.ordenviv == null ? 0 : Integer.parseInt(vr.ordenviv);					
					if(nroVivienda == 14 || nroVivienda == 16 || nroVivienda == 18) {					 
					/*	int	nroViviendaAnterior = (nroVivienda - 1);
						String vivanterior =  nroViviendaAnterior > 9 ? nroViviendaAnterior+"" : "0"+nroViviendaAnterior;*/
						/*ViviendaReemplazoEntity vr2= hogarService.findViviendaReemplazoEntity(cong.conglome, viv);*/
						HogarEntity he = hogarService.findHogarEntityCompletoIncompletoByVivienda(cong.conglome, viv);
						if(he!=null) {
							error = true;
							mensaje = "La vivienda contigua " + viv + " no puede seleccionarse como reemplazo ya que su vivienda de reemplazo correspondiente tiene resultado 1 ó 2";
						}
					}
					if(error) {
						getCuestionarioContext().mostrarMensaje(mensaje);	
						return;
					}
					
					error = false;
					if(nroVivienda == 2 || nroVivienda == 4 || nroVivienda == 6 || nroVivienda == 8 || nroVivienda == 10 || nroVivienda == 12) {					 
							int	nroViviendaAnterior = (nroVivienda - 1);
							String vivanterior =  nroViviendaAnterior > 9 ? nroViviendaAnterior+"" : "0"+nroViviendaAnterior;
							ViviendaReemplazoEntity vr2= hogarService.findViviendaReemplazoEntity(cong.conglome, vivanterior);
							HogarEntity he = hogarService.findHogarEntityCompletoIncompletoByVivienda(cong.conglome, vr2.vivienda);
							if(he!=null) {
								error = true;
								mensaje = "La vivienda contigua " + viv + " no puede seleccionarse como reemplazo ya que su vivienda de reemplazo correspondiente tiene resultado 1 ó 2";
							}
						} 
					if(error) {
						getCuestionarioContext().mostrarMensaje(mensaje);	
						return;
					}
				}
				
				if(vr.seleccion!=null && vr.seleccion.equals("1")) {
					error=true;
					mensaje = "La vivienda " +viv+ " es seleccionada y no puede tomarse como reemplazo en campo";					
				}  
				else if(vr.reemplazo!=null && vr.reemplazo.equals("1")) {
					error=true;
					mensaje = "La vivienda " + viv + " es Reemplazo y no puede tomarse como reemplazo en campo";				
				} 
				else if(vr.ocupada!=null && vr.ocupada.equals("0")) {
					error=true;
					mensaje = "La vivienda " + viv + " es Desocupada y no puede tomarse como reemplazo en campo";					
				} 
				else if(vr.seleccionant!=null && vr.seleccionant.equals("1") && !StringUtil.esVacioONulo(vr.anhoant)) {
					error=true;
					String mes = Util.getNombreMesAbrev(StringUtil.StringtoInt(vr.mesant));
					String anho = vr.anhoant;					
					mensaje = "La vivienda " + viv + " fue trabajada en " + (mes+" - "+anho) + " y no puede tomarse como reemplazo en campo";				
				} 
				
				if(error) {					
					getCuestionarioContext().mostrarMensaje(mensaje);	
					}
				else {
				StringBuilder sb = new StringBuilder();
				sb.append("Opciones:");
				sb.append("Congl. ");
				sb.append(cong);
				sb.append(" - Viv. Sel. ");
				sb.append(viv);
				
				
				menu.setHeaderTitle(sb.toString());
				/*				
				Date d = new Date();
				StringBuilder sbFecha = new StringBuilder();
				sbFecha.append("Fecha: "+DateUtil.DateToString(d,DateUtil.dateFormatFecha));
				sbFecha.append(" Hora: "+DateUtil.DateToString(d,DateUtil.dateFormatHora));
				menu.add(0,-1, 1, sbFecha.toString());//.setEnabled(false);
				*/
				boolean aperturaVivienda = true;
				
				MenuItem m1 =menu.add(0, 0, 1, "Convertir a Reemplazo");
				MenuItem m2 =menu.add(0, 1, 2, "Anular Reemplazo");
				
				if(vr.reemplazocampo!=null && vr.reemplazocampo.equals("1")) {
					m1.setEnabled(false);
					m2.setEnabled(true);				
				}
				else {
					m1.setEnabled(true);
					m2.setEnabled(false);	
				} 
					
				
			
				if(BuildConfig.DEBUG) {
					menu.add(0, 99, 1, "Fragmento actual");
				}
				}
			}
		} catch(Exception e) {
			AndroidUtil.mostrarExcepcionEnToast(getActivity(), e);
		}
	}

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;
			
			ConglomeradoEntity cong = (ConglomeradoEntity)spnCONGLOMERADO.getSelectedItem();			
		/*	CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity()); */
			
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item
					.getMenuInfo();
			ViviendaReemplazoEntity v = (ViviendaReemplazoEntity) info.targetView.getTag();

			final OdeiEntity odei = (OdeiEntity) spnODEI.getValue();
			final MesEntity mes = (MesEntity) spnMES.getValue();
			final PeriodoEntity periodo = (PeriodoEntity) spnPERIODO.getValue();
			final ConglomeradoEntity conglomerado = (ConglomeradoEntity) spnCONGLOMERADO.getValue();
			
			
			//a.setHogar(h.getHogarBean());
			final String viv = v.vivienda;
			
			if (item.getGroupId() == 0) {				
				switch (item.getItemId()) {
				case 0:					
					
					int nroVivienda = hogarService.findNroOrdenViviendaReemplazo(odei.cododei, mes.codigo, periodo.periodo, conglomerado.conglome);					
					final String snrovivienda = nroVivienda > 9 ? nroVivienda+"" : "0"+nroVivienda;  
					
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Vivienda Reemplazo");
					d.setMensaje("¿Acepta la Vivienda Nº " +nroVivienda+ " con Selección Nº " +viv+ " como vivienda de reemplazo?");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}
						@Override
						public void onCancelar() throws Exception {
						}
						@Override
						public boolean onAceptar() throws Exception {
							
							ViviendaReemplazoEntity vre = hogarService.findViviendaReemplazoEntityByVivienda(conglomerado.conglome,viv);
							RegistroImpl r = new RegistroImpl();
							r.agregar("CONGLOME", conglomerado.conglome);
							r.agregar("VIVIENDA", viv);
							r.agregar("REEMPLAZOCAMPO", "1");
							r.agregar("ORDEN", snrovivienda);
							hogarService.saveOrUpdateViviendaReemplazo(r);
							//QL_Update = "Update Reemplazo Set ReemplazoCampo='1', Orden='" & OrdenReemplazo & "' Where Conglome='" & Conglome & "' And Vivienda='" & ViviendaReemplazo & "'"
							
							vre = hogarService.findViviendaReemplazoEntityByVivienda(conglomerado.conglome,viv);
							
							RegistroImpl r2 = new RegistroImpl();
							r2.agregar("CONGLOME",vre.conglome);
							r2.agregar("VIVIENDA",vre.vivienda);
							r2.agregar("MANZANA",vre.mzn);
							r2.agregar("NROVIVIENDA",vre.orden);
							r2.agregar("TIPOVIVIENDA","3");
							r2.agregar("CATVIA",vre.tipvia);
							r2.agregar("NOMBREVIA",vre.nomvia);
							r2.agregar("PUERTA",vre.ptanro);
							r2.agregar("INTERIOR",(vre.intnro == null ? "" : vre.intnro+" ") + (vre.intalf == null ? "" : vre.intalf));
							r2.agregar("PISO",vre.nropiso);
							r2.agregar("MZ",vre.nromza);
							r2.agregar("LOTE",vre.nrolote);
							r2.agregar("KM",vre.nrokm);
							r2.agregar("NROBLOCK",vre.nroblock);
							r2.agregar("CODCCPP",vre.codccpp);
							r2.agregar("NOMCCPP",vre.nomccpp);
							r2.agregar("ACTIVO", "1");
							marcoService.saveViviendaMarco(r2); //saveOrUpdateViviendaReemplazo(r);
							
							llenarListado(odei, mes, periodo, conglomerado);
							getCuestionarioContext().mostrarMensaje("Reemplazo realizado correctamente");	
						return true;
						}
						});
					d.show();
					
					break;
				case 1:
					ViviendaMarcoEntity vivent = marcoService.getViviendaMarco(conglomerado.conglome, viv);
					//int nroVivienda = hogarService.findNroOrdenViviendaReemplazo(odei.cododei, mes.codigo, periodo.periodo, conglomerado.conglome);					
					//final String snrovivienda = nroVivienda > 9 ? nroVivienda+"" : "0"+nroVivienda;  
					String snroVivienda =vivent.nrovivienda;
					
					AceptarCancelarDialogEnaho d2 = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d2.setTitle("Vivienda Reemplazo");					
					d2.setMensaje("¿La Vivienda Nº " +snroVivienda+ " con Selección Nº " +viv+ " deja de ser vivienda de reemplazo?");
					d2.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}
						@Override
						public void onCancelar() throws Exception {
						}
						@Override
						public boolean onAceptar() throws Exception {
							
							ViviendaReemplazoEntity vre = hogarService.findViviendaReemplazoEntityByVivienda(conglomerado.conglome,viv);
							RegistroImpl r = new RegistroImpl();
							r.agregar("CONGLOME", conglomerado.conglome);
							r.agregar("VIVIENDA", viv);
							r.agregar("REEMPLAZOCAMPO", "");
							r.agregar("ORDEN", "");
							hogarService.saveOrUpdateViviendaReemplazo(r);
							//QL_Update = "Update Reemplazo Set ReemplazoCampo='1', Orden='" & OrdenReemplazo & "' Where Conglome='" & Conglome & "' And Vivienda='" & ViviendaReemplazo & "'"
							
							vre = hogarService.findViviendaReemplazoEntityByVivienda(conglomerado.conglome,viv);
							
							RegistroImpl r2 = new RegistroImpl();
							r2.agregar("CONGLOME",vre.conglome);
							r2.agregar("VIVIENDA",vre.vivienda);
														
							marcoService.eliminarViviendaMarco(r2); //saveOrUpdateViviendaReemplazo(r);
							
							llenarListado(odei, mes, periodo, conglomerado);
							getCuestionarioContext().mostrarMensaje("Reemplazo anulado correctamente");	
						return true;
						}
						});
					d2.show();
					
					break;												
					/*	case 99:
					a.nextFragment(FragmentoEnaho.CAP700.ordinal());
					break;*/			
				}
			}
			else if (item.getGroupId() == 1) {
				switch (item.getItemId()) {
					/*case 1:
						a.irMenuEnaho01();
						break;
					case 2:
						a.nextFragment(FragmentoEnaho.C01A_CARATULA.ordinal());
						break;
					case 3:
						a.nextFragment(FragmentoEnaho.C01B_CARATULA.ordinal());
						break;
					case 4:
						a.nextFragment(FragmentoEnaho.C02_CARATULA.ordinal());
						break;
					case 5:
						a.nextFragment(FragmentoEnaho.C04_CARATULA.ordinal());
						break; */
				}
			}
		}
		catch(Exception e) {
			AndroidUtil.mostrarExcepcionEnToast(getActivity(), e);
		}
		return super.onContextItemSelected(item);
	}

	@Override
	public void cargarDatos() {		
		//((CuestionarioFragmentActivity) parent).setTitulo(null);
		//AndroidUtil.mostrarToast(getActivity().getBaseContext(), "CARGAR DATOS");			
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		a.setHogar(null);//Para que no recuerde el ultimo cuestionario seleccionado
				
	}
	
	public MarcoService getService() {
		if (service == null) {
			service = AppContext.getServices().getMarcoService();
		}
		return service;
	}

	public UbigeoService getUbigeoService() {
		if (ubigeoService == null) {
			ubigeoService = AppContext.getServices().getUbigeoService();
		}
		return ubigeoService;
	}

	private void irAperturarVivienda(HogarEntity h) throws SQLException {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity()); 
		a.setHogar(h.getHogarBean());		
		
		String conglomerado = h.getHogarBean().getVivienda().getConglomerado().getCodigo();
		String vivienda = h.getHogarBean().getVivienda().getViviendaMarco().getCodigo();
		
		viviendaService.aperturarVivienda(getActivity(),conglomerado, vivienda);
		
		h.getHogarBean().getVivienda().setCodigo(vivienda);
		
		parent.nextFragment(FragmentoEnaho.APERTURA_VIVIENDA1.ordinal());
	}

	@Override
	public Integer getPaginaSiguiente() throws Exception {		
		return null;
	}

	//private void irVisitas() {
	//	parent.nextFragment(CuestionarioFragmentActivity.VISITA);
	//}
	
	
}