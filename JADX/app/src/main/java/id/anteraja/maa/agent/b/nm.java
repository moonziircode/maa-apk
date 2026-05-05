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
public abstract class nm extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Guideline f11944d;
    public final View e;
    public final FontTextView f;
    public final FontTextView g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;

    protected nm(Object obj, View view, int i, ConstraintLayout constraintLayout, Guideline guideline, View view2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5) {
        super(obj, view, i);
        this.f11943c = constraintLayout;
        this.f11944d = guideline;
        this.e = view2;
        this.f = fontTextView;
        this.g = fontTextView2;
        this.h = fontTextView3;
        this.i = fontTextView4;
        this.j = fontTextView5;
    }

    public static nm a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static nm a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (nm) ViewDataBinding.a(layoutInflater, b.g.dF, viewGroup, z, obj);
    }
}
