package gob.inei.enaho.components;


import android.content.Context;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

public class PasswordFieldEnaho extends TextFieldEnaho {

    private boolean passwordVisible = false;

    public PasswordFieldEnaho(Context context) {
        super(context);
        initPassword();
    }

    public PasswordFieldEnaho(Context context,
            android.util.AttributeSet attrs) {
        super(context, attrs);
        initPassword();
    }

    private void initPassword() {

        passwordMode = true;

        editText.setInputType(
                android.text.InputType.TYPE_CLASS_TEXT |
                android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);

        editText.setTransformationMethod(
                PasswordTransformationMethod.getInstance());

        editText.setImeOptions(
                android.view.inputmethod.EditorInfo.IME_ACTION_DONE);

        toggleView = new TextView(getContext());
        toggleView.setText("◉");
        toggleView.setTextSize(20);
        toggleView.setTextColor(
                android.graphics.Color.rgb(90, 90, 90));
        toggleView.setGravity(Gravity.CENTER);
        toggleView.setPadding(dp(10), dp(5), dp(4), dp(5));
        toggleView.setContentDescription("Mostrar contraseña");

        LayoutParams params = new LayoutParams(
                LayoutParams.WRAP_CONTENT,
                LayoutParams.MATCH_PARENT);

        addView(toggleView, params);

        toggleView.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                togglePasswordVisibility();
            }
        });
    }

    private void togglePasswordVisibility() {

        int cursorPosition = editText.getSelectionStart();

        passwordVisible = !passwordVisible;

        if (passwordVisible) {

            editText.setTransformationMethod(
                    HideReturnsTransformationMethod.getInstance());

            toggleView.setText("⊘");
            toggleView.setContentDescription("Ocultar contraseña");

        } else {

            editText.setTransformationMethod(
                    PasswordTransformationMethod.getInstance());

            toggleView.setText("◉");
            toggleView.setContentDescription("Mostrar contraseña");
        }

        if (cursorPosition >= 0) {
            int length = editText.getText().length();

            if (cursorPosition > length) {
                cursorPosition = length;
            }

            editText.setSelection(cursorPosition);
        }
    }
}
