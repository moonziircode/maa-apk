package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mu extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11924d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final Guideline g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;
    public final FontTextView k;
    public final FontTextView l;

    protected mu(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, Guideline guideline, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5) {
        super(obj, view, i);
        this.f11923c = constraintLayout;
        this.f11924d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = constraintLayout4;
        this.g = guideline;
        this.h = fontTextView;
        this.i = fontTextView2;
        this.j = fontTextView3;
        this.k = fontTextView4;
        this.l = fontTextView5;
    }

    public static mu a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static mu a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (mu) ViewDataBinding.a(layoutInflater, b.g.dw, viewGroup, z, obj);
    }
}
