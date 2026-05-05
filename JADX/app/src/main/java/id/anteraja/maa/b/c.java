package id.anteraja.maa.b;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f16418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f16419d;
    public final FontTextView e;
    public final ConstraintLayout f;

    protected c(Object obj, View view, int i, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, ConstraintLayout constraintLayout) {
        super(obj, view, i);
        this.f16418c = fontTextView;
        this.f16419d = fontTextView2;
        this.e = fontTextView3;
        this.f = constraintLayout;
    }
}
