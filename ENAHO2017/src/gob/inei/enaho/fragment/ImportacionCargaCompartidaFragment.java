package gob.inei.enaho.fragment;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DialogComponent;
import gob.inei.dnce.components.DialogComponent.TIPO_DIALOGO;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.GridComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.dnce.interfaces.Respondible;
import gob.inei.enaho.background.Importacion;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.ImportacionFragmentActivity;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import paul.arian.fileselector.FileSelectionActivity;
import util.form.CuestionarioContext;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.util.Log;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.LinearLayout;
import android.widget.ScrollView;


public class ImportacionCargaCompartidaFragment  extends FragmentForm
implements Respondible{

	private String TAG = ImportacionCargaCompartidaFragment.this.getClass().getSimpleName();
	
	private Importacion importa;
	private List<ViviendaEntity> viviendas;
	
	private static enum PROCESS{EXPORTAR, ENVIAR};
	private PROCESS accion;
	private String ruta="";
	private static int REQUEST_CODE_PICK_FOLDER = 1;
	
	public ProgressDialog prgDialog;
	public List<String> archivosExportados = new ArrayList<String>();
	
	public GridComponent grid1;
	private LabelComponent lblTitulo;
	public CheckGroupOtherField grupoHogar;
	public LinearLayout q1;
	public ButtonComponent btnImportar;
	private static int REQUEST_CODE_PICK_IMPORT = 3;
	
	
//	private Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	HogarService hogarService = AppContext.getServices().getHogarService();
	SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();

	@Override
	public void onActivityCreated(@Nullable Bundle savedInstanceState) {
		//Desactivando doble toque
//		spnODEI.setFocusableInTouchMode(false);
//		spnMES.setFocusableInTouchMode(false);
//		spnPERIODO.setFocusableInTouchMode(false);
//		spnCONGLOMERADO.setFocusableInTouchMode(false);
		
		super.onActivityCreated(savedInstanceState);
	}	
	
	
	
	public ImportacionCargaCompartidaFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
/*
	protected void createUI(LinearLayout form) {
		form.addView(q1);
	}*/
	


	@Override
	public void onCreateContextMenu(ContextMenu menu, View v,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, v, menuInfo);
	}

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		if (!getUserVisibleHint())
			return false;
//		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
		

		return super.onContextItemSelected(item);
	}

	//////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////

	
	/*private void seleccionarRuta() {
		ruta = Configuracion.RUTA_BASE + "/backups/";
		File directorio = new File(ruta);
		if (!directorio.exists()) {
			directorio.mkdirs();
		}
		Intent intent = new Intent(this.getActivity(), FolderSelectionActivity.class);
		intent.putExtra(FolderSelectionActivity.START_FOLDER, ruta);
		startActivityForResult(intent, REQUEST_CODE_PICK_FOLDER);
	}*/

	
	@Override
	public void onCancel() {
		Log.e(TAG, "onCancel()");
	}

	@Override
	public void onAccept() {
				
		Intent intent = new Intent(getActivity(), FileSelectionActivity.class);
//		AppContext.crearCarpetaConfig();
		
		String ruta = Configuracion.RUTA_BASE;
		ruta += "/backups";
		
		File directorio = new File(ruta);
		if (!directorio.exists()) {
			directorio.mkdirs();
		}
		intent.putExtra(FileSelectionActivity.START_FOLDER, ruta);
		intent.putExtra("FILTER_EXTENSION", new String[]{"xml","zip"});
		startActivityForResult(intent, REQUEST_CODE_PICK_IMPORT);
	}
		
	public void onActivityResult(int requestCode, int resultCode, Intent data) {
		
    	if( resultCode != getActivity().RESULT_OK) return;
    	/*if (requestCode != getActivity().REQUEST_CODE_PICK_MARCO && requestCode != getActivity().REQUEST_CODE_PICK_MARCO) {
            if (forms != null) {
                for (FragmentForm fragment : forms) {
                    fragment.onActivityResult(requestCode, resultCode, data);
                }
            }
            return;
		}*/
    	ArrayList<File> files = (ArrayList<File>) data.getSerializableExtra(FileSelectionActivity.FILES_TO_UPLOAD);    	
    	if( files != null && files.size()==0 ){
        	ToastMessage.msgBox(getActivity(), "Ning\u00fan archivo ha sido seleccionado", ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_LONG);
        }    	
       // if( requestCode == REQUEST_CODE_PICK_IMPORT ){
        	importar(files);
        //}
    }
		
	
	private void importar(ArrayList<File> archivos) {
		DialogComponent dlg = new DialogComponent(getActivity(), this,
				DialogComponent.TIPO_DIALOGO.NEUTRAL, getResources().getString(
						R.string.app_name), "Seleccione algún item.");
		if (archivos.size() == 0) {
			dlg.showDialog();
			return;
		}
		if(getActivity() == null) return;
		Importacion r = new Importacion(getActivity(), "Importando información. ");
		//r.setArchivos();
		
		List<String> hogares = new ArrayList<String>();		
		if(grupoHogar.getCheckBoxField("1").isChecked()){
			hogares.add("1");			
		}
		if(grupoHogar.getCheckBoxField("2").isChecked()){
			hogares.add("2");			
		}   
		if(grupoHogar.getCheckBoxField("3").isChecked()){
			hogares.add("3");			
		}   
		if(grupoHogar.getCheckBoxField("4").isChecked()){
			hogares.add("4");			
		}   
		if(grupoHogar.getCheckBoxField("5").isChecked()){
			hogares.add("5");			
		}   
		r.setHogares(hogares);
		r.setArchivos(archivos);
		r.execute();
	}
	

	@Override
	public boolean grabar() {
		return true;
	}

	@Override
	public void cargarDatos() {
		

	}

	@SuppressWarnings("unused")
	private class MarcoAdapter implements OnItemClickListener {
//		private List<Vivienda> localesAdapter;

//		public MarcoAdapter(List<Vivienda> objetos) {
//			localesAdapter = new ArrayList<Vivienda>();
//			localesAdapter.addAll(objetos);
//		}

		@Override
		public void onItemClick(AdapterView<?> parent, View view, int position,
				long id) {
//			Vivienda local = localesAdapter.get(position);
//			Log.e(TAG, local.toString());
		}

	}

	@Override
	protected final View createUI() {
		buildFields();
		
		LinearLayout qTitulo = createQuestionSection(lblTitulo);
		//q1 = createQuestionSection(grid1.component());
		q1 = createQuestionSection(grupoHogar,btnImportar);
		
		ScrollView contenedor = createForm();
		LinearLayout form = (LinearLayout) contenedor.getChildAt(0);
		
		/* Aca agregamos las preguntas a la pantalla */
		form.addView(qTitulo);		
		form.addView(q1);
		
		// /*Aca agregamos las preguntas a la pantalla*/
		return contenedor;
	}


	@Override
	protected final void buildFields() {
		lblTitulo = new LabelComponent(getActivity(),
				R.style.styleHeaderAzul_degradado).text(R.string.titulo_importacion_por_hogar)
				.size(75, MATCH_PARENT).centrar().textSize(24);

		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
         //construirListado();		
		
		grupoHogar = new CheckGroupOtherField(getActivity(), "0", altoComponente, 600);
		grupoHogar.agregar("1", "Hogar 1");
		grupoHogar.agregar("2", "Hogar 2");
		grupoHogar.agregar("3", "Hogar 3");
		grupoHogar.agregar("4", "Hogar 4");
		grupoHogar.agregar("5", "Hogar 5");
		
		btnImportar = new ButtonComponent(getActivity());
		btnImportar.setText("Importar");
		btnImportar.setSize(300, altoComponente);
		btnImportar. setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View arg0) {
				// TODO Auto-generated method stub
				
				if(grupoHogar.getCheckBoxField("1").isChecked() ||
						grupoHogar.getCheckBoxField("2").isChecked() ||
						grupoHogar.getCheckBoxField("3").isChecked() ||
						grupoHogar.getCheckBoxField("4").isChecked() ||
						grupoHogar.getCheckBoxField("5").isChecked()){
					uploadData();
				}
				else {
					ToastMessage.msgBox(getActivity(), "No se ha seleccionado ningun hogar", ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_LONG);
					
				}
			}
		});
		
		
	}
	
	public CuestionarioContext getCuestionarioContext() {
		ImportacionFragmentActivity a = (ImportacionFragmentActivity)this.getActivity();
		/*if(a instanceof CuestionarioContext) {
			return (CuestionarioContext) a;
		}
		return null;*/
		return a;
	}
	

	public void uploadData() {
		//action = PROCCES.DATA;
		DialogComponent dialog = new DialogComponent(getActivity(), this,
				TIPO_DIALOGO.YES_NO, getResources()
						.getString(R.string.app_name),
				"Desea importar archivos de respaldo?");
		dialog.showDialog();
	}
	
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
	}
	
	@Override
	public void onAttach(Activity activity) {
		this.parent = (MasterActivity)activity;
		super.onAttach(activity);
	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
		rootView = createUI();
		boolean existenComponentes = getClass().getDeclaredFields().length>0;
		if(existenComponentes) {
			initObjectsWithoutXML(this, rootView);
			enlazarCajas();
			listening();
		}
		return rootView;
	}
	 
	 
}
