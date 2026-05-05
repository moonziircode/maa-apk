package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class oi extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11968d;
    public final ConstraintLayout e;
    public final Guideline f;
    public final Guideline g;
    public final AppCompatImageView h;
    public final FontTextView i;
    public final FontTextView j;
    public final FontTextView k;

    protected oi(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, Guideline guideline, Guideline guideline2, AppCompatImageView appCompatImageView, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3) {
        super(obj, view, i);
        this.f11967c = constraintLayout;
        this.f11968d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = guideline;
        this.g = guideline2;
        this.h = appCompatImageView;
        this.i = fontTextView;
        this.j = fontTextView2;
        this.k = fontTextView3;
    }
}
