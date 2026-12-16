package gob.inei.enaho.fragment.enaho02;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho02Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2000A;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.List;

import util.StringUtil;
import util.android.window.OnAceptarCancelarListener;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.annotation.SuppressLint;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public abstract class AbstractCap2000Fragment<T extends CAMPOENA02_CAP_2000A>
extends Enaho02Fragment {

	@FieldAnnotation(orderIndex=1)
	public IntegerField txt2c;
	public Input1 inP2c;
	
	
	public DecimalField txtP51;
	public DecimalFieldInput inP51;
	
	public DecimalField txtP52;
	public DecimalFieldInput inP52;
	
	public DecimalField txtP53;
	public DecimalFieldInput inP53;
	
	public DecimalField txtP54;
	public DecimalFieldInput inP54;

	public ButtonComponent btnAgregarParcela;
	
	
	public TableComponentEnaho1 tabla;
	private Integer countparcelas;
	public Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	public Hogar hogar;
	
	Formulario f;
	protected Cap200Entity miembro;
	public Cap2000Entity cap;
	
	public Double extensionPropia;
	public Double extensionNoPropia;
	public Double extensionDeclarada;
	public Double extensionSumatabla = Double.valueOf(0);
	public Double extensionSumaPropiatabla = Double.valueOf(0);
	public Double extensionSumaNoPropiatabla = Double.valueOf(0);
	
	private static final int COLOR_COMPLETO = R.color.green_enapres;
	private static final int COLOR_INCOMPLETO = R.color.red;
	private static final int COLOR_FONDO = R.color.blanco;
	
	LinearLayout ly318;
	
	protected abstract void onDespuesGuardar() throws SQLException;
	
	@SuppressLint("ClickableViewAccessibility") @Override
	protected void buildFields() throws Exception {

		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				enaho02Service.guardarCap2000(reg);
				onDespuesGuardar();
			}
		});
		
		///1
		txt2c = EnahoUtil.getIntegerField(this.getActivity(),altoComponente);
		txt2c.maxLength(2);
		txt2c.setMinValue(0);
		txt2c.setMaxValue(99);
		inP2c = new IntegerFieldInput(txt2c)
		.setRequerido(true)
		
//		.setOmitible(false, "9")//Comentado por:
		/* De: Yamile Patiño Saldaña 
			Enviado el: jueves, 05 de julio de 2018 11:40 a.m.
			Para: Ramon Delacruz Lazaro
			Asunto: RE: PROBLEMAS EN LA TABLET
		 */
		
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {

				int p104 = StringUtil.StringtoInt(valor);
				if(p104 == 0) {
			        return "Error. El valor no puede ser cero";
				}else if (p104>99) {
					return "El valor no puede ser mayor a 99";
				}
				String p2c = inP2c.getValor();  if (p2c==null || p2c.equals("")) p2c="0";
				int ip2c = 0;
				ip2c = Integer.parseInt(p2c);
				if(ip2c!=0 && ip2c != countparcelas) {
					return "El número de parcelas de P2C tiene que ser igual al número de registros de la tabla";
				}

				//Completos
				int incompletos =enaho02Service.EstadoIncompletoCap2000APersonaEntity(hogar, miembro.p201);
				
				if (incompletos!=0) {
					return "Falta completar preguntas 5C al 5F, modificar los registros de color rojo";
				}
				Double dP51 = (inP51.getValor()==null?0: Double.parseDouble(inP51.getValor()));
				Double dP52 = (inP52.getValor()==null?0: Double.parseDouble(inP52.getValor()));
				Double dP53 = (inP53.getValor()==null?0: Double.parseDouble(inP53.getValor()));
				Double dP54 = (inP54.getValor()==null?0: Double.parseDouble(inP54.getValor()));
				
				
				if(dP51.doubleValue() != dP53.doubleValue() || dP52.doubleValue() != dP54.doubleValue()) {

					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Actualizar valores P2B?");
					d.setMensaje("El valor total de la extensión = "+extensionSumatabla+", no coincide con el total declarado en P2B = "+extensionDeclarada+ " ,desea cambiarlo?");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}
						@Override
						public void onCancelar() throws Exception {
						}
						@Override
						public boolean onAceptar() throws Exception {
							
							inP51.setValor(inP53.getValor());
							inP52.setValor(inP54.getValor());
							return true;
						}
						});
					d.show();
					return "";
				}
				return null;
			}
		});
		f.agregar("P20002C", inP2c);
		////
		btnAgregarParcela= new ButtonComponent(getActivity());
		btnAgregarParcela.setSize(280, altoComponente+10);
		btnAgregarParcela.setText("Agregar Parcela");
		btnAgregarParcela.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
				try {	
					String cRenglon = findSiguienteNumeroPersonaCap2000A(hogar, miembro.p201);
					//String cRenglon = "1";
					int countCap2000A =0;
					String p2c;
					p2c = inP2c.getValor(); if (p2c==null || p2c.isEmpty()) p2c="0";
					int ip2c = 0;
					ip2c = Integer.parseInt(p2c);
					countCap2000A= enaho02Service.countCap2000A(hogar,miembro.p201);
					if (countCap2000A>0 && ip2c>0 && ip2c<=countCap2000A) {
						getCuestionarioContext().mostrarMensaje("Ya ingresó las parcelas declaradas en P2C");
					}else if (ip2c==0) {
						getCuestionarioContext().mostrarMensaje("Debe de ingresar un valor en la P2C");
					}else {
						abrirP5ADialog(cRenglon, inP2c.getValor());
					}
					
				
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				}
		});
		//
		txtP51 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(6, 3).readOnly().size(48, 130);
		inP51 = new DecimalFieldInput(txtP51);
		f.agregar("P20002B1", inP51);
		//
		txtP52 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(6, 3).readOnly().size(48, 130);
		inP52 = new DecimalFieldInput(txtP52);
		f.agregar("P20002B3", inP52);
		//
		txtP53 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(6, 3).readOnly().size(48, 130);
		inP53 = new DecimalFieldInput(txtP53);
		//
		txtP54 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(6, 3).readOnly().size(48, 130);
		inP54 = new DecimalFieldInput(txtP54);
		/////
		tabla = (TableComponentEnaho1) new TableComponentEnaho1(getActivity(), this, true)
		.addHeaderProperty(R.string.campoena02a_cap_2000p5b, 3, "getP2005bValor")
		.addHeaderProperty(R.string.campoena02a_cap_2000p5d0, 2, "P2005D")
		;
		tabla.size(400, 650).headerTextSize(16)
		;

	}
	
	protected void onCambioCgGrupo(String valor) throws Exception {
		grabarOrThrow();
	}
	
	protected abstract String findSiguienteNumeroPersonaCap2000A(Hogar hogar, String codperso) throws SQLException;
	
	protected void abrirP5ADialog(String codigo, String p2c) {
		
		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearP5ADialog(codigo, p2c);
		
		dialogo.setParent(AbstractCap2000Fragment.this);
		dialogo.setTitulo("Agregar Parcela");
		dialogo.show(fm, "dialogTag");
	}
	
	protected void abrirP5BDialog(String codigo, Double extension) {
		
		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearP5BDialog(codigo);
		
		dialogo.setParent(AbstractCap2000Fragment.this);
		dialogo.setTitulo("Parcela con extensión de "+extension+" Hectáreas");
		dialogo.show(fm, "dialogTag");
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		
		hogar = this.getActivityParent().getHogar();
		miembro = getActivityParent().getMiembro();
		
		cap = enaho02Service.findCap2000Entity(miembro);
		entityToFormulario(cap, f);

		cargarTabla();
		registerForContextMenu(tabla.getListView());
	}

	public final void cargarTabla() throws Exception {
		List<T> personas = findCap2000APersonaEntity(hogar);
		tabla.setData(personas);
		//Pintar
		int i=0;
		for(T cap2000A : personas) {
			int color =0;
			if(cap2000A.p2005d!=null && !cap2000A.p2005d.isEmpty()) {
				color = COLOR_COMPLETO;
			}
			else {
				color = COLOR_INCOMPLETO;
			}
			tabla.setCellColor(i++, -1, COLOR_FONDO , true, 16, color);		
		}
		//
		try {
			countparcelas= enaho02Service.countCap2000A(hogar,miembro.p201);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String p2c = inP2c.getValor();  if (p2c==null || p2c.equals("")) p2c="0";
		int ip2c = 0;
		ip2c = Integer.parseInt(p2c);
		if(ip2c!=0 && ip2c < countparcelas) {
			inP2c.setValor(String.valueOf(countparcelas));
		}
		
		extensionSumaPropiatabla = Math.round(enaho02Service.SumaHecPropiaCap2000APersonaEntity(hogar, miembro.p201)*1000)/ (double) 1000;
		extensionSumaNoPropiatabla = Math.round(enaho02Service.SumaHecNoPropiaCap2000APersonaEntity(hogar, miembro.p201)*1000)/ (double) 1000;
		
		extensionSumatabla = Math.round((extensionSumaPropiatabla+extensionSumaNoPropiatabla)*1000)/ (double) 1000;
		
		extensionPropia  =Double.valueOf(cap.p20002b1==null? "0.0":cap.p20002b1.toString());
		extensionNoPropia=Double.valueOf(cap.p20002b3==null? "0.0":cap.p20002b3.toString());
		
		extensionDeclarada= Math.round((extensionPropia+extensionNoPropia)*1000)/ (double) 1000;
		
		inP51.setValor(extensionPropia.toString());
		inP52.setValor(extensionNoPropia.toString());
		
		inP53.setValor(extensionSumaPropiatabla.toString());
		inP54.setValor(extensionSumaNoPropiatabla.toString());
		
	}

	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);

		try {
			if (view.equals(tabla.getListView())) {
				
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				CAMPOENA02_CAP_2000A cap2000A = (CAMPOENA02_CAP_2000A) info.targetView.getTag();
				
				menu.add(0, 1, 1, "Modificar Parcela de "+ cap2000A.getP2005bValor()+" Hectáreas");
				menu.add(0, 2, 2, "Eliminar Parcela de "+ cap2000A.getP2005bValor()+" Hectáreas");
			}
		} catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
	}

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
			if (item.getGroupId() == 0) {
				
				final CAMPOENA02_CAP_2000A e = (CAMPOENA02_CAP_2000A) info.targetView.getTag();
				switch (item.getItemId()) {
				case 1:					
					abrirP5BDialog(e.getP2005a(), Double.parseDouble(e.getP2005bValor()));
					break;	
				case 2:	
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Desea eliminar el renglón: "+e.getP2005bValor()+" Hectáreas");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						
						@Override
						public void onCerrar() throws Exception {
							cargarTabla();
						}
						
						@Override
						public void onCancelar() throws Exception {
							// TODO Auto-generated method stub
						}
						
						@Override
						public boolean onAceptar() throws Exception {
							
							eliminarCapPersona(hogar,e.getCodperso(),  e.getP2005a());
														
							return true;
						}
					});
					d.show();
					break;
				}
			}
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return true;
	}

	protected abstract List<T> findCap2000APersonaEntity(Hogar hogar);
	protected abstract DialogFragmentComponentWithoutXML crearP5ADialog(String codigoRenglon, String p2c);
	protected abstract DialogFragmentComponentWithoutXML crearP5BDialog(String codigoRenglon);
	protected abstract void eliminarCapPersona(Hogar hogar, String codigoPersona, String codigo)  throws Exception;
}