package gob.inei.dnce.components;

import gob.inei.dnce.R;
import gob.inei.dnce.components.DialogComponent.TIPO_DIALOGO;
import gob.inei.dnce.components.DialogComponent.TIPO_ICONO;
import gob.inei.dnce.interfaces.Respondible;
import gob.inei.dnce.util.MensajeException;
import android.support.v4.view.ViewPager;
import android.util.Log;

/**
 * 
 * @author Rdelacruz
 *
 */
public class CuestionarioSimpleOnPageChangeListener 
extends FragmentViewPager.SimpleOnPageChangeListener {

	private boolean retrocesoPorError = false;
	
	private int TRANSICION_INACTIVA = -1;//antes de la transicion
	private int TRANSICION_REALIZADA = -2;//despues de la transicion
	private int transicionPersonalizada = TRANSICION_INACTIVA;
	
	private MasterActivity activity;
	
	public CuestionarioSimpleOnPageChangeListener(MasterActivity activity) {
		this.activity = activity;
	}
	
	@Override
	public void onPageScrollStateChanged(int state) {
		if (state == ViewPager.SCROLL_STATE_DRAGGING) {
			activity.setPrevPage(activity.viewPager.getCurrentItem());
			activity.esArrastre = true;
		}
		super.onPageScrollStateChanged(state);
	}
	
	@Override
	public void onPageSelected(final int position) {
		activity.setCurPage(position);
		int prevPage = activity.getPrevPage();
		
		try {			
			boolean continuar = true;
			boolean haciaAdelante = prevPage < position;
			
			if(activity.esArrastre) {
				
				FragmentForm ff_previo = activity.pageAdapter.getItem(prevPage);
				
				if(transicionPersonalizada==TRANSICION_INACTIVA || transicionPersonalizada>=0) {
					if(haciaAdelante) {
						continuar = ff_previo.onAdelantarPagina();
					}
					else {
						continuar = ff_previo.onRetrocederPagina();
					}					
				}
				
				if(continuar)
					continuar =  activity.puedeContinuar(position);
				
				if(continuar) {
											
					if(transicionPersonalizada==TRANSICION_INACTIVA) {							
						//TRANSICION PERSONALIZADA						
						
						//Salto a cualquier fragmento siguiente o anterior
//						Integer fragmentoSiguiente = ff_previo.getSalto();
//						if(fragmentoSiguiente!=null && fragmentoSiguiente>=0) {
//							transicionPersonalizada = fragmentoSiguiente;
//						}
//						else {
							if(position > prevPage) {
								// >= 0 : se salta al número de fragmento indicado
								// < 0 : salto a la página siguiente
								// null : no sucede el salto
								Integer sig = ff_previo.getPaginaSiguiente();
								if(sig!=null) {
									if(sig>=0)//ignoro los negativos del usuario
										transicionPersonalizada = sig;
								}
								else
									continuar = false;
							}
							else {
								// >= 0 : se salta al número de fragmento indicado
								// < 0 : salto a la página anterior
								// null : no sucede el salto
								Integer ant = ff_previo.getPaginaAnterior();							
								if(ant!=null) {
									if(ant>=0)//ignoro los negativos del usuario
										transicionPersonalizada = ant;
								}
								else
									continuar = false;
							}
//						}
						
					}
				}
			}
			
			if(transicionPersonalizada==TRANSICION_REALIZADA)
				transicionPersonalizada = TRANSICION_INACTIVA;
			
			if(continuar) {
				if(transicionPersonalizada>=0) {
					activity.nextFragment(transicionPersonalizada);
					transicionPersonalizada = TRANSICION_REALIZADA;
				} else {
					if(retrocesoPorError) {
						retrocesoPorError = false;
					}
					else {
						FragmentForm ff = activity.pageAdapter.getItem(position);
						boolean cargar;
						if(haciaAdelante) {
							//cargar = ff.preCargarDatosAlAdelantar();
							cargar = ff.preCargarDatos(true);
						}
						else {
							//cargar = ff.preCargarDatosAlRetroceder();
							cargar = ff.preCargarDatos(false);
						}
						
						if(cargar)
							ff.cargarDatos();
						
					}
					activity.esArrastre = false;
				}
			}
			else {			
				if(transicionPersonalizada>=0) {
					transicionPersonalizada = TRANSICION_INACTIVA;
				}
				
				if(prevPage!=position) {
					retrocesoPorError = true;					
					activity.nextFragment(prevPage);
				}
				
				activity.esArrastre = false;
			}
			
								
			//AVANCES
		} catch(Exception e) {
			manejarExcepcion(e);
			
			if(prevPage!=position) {
				retrocesoPorError = true;					
				activity.nextFragment(prevPage);
			}			
			activity.esArrastre = false;
			
		}
	}	
	
	public void manejarExcepcion(Exception e) {
		Log.e("PageChangeListener", "ERROR PageChangeListener: ", e);
		//e.printStackTrace();
		if(e instanceof MensajeException) {
			mostrarDialog(e.getMessage());			
		}
		else {
			ToastMessage.msgBox(activity, "ERROR PageChangeListener: "+e.getMessage(),
					ToastMessage.MESSAGE_ERROR,
					ToastMessage.DURATION_LONG);			
		}
	}

	private void mostrarDialog(String mensaje) {
		Respondible r = new Respondible() {
			@Override
			public void onCancel() {
				
			}
			
			@Override
			public void onAccept() {
				
			}
		}; 
		
		DialogComponent dialog= new DialogComponent(this.activity, r,
                TIPO_DIALOGO.NEUTRAL, this.activity.getResources().getString(R.string.app_name),
                mensaje, TIPO_ICONO.ALERT);  
        //dialog.put("marco", vivienda);  
  		dialog.showDialog();
	}
	
}
