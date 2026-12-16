package gob.inei.enaho.model.domain.reporte;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.ExportacionFragment;
import gob.inei.enaho2027.R;

import java.util.List;

import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;

public class ReporteSubidosDialogFragment extends DialogFragmentComponentWithoutXML
	{
		
		private TableComponentEnaho1 listaSubidos;
		private List<Archivo> lista;
		private String usuario;	
		private ExportacionFragment fragmento;
		
		public ReporteSubidosDialogFragment(ExportacionFragment fragmento) {
			this.fragmento = fragmento;
			this.setParent(fragmento);
		}
		
		
		@Override
		protected void buildFields() throws Exception {
			listaSubidos = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(500, 800)
					.dataColumHeight(45).headerHeight(70).headerTextSize(16));			
			listaSubidos.addHeader(R.string.r_archivo, 0.40f, ALIGN.LEFT);
			listaSubidos.addHeader(R.string.r_usuario, 0.3f, ALIGN.LEFT);		
			listaSubidos.addHeader(R.string.r_fecha, 0.3f, ALIGN.LEFT);						
			listaSubidos.addHeader(R.string.r_hora, 0.2f, ALIGN.LEFT);
		}
		
		@Override
		protected void addComponents(LinearLayout contenedor) {
			LinearLayout ly1 = new LinearLayout(getActivity());
			ly1.addView(listaSubidos.getTableView());
			ly1.setGravity(Gravity.CENTER_HORIZONTAL);
			//ly1.setLayoutParams(new LinearLayout.LayoutParams(780, LinearLayout.LayoutParams.WRAP_CONTENT));
			LinearLayout qListado = createQuestionSection(ly1);
			qListado.setGravity(Gravity.CENTER_HORIZONTAL);
			//qListado.setLayoutParams(new LinearLayout.LayoutParams(780, LinearLayout.LayoutParams.WRAP_CONTENT));
			contenedor.addView(qListado);			
			getBtnAceptar().setVisibility(View.GONE);
			getBtnCancelar().setText("Salir");
		}
		
		@Override
		protected void cargarDatosOrThrow() throws Exception {
			listaSubidos.setData(lista, "getNombre","getUsuario", "getFecha","getHora");			
		}
		
		@Override
		protected boolean onAceptar() throws Exception {		
			return true;
		}
		
		@Override
		protected void onCerrar() throws Exception {			
			super.onCerrar();
		}

		public TableComponentEnaho1 getListaSubidos() {
			return listaSubidos;
		}

		public void setListaSubidos(TableComponentEnaho1 listaSubidos) {
			this.listaSubidos = listaSubidos;
		}

		public List<Archivo> getLista() {
			return lista;
		}

		public void setLista(List<Archivo> lista) {
			this.lista = lista;
		}

		public String getUsuario() {
			return usuario;
		}

		public void setUsuario(String usuario) {
			this.usuario = usuario;
		}

		public ExportacionFragment getFragmento() {
			return fragmento;
		}

//		public void setFragmento(ExportacionFragment fragmento) {
//			this.fragmento = fragmento;
//		}
		
}

