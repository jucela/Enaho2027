package gob.inei.enaho.fragment.verificar;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.TextBoxField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.model.domain.reporte.PreciosExtremosHogarEntity;
import gob.inei.enaho.model.entity.Cap601Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;

import java.util.List;

import util.NumberUtil;
import util.android.form.respuesta.EditTextInput;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.View;
import android.widget.LinearLayout;

public class ProductosNoCompradosDialog 
	extends DialogFragmentComponentWithoutXML
	{
		
		GrupoInputImpl grid01;
		GridComponentEnaho gridRuta;
				
		public IntegerField txtConglome;
		Input1 inConglome;

		public IntegerField txtVivienda;
		Input1 inVivienda;
		
		public IntegerField txtHogar;
		Input1 inHogar;
		
		public TextField txtCuestionario;
		Input1 inCuestionario;
		
		public TextField txtPregunta;
		Input1 inPregunta;		
		
		public TextField txtProducto;
		Input1 inProducto;
		
		public IntegerField txtGrupo;
		Input1 inGrupo;
		
		public IntegerField txtGrupoSugerido;
		Input1 inGrupoSugerido;
		
		ButtonComponent btnCambiarGrupo;
		
				
		public PreciosExtremosHogarEntity producto;		
	
		Formulario f;
		
		private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
		
		public final ProductosNoCompradosVerificacionFragment fragmento;
		
		public ProductosNoCompradosDialog(ProductosNoCompradosVerificacionFragment fragmento) {
			this.fragmento = fragmento;
			this.setParent(fragmento);
		}
		
		@Override
		protected void buildFields() throws Exception {
			CuestionarioContext cc = (CuestionarioContext) getActivity();
			
			f = new Formulario(cc);
			f.setOnGuardarListener(new OnGuardarRegistroListener() {
				@Override
				public void onGuardar(RegistroImpl reg) throws Exception {					 
					reg.agregar("CONGLOME", producto.conglomerado);
					reg.agregar("VIVIENDA", producto.vivienda);
					reg.agregar("HOGAR", producto.hogar);
					reg.agregar("P601A", producto.codigo);
					enaho01Service.guardarOtroProducto(null,reg);					
				}
			});
			
			txtConglome = EnahoUtil.getIntegerField(getActivity(), altoComponente).completarCaracteres(6, "0", TextBoxField.DIRECCION_COMPLETAR.IZQUIERDA);
			inConglome = new IntegerFieldInput(txtConglome)
			.setSoloLectura(true)
			;			
			
			txtVivienda = EnahoUtil.getIntegerField(getActivity(), altoComponente).completarCaracteres(3, "0", TextBoxField.DIRECCION_COMPLETAR.IZQUIERDA);
			inVivienda = new IntegerFieldInput(txtVivienda)
			.setSoloLectura(true)
			;
			
			txtHogar = EnahoUtil.getIntegerField(getActivity(), altoComponente).completarCaracteres(2, "0", TextBoxField.DIRECCION_COMPLETAR.IZQUIERDA);
			inHogar = new IntegerFieldInput(txtHogar)
			.setSoloLectura(true)
			;

			gridRuta = new GridComponentEnaho(this.getActivity(),2);			
			gridRuta.agregarLabelComponent(R.string.pt_conglome, altoComponente, 210);
			gridRuta.addComponent(txtConglome);
			gridRuta.agregarLabelComponent(R.string.pt_vivienda, altoComponente, 210);
			gridRuta.addComponent(txtVivienda);			
			gridRuta.agregarLabelComponent(R.string.ott_hogar, altoComponente, 210);
			gridRuta.addComponent(txtHogar);
			
			gridRuta.agregarLabelComponent(R.string.ott_otros, altoComponente, 250);
			
			txtProducto = gridRuta.agregarTextField(altoComponente, 650);
			inProducto = new EditTextInput(txtProducto)
			.setRequerido(true);	
						
			f.agregar("NOMBRE_OTRO", inProducto);
			
			txtGrupo = new IntegerField(getActivity()).size(altoComponente, 650);
			inGrupo = new EditTextInput(txtGrupo).setRequerido(true).setSoloLectura(true);
			TextFieldInput.cambiarColor(txtGrupo);
			
			txtGrupoSugerido = new IntegerField(getActivity()).size(altoComponente, 650);
			inGrupoSugerido = new EditTextInput(txtGrupoSugerido).setRequerido(true).setSoloLectura(true);
			TextFieldInput.cambiarColor(txtGrupoSugerido);
			
			gridRuta.agregarLabelComponent(R.string.ott_grupo, altoComponente, 210);
			gridRuta.addComponent(txtGrupo);
			
			
			gridRuta.agregarLabelComponent(R.string.ott_grupoSugerido, altoComponente, 210);
			gridRuta.addComponent(txtGrupoSugerido);
			
			btnCambiarGrupo = new ButtonComponent(getActivity(),
					gob.inei.dnce.R.style.btnStyleButtonGreen).text(
					R.string.btn_cambiar_grupo).size(250, 60);
			btnCambiarGrupo.setOnClickListener(new View.OnClickListener() {			
				@Override
				public void onClick(View v) {
					try {
						CuestionarioContext cc = (CuestionarioContext) getActivity();						
						List<Cap601Entity> listaP = enaho01Service.findCap601EntityByCategoria(producto.conglomerado, producto.vivienda, producto.hogar, producto.grupo);						
						if (!listaP.isEmpty()) {
							String nuevoCodigo = producto.grupo+NumberUtil.intToString(listaP.size()+1, 2);
							enaho01Service.actualizarP601Verificar(producto.conglomerado,producto.vivienda,producto.hogar, producto.codigo, nuevoCodigo );							
							inGrupo.setValor(producto.grupo);
							btnCambiarGrupo.setVisibility(View.GONE);
							producto.codigo = nuevoCodigo;
							cc.mostrarMensaje("Se cambio el Grupo");
						}
					}
					catch(Exception e) {
						((CuestionarioContext) getActivity()).manejarExcepcion(e);
					}
				}
			});

		}
		
		@Override
		protected void addComponents(LinearLayout contenedor) {			
			contenedor.addView(createQuestionSection(0, gridRuta.component()));			
		}
		
		@Override
		protected void cargarDatosOrThrow() throws Exception {			
			inConglome.setValor(producto.conglomerado);
			inVivienda.setValor(producto.vivienda);
			inHogar.setValor(producto.hogar);
			inProducto.setValor(producto.descripcion);
			inGrupo.setValor(producto.getGrupo());
			if (producto.grupo==null || producto.getGrupo().equals(producto.grupo)) {				
				btnCambiarGrupo.setVisibility(View.GONE);
			}
			inGrupoSugerido.setValor(producto.grupo);
		}
		
		
		@Override
		protected boolean onAceptar() throws Exception {		
			return f.guardar();
		}
		
		@Override
		protected void onCerrar() throws Exception {
			fragmento.llenarListado();
			super.onCerrar();
		}

		public PreciosExtremosHogarEntity getProducto() {
			return producto;
		}

		public void setProducto(PreciosExtremosHogarEntity producto) {
			this.producto = producto;
		}		
				
				
		
}
