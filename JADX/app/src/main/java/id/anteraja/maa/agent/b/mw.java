package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mw extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11926d;
    public final AppCompatImageView e;
    public final FontTextView f;
    public final FontTextView g;
    public final FontTextView h;
    public final FontTextView i;

    protected mw(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4) {
        super(obj, view, i);
        this.f11925c = constraintLayout;
        this.f11926d = constraintLayout2;
        this.e = appCompatImageView;
        this.f = fontTextView;
        this.g = fontTextView2;
        this.h = fontTextView3;
        this.i = fontTextView4;
    }
}
