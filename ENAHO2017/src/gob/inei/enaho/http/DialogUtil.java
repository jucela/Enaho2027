package gob.inei.enaho.http;

import android.app.Activity;
import android.app.ProgressDialog;

public class DialogUtil {
    public static ProgressDialog showLoading(
            Activity activity,
            String mensaje) {

        ProgressDialog dialog = new ProgressDialog(activity);

        dialog.setMessage(mensaje);
        dialog.setIndeterminate(true);
        dialog.setCancelable(false);
        dialog.show();

        return dialog;
    }

    public static void hideLoading(
            ProgressDialog dialog) {

        if(dialog != null &&
           dialog.isShowing()){

            dialog.dismiss();

        }

    }
}
