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
import id.anteraja.maa.agent.viewmodel.MaaProfileRsaViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x extends ViewDataBinding {
    public final FontTextView A;
    public final AppCompatImageView B;
    public final AppCompatImageView C;
    public final AppCompatImageView D;
    public final ImageView E;
    public final FontTextView F;
    public final FontTextView G;
    public final FontTextView H;
    public final FontTextView I;
    public final AppCompatImageView J;
    public final FontTextView K;
    public final FontTextView L;
    public final FontTextView M;
    public final FontTextView N;
    public final FontTextView O;
    public final FontTextView P;
    public final CardView Q;
    protected MaaProfileRsaViewModel R;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f16440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f16441d;
    public final ImageView e;
    public final ImageView f;
    public final ImageView g;
    public final ImageView h;
    public final ConstraintLayout i;
    public final ConstraintLayout j;
    public final ConstraintLayout k;
    public final ConstraintLayout l;
    public final ConstraintLayout m;
    public final CardView n;
    public final CardView o;
    public final CardView p;
    public final CardView q;
    public final CardView r;
    public final CardView s;
    public final CardView t;
    public final FontTextView u;
    public final FontTextView v;
    public final FontTextView w;
    public final FontTextView x;
    public final FontTextView y;
    public final FontTextView z;

    public abstract void a(MaaProfileRsaViewModel maaProfileRsaViewModel);

    protected x(Object obj, View view, int i, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, CardView cardView, CardView cardView2, CardView cardView3, CardView cardView4, CardView cardView5, CardView cardView6, CardView cardView7, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, ImageView imageView7, FontTextView fontTextView8, FontTextView fontTextView9, FontTextView fontTextView10, FontTextView fontTextView11, AppCompatImageView appCompatImageView4, FontTextView fontTextView12, FontTextView fontTextView13, FontTextView fontTextView14, FontTextView fontTextView15, FontTextView fontTextView16, FontTextView fontTextView17, CardView cardView8) {
        super(obj, view, i);
        this.f16440c = imageView;
        this.f16441d = imageView2;
        this.e = imageView3;
        this.f = imageView4;
        this.g = imageView5;
        this.h = imageView6;
        this.i = constraintLayout;
        this.j = constraintLayout2;
        this.k = constraintLayout3;
        this.l = constraintLayout4;
        this.m = constraintLayout5;
        this.n = cardView;
        this.o = cardView2;
        this.p = cardView3;
        this.q = cardView4;
        this.r = cardView5;
        this.s = cardView6;
        this.t = cardView7;
        this.u = fontTextView;
        this.v = fontTextView2;
        this.w = fontTextView3;
        this.x = fontTextView4;
        this.y = fontTextView5;
        this.z = fontTextView6;
        this.A = fontTextView7;
        this.B = appCompatImageView;
        this.C = appCompatImageView2;
        this.D = appCompatImageView3;
        this.E = imageView7;
        this.F = fontTextView8;
        this.G = fontTextView9;
        this.H = fontTextView10;
        this.I = fontTextView11;
        this.J = appCompatImageView4;
        this.K = fontTextView12;
        this.L = fontTextView13;
        this.M = fontTextView14;
        this.N = fontTextView15;
        this.O = fontTextView16;
        this.P = fontTextView17;
        this.Q = cardView8;
    }

    public static x a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static x a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (x) ViewDataBinding.a(layoutInflater, R.layout.fragment_maa_profile_rsa, viewGroup, z, obj);
    }
}
