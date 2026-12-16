package gob.inei.enaho.fragment.enaho04.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.GridComponent;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.components.TextPicker;
import gob.inei.dnce.components.TextPickerItem;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.AnexoEntity;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_3;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.sql.SQLException;
import java.util.List;

import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.widget.LinearLayout;

public class P23AOtroDialog
extends DialogFragmentComponentItem
{	
	private final P50_001Dialog fragmento;
	protected Cap200Entity miembro;
	public GridComponent gridResultado;
	public GridComponent gridTitulos;
	public LabelComponent label1;
	
	public List<Integer> totales;
	public List<Double> total1;
	
	public IntegerField ntrab;
	protected IntegerFieldInput inntrab;
	
	public P23AOtroDialog(P50_001Dialog fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
	
	Formulario f;
	Formulario f2;
	private Hogar hogar;
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	private TextPicker <AnexoEntity>txtPicker;
	LinearLayout lyprincipal;
	LinearLayout lydetalle;
	LinearLayout lytotal;
	LinearLayout lytitulos;
	public String ocurrencia;
	public String cod;
	public String subcod;
	public Boolean editar;
	public String producto;
	public Integer indexOtros;
	
	@FieldAnnotation(orderIndex = 1)
	public IntegerField txt23A_1;
	Input1 inP23A_1;
	
	CAMPOENA04_CAP_1 cap1;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {
		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		f = new Formulario(cc);
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("ACTIVID", cap1.activid);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("E23N", cod);
				try {
					if (editar) ocurrencia=subcod;  
					else ocurrencia = enaho04Service.findSiguienteNumeroC50_23(hogar, "E23N1",cod,"3",miembro.p201,cap1.activid);					
					reg.agregar("E23N1", ocurrencia);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
				reg.agregar("E23A", "1");				
				reg.agregar("COMPLETO", "1");
				enaho04Service.guardarCap30(reg);				
				f2.guardar();
			}
		});
		
		f2 = new Formulario(cc);		
		f2.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("PREGUNTA", "P609-"+cod);
				reg.agregar("OCURRENCIA", ocurrencia);				
				reg.agregar("DESCRIPCION", txtPicker.getTxtField().getText().toString());
				reg.agregar("COMPLETO", "1");
				TextField temp = EnahoUtil.getTextField(getActivity(), altoComponente).soloTexto();
				temp.setMaxLength(70);
				TextFieldInput temp2 = new TextFieldInput(temp);				
				temp2.setValor(txtPicker.getTxtField().getText().toString());
				enaho04Service.guardarOtrosIngresos(cap1, "E23A-"+cod, ocurrencia,temp2.getValor());
				//enaho01Service.guardarOtrosHogar(hogar,"E23A-"+cod, ocurrencia,txtPicker.getTxtField().getText().toString());
			}
		});
		f2.agregar("COMPLETO", "1");
		
		label1 = new LabelComponent(getActivity()).text("Gasto mensual?").colorFondo(R.color.light_plono).size(altoComponente, 230).centrar();
		
		txtPicker = new TextPickerItem<AnexoEntity>(getActivity());
		List<AnexoEntity> anexos = enaho01Service.findByAnexosByCategoriaOrderByDescripcion("23","O");
		AnexoEntity itemAnexo = new AnexoEntity();
		itemAnexo.orden="";
		itemAnexo.descripcion="";
		txtPicker.agregar(itemAnexo);
		for(AnexoEntity it : anexos) {
			txtPicker.agregar(it);
		}
		
		txtPicker.getTxtField().alfanumerico().readOnly(false).setSize(altoComponente, 550);
		
		txt23A_1 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 230).maxLength(7);				
		inP23A_1 = new IntegerFieldInput(txt23A_1)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if(!valor.isEmpty()) {					
					if (txtPicker.getTxtField().getText().toString().equals("")) return "Debe ingresar la descripción del artículo";					
					}
				return null;
			}
		});
		f.agregar("E23GG", inP23A_1);
								
		f.setRequeridoInicial(true);
	}
	
	public GridComponent gridComponent() {
		return new GridComponent(this.getActivity(),8);
	}
	
	public LinearLayout linearLayout() {
		return new LinearLayout(this.getActivity());
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo)  {
		LinearLayout lyPicker = new LinearLayout(getActivity());
		lyPicker.setOrientation(LinearLayout.HORIZONTAL);
		lyPicker.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,altoComponente+40));
		lyPicker.addView(txtPicker);
		contenedor.addView(createQuestionSection(0,lyPicker));		
		lydetalle = new LinearLayout(getActivity());
		lydetalle.setOrientation(LinearLayout.VERTICAL);
		lydetalle.setGravity(Gravity.CENTER);
		contenedor.addView(createQuestionSection(0, createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, label1), createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, txt23A_1)));		
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		f.limpiar();				
		if (editar) {
			txtPicker.getTxtField().setText(producto);
			CAMPOENA04_CAP_3 e = enaho04Service.findCap3Entities(miembro,miembro.activ, cod, subcod);
			UtilDNCE.entityToFormulario(e, f);
		} else {
			if (indexOtros!=null) txtPicker.setItembyIndex(indexOtros);
		}
				
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar() ;
	}	

	@Override
	protected void onCerrar() throws Exception {
		if (txtPicker.getPos()>0) fragmento.setIndexOtros(txtPicker.getPos()+1);
		fragmento.cargarTabla(cod);
		fragmento.f.guardarSinValidar();
		super.onCerrar();
	}

	public String getCod() {
		return cod;
	}

	public void setCod(String cod) {
		this.cod = cod;
	}

	public String getSubcod() {
		return subcod;
	}

	public void setSubcod(String subcod) {
		this.subcod = subcod;
	}

	public Boolean getEditar() {
		return editar;
	}

	public void setEditar(Boolean editar) {
		this.editar = editar;
	}

	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public CAMPOENA04_CAP_1 getCap1() {
		return cap1;
	}

	public void setCap1(CAMPOENA04_CAP_1 cap1) {
		this.cap1 = cap1;
	}

	public Cap200Entity getMiembro() {
		return miembro;
	}

	public void setMiembro(Cap200Entity miembro) {
		this.miembro = miembro;
	}
	
	public Integer getIndexOtros() {
		return indexOtros;
	}

	public void setIndexOtros(Integer indexOtros) {
		this.indexOtros = indexOtros;
	}
}
