package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ni extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11940d;
    public final AppCompatImageView e;
    public final View f;
    public final FontTextView g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;

    protected ni(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, View view2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4) {
        super(obj, view, i);
        this.f11939c = constraintLayout;
        this.f11940d = constraintLayout2;
        this.e = appCompatImageView;
        this.f = view2;
        this.g = fontTextView;
        this.h = fontTextView2;
        this.i = fontTextView3;
        this.j = fontTextView4;
    }
}
