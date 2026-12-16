package gob.inei.enaho.fragment.enaho02;

import java.sql.SQLException;
import java.util.List;

import android.annotation.SuppressLint;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho02Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.P601ADialog;
import gob.inei.enaho.fragment.enaho01.dialog.P601Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2000A;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2100;
import gob.inei.enaho.model.entity.CAMPOENA02_REPORTE;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap601Entity;
import gob.inei.enaho.model.entity.ProductoE02_601;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import util.NumberUtil;
import util.form.respuesta.Formulario;

public abstract class AbstractCap2800BFragment<T extends CAMPOENA02_CAP_2100> 
extends Enaho02Fragment {
	
	public LabelComponent lblTitulo;	
	
	public TableComponentEnaho1 tabla;
	
	public Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();

	public Hogar hogar;	
	
	Formulario f;
	protected Cap200Entity miembro;	
	
//	private static final int COLOR_COMPLETO = R.color.green_enapres;
//	private static final int COLOR_INCOMPLETO = R.color.red;
//	private static final int COLOR_FONDO = R.color.blanco;
//	private static final int COLOR_FONDO_601 = R.color.super_light_sky;
	
	private CAMPOENA02_REPORTE reporte;

	@SuppressLint("ClickableViewAccessibility") @Override
	protected void buildFields() throws Exception {
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena02_cap_rep_titulo);
		tabla = new TableComponentEnaho1(getActivity(), this, true)
		.addHeaderProperty(R.string.campoena02_cap_rep_01, 1.5f, "cap")
		.addHeaderProperty(R.string.campoena02_cap_rep_02, 3, "producto")
		.addHeaderProperty(R.string.campoena02_cap_rep_03, 2, "p2100b")
		.addHeaderProperty(R.string.campoena02_cap_rep_04, 3, "p21002e")
		.addHeaderProperty(R.string.campoena02_cap_rep_05, 2, "p21001b")
		//.addHeaderProperty(R.string.campoena02_cap_rep_06, 2, "p21002m")//total
		;
		tabla.size(500, 750).headerTextSize(16);
		//
	}	

	@Override
	public void cargarDatosOrThrow() throws Exception {
		
		hogar = this.getActivityParent().getHogar();
		miembro = getActivityParent().getMiembro();				
		cargarTabla();
		registerForContextMenu(tabla.getListView());

	}
	public final void cargarTabla() throws SQLException {
		List<CAMPOENA02_REPORTE> lista = findCapReporteEntity(hogar);		
		tabla.setData(lista);
		//Pintar
//		int total_productos = 0;
//		int i=0;
		Boolean mensaje601 = false;
//		for(CAMPOENA02_REPORTE cap2100 : lista) {
//			int color =0;
						//tabla.setCellColor(i++, -1, COLOR_FONDO , true, 16, color);	
			/*
			if(cap2100.p21002m!=null) {
				if (findProductos601(hogar, cap2100.p21002e, cap2100.p2100b) > 0) 
				{
					tabla.setCellColor(i, -1, COLOR_FONDO_601 , true, 16, color);
					mensaje601 = true;
				}
			} else tabla.setCellColor(i, -1, COLOR_FONDO , true, 16, color);
			i++;
			*/
//		}		
		if (mensaje601) {
			ToastMessage.msgBox(getActivity(), "Revise en los productos marcados su autoconsumo en el cap 601",
			ToastMessage.MESSAGE_INFO,
			ToastMessage.DURATION_SHORT);//ToastMessage.DURATION_LONG);
		}
		
	}
	
	public Integer findProductos601(Hogar hogar, String p21002e, String p2100b) throws SQLException {
		Integer resultado = 0;
		if (p2100b.equals("1127") || p2100b.equals("1152") || p2100b.equals("1424") || p2100b.equals("1432") || p2100b.equals("1610"))	{
//			String p2100b_ = enaho02Service.findProducto02Entity(p2100b).p601a.substring(0, 2);
//			if (enaho02Service.findProductos02in601(hogar, p2100b_) == 0) 
				resultado = 2;				
		}
		else {
//			if (enaho02Service.findProduct02in601(hogar, p2100b) == 0) 
				resultado = 1;
		}
		return resultado;
	}
	
	public Integer findProductos601SinAutoconsumo(Hogar hogar, String p21002e, String p2100b) throws SQLException {
		Integer resultado = 0;
		ProductoE02_601 prod = enaho02Service.findProducto02Entity(p2100b);
		if (prod != null) {		
			if (p2100b.equals("1127") || p2100b.equals("1152") || p2100b.equals("1424") || p2100b.equals("1432") || p2100b.equals("1610"))	{
				String p2100b_ = enaho02Service.findProducto02Entity(p2100b).p601a.substring(0, 2);
				if (enaho02Service.findProductos02in601(hogar, p2100b_) == 0) 
					resultado = 2;				
			}
			else if (enaho02Service.findProduct02in601(hogar, p2100b) == 0) 
				resultado = 1;
		}
		return resultado;
	}	
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view, ContextMenuInfo menuInfo) {
		
		super.onCreateContextMenu(menu, view, menuInfo);
		try {
			if (view.equals(tabla.getListView())) {
				
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				CAMPOENA02_REPORTE cap2100 = (CAMPOENA02_REPORTE) info.targetView.getTag();								
				if(cap2100.p21002m!=null) {
					//Integer temp = findProductos601SinAutoconsumo(hogar, cap2100.p21002e, cap2100.p2100b);
					Integer temp = findProductos601(hogar, cap2100.p21002e, cap2100.p2100b);
					if(temp==1)
						temp=2;//para que siempre abra grupo de productos
					if (temp == 1)//producto
						menu.add(0, 3, 3, "Verificar Autoconsumo Cap 601 de "+ cap2100.producto);
					if (temp == 2)//grupo
						menu.add(0, 4, 4, "Verificar Autoconsumo Cap 601 "+ cap2100.producto);
				}				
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
											
				final CAMPOENA02_REPORTE e = (CAMPOENA02_REPORTE) info.targetView.getTag();
				setReporte(e);

				switch (item.getItemId()) {
				case 1:					
					
					break;
				case 2:
					
					break;
				case 3://PRODUCTO		
					ProductoE02_601 prod = enaho02Service.findProducto02Entity(e.p2100b);
					if(prod!=null) {
						// metodo para agregar en caso no exista tendremos 2 casos
						Cap601Entity c601 = enaho02Service.findCap601Entity(hogar, prod.p601a==null?"":prod.p601a, prod.produc61==null?"":prod.produc61);
						//c601 = null;//para que siempre abra grupo de productos
						if (c601==null) {
							if (prod.p601a!=null) 
								abrirDialog(prod.p601a,e.producto, false, enaho02Service.findProducto61(prod.p601a.substring(0,1), prod.p601a.substring(2,3))); //buscar producto x codigo
							else {
								//ProductoEntity prod601 = enaho02Service.findProducto601(prod.produc61);
								String grupo = enaho02Service.findProductoinAnexo(prod.produc61);
								Integer otros = enaho02Service.findProductosOtrosin601(hogar,grupo);							
								if (otros > 0 ) {
									abrirDialog(grupo+NumberUtil.intToString(otros+1, 2),e.producto, true, prod.produc61);
								} else {
									abrirDialog(grupo+NumberUtil.intToString(enaho02Service.findMaxIteminProducto(grupo)+1, 2),e.producto, true, prod.produc61);
								}
								
							}
						} else 
							abrirDialog(c601.p601a,e.producto, false, "");	
					}
					break;					
				case 4://GRUPO			
					ProductoE02_601 prod2 = enaho02Service.findProducto02Entity(e.p2100b);
					if(prod2!=null) {
						//Cap601Entity c6012 = enaho02Service.findCap601Entity(hogar, prod2.p601a, prod2.produc61);
						abrirDialog02(prod2.p601a.substring(0,2) ,e.producto);
					}
					break;	
				}
			}
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}
	
	protected void abrirDialog(String codigo, String descripcion, Boolean otro, String codProducto) {		
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentItem dialogo = crearDialog(codigo, descripcion, otro, codProducto);		
		dialogo.setParent(this);		
		dialogo.setTitulo(codigo+". "+descripcion);
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentItem crearDialog(String codigo, String descripcion, Boolean otro, String codProducto) {
		P601ADialog d = new P601ADialog(codigo, AbstractCap2800BFragment.this, descripcion, otro, codProducto);
		return d;
	}
	
	protected void abrirDialog02(String codigo, String descripcion) {		
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentItem dialogo = crearDialog02(codigo);
		dialogo.setParent(this);
		dialogo.setTitulo(codigo+". "+descripcion);
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentItem crearDialog02(String codigo) {
		P601Dialog d = new P601Dialog(codigo, AbstractCap2800BFragment.this);
		return d;
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		Integer faltantes = enaho02Service.EstadoIncompletoCap2100PersonaEntity(hogar, miembro.p201);
		if (faltantes !=0) {
			getCuestionarioContext().mostrarMensaje("Falta terminar el diligenciamiento de los registros de color rojo");
			return false;		
		}
		return true;
		
	}

	@Override
	public boolean grabarSinValidar() throws Exception {
		return true;
	}

	protected abstract List<T> findCap2100PersonaEntity(Hogar hogar);
	protected abstract DialogFragmentComponentWithoutXML crearP1ADialog(String codigoRenglon);
	protected abstract DialogFragmentComponentWithoutXML crearCap2100ProdDialog(String codigoRenglon);
	protected abstract void eliminarCapPersona(Hogar hogar, String codigoPersona, String codigo)  throws Exception;

	protected String findSiguienteNumeroPersonaCap2000A(Hogar hogar,
			String codperso) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	protected List<CAMPOENA02_CAP_2000A> findCap2000APersonaEntity(Hogar hogar) {
		// TODO Auto-generated method stub
		return null;
	}

	protected List<CAMPOENA02_REPORTE> findCapReporteEntity(Hogar hogar) {
		// TODO Auto-generated method stub
		return null;
	}

	public CAMPOENA02_REPORTE getReporte() {
		return reporte;
	}

	public void setReporte(CAMPOENA02_REPORTE reporte) {
		this.reporte = reporte;
	}	
	
}