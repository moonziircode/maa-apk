package id.anteraja.maa.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ag extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f16412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f16413d;
    public final ConstraintLayout e;
    public final AppCompatImageView f;
    public final FontTextView g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;

    protected ag(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, AppCompatImageView appCompatImageView, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4) {
        super(obj, view, i);
        this.f16412c = constraintLayout;
        this.f16413d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = appCompatImageView;
        this.g = fontTextView;
        this.h = fontTextView2;
        this.i = fontTextView3;
        this.j = fontTextView4;
    }
}
