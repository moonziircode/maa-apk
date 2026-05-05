package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ms extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11922d;
    public final ConstraintLayout e;
    public final Guideline f;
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

    protected ms(Object obj, View view, int i, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout, Guideline guideline, View view2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8, FontTextView fontTextView9) {
        super(obj, view, i);
        this.f11921c = appCompatImageView;
        this.f11922d = appCompatImageView2;
        this.e = constraintLayout;
        this.f = guideline;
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
    }

    public static ms a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static ms a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ms) ViewDataBinding.a(layoutInflater, b.g.dv, viewGroup, z, obj);
    }
}
