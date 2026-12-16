package gob.inei.enaho.common;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.net.SocketException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.io.CopyStreamEvent;
import org.apache.commons.net.io.CopyStreamListener;
import org.json.JSONException;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.location.LocationManager;
import android.provider.Settings.Secure;
import android.util.Log;
import android.widget.LinearLayout;
//import net.lingala.zip4j.core.ZipFile;
//import net.lingala.zip4j.exception.ZipException;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.Entity;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.GridComponent2;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.fragment.enaho01.Cap600ABC;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.PersonalEntity;
import gob.inei.enaho2027.R;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import util.StringUtil;
import util.android.form.respuesta.CheckBoxInput;
import util.android.sqlite.CommandSQLite;
import util.android.sqlite.SQLiteUtil;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.patron.command.Command1;

public class EnahoUtil {
		
	public static void unzip4j(final String sourceZipFile,
			final String destinationDir, final String password) throws ZipException {
			ZipFile zipFile = new ZipFile(sourceZipFile);
		    if (zipFile.isEncrypted()) {
		        zipFile.setPassword(password);
		    }
		    zipFile.extractAll(destinationDir);
	}
	
	public static ButtonComponent getButtonComponent(Context context, int altoComponente) {
		return new ButtonComponent(context,
				gob.inei.dnce.R.style.btnStyleButtonAzul)
				.size(200,altoComponente);
	}
	
	public static ButtonComponent getButtonComponent(Context context, int altoComponente, int textID) {
		return new ButtonComponent(context,
				gob.inei.dnce.R.style.btnStyleButtonAzul)
				.size(200,altoComponente).text(textID);
	}
	
	public static SpinnerField getSpinnerField(Context context, int altoComponente) {
		return getSpinnerField(context,altoComponente,450);
	}
	
	public static SpinnerField getSpinnerField(Context context, int altoComponente, int ancho) {
		return new SpinnerField(context).size(altoComponente+20, ancho);
	}
	
	public static RadioGroupOtherField getRadioGroupOtherField(Context context, int altoComponente) {
		return new RadioGroupOtherField(context,null,new int[]{}).size(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
	}
	
//	public static RadioGroupOtherField getRadioGroupOtherField(Context context, int altoComponente, int anchoComponente) {
//		return new RadioGroupOtherField(context,null,new int[]{}).size(altoComponente, anchoComponente);
//	}

	public static IntegerField getIntegerField(Context context, int altoComponente) {
		return new IntegerField(context).size(altoComponente, 120);
	}
	
	public static TextField getTextField(Context context, int altoComponente) {
		return new TextField(context).alfanumerico().size(altoComponente, 100);
	}
	
	public static DecimalField getDecimalField(Context context, int altoComponente) {
		return new DecimalField(context).size(altoComponente, 100);
	}
	
	public static LabelComponent getTituloCapitulo(Context context, int textID) {
		LabelComponent lblTitulo =
				new LabelComponent(context, R.style.btnStyleHeaderAzul)
						.size(FragmentForm.MATCH_PARENT, FragmentForm.MATCH_PARENT).text(textID)
						.textSize(24).centrar().negrita();
		return lblTitulo;
	}
	
	public static LabelComponent getSubTituloCapitulo(Context context, int textID) {
		LabelComponent lblTitulo = getSubTituloCapituloIzquierda(context, textID);
		lblTitulo.centrar();
		return lblTitulo;
	}
	
	public static LabelComponent getSubTituloCapituloIzquierda(Context context, int textID) {
		LabelComponent lblTitulo =
				new LabelComponent(context, R.style.btnStyleHeaderAzul)
		.size(FragmentForm.MATCH_PARENT, FragmentForm.MATCH_PARENT).text(textID)
		.textSize(22).negrita();
		return lblTitulo;
	}

	
	public static LabelComponent getLabelComponent(Context context, int ancho, int alto, String texto) {		
		LabelComponent lblMsg = new LabelComponent(context)
		.size(alto, ancho)
		.text(texto).textSize(18).centrar()
		.negrita().colorFondo(R.color.grisaceoclaro);
		return lblMsg;
	}
	
	public static LabelComponent getAvisoIZquierdo(Context context, int mensajeID) {
		LabelComponent lblMsg = new LabelComponent(context)
		.size(FragmentForm.WRAP_CONTENT, FragmentForm.MATCH_PARENT)
		.text(mensajeID).textSize(18)
		.negrita().colorFondo(R.color.amarillo);
		return lblMsg;
	}
	
	public static LabelComponent getAviso(Context context, int mensajeID) {
		LabelComponent lblMsg = getAvisoIZquierdo(context,mensajeID);
		lblMsg.centrar();
		return lblMsg;
	}
	
	//NS_NR: No sabe / No responde
	public static Cap600ABC validarCap600(
			final CheckGroupOtherFieldInput in600a,					 
			final Input1 in600a1,
			final Input1 in600b,
			final Formulario f,
			final String campoC
			) throws Exception {
		
		final Context context = in600a.getView().getContext();
		final String codigoNS_NR = in600a.getUltimoCheckBoxInput().getValorTag(); 
		
		final GridComponent2 gridC = new GridComponent2(context,2);
		
		//LLENANDO EL GRID in600a
		in600a.iterarButtons(new Command1<CheckBoxInput>() {			
			@Override
			public void execute(CheckBoxInput obj) throws Exception {
				int n = Integer.parseInt(obj.getValorTag());
				int nNS_NR = Integer.parseInt(codigoNS_NR);
				
				//Agregando los NO comprados
				if(n>1) {
					int alto = in600a.getView().getAltoCheckBox();
					//int ancho = in600a.getView().getAnchoCheckBox();
					int ancho = 630;
					
					LabelComponent lbl = new LabelComponent(context);
					lbl.negrita();
					lbl.setSize(alto, ancho);
					gridC.addComponent(lbl);
					
					final DecimalField df = getDecimalField(context, alto).numeric(7, 1);					
					gridC.addComponent(df);
					
									
					if(n<nNS_NR) {
						String texto = obj.getView().getText().toString(); 
						lbl.setText(texto);
						
						String hint = "Monto S/.";
						df.setHint(hint);												
						DecimalFieldInput in = in600a.agregarDecimalField(obj, campoC+n, texto, df);
						in.setOmitible(true,Input.MISSING_7_1);	
					}
					else {
						DecimalFieldInput in = new DecimalFieldInput(df);
						in.setOmitible(true,Input.MISSING_7_1);	
						
						lbl.setText("TOTAL");	
						df.readOnly();
						f.agregar(campoC, in);						
					}					
					
				}
			}
		});
		
		final Input1 in600c = f.findInput1(campoC);
		
		//SUMA AUTOMATICA
		in600a.iterarDecimalFieldInputs(new Command1<DecimalFieldInput>() {			
			@Override
			public void execute(DecimalFieldInput in) throws Exception {
				in.setOnCambioTextoListener(new OnCambioValor1Listener() {							
					@Override
					public void onCambioValor(String valor) throws Exception {
						BigDecimal sumaNoComprados = in600a.getTotal(in600c.getMissing());						
						in600c.setValor(sumaNoComprados.toString());
					}
				});
			}
		});
						
		in600a.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//if(valor.contains(codigoNS_NR))
				//	aceptar();
				boolean rb = valor.contains("1");				
				boolean rc = false;
				if(!valor.contains(codigoNS_NR)) {
					rc = false;
					int n = Integer.parseInt(codigoNS_NR);					
					for(int i=2; i<n; i++) {
						if(valor.contains(i+"")) {
							rc = true;							
							break;
						}
					}
				}
				
				if(in600a1!=null)
					in600a1.setRelevancia(rb);
				in600b.setRelevancia(rb);
				in600c.setRelevancia(rc);
				in600a.requestFocus();
			}
		});
		
		in600a.iterarDecimalFieldInputs(new Command1<DecimalFieldInput>() {
			@Override
			public void execute(DecimalFieldInput obj) throws Exception {
				obj.addRestriccion(new Restriccion1() {					
					@Override
					public String validar(String valor) throws Exception {
						BigDecimal b = StringUtil.StringtoBigDecimal(valor);
						if(!(b.doubleValue()>0)) {
							return "El total debe ser mayor que cero";
						}
						return null;
					}
				});
			}
		});
			
		in600c.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				BigDecimal b = StringUtil.StringtoBigDecimal(valor);
				if(!(b.doubleValue()>0)) {
					return "El total debe ser mayor que cero";
				}
				
				BigDecimal sumaNoComprados = in600a.getTotal(in600c.getMissing());
				if(sumaNoComprados.compareTo(b)!=0) {
					return "La suma de montos ("+sumaNoComprados+") debe coincidir con ("+b+")";
				}
				return null;
			}
		})
		//.setOmitible(true, Input.MISSING_7_1)
		;
		
		Cap600ABC c = new Cap600ABC();
		c.gridC = gridC.component();
		c.in600C = in600c;
		return c;
	}
	
	public static Cap600ABC validarCap605(
			final CheckGroupOtherFieldInput in600a,					 
			final Input1 in600a1,
			final Input1 in600b,
			final Formulario f,
			final String campoC,
			final CheckBoxField cb605a_1,
			final CheckBoxField cb605a_2,
			final CheckBoxField cb605a_4,
			final CheckBoxField cb605a_5
			) throws Exception {
		
		final Context context = in600a.getView().getContext();
		final String codigoNS_NR = in600a.getUltimoCheckBoxInput().getValorTag(); 
		
		final GridComponent2 gridC = new GridComponent2(context,2);
		
		//LLENANDO EL GRID in600a
		in600a.iterarButtons(new Command1<CheckBoxInput>() {			
			@Override
			public void execute(CheckBoxInput obj) throws Exception {
				int n = Integer.parseInt(obj.getValorTag());
				int nNS_NR = Integer.parseInt(codigoNS_NR);
				
				//Agregando los NO comprados
				if(n>1) {
					int alto = in600a.getView().getAltoCheckBox();
					//int ancho = in600a.getView().getAnchoCheckBox();
					int ancho = 630;
					
					LabelComponent lbl = new LabelComponent(context);
					lbl.negrita();
					lbl.setSize(alto, ancho);
					gridC.addComponent(lbl);
					
					final DecimalField df = getDecimalField(context, alto).numeric(7, 1);					
					gridC.addComponent(df);
					
									
					if(n<nNS_NR) {
						String texto = obj.getView().getText().toString(); 
						lbl.setText(texto);
						
						String hint = "Monto S/.";
						df.setHint(hint);												
						DecimalFieldInput in = in600a.agregarDecimalField(obj, campoC+n, texto, df);
						in.setOmitible(true,Input.MISSING_7_1);	
					}
					else {
						DecimalFieldInput in = new DecimalFieldInput(df);
						in.setOmitible(true,Input.MISSING_7_1);	
						
						lbl.setText("TOTAL");	
						df.readOnly();
						f.agregar(campoC, in);						
					}					
					
				}
			}
		});
		
		final Input1 in600c = f.findInput1(campoC);
		
		//SUMA AUTOMATICA
		in600a.iterarDecimalFieldInputs(new Command1<DecimalFieldInput>() {			
			@Override
			public void execute(DecimalFieldInput in) throws Exception {
				in.setOnCambioTextoListener(new OnCambioValor1Listener() {							
					@Override
					public void onCambioValor(String valor) throws Exception {
						BigDecimal sumaNoComprados = in600a.getTotal(in600c.getMissing());						
						in600c.setValor(sumaNoComprados.toString());
					}
				});
			}
		});
						
		in600a.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//if(valor.contains(codigoNS_NR))
				//	aceptar();
				boolean rb = valor.contains("1");
				boolean rc = false;
				if(!valor.contains(codigoNS_NR)) {
					rc = false;
					int n = Integer.parseInt(codigoNS_NR);					
					for(int i=2; i<n; i++) {
						if(valor.contains(i+"")) {
							rc = true;							
							break;
						}
					}
				}
				
				if(in600a1!=null)
					in600a1.setRelevancia(rb);
				in600b.setRelevancia(rb);
				in600c.setRelevancia(rc);
				
				if (valor.contains("3") || valor.contains("6")){
					in600c.setValor("");
					cb605a_1.setEnabled(false);
					cb605a_2.setEnabled(false);
					cb605a_4.setEnabled(false);
					cb605a_5.setEnabled(false);
				} else {
					cb605a_1.setEnabled(true);
					cb605a_2.setEnabled(true);
					cb605a_4.setEnabled(true);
					cb605a_5.setEnabled(true);
				}
				
				in600a.requestFocus();
			}
		});
		
		in600a.iterarDecimalFieldInputs(new Command1<DecimalFieldInput>() {
			@Override
			public void execute(DecimalFieldInput obj) throws Exception {
				obj.addRestriccion(new Restriccion1() {					
					@Override
					public String validar(String valor) throws Exception {
						BigDecimal b = StringUtil.StringtoBigDecimal(valor);
						if(!(b.doubleValue()>0)) {
							return "El total debe ser mayor que cero";
						}
						return null;
					}
				});
			}
		});
			
		in600c.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				BigDecimal b = StringUtil.StringtoBigDecimal(valor);
				if(!(b.doubleValue()>0)) {
					return "El total debe ser mayor que cero";
				}
				
				BigDecimal sumaNoComprados = in600a.getTotal(in600c.getMissing());
				if(sumaNoComprados.compareTo(b)!=0) {
					return "La suma de montos ("+sumaNoComprados+") debe coincidir con ("+b+")";
				}
				return null;
			}
		})
		//.setOmitible(true, Input.MISSING_7_1)
		;
		
		Cap600ABC c = new Cap600ABC();
		c.gridC = gridC.component();
		c.in600C = in600c;
		return c;
	}

	public static Cap600ABC validarCap611(
			final CheckGroupOtherFieldInput in600a,					 
			final Input1 in600a1,
			final Input1 in600b,
			final Formulario f,
			final String campoC,
			final CheckBoxField cb605a_1,
			final CheckBoxField cb605a_2,
			final CheckBoxField cb605a_3,
			final CheckBoxField cb605a_4,
			final CheckBoxField cb605a_6
			) throws Exception {
		
		final Context context = in600a.getView().getContext();
		final String codigoNS_NR = in600a.getUltimoCheckBoxInput().getValorTag(); 
		
		final GridComponent2 gridC = new GridComponent2(context,2);
		
		//LLENANDO EL GRID in600a
		in600a.iterarButtons(new Command1<CheckBoxInput>() {			
			@Override
			public void execute(CheckBoxInput obj) throws Exception {
				int n = Integer.parseInt(obj.getValorTag());
				int nNS_NR = Integer.parseInt(codigoNS_NR);
				
				//Agregando los NO comprados
				if(n>1) {
					int alto = in600a.getView().getAltoCheckBox();
					//int ancho = in600a.getView().getAnchoCheckBox();
					int ancho = 630;
					
					LabelComponent lbl = new LabelComponent(context);
					lbl.negrita();
					lbl.setSize(alto, ancho);
					gridC.addComponent(lbl);
					
					final DecimalField df = getDecimalField(context, alto).numeric(7, 1);					
					gridC.addComponent(df);
					
									
					if(n<nNS_NR) {
						String texto = obj.getView().getText().toString(); 
						lbl.setText(texto);
						
						String hint = "Monto S/.";
						df.setHint(hint);												
						DecimalFieldInput in = in600a.agregarDecimalField(obj, campoC+n, texto, df);
						in.setOmitible(true,Input.MISSING_7_1);	
					}
					else {
						DecimalFieldInput in = new DecimalFieldInput(df);
						in.setOmitible(true,Input.MISSING_7_1);	
						
						lbl.setText("TOTAL");	
						df.readOnly();
						f.agregar(campoC, in);						
					}					
					
				}
			}
		});
		
		final Input1 in600c = f.findInput1(campoC);
		
		//SUMA AUTOMATICA
		in600a.iterarDecimalFieldInputs(new Command1<DecimalFieldInput>() {			
			@Override
			public void execute(DecimalFieldInput in) throws Exception {
				in.setOnCambioTextoListener(new OnCambioValor1Listener() {							
					@Override
					public void onCambioValor(String valor) throws Exception {
						BigDecimal sumaNoComprados = in600a.getTotal(in600c.getMissing());						
						in600c.setValor(sumaNoComprados.toString());
					}
				});
			}
		});
						
		in600a.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//if(valor.contains(codigoNS_NR))
				//	aceptar();
				boolean rb = valor.contains("1");
				boolean rc = false;
				if(!valor.contains(codigoNS_NR)) {
					rc = false;
					int n = Integer.parseInt(codigoNS_NR);					
					for(int i=2; i<n; i++) {
						if(valor.contains(i+"")) {
							rc = true;							
							break;
						}
					}
				}
				
				if(in600a1!=null)
					in600a1.setRelevancia(rb);
				in600b.setRelevancia(rb);
				in600c.setRelevancia(rc);
				
				if (valor.contains("5") || valor.contains("7")){
					in600c.setValor("");
					cb605a_1.setEnabled(false);
					cb605a_2.setEnabled(false);
					cb605a_3.setEnabled(false);
					cb605a_4.setEnabled(false);
					cb605a_6.setEnabled(false);
				} else {
					cb605a_1.setEnabled(true);
					cb605a_2.setEnabled(true);
					cb605a_3.setEnabled(true);
					cb605a_4.setEnabled(true);
					cb605a_6.setEnabled(true);
				}
				
				in600a.requestFocus();
			}
		});
		
		in600a.iterarDecimalFieldInputs(new Command1<DecimalFieldInput>() {
			@Override
			public void execute(DecimalFieldInput obj) throws Exception {
				obj.addRestriccion(new Restriccion1() {					
					@Override
					public String validar(String valor) throws Exception {
						BigDecimal b = StringUtil.StringtoBigDecimal(valor);
						if(!(b.doubleValue()>0)) {
							return "El total debe ser mayor que cero";
						}
						return null;
					}
				});
			}
		});
			
		in600c.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				BigDecimal b = StringUtil.StringtoBigDecimal(valor);
				if(!(b.doubleValue()>0)) {
					return "El total debe ser mayor que cero";
				}
				
				BigDecimal sumaNoComprados = in600a.getTotal(in600c.getMissing());
				if(sumaNoComprados.compareTo(b)!=0) {
					return "La suma de montos ("+sumaNoComprados+") debe coincidir con ("+b+")";
				}
				return null;
			}
		})
		//.setOmitible(true, Input.MISSING_7_1)
		;
		
		Cap600ABC c = new Cap600ABC();
		c.gridC = gridC.component();
		c.in600C = in600c;
		return c;
	}
	
	//Cap300	
	public static Cap600ABC validarCap311(
			final CheckGroupOtherFieldInput in311a,					 
			final Input1 in311C,
			final Input1 in311B,
			final Formulario f311,
			final String campoC311
			) throws Exception {
		
		final Context context = in311a.getView().getContext();
		final String codigoNS_NR =  in311a.getUltimoCheckBoxInput().getValorTag();
		
		final GridComponent2 gridC = new GridComponent2(context,2);
		
		//LLENANDO EL GRID in311a
		in311a.iterarButtons(new Command1<CheckBoxInput>() {
			@Override
			public void execute(CheckBoxInput obj) throws Exception {
				int n = Integer.parseInt(obj.getValorTag());
				int nNS_NR = Integer.parseInt(codigoNS_NR);
				
				//Agregando los NO comprados
				if(n>1) {
					int alto = in311a.getView().getAltoCheckBox();
					//int ancho = in311a.getView().getAnchoCheckBox();
					int ancho = 630;
					
					LabelComponent lbl = new LabelComponent(context);
					lbl.negrita();
					lbl.setSize(alto, ancho);
					gridC.addComponent(lbl);
					
					final DecimalField df = getDecimalField(context, alto).numeric(6, 0);					
					gridC.addComponent(df);
					
									
					if(n<nNS_NR) {
						String texto = obj.getView().getText().toString(); 
						lbl.setText(texto);
						
						String hint = "Monto S/.";
						df.setHint(hint);
						DecimalFieldInput in = in311a.agregarDecimalField(obj, campoC311+n, texto, df);
						in.setOmitible(true,Input.MISSING_6);
					}
					else {
						DecimalFieldInput in = new DecimalFieldInput(df);
						in.setOmitible(true,Input.MISSING_6);	
						
						lbl.setText("TOTAL");	
						df.readOnly();
						f311.agregar(campoC311, in);
					}					
					
					
				}
			}
		});
		
		final Input1 in600c = f311.findInput1(campoC311);
		
		//SUMA AUTOMATICA
		in311a.iterarDecimalFieldInputs(new Command1<DecimalFieldInput>() {
			@Override
			public void execute(DecimalFieldInput in) throws Exception {
				in.setOnCambioTextoListener(new OnCambioValor1Listener() {							
					@Override
					public void onCambioValor(String valor) throws Exception {
						BigDecimal sumaNoComprados = in311a.getTotal(in600c.getMissing());						
						in600c.setValor(sumaNoComprados.toString());
					}
				});
			}
		});
						
		in311a.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				//if(valor.contains(codigoNS_NR))
				//	aceptar();
				
				boolean rb = valor.contains("1");				
				boolean rc = false;
				//if(!valor.contains("8")) {
					rc = false;
					int n = Integer.parseInt(codigoNS_NR);					
					for(int i=2; i<=n; i++) {
						if(valor.contains(i+"")) {
							rc = true;							
							break;
						}
					}
				//}
				
				if(in311C!=null)
					in311C.setRelevancia(rb);
				in311B.setRelevancia(rb);
				
				in600c.setRelevancia(rc);
			}
		});
		
		in311a.iterarDecimalFieldInputs(new Command1<DecimalFieldInput>() {
			@Override
			public void execute(DecimalFieldInput obj) throws Exception {
				obj.addRestriccion(new Restriccion1() {					
					@Override
					public String validar(String valor) throws Exception {
						BigDecimal b = StringUtil.StringtoBigDecimal(valor);
						if(!(b.doubleValue()>0)) {
							return "El total debe ser mayor que cero";
						}
						return null;
					}
				});
			}
		});
			
		in600c.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				BigDecimal b = StringUtil.StringtoBigDecimal(valor);
				if(!(b.doubleValue()>0)) {
					return "El total debe ser mayor que cero";
				}
				
				BigDecimal sumaNoComprados = in311a.getTotal(in600c.getMissing());
				if(sumaNoComprados.compareTo(b)!=0) {
					return "La suma de montos ("+sumaNoComprados+") debe coincidir con ("+b+")";
				}
				return null;
			}
		})
		//.setOmitible(true, Input.MISSING_7_1)
		;
		
		Cap600ABC c = new Cap600ABC();
		c.gridC = gridC.component();
		c.in600C = in600c;
		return c;
	}
	
	public static Cap600ABC validarCap312(
			final CheckGroupOtherFieldInput in312a,	
			final Input1 in312B,
			final Formulario f312,
			final String campoC312
			) throws Exception {
		
		final Context context = in312a.getView().getContext();
		final String codigoNS_NR =  in312a.getUltimoCheckBoxInput().getValorTag();
		
		final GridComponent2 gridC = new GridComponent2(context,2);
		
		//LLENANDO EL GRID in312a
		in312a.iterarButtons(new Command1<CheckBoxInput>() {
			@Override
			public void execute(CheckBoxInput obj) throws Exception {
				int n = Integer.parseInt(obj.getValorTag());
				int nNS_NR = Integer.parseInt(codigoNS_NR);
				
				//Agregando los NO comprados
				if(n>1) {
					int alto = in312a.getView().getAltoCheckBox();
					//int ancho = in312a.getView().getAnchoCheckBox();
					int ancho = 630;
					
					LabelComponent lbl = new LabelComponent(context);
					lbl.negrita();
					lbl.setSize(alto, ancho);
					gridC.addComponent(lbl);
					
					final DecimalField df = getDecimalField(context, alto).numeric(6, 0);					
					gridC.addComponent(df);
														
					if(n<nNS_NR) {
						String texto = obj.getView().getText().toString(); 
						lbl.setText(texto);
						
						String hint = "Monto S/.";
						df.setHint(hint);
						DecimalFieldInput in = in312a.agregarDecimalField(obj, campoC312+n, texto, df);
						in.setOmitible(true,Input.MISSING_6);	
					}
					else {
						DecimalFieldInput in = new DecimalFieldInput(df);
						in.setOmitible(true,Input.MISSING_6);	
						
						lbl.setText("TOTAL");	
						df.readOnly();
						f312.agregar(campoC312, in);						
					}
					
				}
			}
		});
		
		final Input1 in600c = f312.findInput1(campoC312);
		
		//SUMA AUTOMATICA
		in312a.iterarDecimalFieldInputs(new Command1<DecimalFieldInput>() {
			@Override
			public void execute(DecimalFieldInput in) throws Exception {
				in.setOnCambioTextoListener(new OnCambioValor1Listener() {							
					@Override
					public void onCambioValor(String valor) throws Exception {
						BigDecimal sumaNoComprados = in312a.getTotal(in600c.getMissing());						
						in600c.setValor(sumaNoComprados.toString());
					}
				});
			}
		});
						
		in312a.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				//if(valor.contains(codigoNS_NR))
				//	aceptar();
				
				boolean rb = valor.contains("1");				
				boolean rc = false;
				//if(!valor.contains("8")) {
					rc = false;
					int n = Integer.parseInt(codigoNS_NR);					
					for(int i=2; i<=n; i++) {
						if(valor.contains(i+"")) {
							rc = true;							
							break;
						}
					}
				//}
				
				//if(in312a1!=null)
					//in312a1.setRelevancia(rb);
				in312B.setRelevancia(rb);
				
				in600c.setRelevancia(rc);
			}
		});
		
		in312a.iterarDecimalFieldInputs(new Command1<DecimalFieldInput>() {
			@Override
			public void execute(DecimalFieldInput obj) throws Exception {
				obj.addRestriccion(new Restriccion1() {					
					@Override
					public String validar(String valor) throws Exception {
						BigDecimal b = StringUtil.StringtoBigDecimal(valor);
						if(!(b.doubleValue()>0)) {
							return "El total debe ser mayor que cero";
						}
						return null;
					}
				});
			}
		});
			
		in600c.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				BigDecimal b = StringUtil.StringtoBigDecimal(valor);
				if(!(b.doubleValue()>0)) {
					return "El total debe ser mayor que cero";
				}
				
				BigDecimal sumaNoComprados = in312a.getTotal(in600c.getMissing());
				if(sumaNoComprados.compareTo(b)!=0) {
					return "La suma de montos ("+sumaNoComprados+") debe coincidir con ("+b+")";
				}
				return null;
			}
		})
		//.setOmitible(true, Input.MISSING_7_1)
		;
		
		Cap600ABC c = new Cap600ABC();
		c.gridC = gridC.component();
		c.in600C = in600c;
		return c;
	}
	
	public static Cap600ABC validarCap315(
			final CheckGroupOtherFieldInput in315,	
			final Input1 in315a,
			final Formulario f315,
			final String campoC315
			) throws Exception {
		
		final Context context = in315.getView().getContext();
		final String codigoNS_NR =  in315.getUltimoCheckBoxInput().getValorTag();
		
		final GridComponent2 gridC = new GridComponent2(context,2);
		
		//LLENANDO EL GRID in315
		in315.iterarButtons(new Command1<CheckBoxInput>() {
			@Override
			public void execute(CheckBoxInput obj) throws Exception {
				int n = Integer.parseInt(obj.getValorTag());
				int nNS_NR = Integer.parseInt(codigoNS_NR);
				
				//Agregando los NO comprados
				if(n>1) {
					int alto = in315.getView().getAltoCheckBox();
					//int ancho = in315.getView().getAnchoCheckBox();
					int ancho = 630;
					
					LabelComponent lbl = new LabelComponent(context);
					lbl.negrita();
					lbl.setSize(alto, ancho);
					gridC.addComponent(lbl);
					
					final DecimalField df = getDecimalField(context, alto).numeric(6, 0);					
					gridC.addComponent(df);
					
									
					if(n<nNS_NR) {
						String texto = obj.getView().getText().toString(); 
						lbl.setText(texto);
						
						String hint = "Monto S/.";
						df.setHint(hint);
						DecimalFieldInput in = in315.agregarDecimalField(obj, campoC315+n, texto, df);
						in.setOmitible(true,Input.MISSING_6);	
					}
					else {
						DecimalFieldInput in = new DecimalFieldInput(df);
						in.setOmitible(true,Input.MISSING_6);	
						
						lbl.setText("TOTAL");	
						df.readOnly();
						f315.agregar(campoC315, in);						
					}
					
				}
			}
		});
		
		final Input1 in600c = f315.findInput1(campoC315);
		
		//SUMA AUTOMATICA
		in315.iterarDecimalFieldInputs(new Command1<DecimalFieldInput>() {
			@Override
			public void execute(DecimalFieldInput in) throws Exception {
				in.setOnCambioTextoListener(new OnCambioValor1Listener() {							
					@Override
					public void onCambioValor(String valor) throws Exception {
						BigDecimal sumaNoComprados = in315.getTotal(in600c.getMissing());						
						in600c.setValor(sumaNoComprados.toString());
					}
				});
			}
		});
						
		//OJO: Esta reemplazadando el OnCambioValorListener anterior
		in315.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				//if(valor.contains(codigoNS_NR))
				//	aceptar();
				
				boolean rb = valor.contains("1");				
				boolean rc = false;
				//if(!valor.contains("8")) {
					rc = false;
					int n = Integer.parseInt(codigoNS_NR);					
					for(int i=2; i<=n; i++) {
						if(valor.contains(i+"")) {
							rc = true;							
							break;
						}
					}
				//}
				
				//if(in3151!=null)
					//in3151.setRelevancia(rb);
				in315a.setRelevancia(rb);
				
				in600c.setRelevancia(rc);
			}
		});
		
		in315.iterarDecimalFieldInputs(new Command1<DecimalFieldInput>() {
			@Override
			public void execute(DecimalFieldInput obj) throws Exception {
				obj.addRestriccion(new Restriccion1() {					
					@Override
					public String validar(String valor) throws Exception {
						BigDecimal b = StringUtil.StringtoBigDecimal(valor);
						if(!(b.doubleValue()>0)) {
							return "El total debe ser mayor que cero";
						}
						return null;
					}
				});
			}
		});
			
		in600c.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				BigDecimal b = StringUtil.StringtoBigDecimal(valor);
				if(!(b.doubleValue()>0)) {
					return "El total debe ser mayor que cero";
				}
				
				BigDecimal sumaNoComprados = in315.getTotal(in600c.getMissing());
				if(sumaNoComprados.compareTo(b)!=0) {
					return "La suma de montos ("+sumaNoComprados+") debe coincidir con ("+b+")";
				}
				return null;
			}
		})
		//.setOmitible(true, Input.MISSING_7_1)
		;
		
		Cap600ABC c = new Cap600ABC();
		c.gridC = gridC.component();
		c.in600C = in600c;
		return c;
	}
	
	public static Cap600ABC validarCap418(
			final CheckGroupOtherFieldInput in415,	
			final Input1 in416,
			final Input1 in417,
			final Formulario f418,
			final String campoC418
			) throws Exception {
		
		final Context context = in415.getView().getContext();
		final String codigoNS_NR =  in415.getUltimoCheckBoxInput().getValorTag();
		
		final GridComponent2 gridC = new GridComponent2(context,2);
		
		//LLENANDO EL GRID in318
		in415.iterarButtons(new Command1<CheckBoxInput>() {
			@Override
			public void execute(CheckBoxInput obj) throws Exception {
				int n = Integer.parseInt(obj.getValorTag());
				int nNS_NR = Integer.parseInt(codigoNS_NR);
				
				//Agregando los NO comprados
				if(n>1) {
					int alto = in415.getView().getAltoCheckBox();
					//int ancho = in318.getView().getAnchoCheckBox();
					int ancho = 630;
					
					LabelComponent lbl = new LabelComponent(context);
					lbl.negrita();
					lbl.setSize(alto, ancho);
					gridC.addComponent(lbl);
					
					final DecimalField df = getDecimalField(context, alto).numeric(7, 1);					
					gridC.addComponent(df);
					
									
					if(n<nNS_NR || n>nNS_NR ) {
						String texto = obj.getView().getText().toString(); 
						lbl.setText(texto);
						
						String hint = "Monto S/.";
						df.setHint(hint);
						DecimalFieldInput in = in415.agregarDecimalField(obj, campoC418+n, texto, df);
						in.setOmitible(true,Input.MISSING_7_1);	
					}
					else {
						DecimalFieldInput in = new DecimalFieldInput(df);
						in.setOmitible(true,Input.MISSING_7_1);	
						
						lbl.setText("TOTAL");	
						df.readOnly();
						f418.agregar(campoC418, in);						
					}
					
				}
			}
		});
		
		final Input1 in600c = f418.findInput1(campoC418);
		
		//SUMA AUTOMATICA
		in415.iterarDecimalFieldInputs(new Command1<DecimalFieldInput>() {
			@Override
			public void execute(DecimalFieldInput in) throws Exception {
				in.setOnCambioTextoListener(new OnCambioValor1Listener() {							
					@Override
					public void onCambioValor(String valor) throws Exception {
						BigDecimal sumaNoComprados = in415.getTotal(in600c.getMissing());						
						in600c.setValor(sumaNoComprados.toString());
					}
				});
			}
		});
						
		in415.setOnCambioValorAlternoListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				//if(valor.contains(codigoNS_NR))
				//	aceptar();
				
				//boolean rb = valor.contains("1");				
				boolean rc = false;
				//if(!valor.contains("8")) {
					rc = false;
					int n = Integer.parseInt(codigoNS_NR);					
					for(int i=2; i<=n+2; i++) {
						if (i!=9) {
						if(valor.contains(i+"")) {
							rc = true;							
							break;
						}
						}
					}
				//}
				
				//if(in3181!=null)
					//in3181.setRelevancia(rb);
				//in416.setRelevancia(rb);
				//in417.setRelevancia(rb);				
				in600c.setRelevancia(rc);
			}
		});
		
		in415.iterarDecimalFieldInputs(new Command1<DecimalFieldInput>() {
			@Override
			public void execute(DecimalFieldInput obj) throws Exception {
				obj.addRestriccion(new Restriccion1() {					
					@Override
					public String validar(String valor) throws Exception {
						BigDecimal b = StringUtil.StringtoBigDecimal(valor);
						if(!(b.doubleValue()>0)) {
							return "El total debe ser mayor que cero";
						}
						return null;
					}
				});
			}
		});
			
		in600c.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				BigDecimal b = StringUtil.StringtoBigDecimal(valor);
				if(!(b.doubleValue()>0)) {
					return "El total debe ser mayor que cero";
				}
				
				BigDecimal sumaNoComprados = in415.getTotal(in600c.getMissing());
				if(sumaNoComprados.compareTo(b)!=0) {
					return "La suma de montos ("+sumaNoComprados+") debe coincidir con ("+b+")";
				}
				return null;
			}
		})
		//.setOmitible(true, Input.MISSING_7_1)
		;
		
		Cap600ABC c = new Cap600ABC();
		c.gridC = gridC.component();
		c.in600C = in600c;
		return c;
	}
	
	public static void setearCamposGenerados(SQLiteDatabase db, final Entity bean, String tabla, String where, String ... args) throws SQLException {
		SQLiteUtil.executeQueryUnaVez(db, 
				"select ID,USUCRE,FECCRE from "+tabla+" where "+where,new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				bean.id = SQLiteUtil.getInteger(cr, "ID");
				//bean.usucre = SQLiteUtil.getInteger(cr, "USUCRE");
				bean.usucre = SQLiteUtil.getString(cr, "USUCRE");
				bean.feccre = SQLiteUtil.getString(cr, "FECCRE");
				return null;
			}
		},args);
	}
	
	public static String setearAcentos(String palabra) {
		String retorno = "";
		retorno = palabra.replaceAll( "[aeiou]", "_" );
		retorno = palabra.replaceAll( "[AEIOU]", "_" );
		return retorno;
	}
	
	public static void ftpLectura(OnConectarFTPListener listener) throws Exception {
		FTPClient ftp = null;
		try {
		    ftp = new FTPClient();
		    ftp.connect("extranet.inei.gob.pe");
		    Log.d("ftp-demo", "Connected. Reply: " + ftp.getReplyString());
		    ftp.login("ftp-enaho", "primavera");
		    Log.d("ftp-demo", "Logged in");
		    ftp.setFileType(FTP.BINARY_FILE_TYPE);
		    ftp.enterLocalPassiveMode();
//		    Log.d("ftp-demo", "Downloading");
//		    ftp.enterLocalPassiveMode();		    			 
		    listener.onConectar(ftp);
		} finally {
		    if (ftp != null) {
		        ftp.logout();
		        ftp.disconnect();
		    }
            if (ftp != null && ftp.isConnected()) {
                try {
                    ftp.logout();
                    ftp.disconnect();
                } catch (Exception e) {
                    Log.e("FTP", "Error FTP", e);                    
                }
            }
		}
	}
	
	public static void leerUltimoAPK(final OnLeerArchivoListener listener) throws Exception {		
		EnahoUtil.ftpLectura(new OnConectarFTPListener() {				
			@Override
			public void onConectar(FTPClient ftp) throws Exception {
				//Retire los timeout debido a que existen conexiones lentas que demoran en descargar el APK
				//final int DATA_TIMEOUT = 30 * 1000;
//				final int DEFAULT_TIMEOUT = 30 * 1000;
//		        final int CONECTION_TIMEOUT = 20 * 1000;
//		        ftp.setConnectTimeout(CONECTION_TIMEOUT);
//		        ftp.setDefaultTimeout(DEFAULT_TIMEOUT);
		        //ftp.setDataTimeout(DATA_TIMEOUT);
				if(!leerAPK(ftp,Configuracion.nANHO,listener))
					leerAPK(ftp,Configuracion.nANHO+1,listener);
			}
		});
	}
	
	@SuppressLint("DefaultLocale")
	private static boolean leerAPK(FTPClient ftp, int anho, OnLeerArchivoListener listener) throws Exception {
		String rutaAPK = "DescargasEnaho"+Configuracion.nANHO+"/Tablet/Instalador";
		FTPFile files[] = ftp.listFiles(rutaAPK);
        if (files == null) {
            Log.e("FTP", "listFiles devolvio null");
            Log.e("FTP", ftp.getReplyString());
            return false;
        }
		for(FTPFile f : files) {
			String name = f.getName();			
			if(name.toLowerCase().endsWith("apk")) {
				listener.onLeerArchivo(rutaAPK,name);
				return true;
			}
		}
		return false;
	}
	
	public static AlertDialog dialogoMarco(Context context, String titulo,String mensaje) {
		AlertDialog alertDialog = new AlertDialog.Builder(context).create();
    	alertDialog.setTitle(titulo);
    	alertDialog.setMessage(mensaje);
    	alertDialog.setButton(AlertDialog.BUTTON_NEUTRAL, "OK",
    	    new DialogInterface.OnClickListener() {
    	        public void onClick(DialogInterface dialog, int which) {
    	            dialog.dismiss();
    	        }
    	    });
    	return alertDialog;
	}
	
	public static void descargarAPK(final Activity activity, final String urlAPK) throws SocketException, IOException {		
		if(urlAPK!=null) {			
			final String archivoAPK = new File(urlAPK).getName();			
			final ProgressDialog pDialog = new ProgressDialog(activity);
			pDialog.setMessage("Descargando '"+archivoAPK+"'");
			pDialog.setIndeterminate(false);
			pDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
			pDialog.setCancelable(false);
			pDialog.show();
			
			pDialog.setMax(100);
			
			new Thread(new Runnable() {
	            public void run() {
	            	try {            		
	            		
	            		EnahoUtil.ftpLectura(new OnConectarFTPListener() {			
	            			@Override
	            			public void onConectar(final FTPClient ftp) throws IOException {
	            				
	            					
	            					///////Mostrando AVANCE////////
	            					FTPFile f[] =  ftp.listFiles(urlAPK);
	            					final long tamanhoFile = f[0].getSize();            					            					
	            					
	            					//https://stackoverflow.com/questions/15309591/ftp-apache-commons-progress-bar-in-java/15309975
	            					ftp.setCopyStreamListener(new CopyStreamListener() {
	            						int porcentajeAnterior = 0;
	            						@Override
	            						public void bytesTransferred(long totalBytesTransferred, int bytesTransferred, long streamSize) {			
	            							int porcentaje = (int)(totalBytesTransferred*100/tamanhoFile);
	            							//System.out.println(porcentaje+" "+porcentajeAnterior);
	            							pDialog.incrementProgressBy(porcentaje-porcentajeAnterior);
	            							porcentajeAnterior = porcentaje;	        							
	            						}
	            						
	            						@Override
	            						public void bytesTransferred(CopyStreamEvent arg0) {
	            							
	            						}
	            					});
	            					
	            					///////////////
	            					
	            	                    		
	            					final String rutaDescargar = Configuracion.RUTA_BASE+"config/"+archivoAPK;
	            				    OutputStream outputStream = null;
	            				    boolean success = false;
	            				    try {
	            				        outputStream = new BufferedOutputStream(new FileOutputStream(rutaDescargar));
	            				        success = ftp.retrieveFile(urlAPK, outputStream);	            				       
	            				        pDialog.dismiss();
	            				    } finally {
	            				        if (outputStream != null) {
	            				            outputStream.close();
	            				        }
	            				    }	                        
	                                
	            				    final boolean exito = success; 
	            				    activity.runOnUiThread(new Runnable() {										
										@Override
										public void run() {
											AlertDialog dialogoMarco;
			            				    if (exito) 
			            				    	dialogoMarco = dialogoMarco(activity,"aviso","Se realizo la descarga del instalador en "+rutaDescargar);
			            				    else 
			            				    	dialogoMarco = dialogoMarco(activity,"aviso","Hubo un problema al descargar el instalador");
			            				    
			            				    dialogoMarco.show();
										}
									});
	                                
	            				
	            			   
	            			}
	            		});
	            		
	            	} catch(Exception e) {
	            		e.printStackTrace();
	            	}
	            }
	        }).start();	
		}
		else {
			dialogoMarco(activity,"aviso","No existe un APK para descargar").show();
		}
					
	}
	
	public static boolean aplicarCuestionarioCovidReducido(Context context, Cap200Entity miembro) throws SQLException, JSONException {
		if(miembro==null) {return false;}
		return aplicarCuestionarioCovidReducido(context,miembro.conglome,miembro.vivienda);
	}
	
	public static boolean aplicarCuestionarioCovidReducido(Context context, Hogar hogar) throws SQLException, JSONException {
		return aplicarCuestionarioCovidReducido(context
				,hogar.getVivienda().getConglomerado().getCodigo()
				,hogar.getVivienda().getCodigo()
				);
	}
	
	public static boolean aplicar311_312_414_ENAHO01(Context context, Hogar hogar) throws SQLException, JSONException {
		int nAnho = Configuracion.nANHO;
		boolean reducido = aplicarCuestionarioCovidReducido(context
				,hogar.getVivienda().getConglomerado().getCodigo()
				,hogar.getVivienda().getCodigo()
				);
		if(nAnho==2020)
			return reducido;
		if(nAnho==2021) {			
			ConglomeradoEntity c = AppContext.getServices().getSegmentacionService().findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
			int mes = StringUtil.StringtoInt(c.mes);
			return reducido && mes==2;
		}
		return false;
	}
	
	public static boolean aplicarSubsistemaReentrevista(Context context) {
		return Preferencias.getSubsistema(context)==SubsistemaSistemaEntrevistas.REENTREVISTA;
	}
	
	public static boolean aplicarSubsistemaSupervision(Context context) {
		return Preferencias.getSubsistema(context)==SubsistemaSistemaEntrevistas.SUPERVISION;
	}
	
	public static boolean aplicarCuestionarioCovidReducido(Context context, String cong, String viv) throws SQLException, JSONException {
		TipoCuestionario t = aplicarCuestionario(context,cong,viv);
		return esCuestionarioReducido(t);
	}
	
	public static boolean aplicarCuestionarioCovid(Context context, String cong, String viv) throws SQLException, JSONException {
		TipoCuestionario t = aplicarCuestionario(context,cong,viv);
		return esCuestionarioReducido(t)
				|| t==TipoCuestionario.COVID19_COMPLETO
				;
	}
	
	private static boolean esCuestionarioReducido(TipoCuestionario t) {
		return  t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL 
				|| t==TipoCuestionario.COVID19_REDUCIDO_AGO
				|| t==TipoCuestionario.COVID19_REDUCIDO_SET
				;
	}
	
	public static boolean aplicarCuestionarioCovid(Context context, Hogar hogar) throws SQLException, JSONException {
		return aplicarCuestionarioCovid(context
				,hogar.getVivienda().getConglomerado().getCodigo()
				,hogar.getVivienda().getCodigo()
				);
	}
	
	public static boolean aplicarCuestionarioCovid(Context context, Cap200Entity miembro) throws SQLException, JSONException {
		if(miembro==null) {return false;}
		return aplicarCuestionarioCovid(context,miembro.conglome,miembro.vivienda);
	}
	
	public static TipoCuestionario aplicarCuestionario(Context context, Hogar hogar) throws SQLException, JSONException {
		return aplicarCuestionario(context
				,hogar.getVivienda().getConglomerado().getCodigo()
				,hogar.getVivienda().getCodigo()
				);
	}

	@SuppressWarnings("unused")
	public static TipoCuestionario aplicarCuestionario(Context context, String cong, String viv) throws SQLException, JSONException {
		ConglomeradoEntity c = AppContext.getServices().getSegmentacionService().findConglomeradoEntity(cong);
		
		/*
		if(Configuracion.nANHO==2020) {
			int mes = StringUtil.StringtoInt(c.mes);
			int p = StringUtil.StringtoInt(c.periodo);
			if(mes>=9) {
				
				if(!StringUtil.esVacioONulo(c.covid19)) {			
					int i = StringUtil.StringtoInt(c.covid19);
					switch(i) {
						case 0:
							return TipoCuestionario.NORMAL;
						case 1:
							return TipoCuestionario.COVID19_REDUCIDO_SET;
						case 2:
							return TipoCuestionario.COVID19_COMPLETO;	
					}
				}
			}
			else if(mes>=8) {
				return TipoCuestionario.COVID19_REDUCIDO_AGO;
			}
			else if((mes==3 && p>=4) || mes>3) {
				return TipoCuestionario.COVID19_REDUCIDO_MAR_JUL;
			}
		}
		*/
		
		if(Configuracion.nANHO>=2021) {						
			if(!StringUtil.esVacioONulo(c.covid19)) {			
				int i = StringUtil.StringtoInt(c.covid19);
				switch(i) {
					case 0:
						return TipoCuestionario.NORMAL;
					case 1:
						return TipoCuestionario.COVID19_REDUCIDO_SET;
					case 2:
						return TipoCuestionario.COVID19_COMPLETO;	
				}
			}
			return TipoCuestionario.COVID19_COMPLETO;
		}
		
		return TipoCuestionario.NORMAL;		
	}

	public static TipoCuestionario aplicarCuestionario(Context context, Cap200Entity miembro) throws SQLException, JSONException {
		return aplicarCuestionario(context,miembro.conglome,miembro.vivienda);
	}
	
	public static Map<String, String> getMap701() {
		Map<String,String> map = new HashMap<String, String>();
		map.put("1", "Vaso de leche?");
		map.put("2", "Comedor popular (incluye club de madres)?");
		map.put("3", "Desayunos Escolares en Instituciones Educativas de Inicial,PRONOEI, Primaria o Secundaria - Programa de Alimentación Escolar(Antes Wasi Mikuna)?");
		map.put("4", "Almuerzos Escolares en Instituciones Educativas de Inicial,PRONOEI, Primaria o Secundaria - Programa de alimentación Escolar(Antes Wasi Mikuna)?");		
		map.put("5", "Atención Alimentaria Wawa Wasi / Cuna Más (Servicio de cuidado diurno)?");
		map.put("10", "¿Canasta de víveres otorgada por el Municipio?");
						
		return map;
	}

	public static Map<String, String> getMap710() {
		Map<String,String> map = new HashMap<String, String>();
		map.put("1", "Programa Nacional Wawa Wasi / Cuna Más-Cuidado Diurno?");
		map.put("2", "Programa Nacional Wawa Wasi / Cuna Más-Acompañamiento a Familias?");
		map.put("3", "Programa Nacional contra la Violencia Familiar y Sexual -Centro de Emergencia Mujer (CEM)?");
		map.put("4", "Programa de Apoyo Directo a los más Pobres - JUNTOS?");
		map.put("5", "Programa Pensión 65?");
		map.put("6", "Programa de Alfabetización - (PA-EBA)?");
		//map.put("6", "Programa de Alfabetización - PNA/DIALFA (antes PRONAMA)?");
		map.put("7", "Programa Nacional de empleo \"Jóvenes Productivos\" (Fusionado con el programa \"Impulsa Perú\")?");
		map.put("8", "Programa de Empleo Temporal LLamkasum Perú (antes Lurawi Perú)?");
		//map.put("9", "Programa Nacional para la Promoción de Oportunidades Laborales \"Impulsa Perú\" (antes, Programa Especial de Reconversión Laboral \"Vamos Perú\")?");
		map.put("10", "Programa Beca 18?");
		map.put("15", "Programa Bono Gas (Fondo de Inclusión Social Energético - FISE)?");
			
		map.put("16", "Bono Yo Me Quedo en Casa (MIDIS)?");
		map.put("17", "Bono Independiente (Ministerio de Trabajo)?");
		map.put("18", "Bono Rural?");
		map.put("19", "Bono Familiar Universal?");
		
		map.put("33", "Asistencia económica por orfandad?");
		
		map.put("20", "¿Retiro de CTS?");
		//map.put("20", "¿Retiro de CTS por aislamiento social?");
		map.put("21", "¿Retiro de AFP?");
		//map.put("22", "¿Beneficio del no descuento de AFP por ser aportante activo?");
		map.put("28", "¿Programa de dotación de materiales educativos?");
		//map.put("29", "¿Bono Yanapay?");
		map.put("30", "¿Bono 600?");
		map.put("31", "¿Bono Wanuchay?");
		map.put("32", "¿Bono 210?");	
		
		map.put("34", "Programa Social Contigo?");
		
		return map;
	}

	public static boolean checkReentrevistaEditable() {
		String usuario = AppContext.getNombreUsuarioLogueado();
		PersonalEntity p = AppContext.getServices().getPersonalService().findByUsuario(usuario);
		return p!=null && "1".equals(p.reentrevista) && "1".equals(p.movil);
	}

//	public static void manejarExcepcion(Context ctx, Exception e) {
//		ToastMessage.msgBox(ctx, "ERROR: "+e.getMessage(),
//				ToastMessage.MESSAGE_ERROR,
//				ToastMessage.DURATION_LONG);	
//		Log.e("EnahoUtil", "ERROR: ", e);
//	}
	
	public static boolean aplicarPreguntaRescate114A(Context context, String conglomerado) throws SQLException, JSONException {
		ConglomeradoEntity c = AppContext.getServices().getSegmentacionService().findConglomeradoEntity(conglomerado);
		int mes = StringUtil.StringtoInt(c.mes);
		int anho = Configuracion.nANHO;
		return (anho==2021 && mes>=9) || anho>2021;
	}

	public static boolean aplicarCuestionarioMigrante(String cong) throws SQLException {
		ConglomeradoEntity c = AppContext.getServices().getSegmentacionService().findConglomeradoEntity(cong);
		int mes = StringUtil.StringtoInt(c.mes);
		int anho = Configuracion.nANHO;
		return (anho==2021 && mes>=10);
	}

	public static boolean aplicarCap600(Context ctx) {		
		return !EnahoUtil.aplicarSubsistemaReentrevista(ctx);
	}
	
	public static boolean esCargoParaSupervision(String cargo) {
		for(String c : Configuracion.CARGOS_SUBSISTEMA_SUPERVISION) {
			if(c.equals(cargo))
				return true;
		}
		return false;
	}

	//https://stackoverflow.com/questions/59326190/build-getserial-returns-unknown-on-api-29
	public static String getSerial(Context context) {
		String serial = android.os.Build.SERIAL;
		if("unknown".equalsIgnoreCase(serial)) {
			String androidId = Secure.getString(context.getContentResolver(), Secure.ANDROID_ID);
			serial = "AID_"+androidId;
		}
        return serial;
	}
	
	//https://www.programcreek.com/java-api-examples/?class=android.os.Build&method=SERIAL
//	@SuppressLint("NewApi")
//	public static String getSerial(final Context context) {
//		final String androidId = Secure.getString(context.getContentResolver(), Secure.ANDROID_ID);
//		String mDeviceId = null;
//		if (androidId != null && !androidId.equals("") && !androidId.equalsIgnoreCase("9774d56d682e549c")) {
//			mDeviceId = androidId;
//		}
//		else {
//			if (Build.VERSION.SDK_INT >= 9) {
//				if (Build.SERIAL != null && !Build.SERIAL.equals("")) {
//					mDeviceId = Build.SERIAL;
//				}
//				else {
//					mDeviceId = getInstallationId(context);
//				}
//			}
//			else {
//				mDeviceId = getInstallationId(context);
//			}
//		}
//		return mDeviceId;
//	}
	
	//https://www.codegrepper.com/code-examples/java/android+check+if+gps+enabled
	public static boolean tieneGpsActivado(Context context) {
		LocationManager lm = (LocationManager)context.getSystemService(Context.LOCATION_SERVICE);
		return lm.isProviderEnabled(LocationManager.GPS_PROVIDER);
	}
	
	public static void verificarGpsActivado(Context context) throws Exception {
		if(!tieneGpsActivado(context))
			throw new Exception("Por favor activar el GPS.");
	}
	
	public static ParametrosPreguntaAleatoria generarParametrosP130(String conglome, String vivienda, String hogar) {
		String semilla = Configuracion.nANHO+conglome+vivienda+hogar+"P130";
		Random r = new Random(semilla.hashCode());
		ParametrosPreguntaAleatoria pp = new ParametrosPreguntaAleatoria();
		pp.ubicacion = r.nextInt(4)+1;
		//pp.periodo	 = r.nextInt(3)+1;
		pp.periodo	 = r.nextInt(4)+1;
		return pp;
	}

}