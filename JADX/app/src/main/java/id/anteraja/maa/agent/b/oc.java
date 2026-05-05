package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class oc extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11962d;
    public final ConstraintLayout e;
    public final FontTextView f;
    public final FontTextView g;
    public final FontTextView h;
    public final Guideline i;
    public final Guideline j;
    public final View k;

    protected oc(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, Guideline guideline, Guideline guideline2, View view2) {
        super(obj, view, i);
        this.f11961c = constraintLayout;
        this.f11962d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = fontTextView;
        this.g = fontTextView2;
        this.h = fontTextView3;
        this.i = guideline;
        this.j = guideline2;
        this.k = view2;
    }
}
