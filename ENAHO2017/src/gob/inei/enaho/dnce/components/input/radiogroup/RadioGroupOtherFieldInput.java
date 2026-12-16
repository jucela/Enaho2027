package gob.inei.enaho.dnce.components.input.radiogroup;

import java.util.List;

import android.support.v4.app.FragmentManager;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import gob.inei.dnce.R;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DialogFragmentComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.dnce.components.EnahoFactory;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.Parameters;
import gob.inei.enaho.dnce.components.input.RadioGroupOtherFieldInputDialog;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import util.android.form.RadioButtonData;
import util.android.form.respuesta.CheckBoxInput;
import util.android.form.respuesta.EditTextInput;
import util.android.form.respuesta.RadioGroupInput;
import util.form.pregunta.ItemsOtro;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;


/**
 * 
 * @author Rdelacruz
 *
 */
public class RadioGroupOtherFieldInput 
extends RadioGroupInput
{
	//private final GridFormComponent gridForm;
	private final int altoComponente;	
	private int indice = 0; 
	
	private OnCheckedChangeListener onCheckedChangeListenerDNCE;

	private RadioButtonOnClickListener listenerSubvaloresRadioButton;
	private CheckGroupOnClickListener listenerSubvaloresCheckGroup;
	
	//boolean incluirKeyEnEtiqueta
	public RadioGroupOtherFieldInput(RadioGroupOtherField view, String ... keysExcluidos) {
		super(view);
		
		view.sizeText(Parameters.TAMANHO_TEXTO);//tamaño a todos los buttons creados hasta el momento
		
		this.altoComponente = view.getLayoutParams().height;
						
		agregarFromRadioButtonsExistentes(keysExcluidos);
		
	}
	
	public RadioGroupOtherFieldInput(RadioGroupOtherField view) {
		this(view, new String[]{});
	}
	
	@Override
	protected String getKey(RadioButton rb) {		
		return rb.getTag(R.id.key).toString();
	}
	
	@Override
	protected void soloLectura(boolean soloLectura) {
		//getView().setReadOnly(soloLectura);
		Util.lockView(getView().getContext(), soloLectura, getView());
	}

	@Override
	public RadioButtonData agregar(String key, String etiqueta,RadioButton rb, EditTextInput inOtro, ItemsOtro itemsOtro) throws Exception {
		if(rb!=null)
			rb.setTag(R.id.key,key);		
		return super.agregar(key, etiqueta, rb, inOtro, itemsOtro);
	}
		
	public RadioGroupOtherFieldInput agregar(String key, String etiqueta) throws Exception {
		agregarButton(key,etiqueta,null,null);
		return this;
	}
	
	public RadioGroupOtherFieldInput agregarOtro(String key, String etiqueta, String nombreInput) throws Exception {
		return agregarOtro(key,etiqueta,nombreInput,null,null);
	}
	
	public RadioGroupOtherFieldInput agregarOtro(String key, Input1Listener listener) throws Exception {
		return agregarOtro(key,null,null,listener,null);
	}
	
	public RadioGroupOtherFieldInput agregarOtro(String key, String etiqueta, Input1Listener listener) throws Exception {
		return agregarOtro(key,etiqueta,null,listener,null);
	}
	
	public RadioGroupOtherFieldInput agregarOtro(String key, String etiqueta, Input1Listener listener, ItemsOtro itemsOtro) throws Exception {
		return agregarOtro(key,etiqueta,null,listener,itemsOtro);
	}
	
	public RadioGroupOtherFieldInput agregarOtroV(String key, String etiqueta, Input1Listener listener) throws Exception {
		return agregarOtroV(key,etiqueta,null,listener);
	}
	
	@Override
	protected void setOnCheckedChangeListener(RadioButton rb) {
		if(onCheckedChangeListenerDNCE==null)
			onCheckedChangeListenerDNCE = getView().getMyRadioButtonListener();
		
		super.setOnCheckedChangeListener(rb);		
	}
	
	@Override
	public void onClick(View v) {		
		super.onClick(v);
		
		final String key = (String) v.getTag(R.id.key);
		RadioButtonData rbd = getByKey(key);
		if(rbd.inOtro!=null) {
			if(rbd.itemsOtro!=null) {
	//			Toast.makeText(v.getContext(), "onClick "+rbd.inOtro, Toast.LENGTH_LONG).show();				
				RadioGroupOtherFieldInputDialog d = new RadioGroupOtherFieldInputDialog(rbd.itemsOtro,rbd);
				d.setTitulo("SELECCIONE UN ITEM");
				FragmentManager fm = rbd.itemsOtro.getFragmento().getFragmentManager();
				d.show(fm, "dialog");
			}
		}
		
		if(listenerSubvaloresRadioButton!=null) {
			DialogFragmentComponentWithoutXML dialogo = new DialogFragmentComponentWithoutXML() {			
				public RadioGroupOtherField rg1;
				RadioGroupOtherFieldInput in1;
				private Formulario f;
				
				@Override
				protected boolean onAceptar() throws Exception {					
					return f.guardar();
				}
				
				@Override
				protected void cargarDatosOrThrow() throws Exception {
					String valor = listenerSubvaloresRadioButton.getValor(key);
					in1.setValor(valor);
				}
				
				@Override
				protected void buildFields() throws Exception {
					f = new Formulario(getContext());
					f.setOnGuardarListener(new OnGuardarRegistroListener() {						
						@Override
						public void onGuardar(RegistroImpl reg) throws Exception {
							listenerSubvaloresRadioButton.guardar(key,in1.getValor());
						}
					});
					
					rg1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente*3);
					rg1.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
					in1 = new RadioGroupOtherFieldInput(rg1);
					listenerSubvaloresRadioButton.agregarSubvalores(key,in1);					
					f.agregar("opcion",in1);//cualquier nombre
				}
				
				@Override
				protected void addComponents(LinearLayout contenedor) throws Exception {
					contenedor.addView(createQuestionSection(rg1));
				}
			};
			
			dialogo.setTitulo(key+" "+rbd.etiqueta);		
			dialogo.setParent(listenerSubvaloresRadioButton.getFragmento());
			dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
			FragmentManager fm = listenerSubvaloresRadioButton.getFragmento().getFragmentManager();
			dialogo.show(fm, "dialogTag");
		}
		
		if(listenerSubvaloresCheckGroup!=null) {
			DialogFragmentComponentWithoutXML dialogo = new DialogFragmentComponentWithoutXML() {			
				public CheckGroupOtherField cg1;
				CheckGroupOtherFieldInput in1;
				private Formulario f;
				
				@Override
				protected boolean onAceptar() throws Exception {					
					return f.guardar();
				}
				
				@Override
				protected void cargarDatosOrThrow() throws Exception {
					in1.iterarButtons(new Command1<CheckBoxInput>() {								
						@Override
						public void execute(CheckBoxInput obj) throws Exception {
							String v = listenerSubvaloresCheckGroup.getValor(key, obj.getPregunta().getNombre());
							obj.setValor(v);
						}
					});
					
				}
				
				@Override
				protected void buildFields() throws Exception {
					f = new Formulario(getContext());
					f.setOnGuardarListener(new OnGuardarRegistroListener() {						
						@Override
						public void onGuardar(RegistroImpl reg) throws Exception {
							//listenerSubvaloresCheckGroup.guardar(key,reg);
							in1.iterarButtons(new Command1<CheckBoxInput>() {								
								@Override
								public void execute(CheckBoxInput obj) throws Exception {
									listenerSubvaloresCheckGroup.guardar(key, obj.getPregunta().getNombre(),obj.getValor());									
								}
							});
						}
					});
					
					cg1 = new CheckGroupOtherField(getActivity(), "0", altoComponente+15, 740);
					in1 = new CheckGroupOtherFieldInput(cg1);
					listenerSubvaloresCheckGroup.agregarSubvalores(key,in1);										
					f.agregar(in1);
				}
				
				@Override
				protected void addComponents(LinearLayout contenedor) throws Exception {
					contenedor.addView(createQuestionSection(cg1));
				}
			};
			
			dialogo.setTitulo(key+" "+rbd.etiqueta);		
			dialogo.setParent(listenerSubvaloresCheckGroup.getFragmento());
			dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
			FragmentManager fm = listenerSubvaloresCheckGroup.getFragmento().getFragmentManager();
			dialogo.show(fm, "dialogTag");
		}
	}
	
	@Override
	public void onCheckedChanged(CompoundButton buttonView,	boolean isChecked) {
		if(onCheckedChangeListenerDNCE!=null)
			onCheckedChangeListenerDNCE.onCheckedChanged(buttonView, isChecked);
		/*
		if (isChecked) {
			try {
				int index = Integer.parseInt(((RadioButton) buttonView)
						.getTag().toString());
				//TODO arreglar cuando tag empiece en 0				
				getView().setTagIndexSelected(index-1);				
			} catch (NumberFormatException e) {
				getView().setTagIndexSelected(-1);
			}
		}
		*/
		
		super.onCheckedChanged(buttonView, isChecked);
	}
		
	public RadioGroupOtherFieldInput agregarOtro(String key, TextField txtOTRO, Input1Listener listener) throws Exception {
		RadioButtonData rbd = getByKey(key);
		if(rbd!=null) {
			TextFieldInput inOtro = new TextFieldInput(txtOTRO);
			otros.getSubInputs(key).agregarOtro(null, inOtro, listener);	
			
			if(txtOTRO.getParent()==null)
				getView().addEspecifique(rbd.indice, rbd.button, txtOTRO, null);	
		
			//quizas solo para el caso de otros se tiene que agregar setOnCheckedChangeListener()
			setOnCheckedChangeListener(rbd.button);
			
			rbd.inOtro = inOtro;
		}
		return this;
	}
	
	private RadioGroupOtherFieldInput agregarOtro(String key, String etiqueta, String nombreInput, Input1Listener listener, ItemsOtro itemsOtro) throws Exception {		
		TextField tf = EnahoFactory.getInstance().crearTxtOtroRadioGroup(getView().getContext(), altoComponente, null);
		TextFieldInput inOtro = new TextFieldInput(tf);		
		RadioButtonData	rbd	= agregarButton(key,etiqueta, inOtro,itemsOtro);
		otros.getSubInputs(key).agregarOtro(nombreInput, inOtro, listener);
		
		TextField tfCodigoOtro = null;
		if(itemsOtro!=null && itemsOtro.getListenerCodigo()!=null) {
			tfCodigoOtro = new TextField(getView().getContext()).maxLength(5).size(altoComponente+60, 60);			
			TextFieldInput inCodigoOtro = new TextFieldInput(tfCodigoOtro);
			inCodigoOtro.setSoloLectura(true);
			rbd.inCodigoOtro = inCodigoOtro;	
			otros.getSubInputs(key).agregarOtro(null, inCodigoOtro, itemsOtro.getListenerCodigo());
			tfCodigoOtro.alfanumerico();
			tfCodigoOtro.setHint("");
		}
		
		getView().addEspecifique(rbd.indice, rbd.button, tf,tfCodigoOtro);
		
		return this;
	}
	
	private RadioGroupOtherFieldInput agregarOtroV(String key, String etiqueta, String nombreInput, Input1Listener listener) throws Exception {
		TextField tf = EnahoFactory.getInstance().crearTxtOtroRadioGroup(getView().getContext(), altoComponente, null);		
		TextFieldInput inOtro = new TextFieldInput(tf); 
		RadioButtonData	rbd	= agregarButton(key,etiqueta, inOtro, null);
		otros.getSubInputs(key).agregarOtro(nombreInput, inOtro, listener);
		getView().addEspecifiqueV(rbd.indice, rbd.button, tf);
		return this;
	}
	
	private RadioButtonData agregarButton(String key, String etiqueta, EditTextInput inOtro, ItemsOtro itemsOtro) 
			throws Exception {		
		
		//Al agregar el 4to elemento, el RadioGroup se vuelve vertical
		if(this.getTamanho()==3) {
			getView().setOrientation(RadioGroupOtherField.VERTICAL);
		}
		
		RadioButton rb = null;
		if(etiqueta!=null) {
			String et = null;
			if(isEtiquetarSinValor())
				et = etiqueta;
			else
				et = key+" "+etiqueta;
			
			//String keyComponente = key;
			String keyComponente = getKeyAntesAgregar(null,null);
			
			rb = getView().addOption(Integer.parseInt(keyComponente), et);		
			//rb.setTag(R.id.key,key);
			//ORIGINA COLOR BLANCO EN LOS RADIO GROUP
			//rb.setBackgroundColor(getView().getResources().getColor(QuestionSection.colorFondo));//RAMON
			rb.setTextSize(Parameters.TAMANHO_TEXTO);
	//		rb.setOnCheckedChangeListener(this);
		}
		return this.agregar(key,etiqueta,rb,inOtro,itemsOtro);
	}
	
	@Override
	protected String getKeyAntesAgregar(List<String> listaKeysExluidos, RadioButton rb) {
		String key = String.valueOf(indice+1); 
		if(listaKeysExluidos!=null && listaKeysExluidos.contains(key)) {
			indice++;
			key = String.valueOf(indice+1);
		}		
		indice++;
		return key;
	}
	
	
	public RadioGroupOtherField getView() {
		return (RadioGroupOtherField)super.getView();
	}
	
	public void onSetRelevancia(boolean relevancia) {
		Util.lockView(getView().getContext(), !relevancia, getView());
	}
	
	@Override
	public RadioGroupOtherFieldInput setEtiquetarSinValor(boolean etiquetarSinValor) {
		return (RadioGroupOtherFieldInput) super.setEtiquetarSinValor(etiquetarSinValor);
	}

	public RadioGroupOtherFieldInput agregar(String key, int ID_STRING) throws Exception {
		String etiqueta = getView().getResources().getString(ID_STRING);
		return agregar(key,etiqueta);
	}

	public RadioButtonOnClickListener getListenerSubvaloresRadioButton() {
		return listenerSubvaloresRadioButton;
	}

	public void setListenerSubvaloresRadioButton(RadioButtonOnClickListener listenerSubvaloresRadioButton) {
		this.listenerSubvaloresRadioButton = listenerSubvaloresRadioButton;
	}

	public CheckGroupOnClickListener getListenerSubvaloresCheckGroup() {
		return listenerSubvaloresCheckGroup;
	}

	public void setListenerSubvaloresCheckGroup(CheckGroupOnClickListener listenerSubvaloresCheckGroup) {
		this.listenerSubvaloresCheckGroup = listenerSubvaloresCheckGroup;
	}

	

}
