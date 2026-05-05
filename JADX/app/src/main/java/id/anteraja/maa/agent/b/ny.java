package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ny extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11956d;
    public final ConstraintLayout e;
    public final FontTextView f;
    public final FontTextView g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;
    public final Guideline k;
    public final View l;

    protected ny(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, Guideline guideline, View view2) {
        super(obj, view, i);
        this.f11955c = constraintLayout;
        this.f11956d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = fontTextView;
        this.g = fontTextView2;
        this.h = fontTextView3;
        this.i = fontTextView4;
        this.j = fontTextView5;
        this.k = guideline;
        this.l = view2;
    }
}
