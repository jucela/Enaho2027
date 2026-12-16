package gob.inei.enaho.fragment.enaho02;


import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho02Fragment;
import gob.inei.enaho.fragment.enaho02.dialog.Cap2700BDialog;
import gob.inei.enaho.fragment.enaho02.dialog.P2700DDialog;
import gob.inei.enaho.fragment.enaho02.dialog.P2700EDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2700;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.support.v4.app.FragmentManager;
import android.view.Gravity;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;

public class Cap2700Fragment_001 
extends Enaho02Fragment {
	
	private static final String FRAGMENTO = "02_2700_1";
	private RegistroImpl rlt;
	
	private LabelComponent lblTitulo; 
	protected Cap2000Entity cap2000;
	private String p20001a;
	private String p20001b;
	private String p20001c;
	//arreglar el orden en que se ejecutan onCambioValor(). Debug a 301B0 
	
	GridComponentEnaho grid2700;
	@FieldAnnotation(orderIndex=1)
	public IntegerField txtP2700a;
	IntegerFieldInput inP2700a;
	@FieldAnnotation(orderIndex=2)
	public IntegerField txtP2700b;
	IntegerFieldInput inP2700b;
	@FieldAnnotation(orderIndex=3)
	public IntegerField txtP2700c;
	IntegerFieldInput inP2700c;
	@FieldAnnotation(orderIndex=4)
	public IntegerField txtP2700d;
	IntegerFieldInput inP2700d;
	@FieldAnnotation(orderIndex=5)
	public IntegerField txtP2700e;
	IntegerFieldInput inP2700e;
	@FieldAnnotation(orderIndex=6)
	public IntegerField txtP2700f;
	IntegerFieldInput inP2700f;
	
	public IntegerField txtP2700g;
	IntegerFieldInput inP2700g;
	
	public TextField txtOtro;
	public TextFieldInput inOtro;
	
	public ButtonComponent boton;
	public ButtonComponent botonE;
	public ButtonComponent botonD;

	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	HogarService hogarService = AppContext.getServices().getHogarService();
	
	
	private Formulario f;
	public Cap200Entity miembro;
	public Hogar hogar;
	public CAMPOENA02_CAP_2700 cap;
	public String total_alimento_2100;
	//P301A r301;

	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 2700";
	}
	
	protected String getSubtitulo(String subtituloAnterior) {
		return subtituloAnterior+" Persona="+miembro.p201;
	}
	
	@Override
	protected void buildFields() throws Exception {
		
		hogar = getActivityParent().getHogar();
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				reg.agregar("COMPLETO", "1");
				
				enaho02Service.guardarOtrosProducto(miembro, "2700", "1", inOtro.getValor());
								
				//getCuestionarioContext().mostrarMensaje(JsonUtil.toJSON(f));				
				enaho02Service.guardarCap2700(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
			
		// TODO INICIALIZAR COMPONENTES AQUI
		//lblTitulo=new LabelComponent(this.getActivity()).size(MATCH_PARENT, MATCH_PARENT).text(R.string.campoena01a_cap_300).textSize(21).centrar().negrita().colorFondo(R.color.griscabece);
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena02_cap_2700);
	
		OnCambioValor1Listener listener = new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				int i2700a=0,i2700b=0,i2700c=0,i2700d=0,i2700e=0,i2700f=0;
				
				int total = 0;
				String c2700a = inP2700a.getValor();
				String c2700b = inP2700b.getValor();
				String c2700c = inP2700c.getValor();
				String c2700d = inP2700d.getValor();
				String c2700e = inP2700e.getValor();
				String c2700f = inP2700f.getValor();
								
				if(!c2700a.isEmpty()) {
					i2700a = Integer.parseInt(c2700a);					
				}
				if(!c2700b.isEmpty()) {
					i2700b = Integer.parseInt(c2700b);					
				}
				if(!c2700c.isEmpty()) {
					i2700c = Integer.parseInt(c2700c);					
				}
				if(!c2700d.isEmpty()) {
					i2700d = Integer.parseInt(c2700d);					
				}
				
				if(!c2700e.isEmpty()) {
					i2700e = Integer.parseInt(c2700e);					
				}
				
				if(!c2700f.isEmpty() && Integer.parseInt(c2700f)>0) {
					
					i2700f = Integer.parseInt(c2700f);	
					inOtro.setRequerido(true);
				}
				else {
					inOtro.setRequerido(false);
				}
				
				total = i2700a + i2700b + i2700c + i2700d + i2700e + i2700f;
				
				inP2700g.setValor(""+total);
				
			}
		};
				
	
	
		txtP2700a=new IntegerField(this.getActivity()).size(altoComponente, 100).maxLength(6);
		txtP2700a.setHint("S/.");
		TextFieldInput.cambiarColor(txtP2700a);
		inP2700a = new IntegerFieldInput(txtP2700a);
		//inP2700a.addRestriccionInmediata(restriccion8A);
		inP2700a.setOnCambioTextoListener(listener);
		inP2700a.setRequerido(true);
		f.agregar("P2700A",inP2700a);

		
		txtP2700b=new IntegerField(this.getActivity()).size(altoComponente, 160).maxLength(6);
		txtP2700b.setHint("S/.");
		TextFieldInput.cambiarColor(txtP2700b);
		inP2700b = new IntegerFieldInput(txtP2700b);
		//inP2700a.addRestriccionInmediata(restriccion8A);
		inP2700b.setOnCambioTextoListener(listener);
		inP2700b.setRequerido(true);
		f.agregar("P2700B",inP2700b);
		
		txtP2700c=new IntegerField(this.getActivity()).size(altoComponente, 160).maxLength(6);
		txtP2700c.setHint("S/.");
		TextFieldInput.cambiarColor(txtP2700c);
		inP2700c = new IntegerFieldInput(txtP2700c);
		//inP2700a.addRestriccionInmediata(restriccion8A);
		inP2700c.setOnCambioTextoListener(listener);
		inP2700c.setRequerido(true);
		f.agregar("P2700C",inP2700c);
		
		txtP2700d=new IntegerField(this.getActivity()).size(altoComponente, 160).maxLength(6);
		txtP2700d.setHint("S/.");
		TextFieldInput.cambiarColor(txtP2700d);
		inP2700d = new IntegerFieldInput(txtP2700d);
		//inP2700a.addRestriccionInmediata(restriccion8A);
		inP2700d.setOnCambioTextoListener(listener);
		inP2700d.setRequerido(true);
		f.agregar("P2700D",inP2700d);
		
		txtP2700e=new IntegerField(this.getActivity()).size(altoComponente, 160).maxLength(6);
		txtP2700e.setHint("S/.");
		TextFieldInput.cambiarColor(txtP2700e);
		inP2700e = new IntegerFieldInput(txtP2700e);
		//inP2700a.addRestriccionInmediata(restriccion8A);
		inP2700e.setOnCambioTextoListener(listener);
		inP2700e.setRequerido(true);
		f.agregar("P2700E",inP2700e);
		
		txtP2700f=new IntegerField(this.getActivity()).size(altoComponente, 160).maxLength(6);
		txtP2700f.setHint("S/.");
		TextFieldInput.cambiarColor(txtP2700f);
		inP2700f = new IntegerFieldInput(txtP2700f);
		//inP2700a.addRestriccionInmediata(restriccion8A);
		inP2700f.setOnCambioTextoListener(listener);
		inP2700f.setRequerido(true);
		f.agregar("P2700F",inP2700f);
		
		
		
		
		txtP2700g=new IntegerField(this.getActivity()).size(altoComponente, 160).maxLength(6);
		//txtP2700g.setHint("S/.");
		
		TextFieldInput.cambiarColor(txtP2700g);
		inP2700g = new IntegerFieldInput(txtP2700g);
		inP2700g.setSoloLectura(true);
		//inP2700a.addRestriccionInmediata(restriccion8A);
		inP2700g.setRequerido(true);
		f.agregar("P2700G",inP2700g);
		
		txtOtro = new TextField(getActivity()).size(altoComponente, 320).soloTexto();
		txtOtro.setHint("Especifique");
		inOtro = new TextFieldInput(txtOtro);
		f.agregar(null,inOtro);
		
		boton = new ButtonComponent(getActivity());
		boton.setText("+");
		boton.setSize(60, altoComponente);
		boton.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				abrirDialog();
			}
		});
		
		botonE = new ButtonComponent(getActivity());
		botonE.setText("+");
		botonE.setSize(60, altoComponente);
		botonE.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				abrirDialogE();
			}
		});
		
		botonD = new ButtonComponent(getActivity());
		botonD.setText("+");
		botonD.setSize(60, altoComponente);
		botonD.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				abrirDialogD();
			}
		});
		
		grid2700 = new GridComponentEnaho(this.getActivity(),3);
		//grid2700.addComponent(3,createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, new LabelComponent(getActivity()).size(altoComponente, 700)));
		grid2700.agregarLabelComponent(R.string.campoena02_cap_2700p0_a, altoComponente, 550 );
		grid2700.addComponent(txtP2700a,1);
		grid2700.addComponent(  boton,1);
		grid2700.agregarLabelComponent(R.string.campoena02_cap_2700p0_b, altoComponente, 550 );
		grid2700.addComponent(txtP2700b,2);
		grid2700.agregarLabelComponent(R.string.campoena02_cap_2700p0_c, altoComponente , 550);
		grid2700.addComponent(txtP2700c,2);
		grid2700.agregarLabelComponent(R.string.campoena02_cap_2700p0_d, altoComponente, 550);
		grid2700.addComponent(txtP2700d,1);//2
		grid2700.addComponent( botonD,1);
		grid2700.agregarLabelComponent(R.string.campoena02_cap_2700p0_e, altoComponente, 550);
		grid2700.addComponent(txtP2700e,1);//2
		grid2700.addComponent(  botonE,1);
		
		LabelComponent lbl = new LabelComponent(getActivity());
		lbl.size(altoComponente, 200);
		lbl.textSize(20).negrita();
		lbl.setText(R.string.campoena02_cap_2700p0_f);
		LinearLayout ly = createLy(LinearLayout.HORIZONTAL, Gravity.START, lbl, txtOtro);
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		ly.setLayoutParams(params);
		grid2700.addComponent(ly);
		//grid2700.addComponent(txtOtro);
		grid2700.addComponent(txtP2700f,2);
		
		grid2700.agregarLabelComponent(R.string.campoena02_cap_2700p0_total, altoComponente+25, 550);
		grid2700.addComponent(txtP2700g,2);
	
		//////////////////////////////////////
					
		//f.setRequeridoInicial(true);
	}
	

	@Override
	protected void addComponents(LinearLayout contenedor) {
		
		contenedor.addView(createQuestionSection(lblTitulo)); 
		
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2600p0,grid2700.component()));
		
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		cap = enaho02Service.findCap2700Entity(miembro);
		total_alimento_2100 = enaho02Service.findTotalAlimentoAnimalesCap2100(miembro);
		
		if(cap!=null) {
			inOtro.setValor(enaho02Service.findDescripcionOtrosProductoById(miembro, "2700", "1"));		
		}
		
		entityToFormulario(cap, f);

	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(adelantar) {
			miembro = getActivityParent().getMiembro();
			cap2000 = enaho02Service.findCap2000Entity(miembro);
			p20001a  = cap2000.p20001a;  if (p20001a==null) p20001a="";
			p20001b  = cap2000.p20001b;  if (p20001b==null) p20001b="";
			p20001c  = cap2000.p20001c;  if (p20001c==null) p20001c="";	
			
			if(p20001b.equals("2")) {
				return true;
			}
			if( !p20001b.equals("2") ) {
				enaho02Service.limpiar2700(miembro);
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2700");
				getActivityParent().nextFragment(FragmentoEnaho.CAP2800_A.ordinal());
			}
		}
		return true;//para que continue con cargarDatosOrThrow()
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {				
		return f.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}

	public void abrirDialog() {
		
		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDialog();
		//dialogo.setParent(AbstractCap700800Fragment.this);
		dialogo.setParent(this);		
		dialogo.setTitulo("A. Alimentos para animales?");		
		dialogo.show(fm, "dialogTag");
			
	}
	
	public void abrirDialogD() {
		
		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDialogD();
		dialogo.setParent(this);		
		dialogo.setTitulo("Mano de Obra");
		dialogo.show(fm, "dialogTag");
			
	}
	
	public void abrirDialogE() {
		
		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDialogE();
		dialogo.setParent(this);		
		dialogo.setTitulo("Elaboración de Subproductos?");
		dialogo.show(fm, "dialogTag");
			
	}
	
	public void onSelectedP200J(String valor) throws Exception {		
		inP2700e.setValor(valor);
	}
	
	protected DialogFragmentComponentWithoutXML crearDialog() {		
		Cap2700BDialog d = new Cap2700BDialog((Cap2700Fragment_001)this,inP2700a,total_alimento_2100);
	    return d;
	}
	
	protected DialogFragmentComponentWithoutXML crearDialogD() {
		P2700DDialog d = new P2700DDialog((Cap2700Fragment_001)this, miembro, inP2700d);
	    return d;
	}
	
	protected DialogFragmentComponentWithoutXML crearDialogE() {
		P2700EDialog d = new P2700EDialog(Cap2700Fragment_001.this);
		return d;
	}
	
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho02(miembro, "2700", "01", this);
	}	
}
