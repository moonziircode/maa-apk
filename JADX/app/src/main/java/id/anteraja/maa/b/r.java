package id.anteraja.maa.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.R;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.viewmodel.MaaHomeViewModel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends ViewDataBinding {
    public final FontTextView A;
    public final FontTextView B;
    public final AppCompatImageView C;
    public final AppCompatImageView D;
    public final FontTextView E;
    public final CardView F;
    protected MaaHomeViewModel G;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f16434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f16435d;
    public final AppCompatImageView e;
    public final AppCompatImageView f;
    public final AppCompatImageView g;
    public final AppCompatImageView h;
    public final ConstraintLayout i;
    public final ConstraintLayout j;
    public final FontTextView k;
    public final CardView l;
    public final CardView m;
    public final CardView n;
    public final CardView o;
    public final CardView p;
    public final CardView q;
    public final FontTextView r;
    public final FontTextView s;
    public final FontTextView t;
    public final FontTextView u;
    public final FontTextView v;
    public final FontTextView w;
    public final Guideline x;
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    public abstract void a(MaaHomeViewModel maaHomeViewModel);

    protected r(Object obj, View view, int i, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, AppCompatImageView appCompatImageView5, AppCompatImageView appCompatImageView6, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FontTextView fontTextView, CardView cardView, CardView cardView2, CardView cardView3, CardView cardView4, CardView cardView5, CardView cardView6, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, Guideline guideline, AppCompatImageView appCompatImageView7, AppCompatImageView appCompatImageView8, FontTextView fontTextView8, FontTextView fontTextView9, AppCompatImageView appCompatImageView9, AppCompatImageView appCompatImageView10, FontTextView fontTextView10, CardView cardView7) {
        super(obj, view, i);
        this.f16434c = appCompatImageView;
        this.f16435d = appCompatImageView2;
        this.e = appCompatImageView3;
        this.f = appCompatImageView4;
        this.g = appCompatImageView5;
        this.h = appCompatImageView6;
        this.i = constraintLayout;
        this.j = constraintLayout2;
        this.k = fontTextView;
        this.l = cardView;
        this.m = cardView2;
        this.n = cardView3;
        this.o = cardView4;
        this.p = cardView5;
        this.q = cardView6;
        this.r = fontTextView2;
        this.s = fontTextView3;
        this.t = fontTextView4;
        this.u = fontTextView5;
        this.v = fontTextView6;
        this.w = fontTextView7;
        this.x = guideline;
        this.y = appCompatImageView7;
        this.z = appCompatImageView8;
        this.A = fontTextView8;
        this.B = fontTextView9;
        this.C = appCompatImageView9;
        this.D = appCompatImageView10;
        this.E = fontTextView10;
        this.F = cardView7;
    }

    public static r a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static r a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (r) ViewDataBinding.a(layoutInflater, R.layout.fragment_maa_home_rsa, viewGroup, z, obj);
    }
}
