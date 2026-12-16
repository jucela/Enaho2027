package gob.inei.enaho.fragment.consistencia;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.domain.reporte.CoberturaRecuperacionEntity;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.DiccionarioItem;
import gob.inei.enaho.model.entity.DiccionarioSeccion;
import gob.inei.enaho.model.entity.Enaho01OtrosHogarEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.model.entity.SupervisionItemHogar;
import gob.inei.enaho.model.entity.SupervisionItemPersona;
import gob.inei.enaho.model.entity.ReporteSupervisionItem;
import gob.inei.enaho.model.entity.SupervisionHogarAnexo601;
import gob.inei.enaho.model.entity.SupervisionHogarProducto;
import gob.inei.enaho.service.DiccionarioService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.SupervisionService;
import gob.inei.enaho2027.R;
import rmdl.util.funcion.string.FuncionParseada;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import util.StringUtil;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.View;
import android.widget.LinearLayout;

public class ReporteSupervisionDialog
extends DialogFragmentComponentWithoutXML
{
		
	GrupoInputImpl grid01;
	GridComponentEnaho gridIntercambio;
	
	public SpinnerField spnTraslado; 
	SpinnerFieldInput inTraslado;
	
	public LabelComponent txtActual;
	
	public TextField txtPersona;
	Input1 inPersona;
			
	Formulario f;
	
	public String conglomerado;
	public String vivienda;
	public String hogar;
	public String odei;
	public String mes;
	public String periodo;

	public LabelComponent lblConglomerado;
	public LabelComponent lblVivienda;	
	private TableComponentEnaho1 tcCobertura;	
		
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public MarcoService marcoService = AppContext.getServices().getMarcoService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private final SupervisionService supervisionService = AppContext.getServices().getSupervisionService();
	
	private DiccionarioService diccionarioService = AppContext.getServices().getDiccionarioService();
	
	

	
	public ReporteSupervisionDialog() {
		
	}
	
	@Override
	protected void buildFields() throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
			}
		});
		
		tcCobertura = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(),this,false).size(480, 1200)
						.dataColumHeight(90).headerHeight(55).headerTextSize(14));
		
		tcCobertura.addHeader(R.string.rep_sup_pregunta, 0.4f, ALIGN.CENTER);
		tcCobertura.addHeader(R.string.rep_sup_nombre, 1f, ALIGN.CENTER);
		//tcCobertura.addHeader(R.string.rep_sup_subpregunta, 0.2f, ALIGN.CENTER);
		tcCobertura.addHeader(R.string.rep_sup_persona, 0.2f, ALIGN.CENTER);
		tcCobertura.addHeader(R.string.rep_sup_error, 0.8f, ALIGN.CENTER);
		tcCobertura.addHeader(R.string.rep_sup_osbervacion, 3f, ALIGN.CENTER);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor){
		contenedor.addView(createQuestionSection(0,tcCobertura.getTableView()));
	}
	
	public void cargarTabla(String conglomerado, String vivienda, String hogar) throws SQLException {		
		List<CoberturaRecuperacionEntity> cobertura = null;
		cobertura = marcoService.findCoberturaRecuperacion(conglomerado, vivienda);		
		tcCobertura.setData(cobertura,"hogar", "resini", "resfin", "cap200", "cap300");
	}
		
	
	public void loadDataFinal(String conglomerado, String vivienda, String hogar) throws Exception{		
		List<ReporteSupervisionItem> listaView = new ArrayList<ReporteSupervisionItem>();
		List<SupervisionItemHogar>     listaItemHogar        = supervisionService.getData(conglomerado, vivienda, hogar);
		List<SupervisionHogarProducto> listaProductoHogar    = supervisionService.getDataProducto(conglomerado, vivienda, hogar);
		List<SupervisionHogarAnexo601> listaProductoHogar601 = supervisionService.getDataProducto601Anexo(conglomerado, vivienda, hogar);
		List<SupervisionItemPersona>   listaPersonaHogar     = supervisionService.getDataPersona(conglomerado, vivienda, hogar);
		List<Enaho01OtrosHogarEntity>  listaOtrosHogar       = enaho01Service.getDataOtrosHogar(conglomerado, vivienda, hogar);
		
		
        //ITEM
		for (SupervisionItemHogar h : listaItemHogar) {
			DiccionarioItem       item = diccionarioService.findItemParaObservacionEntrevistas2(h.item);
			ReporteSupervisionItem x = new ReporteSupervisionItem();
				//if(h.observaciones!=null && h.observaciones.trim()!=""){
				if(h.tiene_error!=null && h.tiene_error==1){
					if(item!=null) {
						if(item.nombre!=null) {
							if(item.nombre.contains("P") || item.nombre.contains("p")) {
								System.out.println("GAELITO:1");
								x.nroPregunta = item.nombre;
								x.pregunta    = item.etiqueta;
							}else {
								System.out.println("GAELITO:2");
								if(item.padre!=null){
									System.out.println("GAELITO:3");
									DiccionarioItem  item2 = diccionarioService.findItemParaObservacionEntrevistas2(item.padre);
									x.nroPregunta = item2.nombre;
									x.pregunta    = item2.etiqueta;
								}else {
									if(item.seccion!=null) {
										DiccionarioSeccion  item3 = diccionarioService.findDiccionarioSeccionById(String.valueOf(item.seccion));
										if(item3.nombre!=null) {
											System.out.println("GAELITO:4");
											x.nroPregunta = item3.nombre;
											x.pregunta    = item.etiqueta;
										}else {
											System.out.println("GAELITO:5");
											DiccionarioSeccion  item4 = diccionarioService.findDiccionarioSeccionById(String.valueOf(item3.seccion_padre));
											x.nroPregunta = item4.nombre;
											x.pregunta    = item.etiqueta;
										}
									}
								}
							}
						}else {
							if(item.seccion!=null) {
								DiccionarioSeccion  item3 = diccionarioService.findDiccionarioSeccionById(String.valueOf(item.seccion));
								if(item3.nombre!=null) {
									System.out.println("GAELITO:6");
									x.nroPregunta = item3.nombre;
									x.pregunta    = item.etiqueta;
								}else {
									System.out.println("GAELITO:7");
									DiccionarioSeccion  item4 = diccionarioService.findDiccionarioSeccionById(String.valueOf(item3.seccion_padre));
									x.nroPregunta = item4.nombre;
									x.pregunta    = item.etiqueta;
								}
							}else {
								x.nroPregunta = "***";
								x.pregunta    = "***";
							}
						}
					}
						x.item = "---";
						x.persona = "---";
						x.tipo = setErrores1(h.tipo_error1, h.tipo_error2, h.tipo_error3,h.tipo_error4);
						x.ubicacion = "---";
						x.observacion = h.observaciones;
						System.out.println("GAELITO:"+"ID:"+h.item+"|PREGUNTA:"+x.nroPregunta+"|NOMBRE P:"+x.pregunta+"|ITEM P:"+x.item+"|PERSONA:"+x.item+"|TIPO:"+x.tipo+"|OBSERVACION:"+x.observacion);
						listaView.add(x);
				}
			}
        //PRODUCTO
		for (SupervisionHogarProducto p : listaProductoHogar) {
			ProductoEntity   product = diccionarioService.findProduct(p.categoria,p.codigo);
			ReporteSupervisionItem x = new ReporteSupervisionItem();
				//if(p.observaciones!=null && p.observaciones.trim()!=""){
				if(p.tiene_error!=null && p.tiene_error==1){
					if(product!=null){
					    x.nroPregunta = "P601";
					    x.pregunta    = product.descripcion;
						x.item = "---";
						x.persona = "---";
						x.tipo = setErrores1(p.tipo_error1, p.tipo_error2, p.tipo_error3,p.tipo_error4)+""+setErrores2(p.ubicacion_error1, p.ubicacion_error2, p.ubicacion_error3,p.ubicacion_error4);
						x.ubicacion = "---";
						x.observacion = p.observaciones;
						listaView.add(x);
					}
				}
		}
        //PRODUCTO ANEXO 601
		for (SupervisionHogarAnexo601 p : listaProductoHogar601) {
			//ProductoEntity   product = diccionarioService.findProduct(p.categoria,p.codigo);
			ReporteSupervisionItem x = new ReporteSupervisionItem();
				//if(p.observaciones!=null && p.observaciones.trim()!=""){
				if(p.tiene_error!=null && p.tiene_error==1){
				//	if(product!=null){
					    x.nroPregunta = "P601";
					    x.pregunta    = p.nombre;
						x.item = "---";
						x.persona = "---";
						x.tipo = setErrores1(p.tipo_error1, p.tipo_error2, p.tipo_error3,p.tipo_error4)+""+setErrores2(p.ubicacion_error1, p.ubicacion_error2, p.ubicacion_error3,p.ubicacion_error4);
						x.ubicacion = "---";
						x.observacion = p.observaciones;
						listaView.add(x);
				//	}
				}
		}
        //PERSONA
		for (SupervisionItemPersona ip : listaPersonaHogar) {
			DiccionarioItem       item = diccionarioService.findItemParaObservacionEntrevistas2(ip.item);
			ReporteSupervisionItem x = new ReporteSupervisionItem();
				//if(ip.observaciones!=null && ip.observaciones.trim()!=""){
				if(ip.tiene_error!=null && ip.tiene_error==1){
					if(item!=null) {
						if(item.nombre!=null) {
							if(item.nombre.contains("P") || item.nombre.contains("p")) {
								System.out.println("GAELITO:1");
								x.nroPregunta = item.nombre;
								x.pregunta    = item.etiqueta;
							}else {
								System.out.println("GAELITO:2");
								if(item.padre!=null){
									System.out.println("GAELITO:3");
									DiccionarioItem  item2 = diccionarioService.findItemParaObservacionEntrevistas2(item.padre);
									x.nroPregunta = item2.nombre;
									x.pregunta    = item2.etiqueta;
								}else {
									if(item.seccion!=null) {
										DiccionarioSeccion  item3 = diccionarioService.findDiccionarioSeccionById(String.valueOf(item.seccion));
										if(item3.nombre!=null) {
											System.out.println("GAELITO:4");
											x.nroPregunta = item3.nombre;
											x.pregunta    = item.etiqueta;
										}else {
											System.out.println("GAELITO:5");
											DiccionarioSeccion  item4 = diccionarioService.findDiccionarioSeccionById(String.valueOf(item3.seccion_padre));
											x.nroPregunta = item4.nombre;
											x.pregunta    = item.etiqueta;
										}
									}
								}
							}
						}else {
							if(item.seccion!=null) {
								DiccionarioSeccion  item3 = diccionarioService.findDiccionarioSeccionById(String.valueOf(item.seccion));
								if(item3.nombre!=null) {
									System.out.println("GAELITO:6");
									x.nroPregunta = item3.nombre;
									x.pregunta    = item.etiqueta;
								}else {
									System.out.println("GAELITO:7");
									DiccionarioSeccion  item4 = diccionarioService.findDiccionarioSeccionById(String.valueOf(item3.seccion_padre));
									x.nroPregunta = item4.nombre;
									x.pregunta    = item.etiqueta;
								}
							}else {
								x.nroPregunta = "***";
								x.pregunta    = "***";
							}
						}
						
						if(ip.p201!=null){
							x.persona = ""+ip.p201;
						}else{
							x.persona = "---";
						}
					}
						x.item = "---";
						x.tipo = setErrores1(ip.tipo_error1, ip.tipo_error2, ip.tipo_error3,ip.tipo_error4);
						x.ubicacion = "---";
						x.observacion = ip.observaciones;
						listaView.add(x);	
				}
			}
		
        //OBSERVACIONES OTROS HOGAR 
		for (Enaho01OtrosHogarEntity p : listaOtrosHogar) {
			ReporteSupervisionItem x = new ReporteSupervisionItem();
			if(p.pregunta.equals("P110T1_O") || p.pregunta.equals("P110T2_O") || p.pregunta.equals("P110T3_O") ||
			   p.pregunta.equals("P110T4_O") || p.pregunta.equals("OBS_EVAL_CLORO")) {
			    x.nroPregunta = p.pregunta;
			    x.pregunta    = setPregunta(p.pregunta);
				x.item      = "---";
				x.persona   = "---";
				x.tipo      = "---";
				x.ubicacion = "---";
				x.observacion = setObservacion(p.descripcion);
				listaView.add(x);
				
				
			}
		}
		tcCobertura.setData(listaView,"nroPregunta", "pregunta","persona","tipo","observacion");
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		try {
			loadDataFinal(conglomerado, vivienda, hogar);
			ButtonComponent btnAceptar = getBtnAceptar();
			btnAceptar.setVisibility(View.GONE);			
			ButtonComponent btnCancelar = getBtnCancelar();
			btnCancelar.setText("Salir");			
		} catch (SQLException e) {	
			e.printStackTrace();
		}
	}	
	
	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		super.onCerrar();
	}

	public String getConglomerado() {
		return conglomerado;
	}

	public void setConglomerado(String conglomerado) {
		this.conglomerado = conglomerado;
	}

	public String getVivienda() {
		return vivienda;
	}

	public void setVivienda(String vivienda) {
		this.vivienda = vivienda;
	}

	public String getOdei() {
		return odei;
	}

	public void setOdei(String odei) {
		this.odei = odei;
	}

	public String getMes() {
		return mes;
	}

	public void setMes(String mes) {
		this.mes = mes;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public String getHogar() {
		return hogar;
	}

	public void setHogar(String hogar) {
		this.hogar = hogar;
	}	
	
	
	private String setErrores1(Integer x1,Integer x2,Integer x3,Integer x4) {
		StringBuilder sb = new StringBuilder();
		List<Integer> lista = new ArrayList<Integer>();
		if(x1!=null){lista.add(x1);}
		if(x2!=null){lista.add(x2);}
		if(x3!=null){lista.add(x3);}
		if(x4!=null){lista.add(x4);}
		for (Integer integer : lista) {
				if(integer!=0 && integer!=null) {
					sb.append(setNombreError1(integer)+"|");
				}	
			}	
		return sb.toString();
	}
	
	private String setErrores2(Integer x1,Integer x2,Integer x3,Integer x4) {
		StringBuilder sb = new StringBuilder();
		List<Integer> lista = new ArrayList<Integer>();
		if(x1!=null){lista.add(x1);}
		if(x2!=null){lista.add(x2);}
		if(x3!=null){lista.add(x3);}
		if(x4!=null){lista.add(x4);}
		for (Integer integer : lista){
				if(integer!=0 && integer!=null) {
					sb.append(setNombreError2(integer)+"|");
				}
		}	
		return sb.toString();
	}
	
	private String setNombreError1(Integer x) {
		String error = "";
		switch (x) { 
	    case 1:
	        error = "Omision";
	     break;
	    case 2:
	    	error = "Sondeo";
	     break;
	    case 3:
	    	error = "Concepto";
		     break;
	    case 4 :
	    	error = "Forma";
	     break;
	    default:
	    	error = "";
	  }
		return error;
	}
	
	private String setNombreError2(Integer x) {
		String error = "";
		switch (x) { 
	    case 1:
	        error = "Frecuencia";
	     break;
	    case 2:
	    	error = "Cantidad";
	     break;
	    case 3:
	    	error = "Lugar Compra";
		     break;
	    case 4 :
	    	error = "Monto";
	     break;
	    default:
	    	error = "";
	  }
		return error;
	}
	
	private String setPregunta(String value) {
		String opcion = "";
		if(value.equals("P110T1_O")){
		    return opcion = "¿Solicito permiso para tomar una muestra?";
	 	}
		if(value.equals("P110T2_O")){
		    return opcion = "¿Extrajo correctamente la muestra?";
	 	}
		if(value.equals("P110T3_O")){
		    return opcion = "¿Aplico correctamente el procedimiento?";
	 	}
		if(value.equals("P110T4_O")){
		    return opcion = "¿Guardo el Kit comparador dándole la limpieza respectiva?";
	 	}
		if(value.equals("OBS_EVAL_CLORO")){
		    return opcion = "OBSERVACION EVALUACION DE CLORO";
	 	}
		return opcion;
	}
	
	
	private String setObservacion(String value) {
		String opcion = value;
		if(isNumeric(value)){
			int x = Integer.parseInt(value);
			switch (x) { 
		    case 1:
		    	opcion = "Se Marco la Opcion 1 (SI)";
			     break;
		    case 2 :
		    	opcion = "Se Marco la Opcion 2 (NO)";
		     break;
		    default:
		    	opcion = "";
		  }
		}
		
		if(value.equals("OBS_EVAL_CLORO")){
		    return opcion = value;
	 	}
		return opcion;
	}
	
	
	
    public boolean isNumeric(String cadena) {

        boolean resultado;

        try {
            Integer.parseInt(cadena);
            resultado = true;
        } catch (NumberFormatException excepcion) {
            resultado = false;
        }

        return resultado;
    }
	
	
}