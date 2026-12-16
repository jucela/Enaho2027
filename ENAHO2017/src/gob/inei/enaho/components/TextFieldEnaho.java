package gob.inei.enaho.components;


import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

public class TextFieldEnaho extends LinearLayout {

    protected TextView labelView;
    protected EditText editText;
    protected TextView errorView;
    protected TextView toggleView;

    protected String label = "";
    protected String hint = "";
    protected boolean hasError = false;
    protected boolean passwordMode = false;

    private Drawable normalBackground;
    private Drawable focusedBackground;
    private Drawable errorBackground;

    public TextFieldEnaho(Context context) {
        super(context);
        init(context);
    }

    public TextFieldEnaho(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public TextFieldEnaho(Context context, AttributeSet attrs,
            int defStyle) {
        super(context, attrs, defStyle);
        init(context);
    }

    private void init(Context context) {

        setOrientation(HORIZONTAL);
        setGravity(Gravity.CENTER_VERTICAL);

        int padding = dp(12);
        setPadding(padding, dp(6), padding, dp(6));

        normalBackground = getResources().getDrawable(
                gob.inei.enaho2027.R.drawable.bg_input_normal);

        focusedBackground = getResources().getDrawable(
                gob.inei.enaho2027.R.drawable.bg_input_focused);

        errorBackground = getResources().getDrawable(
                gob.inei.enaho2027.R.drawable.bg_input_error);

        setBackgroundDrawable(normalBackground);

        LinearLayout content = new LinearLayout(context);
        content.setOrientation(VERTICAL);
        content.setGravity(Gravity.CENTER_VERTICAL);

        LayoutParams contentParams = new LayoutParams(
                0, LayoutParams.WRAP_CONTENT, 1);

        addView(content, contentParams);

        labelView = new TextView(context);
        labelView.setTextColor(Color.rgb(103, 80, 164));
        labelView.setTextSize(12);
        labelView.setTypeface(null, Typeface.BOLD);
        labelView.setVisibility(View.GONE);

        content.addView(labelView);

        editText = new EditText(context);
        editText.setSingleLine(true);
        editText.setTextSize(16);
        editText.setTextColor(Color.rgb(30, 30, 30));
        editText.setHintTextColor(Color.GRAY);
        editText.setBackgroundDrawable(null);
        editText.setPadding(0, dp(5), 0, dp(5));
        editText.setImeOptions(EditorInfo.IME_ACTION_NEXT);

        content.addView(editText,
                new LayoutParams(
                        LayoutParams.MATCH_PARENT,
                        LayoutParams.WRAP_CONTENT));

        errorView = new TextView(context);
        errorView.setTextColor(Color.rgb(179, 38, 30));
        errorView.setTextSize(12);
        errorView.setVisibility(View.GONE);

        LayoutParams errorParams = new LayoutParams(
                LayoutParams.MATCH_PARENT,
                LayoutParams.WRAP_CONTENT);

        errorParams.topMargin = dp(4);

        content.addView(errorView, errorParams);

        editText.setOnFocusChangeListener(
                new OnFocusChangeListener() {
                    public void onFocusChange(View view,
                            boolean hasFocus) {
                        updateAppearance();
                    }
                });

        editText.addTextChangedListener(new TextWatcher() {

            public void beforeTextChanged(CharSequence s,
                    int start, int count, int after) {
            }

            public void onTextChanged(CharSequence s,
                    int start, int before, int count) {

                updateAppearance();

                if (hasError) {
                    clearError();
                }
            }

            public void afterTextChanged(Editable s) {
            }
        });

        updateAppearance();
    }

    protected int dp(float value) {
        float density = getResources().getDisplayMetrics().density;
        return (int) (value * density + 0.5f);
    }

    public void setLabel(String value) {
        label = value;
        labelView.setText(value);
        updateAppearance();
    }

    public void setHint(String value) {
        hint = value;
        updateAppearance();
    }

    public void setText(String value) {
        editText.setText(value);
    }

    public String getText() {
        return editText.getText().toString().trim();
    }

    public EditText getEditText() {
        return editText;
    }

    public void setInputType(int inputType) {
        editText.setInputType(inputType);
    }

    public void setError(String message) {
        hasError = true;
        errorView.setText(message);
        errorView.setVisibility(View.VISIBLE);
        updateAppearance();
    }

    public void clearError() {
        hasError = false;
        errorView.setText("");
        errorView.setVisibility(View.GONE);
        updateAppearance();
    }

    protected void updateAppearance() {

        boolean hasText = editText.getText().length() > 0;
        boolean focused = editText.hasFocus();

        labelView.setVisibility(
                (focused || hasText) && label.length() > 0
                        ? View.VISIBLE : View.GONE);

        if (focused || hasText) {
            editText.setHint("");
        } else {
            editText.setHint(hint);
        }

        if (hasError) {
            setBackgroundDrawable(errorBackground);
        } else if (focused) {
            setBackgroundDrawable(focusedBackground);
        } else {
            setBackgroundDrawable(normalBackground);
        }
    }

    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);

        if (editText != null) {
            editText.setEnabled(enabled);
        }

        if (toggleView != null) {
            toggleView.setEnabled(enabled);
        }
    }
}
