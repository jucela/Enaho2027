package gob.inei.enaho.fragment.enaho04;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho04.dialog.P40_001Dialog;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho2027.R;
import util.form.respuesta.RegistroImpl;

import java.util.HashMap;
import java.util.Map;

import android.support.v4.app.FragmentManager;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;

public class Cap40Fragment_001 
extends AbstractCap20FragmentA {
	
	private static final String FRAGMENTO = "04_40_1";
	private RegistroImpl rlt;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 40";
	}
		
	protected void buildFields() throws Exception {
		super.buildFields();
	    modulo = "20";
		// TODO INICIALIZAR COMPONENTES AQUI
				//lblTitulo=new LabelComponent(this.getActivity()).size(MATCH_PARENT, MATCH_PARENT).text(R.string.campoena01a_cap_300).textSize(21).centrar().negrita().colorFondo(R.color.griscabece);
				lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena04_cap_40);
				
				f.agregar("ACTIVID",inE10A);
					
				f.agregar("E20GT", inE14GT);		
				f.agregar("E20CT", inE14CT);
				f.agregar("E20GGT", inE14GGT);
					
				grid14 = new GridComponentEnaho(this.getActivity(),2);		
				grid14.agregarLabelComponent(R.string.campoena04_cap_10e20A_valor, altoComponente, 200);
				grid14.addComponent(txtE14GT);
				grid14.agregarLabelComponent(R.string.campoena04_cap_10e20A_frecuencia, altoComponente, 200);
				grid14.addComponent(spE14CT);
				grid14.agregarLabelComponent(R.string.campoena04_cap_10e20A_mensual, altoComponente, 200);
				grid14.addComponent(txtE14GGT);
			
							
				tabla = new TableComponentEnaho1(getActivity(), this, true)		
				//.addHeaderProperty(R.string.NRO, 1, "getCodigo")
				
				.addHeaderProperty(R.string.campoena04_cap_10e20A_producto, 1, "getProducto")
				.addHeaderProperty(R.string.campoena04_cap_10e20A_valor, 1, "getPrecio")
				.addHeaderProperty(R.string.campoena04_cap_10e20A_frecuencia, 1, "getNomfrecuenc")
				.addHeaderProperty(R.string.campoena04_cap_10e20A_venta_total, 1, "getMontotot")
				;
				
				tabla.size(400,900);
				
				btnAgregarProducto.setText("Agregar Servicio");
		
	}

	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		contenedor.addView(createQuestionSection(lblTitulo)); 
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena04_cap_40_A);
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
		
		TextView tv16a = createQuestionLabel(R.string.campoena04_cap_10e20A_ventas_productos);
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e20A,grid14.component(),tv16a,btnAgregarProducto,tabla.getTableView()));
		
	}
	
	@Override
	protected DialogFragmentComponentWithoutXML crearDialog(String norden,
			String modulo) {		
		
		P40_001Dialog d = new P40_001Dialog((AbstractCap20FragmentA)this);
		d.setCap1(cap1);
		d.setActivid(cap1.activid);
		d.setCodperso(cap1.codperso);
		d.setModulo(modulo);
		d.setNorden(norden);
			
		return d;		
	}
	
	protected void abrirDialog(String norden, String modulo) {		
		FragmentManager fm = getFragmentManager();
				
		DialogFragmentComponentWithoutXML dialogo = crearDialog(norden,modulo);
		//dialogo.setParent(AbstractCap700800Fragment.this);
		dialogo.setParent(this);
		
		dialogo.setTitulo("Datos Servicio");		
		//dialogo.setTitulo(findGrupoByCodigo(cGrupo));
		dialogo.show(fm, "dialogTag");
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
		//irCapitulosSiguientes();
	}

	@Override
	protected void onDespuesGuardar() throws Exception {
		Map<String, String> map = new HashMap<String, String>();
		map.put("ACTIVID", inE10A.getValor());
		hogarService.guardarLogTiempo(rlt,map);
		enaho04Service.eliminarCap4DetalleCalculo();
	}
	
	
	
}
