package gob.inei.enaho.dnce.components.widgets;

import gob.inei.dnce.adapter.EntitySpinnerAdapter;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.MyUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.model.entity.PaisEntity;
import gob.inei.enaho.model.entity.UbigeoEntity;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho2027.R;
import util.form.respuesta.listener.OnCambioValor1Listener;

import java.util.ArrayList;
import java.util.List;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.LinearLayout;

public class UbigeoComponent
{
	private final UbigeoService mUbigeoService;
	
	public final TextField txtUBIGEO;
	public final ButtonComponent btnBuscarDistrito;
	public final SpinnerField spnDEPARTAMENTO;
	public final SpinnerField spnPROVINCIA;
	public final SpinnerField spnDISTRITO;
	
	public final SpinnerField spnCONTINENTE;
	public final SpinnerField spnPAIS;
	
	public final CheckBoxField cbEXTRANJERO;
	private GridComponentEnaho grid;
	
	//private Command onChangeInicial;
	
	private String prov;
	private String dist;
	
	private String pais;
	
	private final boolean incluirPais;
	private final int altoComponente;
	
	private boolean buscandoDistrito = true;
	private ButtonComponent btnPais;
	private ButtonComponent btnDistrito;
	
	private final Fragment mFragment;
	
	private OnCambioValor1Listener listener;
	
	public UbigeoComponent(Fragment fragment, int altoComponente, boolean incluirPais) {
		this.mFragment = fragment;
		this.altoComponente = altoComponente; 
		this.incluirPais = incluirPais;
		
		Context context = fragment.getActivity();
		
		mUbigeoService = AppContext.getServices().getUbigeoService();
		
				
		txtUBIGEO = new TextField(context);		
		txtUBIGEO.readOnly().size(altoComponente, 250).alfanumerico();
		//Util.lockView(getContext(), true, this);
		txtUBIGEO.addTextChangedListener(new TextWatcher() {			
			@Override
			public void onTextChanged(CharSequence arg0, int arg1, int arg2, int arg3) {
				try {
					if(listener!=null)
						listener.onCambioValor(arg0.toString());
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			
			@Override
			public void beforeTextChanged(CharSequence arg0, int arg1, int arg2, int arg3) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void afterTextChanged(Editable arg0) {
				// TODO Auto-generated method stub
				
			}
		});
		
		btnBuscarDistrito = new ButtonComponent(context);
		btnBuscarDistrito.setSize(300, altoComponente);
		btnBuscarDistrito.setText("Buscar Distrito");
		btnBuscarDistrito.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
					BuscarDistritoDialog d = new BuscarDistritoDialog(UbigeoComponent.this);
					d.setTitulo("Seleccione el Distrito");
					FragmentManager fm = mFragment.getFragmentManager();
					d.show(fm, "dialog");				
			}
		});
		
		spnDEPARTAMENTO = new SpinnerField(context)
		.size(altoComponente + 15, 500);//.callback("onDepartamentoChangeValue");
				
		spnPROVINCIA = new SpinnerField(context)		
		.size(altoComponente + 15, 500);//.callback("onProvinciaChangeValue");
		
		spnDISTRITO = new SpinnerField(context)
		.size(altoComponente + 15, 500);//.callback("onDistritoChangeValue");
		
		MyUtil.llenarDepartamento(context, mUbigeoService, spnDEPARTAMENTO);
		
		if(incluirPais) {	
			spnCONTINENTE = new SpinnerField(context)
			.size(altoComponente + 15, 500);
			
			llenarContinentes(context, spnCONTINENTE);
			
			spnPAIS = new SpinnerField(context)
			.size(altoComponente + 15, 500);
			
			
			spnCONTINENTE.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
				@Override
				public void onItemSelected(AdapterView<?> parent, View view,
						int position, long id) {
					PaisEntity p = (PaisEntity) spnCONTINENTE.getValue();
					if(p!=null) {
						if (view != null)
						llenarPaises(view.getContext(), spnPAIS, p.codpais);
					}
				}

				@Override
				public void onNothingSelected(AdapterView<?> parent) {
					
				}
			});
			
			spnPAIS.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
				@Override
				public void onItemSelected(AdapterView<?> parent, View view,
						int position, long id) {
					PaisEntity p = (PaisEntity) spnPAIS.getValue();
					if(p!=null) {					
						if(UbigeoComponent.this.pais!=null) {
							spnPAIS.setSelectionKey(UbigeoComponent.this.pais);
							UbigeoComponent.this.pais = null;
							p = (PaisEntity) spnPAIS.getValue();
						}
						actualizarTextField(p);					
					}
				}

				@Override
				public void onNothingSelected(AdapterView<?> parent) {
					
				}
			});
			
			
			cbEXTRANJERO = new CheckBoxField(context)
			.size(altoComponente, 100);
			
			cbEXTRANJERO.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {				
				@Override
				public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
					mostrarDistrito(!isChecked);
				}
			});
			
			cbEXTRANJERO.setOnClickListener(new View.OnClickListener() {				
				@Override
				public void onClick(View v) {
					if(cbEXTRANJERO.isChecked()) {
						try {
							setValor("");
						} catch (Exception e) {
	//						e.printStackTrace();
						}
					}
				}
			});
			
			lockUbigeoExtranjero(true);
		}
		else {
			spnCONTINENTE = null;
			spnPAIS = null;
			cbEXTRANJERO = null;
		}
					
		
		spnDEPARTAMENTO.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

			@Override
			public void onItemSelected(AdapterView<?> parent, View view,
					int position, long id) {
				UbigeoEntity u = (UbigeoEntity) spnDEPARTAMENTO.getValue();
				if(u!=null) {					
					UbigeoEntity uProv = (UbigeoEntity) spnPROVINCIA.getValue();
					if(uProv==null || (u.ccdd!=null && !u.ccdd.equals(uProv.ccdd)))
						MyUtil.llenarProvincia(txtUBIGEO.getContext(), mUbigeoService, spnPROVINCIA, u.ccdd);
					
					setearProvincias();
					actualizarTextField(u);
					
					//spnPROVINCIA.requestFocus();
				}
			}

			@Override
			public void onNothingSelected(AdapterView<?> parent) {
				
			}
		});
				
		spnPROVINCIA.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

			@Override
			public void onItemSelected(AdapterView<?> parent, View view,
					int position, long id) {
				UbigeoEntity u = (UbigeoEntity) spnPROVINCIA.getValue();
				
				if(u!=null) {
					
					if(u.isIndefinido()) {
						if(setearProvincias()) {
							u = (UbigeoEntity) spnPROVINCIA.getValue();
						}
						else {
							spnDISTRITO.setSelection(0);
						}
						
					}
					
					UbigeoEntity uDist = (UbigeoEntity) spnDISTRITO.getValue();
					if(uDist==null || (u.ccdd!=null && !u.ccdd.equals(uDist.ccdd)) || (u.ccpp!=null && !u.ccpp.equals(uDist.ccpp)) )
						MyUtil.llenarDistrito(txtUBIGEO.getContext(), mUbigeoService, spnDISTRITO, u.ccdd, u.ccpp);
										
					setearDistritos();
					actualizarTextField(u);
					
					//spnDISTRITO.requestFocus();
				}			
				
			}

			@Override
			public void onNothingSelected(AdapterView<?> parent) {
				
			}
		});
		
		spnDISTRITO.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

			@Override
			public void onItemSelected(AdapterView<?> parent, View view,
					int position, long id) {
				UbigeoEntity u = (UbigeoEntity) spnDISTRITO.getValue();
				if(u!=null) {
					
					if(u.isIndefinido()) {
						setearDistritos();
						u = (UbigeoEntity) spnDISTRITO.getValue();
					}
					
					actualizarTextField(u);
				}
				
				/*
				try {
					if(onChangeDistrito!=null)
						onChangeDistrito.execute();
				}
				catch(Exception e) {
					e.printStackTrace();
				}
				*/
			}

			@Override
			public void onNothingSelected(AdapterView<?> parent) {
				
			}
		});
		
		
	}
	
	protected void onSelectedUbigeo(UbigeoEntity u) throws Exception {		
		setValor(u.ubigeo);		
	}
	
	private void llenarContinentes(Context context, SpinnerField spinner) {	
		List<PaisEntity> lista = new ArrayList<PaisEntity>();
		PaisEntity p = new PaisEntity();
		p.codpais = "0";
		p.nompais = "-- Continente --";
		lista.add(p);
		
		p = new PaisEntity();
		p.codpais = "1";
		p.nompais = "África";
		lista.add(p);
		
		p = new PaisEntity();
		p.codpais = "2";
		p.nompais = "América";
		lista.add(p);
		
		p = new PaisEntity();
		p.codpais = "3";
		p.nompais = "Asia";
		lista.add(p);
		
		p = new PaisEntity();
		p.codpais = "4";
		p.nompais = "Europa";
		lista.add(p);
		
		p = new PaisEntity();
		p.codpais = "5";
		p.nompais = "Oceanía";
		lista.add(p);
		
		EntitySpinnerAdapter<PaisEntity> spinnerAdapter = new EntitySpinnerAdapter<PaisEntity>(
				context, android.R.layout.simple_spinner_item, lista);
		List<Object> keysAdapter = new ArrayList<Object>();
		for (PaisEntity u : lista) {
			keysAdapter.add(u.codpais);
		}
		spinner.setAdapterWithKey(spinnerAdapter, keysAdapter);
	}
	
	private void llenarPaises(Context context, SpinnerField spinner, String codContinente) {	
		List<PaisEntity> lista = new ArrayList<PaisEntity>();
		
		PaisEntity p = new PaisEntity();
		p.codpais = null;
		p.nompais = "-- Pais --";
		lista.add(p);
		
		List<PaisEntity> paises = mUbigeoService.findPaisesByContinente(codContinente);
		lista.addAll(paises);
		
		EntitySpinnerAdapter<PaisEntity> spinnerAdapter = new EntitySpinnerAdapter<PaisEntity>(
				context, android.R.layout.simple_spinner_item, lista);
		List<Object> keysAdapter = new ArrayList<Object>();
		for (PaisEntity u : lista) {
			keysAdapter.add(u.codpais);
		}
		spinner.setAdapterWithKey(spinnerAdapter, keysAdapter);
	}
	
	private boolean setearProvincias() {
		//actualizando spinner
		//if(u.ccdd!=null && UbigeoComponent.this.prov!=null) {
		if(UbigeoComponent.this.prov!=null) {
			spnPROVINCIA.setSelectionKey(UbigeoComponent.this.prov);
			UbigeoComponent.this.prov = null;			
			return true;
		}
		return false;
	}
	
	private boolean setearDistritos() {
		//actualizando spinner
		//if(u.ccdd!=null && u.ccpp!=null && UbigeoComponent.this.dist!=null) {
		if(UbigeoComponent.this.dist!=null) {
			spnDISTRITO.setSelectionKey(UbigeoComponent.this.dist);
			UbigeoComponent.this.dist = null;
			return true;
		}
		return false;
	}

	
	public void setValor(String v) throws Exception {
		if(v!=null) {
			v = v.trim();
			if(v.isEmpty()) {
				txtUBIGEO.setText("");
				spnDEPARTAMENTO.setSelection(0);
				spnPROVINCIA.setSelection(0);
				spnDISTRITO.setSelection(0);
				
				if(cbEXTRANJERO!=null) {
//					ubigeoExtranjero = false;
					spnCONTINENTE.setSelection(0);
					spnPAIS.setSelection(0);	
					//cbEXTRANJERO.setChecked(false);
				}
				
				//comentado, porque hace que se habilite cuando esta deshabilitado y solo se quiere limpiar
				//lockUbigeoNacional(false);//por si acaso				
			}
			else if(v.length()==6) {//DISTRITO
				if(incluirPais)
					mostrarDistrito(true);
				
				String dep = v.substring(0,2);
				String prov = v.substring(2,4);
				String dist = v.substring(4,6);
				
				spnDEPARTAMENTO.setSelectionKey(dep);
				this.prov = prov;
				this.dist = dist;
				
				//if(cbEXTRANJERO!=null)
				//	cbEXTRANJERO.setChecked(false);
			}
			else if(v.length()==4) {//PAIS
				if(incluirPais) {			
					mostrarDistrito(false);
					
					int codContinente = Integer.parseInt(v.charAt(0)+"") - 2;
					spnCONTINENTE.setSelectionKey(codContinente+"");
					this.pais = v;					
					//cbEXTRANJERO.setChecked(true);
				}
			}			
		}
		
		
		
	}
	
	private void actualizarTextField(PaisEntity p) {
		if(p!=null) {
			if(p.codpais!=null) {
				txtUBIGEO.setValue(p.codpais);
			}
			else {
				txtUBIGEO.setValue("");
			}			
		}
	}
	
	private void actualizarTextField(UbigeoEntity u) {
		if(u!=null) {
			StringBuilder sb = new StringBuilder();
			if(u.ccdd!=null) {
				sb.append(u.ccdd);
			}
			if(u.ccpp!=null) {
				sb.append(u.ccpp);
			}
			if(u.ccdi!=null) {
				sb.append(u.ccdi);
			}
			
			if(sb.length()>0)
				txtUBIGEO.setValue(sb.toString());
		}
		else {
			txtUBIGEO.setValue("");
		}
		
		//NOTA: por alguna razon el readOnly() inicial se desactiva, por eso lo vuelvo activar cada vez que seteo un valor
		txtUBIGEO.readOnly();
		
		/*
		try {
			if(onChangeInicial!=null) {
				onChangeInicial.execute();
				onChangeInicial = null;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		*/
	}

	public SpinnerField getSpnDEPARTAMENTO() {
		return spnDEPARTAMENTO;
	}

	public SpinnerField getSpnPROVINCIA() {
		return spnPROVINCIA;
	}

	public SpinnerField getSpnDISTRITO() {
		return spnDISTRITO;
	}
	
	public void lockView(boolean lock) {
		
		if(lock) {			
			if(incluirPais)
				Util.lockView(txtUBIGEO.getContext(), lock, cbEXTRANJERO);
			lockUbigeoExtranjero(lock);
			lockUbigeoNacional(lock);			
		}
		else {
			if(isBuscandoDistrito()) {
				if(incluirPais)
					Util.lockView(txtUBIGEO.getContext(), lock, cbEXTRANJERO);
				lockUbigeoNacional(lock);
			}
			else {				
				Util.lockView(txtUBIGEO.getContext(), lock, cbEXTRANJERO);
				lockUbigeoExtranjero(lock);
			}
		}
		
		btnBuscarDistrito.setEnabled(!lock);
	}
	
	public void lockUbigeoNacional(boolean lock) {
		Util.lockView(txtUBIGEO.getContext(), lock, spnDEPARTAMENTO, spnPROVINCIA, spnDISTRITO);
		if(incluirPais) {
			btnPais.setEnabled(!lock);
		}
	}
	
	private void lockUbigeoExtranjero(boolean lock) {
		if(incluirPais) {
			Util.lockView(txtUBIGEO.getContext(), lock, spnCONTINENTE, spnPAIS);
			if(btnDistrito!=null)
				btnDistrito.setEnabled(!lock);
		}
	}

	public TextField getTxtUBIGEO() {
		return txtUBIGEO;
	}

	public SpinnerField getSpnCONTINENTE() {
		return spnCONTINENTE;
	}

	public SpinnerField getSpnPAIS() {
		return spnPAIS;
	}
	

	public CheckBoxField getCbEXTRANJERO() {
		return cbEXTRANJERO;
	}

	public boolean isBuscandoDistrito() {
		//return cbEXTRANJERO!=null && cbEXTRANJERO.isChecked();
		return buscandoDistrito;
	}

	//public void setOnChangeInicial(Command onChange) {
		//this.onChangeInicial = onChange;
	//}
	
	public GridComponentEnaho getComponent() {
		if(grid!=null)
			return grid;
		
		Context context = txtUBIGEO.getContext();
		int ancho = 200; 
		
		grid = new GridComponentEnaho(context,2);
		
		grid.agregarLabelComponent(R.string.ubigeo,altoComponente, ancho+5);
		grid.addComponent(txtUBIGEO);		
		grid.agregarLabelComponent(R.string.departamento,altoComponente, ancho+20);		
		grid.addComponent(spnDEPARTAMENTO);
		grid.agregarLabelComponent(R.string.provincia,altoComponente, ancho+5);				
		grid.addComponent(spnPROVINCIA);
		grid.agregarLabelComponent(R.string.distrito,altoComponente, ancho+5);				
		grid.addComponent(spnDISTRITO);
		
		if(incluirPais) {
			grid.agregarLabelComponent(R.string.continente,altoComponente, ancho+5);
			grid.addComponent(spnCONTINENTE);
			grid.agregarLabelComponent(R.string.pais,altoComponente, ancho+5);				
			grid.addComponent(spnPAIS);			
			
			btnPais = new ButtonComponent(context);		
			btnPais.setSize(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
			btnPais.setText("Buscar Pais");			
			btnPais.setOnClickListener(new View.OnClickListener() {				
				@Override
				public void onClick(View v) {
					mostrarDistrito(false);
				}
			});
			grid.agregarLabelComponent(R.string.vacio, altoComponente, ancho);				
			grid.addComponent(btnPais);
			
			btnDistrito = new ButtonComponent(context);		
			btnDistrito.setSize(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
			btnDistrito.setText("Buscar Distrito");			
			btnDistrito.setOnClickListener(new View.OnClickListener() {				
				@Override
				public void onClick(View v) {
					mostrarDistrito(true);
				}
			});
			grid.agregarLabelComponent(R.string.vacio, altoComponente, ancho);				
			grid.addComponent(btnDistrito);			
		}
		
		grid.component();
		
		if(incluirPais) {
			mostrarDistrito(true);
		}
		
		return grid;		
	}
	
	private void mostrarDistrito(boolean mostrar) {
		buscandoDistrito = mostrar;
		
		if(grid!=null) {
			grid.hideRow(1,!mostrar);
			grid.hideRow(2,!mostrar);
			grid.hideRow(3,!mostrar);
			grid.hideRow(6,!mostrar);
			
			grid.hideRow(4,mostrar);
			grid.hideRow(5,mostrar);
			grid.hideRow(7,mostrar);
		}
		
		if(cbEXTRANJERO!=null) {
			cbEXTRANJERO.setChecked(!mostrar);
		}
		
		
		try {
			setValor("");
		} catch (Exception e) {
//			e.printStackTrace();
		}	
		
		lockUbigeoNacional(!mostrar);					
		lockUbigeoExtranjero(mostrar);
	}

	public ButtonComponent getBtnBuscarDistrito() {
		return btnBuscarDistrito;
	}

	public Fragment getFragment() {
		return mFragment;
	}

	public OnCambioValor1Listener getListener() {
		return listener;
	}

	public void setListener(OnCambioValor1Listener listener) {
		this.listener = listener;
	}

	
}
