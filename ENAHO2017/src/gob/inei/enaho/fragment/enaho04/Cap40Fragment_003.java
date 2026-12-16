package gob.inei.enaho.fragment.enaho04;


import java.util.HashMap;
import java.util.Map;

import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho04.dialog.P40_003Dialog;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.window.OnAceptarCancelarListener;
import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap40Fragment_003 
extends AbstractCap20FragmentA {
	
	private static final String FRAGMENTO = "04_40_3";
	private RegistroImpl rlt;
	
	public CheckBoxField ch22a;
	public CheckBoxFieldInput in22a;
	LinearLayout ly22;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 40";
	}
		
	protected void buildFields() throws Exception {
		super.buildFields();
	    modulo = "22";
	    
	    f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
					
				//getCuestionarioContext().mostrarMensaje(JsonUtil.toJSON(f));				
				enaho04Service.guardarCap10(reg);
				String s22 = in22a.getValor() == null ? "" : in22a.getValor();
				if(s22.equals("1"))
					enaho04Service.eliminarCap20Modulo(cap1,modulo);
				
				onDespuesGuardar();
			}
		});
	    
		// TODO INICIALIZAR COMPONENTES AQUI
				//lblTitulo=new LabelComponent(this.getActivity()).size(MATCH_PARENT, MATCH_PARENT).text(R.string.campoena01a_cap_300).textSize(21).centrar().negrita().colorFondo(R.color.griscabece);
				lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena04_cap_40);
												
				f.agregar("ACTIVID",inE10A);					
				f.agregar("E22GT", inE14GT);		
				f.agregar("E22CT", inE14CT);
				f.agregar("E22GGT", inE14GGT);
					
				grid14 = new GridComponentEnaho(this.getActivity(),2);		
				grid14.agregarLabelComponent(R.string.campoena04_cap_10e22A_valor, altoComponente, 200);
				grid14.addComponent(txtE14GT);
				grid14.agregarLabelComponent(R.string.campoena04_cap_10e22A_frecuencia, altoComponente, 200);
				grid14.addComponent(spE14CT);
				grid14.agregarLabelComponent(R.string.campoena04_cap_10e22A_mensual, altoComponente, 200);
				grid14.addComponent(txtE14GGT);
										
				tabla = new TableComponentEnaho1(getActivity(), this, true)		
				//.addHeaderProperty(R.string.NRO, 1, "getCodigo")
				
				.addHeaderProperty(R.string.campoena04_cap_10e22A_producto, 1, "getProducto")
				.addHeaderProperty(R.string.campoena04_cap_10e22A_valor, 1, "getPrecio")
				.addHeaderProperty(R.string.campoena04_cap_10e22A_frecuencia, 1, "getNomfrecuenc")
				.addHeaderProperty(R.string.campoena04_cap_10e22A_gasto_total, 1, "getMontotot")
				;
				
				tabla.size(400,750).headerTextSize(16);
								
				btnAgregarProducto.setText("Agregar Insumos");
				
				f.addAdvertencia(new Restriccion0() {
					
					@Override
					public String validar() throws Exception {
						
						String tv = cap1.e20ggt;
						int tvn = 0;
						tvn = Integer.parseInt(tv);
						
						String oc = cap1.e21;
						String tc = cap1.e21gg;
						int tcn = 0;
						
						String tm = inE14GGT.getValor() == null || inE14GGT.getValor().isEmpty() ? "0" : inE14GGT.getValor();
						int tmn = 0;
						tmn = Integer.parseInt(tm); 
										
						if(!oc.equals("2")) {
						 
						 tcn = Integer.parseInt(tc);
						 
						 if(tmn > tvn + tcn) {
							 return "Las ventas más el consumo es menor que los gastos en materia prima."; 					 
						 }	
						}				
						else {
							if(tmn > tvn) {
								 return "Las ventas más el consumo es menor que los gastos en materia prima."; 					 
							 }					
						}				
						return null;
					}
				});
		
				ch22a = new CheckBoxField(this.getActivity());
				ch22a.setTag("1:0");
				ch22a.setText("NO GASTO");
				ch22a.setTextSize(20);
				ch22a.setBackgroundColor(getResources().getColor(R.color.amarillo));
				LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
				params.weight = 1.0f;
				ch22a.setLayoutParams(params);			
				in22a = (CheckBoxFieldInput) new CheckBoxFieldInput(ch22a)
				.setOnCambioValorListener(new OnCambioValor1Listener() {			
					@Override
					public void onCambioValor(String valor) throws Exception {
						
						if(!valor.isEmpty()) {
						boolean r = !valor.equals("1");
						/*inP301B1.setRelevancia(r);
						inP301B2.setRelevancia(r); */
						if(r) {
							ly22.setVisibility(View.VISIBLE); 
							inE14GT.setSoloLectura(false);
							inE14CT.setSoloLectura(false);
						    grid14.setVisibility(View.VISIBLE);
							//g14.setRelevancia(true);
						}
						else { 
							ly22.setVisibility(View.GONE);
							inE14GT.setValor("0");
							inE14GT.setSoloLectura(true);
							inE14CT.setValor("4");
							inE14CT.setSoloLectura(true);
							grid14.setVisibility(View.GONE);
						}
					}
					}
					
				})
				;
				f.agregar("E22", in22a);
	}

	
	@Override
	public Restriccion0 restriccion() {
		Restriccion0 restric = new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
				String s22 = in22a.getValor() == null ? "" : in22a.getValor();
				if(!s22.equals("1")) {
				int nproducto = findCantidadProductosCap20(cap1,modulo);
				if(nproducto< 1 ) {	
					//getCuestionarioContext().mostrarMensaje("Debe de ingresar al menos 1 detalle de ventas");
					btnAgregarProducto.requestFocus();
					return "Debe de ingresar al menos 1 detalle de ventas";
				} 
				else {			 
					 monto_total_producto = findMontoTotalProductosCap20(cap1, modulo);
							 
					 
					if(!inE14GGT.getValor().equals(String.valueOf(monto_total_producto))) {
						AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
						d.setMensaje(mensajeDialogo(inE14GGT.getValor() ,String.valueOf(monto_total_producto)));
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
								inE14CT.setValor("4");
								inE14GGT.setValor(String.valueOf(monto_total_producto));
								int ofre=Integer.parseInt(inE14CT.getValor());
								int monto = Integer.parseInt(inE14GGT.getValor());
								double total = 0;
								
								 if(ofre == 2) {
									 	total = Math.floor(monto / obtenerFactorFrecuencia(ofre));  				    	
								    }				    
								 else if(ofre == 1 || ofre == 3 || ofre == 4) {
								    	total = monto / obtenerFactorFrecuencia(ofre); 
								   }							
							    
							    String val = String.valueOf((int)total);
								inE14GT.setValor(val);						
								
								return true;
							}

							
						});
						d.show();
						return "";						
						}
					}	
				}
				return null;
			}
		};
		return restric;
	}
	
	@Override
	public Restriccion1 restriccion14gt() {
		return new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String s22 = in22a.getValor() == null ? "" : in22a.getValor();
				if(!s22.equals("1")) {
				int monto = StringUtil.StringtoInt(valor);
				
				if(!valor.isEmpty()) {										
					if(monto<=0) {
						return "El monto debe ser mayor a 0";
					}
				}		
				}
				return null;
			}
		};		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		contenedor.addView(createQuestionSection(lblTitulo)); 
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena04_cap_40_C);
		contenedor.addView(lblTitulo); 
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e10ac,Gravity.CENTER_HORIZONTAL|Gravity.CENTER_VERTICAL,rgE10A));
		
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT);
		params.gravity = Gravity.CENTER;
		LinearLayout lyact = new LinearLayout(getActivity());
		lyact.setBackgroundColor(getResources().getColor(R.color.amarillo));
		lyact.addView(tvact);
		lyact.setLayoutParams(params);
		tvact.setLayoutParams(params);
		contenedor.addView(lyact);
		
		TextView tv16a = createQuestionLabel(R.string.campoena04_cap_10e22A_gastos_insumos);
		//contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e22A,grid14.component(),tv16a,btnAgregarProducto,tabla.getTableView()));
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e22A,grid14.component(),ch22a));
		contenedor.addView(ly22=createQuestionSection(0,tv16a,btnAgregarProducto,tabla.getTableView()));
	}
	
	@Override
	protected DialogFragmentComponentWithoutXML crearDialog(String norden,
			String modulo) {		
		
		P40_003Dialog d = new P40_003Dialog((AbstractCap20FragmentA)this);
		d.setCap1(cap1);
		d.setActivid(cap1.activid);
		d.setCodperso(cap1.codperso);
		d.setModulo(modulo);
		d.setNorden(norden);
			
		return d;		
	}
	
	@Override
	public String mensajeDialogo(String total, String totalDetalle) {
		String mensaje = "No concuerda el GASTO TOTAL MENSUAL = ";
		mensaje = mensaje + total ; 
		mensaje = mensaje + "  \ncon la suma de los insumos = ";
		mensaje = mensaje + totalDetalle;
		mensaje = mensaje + "\n Desea actualizar el GASTO TOTAL MENSUAL a este nuevo valor?";
		return mensaje;		
	}
	
	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		super.cargarDatosOrThrow();
		
		if(cap1.activid.equals("1")) {
			String p506 = cap500.p506 == null || cap500.p506.isEmpty() ? "" :  cap500.p506;
			
			tvact.setText("506: "+ p506);
			//irCapitulosSiguientes();
			}	
			else if(cap1.activid.equals("2")) {
				
				CAMPOENA01A_CAP_500A cap500a = enaho01AService.findCap500AEntity(miembro);	
				
				String s5377 = cap500a.p5377 == null ? "":cap500a.p5377;
				String s5378 = cap500a.p5378 == null ? "":cap500a.p5378;
				
				String p516 = cap500.p516 == null || cap500.p516.isEmpty() ? "" :  cap500.p516;
				
				if(!(s5377.equals("7") && s5378.equals("8"))) {			
					tvact.setVisibility(View.VISIBLE);
					tvact.setText("516: "+ p516);				
				}
				else {
					tvact.setVisibility(View.GONE);
				}
				
			}
	}

	@Override
	protected void onDespuesGuardar() throws Exception {
		Map<String, String> map = new HashMap<String, String>();
		map.put("ACTIVID", inE10A.getValor());
		hogarService.guardarLogTiempo(rlt,map);
		enaho04Service.eliminarCap4DetalleCalculo();
	}
	
	
	
	
}
