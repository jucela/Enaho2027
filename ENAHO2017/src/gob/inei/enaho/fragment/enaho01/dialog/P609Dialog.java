package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho01.Cap609Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap609Entity;
import gob.inei.enaho.model.entity.Otros609;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.math.BigDecimal;
import java.util.List;

import util.StringUtil;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class P609Dialog
extends DialogFragmentComponentItem
{	
	Formulario f;
	Formulario f2;
	private Hogar hogar;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	public DecimalField txt609a;
	private TableComponentEnaho1 tcOtros;
	public ButtonComponent btnAgregar;
	
	Input1 in609a;
	
	public Double opcion1;
	
	public DecimalField txt609_1;
	Input1 inP609_1; 
	
	Cap609Fragment fragmCap609;
	public String cod;
	public String producto;
	public Integer indexOtros;
			
	@Override
	protected void buildFields(final String codigo) throws Exception {		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
			
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P609N", codigo);
				reg.agregar("P609N1", getSubCodigo());
				reg.agregar("P609", "1");				
				reg.agregar("COMPLETO", "1");				
				enaho01Service.guardarCap609(reg);
				enaho01Service.guardarOtrosHogar(hogar,"P609", codigo+getSubCodigo(), producto);
				if (codigo.equals("09")) fragmCap609.actualizarEspecifique();
			}
		});
		
		tcOtros = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(420, 900)
				.dataColumHeight(65).headerHeight(65).headerTextSize(15));
		
		tcOtros.addHeader(R.string.p609_otros_1, 2f);
		tcOtros.addHeader(R.string.p609_otros_2, 1f);

		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setSize(180, altoComponente+10);
		btnAgregar.setText("Agregar Otro");
		btnAgregar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
					P609OtroDialog d = new P609OtroDialog(P609Dialog.this);
					d.setTitulo("Seleccione los datos de Otros");
					d.setCod(codigo);
					d.setEditar(false);
					d.setIndexOtros(indexOtros);
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
			}	
		});
		
		txt609a = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7,1);
		in609a = new DecimalFieldInput(txt609a).setOmitible(true,Input.MISSING_7_1)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				BigDecimal b = StringUtil.StringtoBigDecimal(valor);
				if(!(b.doubleValue()>0)) {
					return "El valor debe ser mayor que cero";
				}
				return null;
			}
		})
		;
		f.agregar("P609A",in609a);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		if (codigo.equals("09")) { 
			contenedor.addView(createQuestionSection(0,btnAgregar,tcOtros.getTableView()));
		}
		contenedor.addView(createQuestionSection(R.string.p609a,txt609a));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		cod = codigo;
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		if (codigo.equals("09")) { 
			cargarTabla(cod);
			registerForContextMenu(tcOtros.getListView());
		}
		Cap609Entity e = enaho01Service.findCap609Entity(hogar, codigo, getSubCodigo());
		fragmCap609 = (Cap609Fragment) this.getParent();
		UtilDNCE.entityToFormulario(e, f);		
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,ContextMenuInfo menuInfo) {
		
		fragmCap609 = (Cap609Fragment)this.getParent();		
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {		
			if (view.equals(tcOtros.getListView())) {
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
				final Otros609 c = (Otros609) info.targetView.getTag();
				MenuItem modify = menu.add("Modificar");
		        MenuItem delete = menu.add("Eliminar");
		        delete.setOnMenuItemClickListener(new OnMenuItemClickListener() {
	                  public boolean onMenuItemClick(MenuItem item) {	               	                      
		  					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), fragmCap609.getCuestionarioContext());
		  					d.setTitle("Desea eliminar el articulo: "+c.descripcion);
		  					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {						
	  						@Override
	  						public void onCerrar() throws Exception {
	  							cargarTabla(cod);
	  						}
	  						
	  						@Override
	  						public void onCancelar() throws Exception {
	  							// TODO Auto-generated method stub
	  						}
	  						
	  						@Override
	  						public boolean onAceptar() throws Exception {
	  							enaho01Service.eliminar609Otros(hogar, c.p609n, c.p609n1, "P609-"+cod);
	  							cargarTabla(cod);
	  							f.guardarSinValidar();
	  							return true;
	  						}
	  					});
	  					d.show();						
	                          return true;
	                  }
		        });		
		        
		        modify.setOnMenuItemClickListener(new OnMenuItemClickListener() {
	                  public boolean onMenuItemClick(MenuItem item) {
	                	  P609OtroDialog d = new P609OtroDialog(P609Dialog.this);
	  						d.setTitulo("Seleccione los datos de Otros");
	  						d.setCod(cod);
	  						d.setSubcod(c.p609n1);
	  						d.setEditar(true);
	  						d.setProducto(c.descripcion);
	  						FragmentManager fm = getFragmentManager();
	  						d.show(fm, "dialog");                      
                            return true;
	                  }
		        });		
		        
			}
		} catch(Exception e) {
			fragmCap609.getCuestionarioContext().manejarExcepcion(e);			
		}
	}
	
	public final void cargarTabla(String codigo) throws Exception {
		List<Otros609> lista =  enaho01Service.findCap609ListOtros(hogar, "P609-"+codigo,codigo, "00");
		opcion1=0.0;
		producto = "";
		int i=1;
		for (Otros609 item:lista) {
			if (!(item.p609a == null)) opcion1 = opcion1 + item.p609a.doubleValue();
			if (i==1) producto = item.descripcion; else producto = producto+" ,"+item.descripcion;i++;
		}
		 			 
		 in609a.setValor(String.valueOf(opcion1));		 
		tcOtros.setData(lista, "descripcion","getP609a");
	}


	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
	
	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public Integer getIndexOtros() {
		return indexOtros;
	}

	public void setIndexOtros(Integer indexOtros) {
		this.indexOtros = indexOtros;
	}	
	
}
