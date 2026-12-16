package gob.inei.enaho.common;

import gob.inei.dnce.R;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.DialogFragmentComponent;
import gob.inei.dnce.components.Entity;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.GridComponent2;
import gob.inei.dnce.components.ListViewComponent;
import gob.inei.dnce.dao.SQLiteDAO;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.model.entity.ParameterEntity;
import gob.inei.enaho.model.entity.UsuarioEntity;

import java.util.Map;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;

public final class App {
	
	private int textQuestionSize = 19;
	private int leftMargin = 30;
	private int rightMargin = 30;
	private int topMargin = 10;
	private int bottomMargin = 10;
	private int cellspacing = 2;
	private int leftPadding = 7;
	private int rightPadding = 7;
	private int topPadding = 7;
	private int bottomPadding = 7;
	private int heightSize = 54;
	private String version = null;	
	private UsuarioEntity usuario = null;
	private Map<Integer, ParameterEntity> parameters = null;
	

	private App() {
		Entity.PatronVariable pv = new Entity.PatronVariable("P$[A-Z0-9_]*#;", -1, -1, 1);
		Entity.PATRON_VARIABLE = pv;
		DateTimeField.THEME = DateTimeField.DEFAULT;
		ListViewComponent.HAS_ANIMATION = true;
		FragmentForm.COLOR_LINEA_SECCION_PREGUNTA = R.color.light_azul_acero;
		//DialogFragmentComponent.COLOR_LINEA_SECCION_PREGUNTA = R.color.light_red;
		DialogFragmentComponent.COLOR_LINEA_SECCION_PREGUNTA = R.color.light_green;
		//GridComponent2.COLOR_FONDO = R.color.light_red;
		GridComponent2.COLOR_FONDO = R.color.azul_oscuro;
	}
	
	public static App getInstance() {
		return AppHolder.INSTANCE;
	}
	
	private static class AppHolder {
		private static App INSTANCE = new App();		
	}

	public int getTextQuestionSize() {
		return textQuestionSize;
	}

	public int getLeftMargin() {
		return leftMargin;
	}

	public int getRightMargin() {
		return rightMargin;
	}

	public int getTopMargin() {
		return topMargin;
	}

	public int getBottomMargin() {
		return bottomMargin;
	}

	public int getCellspacing() {
		return cellspacing;
	}

	public int getLeftPadding() {
		return leftPadding;
	}

	public int getRightPadding() {
		return rightPadding;
	}

	public int getTopPadding() {
		return topPadding;
	}

	public int getBottomPadding() {
		return bottomPadding;
	}

	public String getVersion(Context context) throws NameNotFoundException {
		if (version == null || "".equals(version)) {
			PackageInfo pInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
			version = pInfo.versionName;
		}
		return version;
	}
	
	public UsuarioEntity getUsuario() {
		return usuario;
	}

	public void setUsuario(UsuarioEntity usuario) {
		SQLiteDAO.USER_ID = usuario == null ? null : usuario.id;
		this.usuario = usuario;
	}

	public int getDefaultHeightSize() {
		return heightSize;
	}

	public Map<Integer, ParameterEntity> getParameters(Context context) {
		if (parameters == null) {
			//parameters = ParameterService.getInstance(context).getParameters();
			parameters = AppContext.getServices().getParameterService().getParameters();
		}
		return parameters;
	}

	public void setParameters(Map<Integer, ParameterEntity> parameters) {
		this.parameters = parameters;
	}		
}