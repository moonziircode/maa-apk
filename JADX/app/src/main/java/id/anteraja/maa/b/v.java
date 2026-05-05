package id.anteraja.maa.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.R;
import id.anteraja.maa.agent.viewmodel.MaaPartnerViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v extends ViewDataBinding {
    public final FontTextView A;
    public final FontTextView B;
    public final FontTextView C;
    public final FontTextView D;
    public final FontTextView E;
    public final FontTextView F;
    public final FontTextView G;
    public final CardView H;
    protected MaaPartnerViewModel I;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f16438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f16439d;
    public final ImageView e;
    public final ImageView f;
    public final ImageView g;
    public final ImageView h;
    public final ConstraintLayout i;
    public final ConstraintLayout j;
    public final ConstraintLayout k;
    public final FontTextView l;
    public final CardView m;
    public final CardView n;
    public final CardView o;
    public final CardView p;
    public final CardView q;
    public final CardView r;
    public final FontTextView s;
    public final FontTextView t;
    public final FontTextView u;
    public final FontTextView v;
    public final FontTextView w;
    public final FontTextView x;
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    public abstract void a(MaaPartnerViewModel maaPartnerViewModel);

    protected v(Object obj, View view, int i, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FontTextView fontTextView, CardView cardView, CardView cardView2, CardView cardView3, CardView cardView4, CardView cardView5, CardView cardView6, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, FontTextView fontTextView8, FontTextView fontTextView9, FontTextView fontTextView10, FontTextView fontTextView11, FontTextView fontTextView12, FontTextView fontTextView13, FontTextView fontTextView14, CardView cardView7) {
        super(obj, view, i);
        this.f16438c = imageView;
        this.f16439d = imageView2;
        this.e = imageView3;
        this.f = imageView4;
        this.g = imageView5;
        this.h = imageView6;
        this.i = constraintLayout;
        this.j = constraintLayout2;
        this.k = constraintLayout3;
        this.l = fontTextView;
        this.m = cardView;
        this.n = cardView2;
        this.o = cardView3;
        this.p = cardView4;
        this.q = cardView5;
        this.r = cardView6;
        this.s = fontTextView2;
        this.t = fontTextView3;
        this.u = fontTextView4;
        this.v = fontTextView5;
        this.w = fontTextView6;
        this.x = fontTextView7;
        this.y = appCompatImageView;
        this.z = appCompatImageView2;
        this.A = fontTextView8;
        this.B = fontTextView9;
        this.C = fontTextView10;
        this.D = fontTextView11;
        this.E = fontTextView12;
        this.F = fontTextView13;
        this.G = fontTextView14;
        this.H = cardView7;
    }

    public static v a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static v a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (v) ViewDataBinding.a(layoutInflater, R.layout.fragment_maa_profile, viewGroup, z, obj);
    }
}
