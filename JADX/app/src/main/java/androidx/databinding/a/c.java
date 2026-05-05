package androidx.databinding.a;

import android.text.Editable;
import android.text.Spanned;
import android.text.TextWatcher;
import android.widget.TextView;
import androidx.databinding.f;
import androidx.databinding.library.baseAdapters.a;

/* JADX INFO: loaded from: classes.dex */
public class c {

    public interface a {
        void a(Editable editable);
    }

    public interface b {
        void a(CharSequence charSequence, int i, int i2, int i3);
    }

    /* JADX INFO: renamed from: androidx.databinding.a.c$c, reason: collision with other inner class name */
    public interface InterfaceC0051c {
        void a(CharSequence charSequence, int i, int i2, int i3);
    }

    public static void a(TextView textView, CharSequence charSequence) {
        CharSequence text = textView.getText();
        if (charSequence != text) {
            if (charSequence == null && text.length() == 0) {
                return;
            }
            if (charSequence instanceof Spanned) {
                if (charSequence.equals(text)) {
                    return;
                }
            } else if (!a(charSequence, text)) {
                return;
            }
            textView.setText(charSequence);
        }
    }

    public static String a(TextView textView) {
        return textView.getText().toString();
    }

    private static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence == null) != (charSequence2 == null)) {
            return true;
        }
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        if (length != charSequence2.length()) {
            return true;
        }
        for (int i = 0; i < length; i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i)) {
                return true;
            }
        }
        return false;
    }

    public static void a(TextView textView, final b bVar, final InterfaceC0051c interfaceC0051c, final a aVar, final f fVar) {
        TextWatcher textWatcher = (bVar == null && aVar == null && interfaceC0051c == null && fVar == null) ? null : new TextWatcher() { // from class: androidx.databinding.a.c.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(charSequence, i, i2, i3);
                }
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                InterfaceC0051c interfaceC0051c2 = interfaceC0051c;
                if (interfaceC0051c2 != null) {
                    interfaceC0051c2.a(charSequence, i, i2, i3);
                }
                f fVar2 = fVar;
                if (fVar2 != null) {
                    fVar2.a();
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(editable);
                }
            }
        };
        TextWatcher textWatcher2 = (TextWatcher) androidx.databinding.a.b.a(textView, textWatcher, a.C0053a.f2236a);
        if (textWatcher2 != null) {
            textView.removeTextChangedListener(textWatcher2);
        }
        if (textWatcher != null) {
            textView.addTextChangedListener(textWatcher);
        }
    }
}
