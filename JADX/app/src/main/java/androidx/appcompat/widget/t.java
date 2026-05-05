package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextClassifier f751b;

    t(TextView textView) {
        this.f750a = (TextView) androidx.core.f.f.a(textView);
    }

    public void a(TextClassifier textClassifier) {
        this.f751b = textClassifier;
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f751b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.f750a.getContext().getSystemService(TextClassificationManager.class);
        if (textClassificationManager != null) {
            return textClassificationManager.getTextClassifier();
        }
        return TextClassifier.NO_OP;
    }
}
