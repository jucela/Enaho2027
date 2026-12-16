package gob.inei.enaho.dnce.components.widgets;

import gob.inei.dnce.R;
import android.content.Context;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * Creado a partir de los métodos createQuestionSection() de FragmentForm
 * @author Rdelacruz
 *
 */
public class QuestionSection 
extends LinearLayout
{
	private int cellSpacing = 2;
	private int textQuestionSize = 19;
	private int topMargin = 10;
	private int bottomMargin = 10;
	private int leftMargin = 10;
	private int rightMargin = 10;
	private LinearLayout contenido;
	
	public static final int colorFondo = R.color.WhiteSmoke;
	
	
	public QuestionSection(Context context, View... components) {
		this(context, 0, components);
	}
	
	public QuestionSection(Context context, int question, View... components) {		
		this(context, question, Gravity.CENTER, components);
	}
	
	public QuestionSection(Context context, String question, View... components) {		
		this(context);
		inicializar(question, Gravity.CENTER, LinearLayout.VERTICAL, components);
	}
			
	public QuestionSection(Context context, int question, int gravity, View... components) {		
		this(context, question, gravity, LinearLayout.VERTICAL, components);
	}
	
	public QuestionSection(Context context, int question, int gravity, int orientacion, View... components) {		
		super(context);
		inicializar(question, gravity, orientacion, components);
	}
	
	private String getQuestion(int question) {
		return question==0 ? null : getResources().getString(question);
	}	
	
	private void inicializar(int question, int gravity, int orientacion, View... components) {
		inicializar(getQuestion(question), gravity, orientacion, components);
	}
	private void inicializar(String question, int gravity, int orientacion, View... components) {
		setOrientation(LinearLayout.VERTICAL);
		setBackgroundColor(getResources().getColor(colorFondo));
		LinearLayout.LayoutParams llp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 
				LinearLayout.LayoutParams.WRAP_CONTENT);
		llp.setMargins(getCellSpacing(), getCellSpacing(), 
				getCellSpacing(), getCellSpacing());
		setLayoutParams(llp);
		if (question != null) {
	        TextView tv = createQuestionLabel(question);
	        addView(tv);	
		}        
        
		contenido = createSection(orientacion, gravity);        
        for (View view : components) {
            LinearLayout.LayoutParams params;

            ViewGroup.LayoutParams current = view.getLayoutParams();

            if (current instanceof LinearLayout.LayoutParams) {
                params = (LinearLayout.LayoutParams) current;
            } else {
                params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
            }

            view.setLayoutParams(params);
        	contenido.addView(view);
		}
        addView(contenido);
	}
	
	//protected TextView createQuestionLabel(int question) {
	//	return createQuestionLabel(getResources().getString(question));
	//}
	
	protected TextView createQuestionLabel(String question) {
		TextView tv = new TextView(super.getContext());
		tv.setPadding(7, 10, 7, 0);
		tv.setTextSize(getTextQuestionSize());
        tv.setText(question);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
		return tv;
	}
	
	protected LinearLayout createSection(int orientacion, int gravity) {
		LayoutParams lp = new LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 
				LinearLayout.LayoutParams.WRAP_CONTENT);
		LinearLayout ll = new LinearLayout(getContext());
		ll.setOrientation(orientacion);
		lp.topMargin = getTopMargin();
		lp.bottomMargin = getBottomMargin();
		if (gravity != Gravity.CENTER) {
			lp.leftMargin = getLeftMargin();
			lp.rightMargin = getRightMargin();	
		}
		ll.setLayoutParams(lp);
		ll.setGravity(gravity);	
		return ll;
	}

	public int getCellSpacing() {
		return cellSpacing;
	}

	public void setCellSpacing(int cellSpacing) {
		this.cellSpacing = cellSpacing;
	}

	public int getTextQuestionSize() {
		return textQuestionSize;
	}

	public void setTextQuestionSize(int textQuestionSize) {
		this.textQuestionSize = textQuestionSize;
	}

	public int getTopMargin() {
		return topMargin;
	}

	public void setTopMargin(int topMargin) {
		this.topMargin = topMargin;
	}

	public int getBottomMargin() {
		return bottomMargin;
	}

	public void setBottomMargin(int bottomMargin) {
		this.bottomMargin = bottomMargin;
	}

	public int getLeftMargin() {
		return leftMargin;
	}

	public void setLeftMargin(int leftMargin) {
		this.leftMargin = leftMargin;
	}

	public int getRightMargin() {
		return rightMargin;
	}

	public void setRightMargin(int rightMargin) {
		this.rightMargin = rightMargin;
	}
	
	public void addComponent(View v) {
		contenido.addView(v);
	}
	
}
