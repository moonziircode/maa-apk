package id.anteraja.maa.common.utils;

import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.common.utils.t, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0017J(\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016J(\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/common/utils/PhoneNumberTextWatcher;", "Landroid/text/TextWatcher;", "editText", "Lcom/google/android/material/textfield/TextInputEditText;", "(Lcom/google/android/material/textfield/TextInputEditText;)V", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "cursorPosition", "before", "common_release"}, k = 1, mv = {1, 1, 15})
public final class PhoneNumberTextWatcher implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextInputEditText f16626a;

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        kotlin.jvm.internal.j.c(s, "s");
    }

    public PhoneNumberTextWatcher(TextInputEditText textInputEditText) {
        kotlin.jvm.internal.j.c(textInputEditText, "editText");
        this.f16626a = textInputEditText;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s, int cursorPosition, int before, int count) {
        kotlin.jvm.internal.j.c(s, "s");
        if (kotlin.text.n.b(s.toString(), "+62 0", false, 2, (Object) null)) {
            if (before == 0 && (s.length() == 8 || s.length() == 13 || s.length() == 18)) {
                this.f16626a.append(" ");
            }
            if (before == 0 && s.length() == 6) {
                String string = s.toString();
                Objects.requireNonNull(string, "null cannot be cast to non-null type java.lang.String");
                kotlin.jvm.internal.j.b(string.substring(5, 6), "(this as java.lang.Strin…ing(startIndex, endIndex)");
                if (!kotlin.jvm.internal.j.a((Object) r6, (Object) "8")) {
                    Editable text = this.f16626a.getText();
                    if (text == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    int length = text.length();
                    Editable text2 = this.f16626a.getText();
                    if (text2 == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    text2.delete(length - 1, length);
                    return;
                }
                return;
            }
            return;
        }
        if (kotlin.text.n.b(s.toString(), "+62 8", false, 2, (Object) null)) {
            if (before == 0) {
                if (s.length() == 7 || s.length() == 12 || s.length() == 17) {
                    this.f16626a.append(" ");
                    return;
                }
                return;
            }
            return;
        }
        if (before == 0 && s.length() == 5) {
            Editable text3 = this.f16626a.getText();
            if (text3 == null) {
                kotlin.jvm.internal.j.a();
            }
            text3.clear();
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        kotlin.jvm.internal.j.c(s, "s");
        if (kotlin.text.n.b(s.toString(), "+62 ", false, 2, (Object) null)) {
            return;
        }
        this.f16626a.setText("+62 ");
        Editable text = this.f16626a.getText();
        Editable text2 = this.f16626a.getText();
        if (text2 == null) {
            kotlin.jvm.internal.j.a();
        }
        Selection.setSelection(text, text2.length());
    }
}
