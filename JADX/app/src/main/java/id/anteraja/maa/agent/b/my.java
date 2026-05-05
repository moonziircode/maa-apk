package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class my extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11928d;
    public final ConstraintLayout e;
    public final AppCompatImageView f;
    public final View g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;
    public final FontTextView k;
    public final FontTextView l;
    public final FontTextView m;
    public final FontTextView n;
    public final FontTextView o;
    public final FontTextView p;
    public final FontTextView q;
    public final FontTextView r;
    public final FontTextView s;
    public final FontTextView t;

    protected my(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, AppCompatImageView appCompatImageView, View view2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8, FontTextView fontTextView9, FontTextView fontTextView10, FontTextView fontTextView11, FontTextView fontTextView12, FontTextView fontTextView13) {
        super(obj, view, i);
        this.f11927c = constraintLayout;
        this.f11928d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = appCompatImageView;
        this.g = view2;
        this.h = fontTextView;
        this.i = fontTextView2;
        this.j = fontTextView3;
        this.k = fontTextView4;
        this.l = fontTextView5;
        this.m = fontTextView6;
        this.n = fontTextView7;
        this.o = fontTextView8;
        this.p = fontTextView9;
        this.q = fontTextView10;
        this.r = fontTextView11;
        this.s = fontTextView12;
        this.t = fontTextView13;
    }

    public static my a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static my a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (my) ViewDataBinding.a(layoutInflater, b.g.dy, viewGroup, z, obj);
    }
}
