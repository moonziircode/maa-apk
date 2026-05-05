package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.ProgressBar;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class eu extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ProgressBar f11392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11393d;

    protected eu(Object obj, View view, int i, ProgressBar progressBar, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11392c = progressBar;
        this.f11393d = fontTextView;
    }
}
