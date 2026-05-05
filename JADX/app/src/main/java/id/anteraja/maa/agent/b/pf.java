package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pf extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f12001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f12002d;
    public final Guideline e;
    public final ImageView f;
    public final ImageView g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;
    public final View k;
    public final View l;
    public final View m;
    public final View n;

    protected pf(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Guideline guideline, ImageView imageView, ImageView imageView2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, View view2, View view3, View view4, View view5) {
        super(obj, view, i);
        this.f12001c = constraintLayout;
        this.f12002d = constraintLayout2;
        this.e = guideline;
        this.f = imageView;
        this.g = imageView2;
        this.h = fontTextView;
        this.i = fontTextView2;
        this.j = fontTextView3;
        this.k = view2;
        this.l = view3;
        this.m = view4;
        this.n = view5;
    }

    public static pf a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static pf a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (pf) ViewDataBinding.a(layoutInflater, b.g.ej, viewGroup, z, obj);
    }
}
