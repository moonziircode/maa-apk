package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ge extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11455d;
    public final ConstraintLayout e;
    public final Guideline f;
    public final FontTextView g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;
    public final FontTextView k;
    public final FontTextView l;

    protected ge(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, Guideline guideline, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6) {
        super(obj, view, i);
        this.f11454c = constraintLayout;
        this.f11455d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = guideline;
        this.g = fontTextView;
        this.h = fontTextView2;
        this.i = fontTextView3;
        this.j = fontTextView4;
        this.k = fontTextView5;
        this.l = fontTextView6;
    }
}
