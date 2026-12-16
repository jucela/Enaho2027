package util.android.cuestionario.fragment;

import com.androidutil.R;

import util.android.AndroidUtil;
import util.android.CuestionarioContextImpl;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;

public abstract class CuestionarioFragmentActivity 
extends FragmentActivity
implements CuestionarioContext
{
	//private DrawerLayout drawerLayout;
	
	private ViewPager mPager;	
	//private PagerAdapter mPagerAdapter;
	
	public CuestionarioFragmentAdapter getAdapter() {
		return (CuestionarioFragmentAdapter) mPager.getAdapter();
	}
	
	protected abstract CuestionarioFragmentAdapter crearPagerAdapter();
	
	@Override
	protected final void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		//setContentView(R.layout.cuestionario);
		setContentView(R.layout.view_pager);		
		//drawerLayout = (DrawerLayout) findViewById(R.id.drawer_principal_layout);
					
        // Instantiate a ViewPager and a PagerAdapter.
        mPager = (ViewPager) findViewById(R.id.viewpager);
        //mPager.setCurrentItem(2);//cambiando la página que se mostrará inicialmente
        mPager.setAdapter(crearPagerAdapter());  
        mPager.setOnPageChangeListener(new CuestionarioFragmentOnPageChangeListener(this, mPager));
        
        
        /*
        final ScrollView mScrollView = (ScrollView) findViewById(R.id.scrollView);   
        
        mPager.setOnTouchListener(new View.OnTouchListener() {

            int dragthreshold = 30;
            int downX;
            int downY;

            @Override
            public boolean onTouch(View v, MotionEvent event) {

                switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    downX = (int) event.getRawX();
                    downY = (int) event.getRawY();
                    break;
                case MotionEvent.ACTION_MOVE:
                    int distanceX = Math.abs((int) event.getRawX() - downX);
                    int distanceY = Math.abs((int) event.getRawY() - downY);

                    if (distanceY > distanceX && distanceY > dragthreshold) {
                        mPager.getParent().requestDisallowInterceptTouchEvent(false);
                        mScrollView.getParent().requestDisallowInterceptTouchEvent(true);
                    } else if (distanceX > distanceY && distanceX > dragthreshold) {
                        mPager.getParent().requestDisallowInterceptTouchEvent(true);
                        mScrollView.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    break;
                case MotionEvent.ACTION_UP:
                    mScrollView.getParent().requestDisallowInterceptTouchEvent(false);
                    mPager.getParent().requestDisallowInterceptTouchEvent(false);
                    break;
                }
                return false;
            }
        });
*/
        
        AndroidUtil.ocultarTeclado(this);        
	}
	
	@Override
	public final void manejarExcepcion(Exception e) {
		CuestionarioContextImpl.getInstance(getBaseContext()).manejarExcepcion(e);
	}

	@Override
	public final void mostrarMensaje(String mensaje) {
		CuestionarioContextImpl.getInstance(getBaseContext()).mostrarMensaje(mensaje);
	}
	
	@Override
	public final void mostrarDialogo(String mensaje, OnAceptarCancelarListener listener) {
		CuestionarioContextImpl.getInstance(getBaseContext()).mostrarDialogo(mensaje, listener);
	}
	
	public void setTitulo(String titulo) {
		this.getActionBar().setTitle(titulo);
	}
	
	public void setSubTitulo(String subtitulo) {
		this.getActionBar().setSubtitle(subtitulo);
	}

	@Override
    public void onBackPressed() {
        if (mPager.getCurrentItem() == 0) {
            // If the user is currently looking at the first step, allow the system to handle the
            // Back button. This calls finish() on this activity and pops the back stack.
            super.onBackPressed();
        } else {
            // Otherwise, select the previous step.
            mPager.setCurrentItem(mPager.getCurrentItem() - 1);
        }
    }
	
	public void salir() {
		super.onBackPressed();
	}
	

	@Override
	protected void onResume() {
		super.onResume();
		((CuestionarioFragmentAdapter)this.mPager.getAdapter()).onResumeActivity();
	}

		
}
