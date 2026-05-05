package id.anteraja.maa.agent.b;

import android.view.View;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class el extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11382d;
    public final ProgressBar e;
    public final FontTextView f;
    public final ConstraintLayout g;
    public final WebView h;

    protected el(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ProgressBar progressBar, FontTextView fontTextView, ConstraintLayout constraintLayout2, WebView webView) {
        super(obj, view, i);
        this.f11381c = appCompatImageView;
        this.f11382d = constraintLayout;
        this.e = progressBar;
        this.f = fontTextView;
        this.g = constraintLayout2;
        this.h = webView;
    }
}
