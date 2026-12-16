package gob.inei.enaho.dnce.components.input;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.R;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.CheckGroupOtherField.Data;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.dnce.components.EnahoFactory;
import gob.inei.enaho.dnce.components.widgets.QuestionSection;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.form.RadioButtonData;
import util.android.form.respuesta.CheckBoxInput;
import util.android.form.respuesta.CheckGroupInput;
import util.form.pregunta.ItemsOtro;
import util.form.respuesta.listener.Input1Listener;
import util.patron.command.Command1;

/**
 * 
 * @author Rdelacruz
 *
 */
public class CheckGroupOtherFieldInput 
extends CheckGroupInput
{
	private final int altoComponente;
	private final List<DecimalFieldInput> decimalFieldInputs;
	private boolean mostrarValor;
	
	private boolean llamadoSoloLectura = false; 
	
	public CheckGroupOtherFieldInput(CheckGroupOtherField view) {
		super(view);
		view.setOnCheckedChangeListenerAlterno(this);
		decimalFieldInputs = new ArrayList<DecimalFieldInput>();
		
		int alto = view.getAltoCheckBox();//view.getLayoutParams().height;
		if(alto==LinearLayout.LayoutParams.WRAP_CONTENT) {
			alto = 54;
		}
		this.altoComponente = alto;
		this.mostrarValor = true;
	}
	
	@Override
	protected void soloLectura(final boolean soloLectura) {		
		try {
			if(soloLectura==false && llamadoSoloLectura==false)
				return ;
			
			iterarButtons(new Command1<CheckBoxInput>() {			
				@Override
				public void execute(CheckBoxInput obj) throws Exception {
					Util.lockView(getView().getContext(), soloLectura, obj.getView());
					//Util.lockView(getView().getContext(), false, obj.getView());//Causa que se tenga que presionar dos veces un check
				}
			});
			llamadoSoloLectura = true;			
		} catch (Exception e) {
			this.getContext().manejarExcepcion(e);
		}
	}
	
	//Cuando hago check no se llama este método
	protected void setOnCheckedChangeListener(CheckBox b) {		
		
	}
	
	protected final void onCambioValor(CheckBoxInput cbiSeleccionado) throws Exception {
		CheckBox b = cbiSeleccionado.getView();
		Data dt = (Data) b.getTag(R.id.textview);
		if(dt!=null && dt.txtCodigoOtro!=null) {
			RadioButtonData rbd = (RadioButtonData) dt.radioButtonData;
			Fragment f = rbd.itemsOtro.getFragmento();			
			FragmentForm ff = f instanceof FragmentForm ? (FragmentForm)f : null;
						
			if(b.isChecked() && ff!=null && !ff.isCargaInicial()) {				
				RadioGroupOtherFieldInputDialog d = new RadioGroupOtherFieldInputDialog(rbd.itemsOtro,rbd);
				d.setTitulo("Seleccione un item");
				FragmentManager fm = rbd.itemsOtro.getFragmento().getFragmentManager();
				d.show(fm, "dialog");
			}
		}
		
		if(cbiSeleccionado instanceof CheckBoxFieldInput) {
			CheckBoxFieldInput cgin = (CheckBoxFieldInput) cbiSeleccionado; 
			if(cgin.getSubitems()!=null) {
				Fragment f = cgin.getSubitems().getFragmento();
				FragmentForm ff = f instanceof FragmentForm ? (FragmentForm)f : null;
				
				if(b.isChecked() && ff!=null && !ff.isCargaInicial()) {
					abrirSubitems(cgin.getSubitems());
				}
				
				cgin.getSubitems().getBtn().setEnabled(b.isChecked());
			}
		}
		
		super.onCambioValor(cbiSeleccionado);
	}
	
	private void abrirSubitems(SubItems items) {
		CheckGroupOtherFieldInputDialog d = new CheckGroupOtherFieldInputDialog(items);
		d.setTitulo("Seleccione un item");
		FragmentManager fm = items.getFragmento().getFragmentManager();
		d.show(fm, "dialog");
	}
	
	public CheckGroupOtherFieldInput agregar(String key, int etiquetaID, String nombreCheck, SubItems items, View ... views) throws Exception {
		return agregar(key,getView().getResources().getString(etiquetaID),nombreCheck,items,views);
	}
	
	public CheckGroupOtherFieldInput agregar(String key, int etiquetaID, String nombreCheck, View ... views) throws Exception {
		return agregar(key,etiquetaID,nombreCheck,null,views);
	}
	
	public CheckGroupOtherFieldInput agregar(String key, String etiqueta, String nombreCheck, SubItems items, View ... views) throws Exception {
		agregarInput(key,etiqueta,nombreCheck,items,views);
		return this;
	}
	
	public CheckGroupOtherFieldInput agregar(String key, String etiqueta, String nombreCheck, View ... views) throws Exception {
		return agregar(key,etiqueta,nombreCheck,(SubItems)null,views);
	}
	
	public DecimalFieldInput agregarDecimalField(CheckBoxInput cb, String nombre, String etiqueta, DecimalField df) throws Exception {
		DecimalFieldInput in = new DecimalFieldInput(df);
		if(etiqueta!=null)
			in.setEtiquetaCorta(etiqueta);
		decimalFieldInputs.add(in);	
		cb.agregarEditText(nombre, in, null);
		return in;
	}
	
	public DecimalFieldInput agregarDecimalField(String nombre, String etiquetaDecimalField, int longitud, int decimales) throws Exception {
		CheckGroupOtherField cg = this.getView();
		DecimalField df = new DecimalField(cg.getContext())
			.size(cg.getAltoCheckBox(), 100)
			.numeric(longitud, decimales);
		cg.getLyUltimo().addView(df);		
		df.setHint(etiquetaDecimalField);		
		return agregarDecimalField(getUltimoCheckBoxInput(),nombre,etiquetaDecimalField,df);
	}
	
	public void iterarDecimalFieldInputs(Command1<DecimalFieldInput> comando) throws Exception {
		for(DecimalFieldInput in : decimalFieldInputs) {
			comando.execute(in);
		}
	}
	
	public BigDecimal getTotal(String missingTotal) throws Exception {		
		boolean porLoMenosUnoHabilitado = false;
		boolean todosMissing = true;
		
		BigDecimal total = new BigDecimal(0);
		for(DecimalFieldInput in : decimalFieldInputs) {
			DecimalField df = in.getView();
			if(df.isEnabled()) {
				porLoMenosUnoHabilitado = true;
				
				if(!in.isMissing()) {
					todosMissing = false;
					BigDecimal b = StringUtil.StringtoBigDecimal(df.getText().toString());
					if(b!=null)
						total = total.add(b);	
				}								
			}
		}
		
		if(porLoMenosUnoHabilitado && todosMissing)
			return StringUtil.StringtoBigDecimal(missingTotal);
		
		return total;
	}
	
	private CheckBoxFieldInput agregarInput(String key, String etiqueta, String nombreCheck, final SubItems items, View ... views) throws Exception {
		CheckBoxField cb = getView().agregar(key,calcularEtiqueta(key,etiqueta), views);		
		CheckBoxFieldInput input = new CheckBoxFieldInput(cb);
		input.setSubitems(items);
		input.setNoCambiarColorOnFocus(true);
		if(items!=null) {
			ButtonComponent btn = new ButtonComponent(getView().getContext());
			btn.setText("ABRIR");
			btn.setSize(200, altoComponente);
			btn.setEnabled(false);
			btn.setOnClickListener(new View.OnClickListener() {
				
				@Override
				public void onClick(View arg0) {
					abrirSubitems(items);
				}
			});
			
			items.setBtn(btn);
			LinearLayout ly = (LinearLayout)cb.getParent();
			ly.addView(btn);
		}
		this.agregar(nombreCheck, input);
		return input; 
	}
	
	public CheckGroupOtherFieldInput agregarOtro(String key, String etiqueta,String nombreCheck, String nombreOtro) throws Exception {
		return agregarOtro(key,etiqueta,nombreCheck,nombreOtro,null,false, null);
	}
	
	public CheckGroupOtherFieldInput agregarOtro(String key, int etiquetaID,String nombreCheck, String nombreOtro) throws Exception {
		return agregarOtro(key,getView().getResources().getString(etiquetaID),nombreCheck, nombreOtro);
	}

	public CheckGroupOtherFieldInput agregarOtroExclusivo(String key, String etiqueta,String nombreCheck, Input1Listener listener) throws Exception {
		return agregarOtro(key,etiqueta,nombreCheck,null,listener,true, null);
	}
	
	public CheckGroupOtherFieldInput agregarOtro(String key, int etiquetaID, String nombreCheck, Input1Listener listener) throws Exception {
		return agregarOtro(key,getView().getResources().getString(etiquetaID), nombreCheck, listener);
	}
	
	public CheckGroupOtherFieldInput agregarOtro(String key, String etiqueta,String nombreCheck, Input1Listener listener, View ... views) throws Exception {
		return agregarOtro(key,etiqueta,nombreCheck,listener,null, views);
	}
	
	//Abre dialogo para seleccionar un solo otro de una lista
	public CheckGroupOtherFieldInput agregarOtro(String key, String etiqueta,String nombreCheck, Input1Listener listener, ItemsOtro itemsOtro, View ... views) throws Exception {
		return agregarOtro(key,etiqueta,nombreCheck,null,listener,false, itemsOtro, views);
	}	
	
	private CheckGroupOtherFieldInput agregarOtro(String key, String etiqueta,String nombreCheck, String nombreOtro, Input1Listener listener, boolean exclusivo, ItemsOtro itemsOtro, View ... views) throws Exception {
		TextField tf = EnahoFactory.getInstance().crearTxtOtroCheckGroup(getView().getContext(), altoComponente);
		
		TextField tfCodigoOtro = null;
		if(itemsOtro!=null && itemsOtro.getListenerCodigo()!=null) {
			tfCodigoOtro = new TextField(getView().getContext()).maxLength(5).size(altoComponente+60, 60);		
		}
		Data d = getView().agregarEspecifique(key,calcularEtiqueta(key,etiqueta), tf, tfCodigoOtro, views);	
		
		CheckBoxFieldInput in = new CheckBoxFieldInput(d.checkBox);
		in.setExclusivo(exclusivo);
		TextFieldInput inOtro = in.agregarOtro(key,nombreOtro,d.textField, listener);
		if(tfCodigoOtro!=null) {
			RadioButtonData rbd = new RadioButtonData();
			//rbd.button = d.checkBox;
			rbd.inOtro = inOtro;
			rbd.itemsOtro = itemsOtro;			
			d.radioButtonData = rbd;
			
			rbd.inCodigoOtro = in.agregarOtro(null,null,tfCodigoOtro, itemsOtro.getListenerCodigo());
			rbd.inCodigoOtro.setSoloLectura(true);			
			tfCodigoOtro.alfanumerico();
			tfCodigoOtro.setHint("");
		}
		this.agregar(nombreCheck, in);
		return this;
	}
	
	private String calcularEtiqueta(String key, String etiqueta) {		
		if(mostrarValor)
			return key+". "+etiqueta;
		else
			return etiqueta;
	}
	
	public final CheckGroupOtherFieldInput agregarExclusivo(String key, int etiquetaID, final String nombreCheck) throws Exception {
		return agregarExclusivo(key, getView().getContext().getResources().getString(etiquetaID), nombreCheck);
	}
	
	public final CheckGroupOtherFieldInput agregarExclusivo(String key, String etiqueta, final String nombreCheck) throws Exception {
		CheckBoxFieldInput input = agregarInput(key,etiqueta,nombreCheck,null);
		input.setExclusivo(true);		
		return this;
	}

	public CheckGroupOtherField getView() {
		return (CheckGroupOtherField) super.getView();
	}
	
	@Override
	public CheckGroupOtherFieldInput agregarSelectOne(String etiqueta, String nombreInput) throws Exception {		
		Context context = view.getContext();
		View v1,v2;
		view.addView(v1=new TextView(view.getContext()));
		
		int altoComponente = getView().getAltoCheckBox();
			
		SpinnerField spn = EnahoUtil.getSpinnerField(context,altoComponente+10);		
		view.addView(v2=new QuestionSection(context, etiqueta, spn));
				
		spnInput = new SpinnerFieldInput(spn);		
		spnInput.setNombre(nombreInput);
		spnInput.setEtiquetaCorta(etiqueta);
		spnInput.setContenedor(new ContenedorGoneView(v1,v2));
//		super.agregar(spnInput);
		agregarSpinnerSelectOne(spnInput);
		
		return this;
	}

	@Override
	public CheckBoxFieldInput getUltimoCheckBoxInput() {
		return (CheckBoxFieldInput) super.getUltimoCheckBoxInput();
	}
	
	@Override
	public final CheckGroupOtherFieldInput setLongitudOpcion(int longitud, String valorRelleno) {
		return (CheckGroupOtherFieldInput) super.setLongitudOpcion(longitud, valorRelleno);
	}

	public boolean isMostrarValor() {
		return mostrarValor;
	}

	public void setMostrarValor(boolean mostrarValor) {
		this.mostrarValor = mostrarValor;
	}	
}
