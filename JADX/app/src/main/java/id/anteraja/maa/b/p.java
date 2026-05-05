package id.anteraja.maa.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.R;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.viewmodel.MaaHomeViewModel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p extends ViewDataBinding {
    public final FontTextView A;
    public final AppCompatTextView B;
    public final FontTextView C;
    public final FontTextView D;
    public final View E;
    public final LinearLayout F;
    public final ConstraintLayout G;
    public final RecyclerView H;
    public final FontTextView I;
    public final FontTextView J;
    public final FontTextView K;
    public final FontTextView L;
    public final TextView M;
    public final TextView N;
    public final FontTextView O;
    public final FontTextView P;
    public final FontTextView Q;
    public final CardView R;
    protected MaaHomeViewModel S;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f16432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f16433d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final ConstraintLayout h;
    public final ConstraintLayout i;
    public final ConstraintLayout j;
    public final ConstraintLayout k;
    public final ConstraintLayout l;
    public final ConstraintLayout m;
    public final AppCompatTextView n;
    public final AppCompatTextView o;
    public final TextView p;
    public final Guideline q;
    public final AppCompatImageView r;
    public final AppCompatImageView s;
    public final AppCompatImageView t;
    public final ImageView u;
    public final ImageView v;
    public final AppCompatImageView w;
    public final AppCompatTextView x;
    public final AppCompatTextView y;
    public final FontTextView z;

    public abstract void a(MaaHomeViewModel maaHomeViewModel);

    protected p(Object obj, View view, int i, ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, ConstraintLayout constraintLayout8, ConstraintLayout constraintLayout9, ConstraintLayout constraintLayout10, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, TextView textView2, Guideline guideline, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, ImageView imageView, ImageView imageView2, AppCompatImageView appCompatImageView4, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, FontTextView fontTextView, FontTextView fontTextView2, AppCompatTextView appCompatTextView5, FontTextView fontTextView3, FontTextView fontTextView4, View view2, LinearLayout linearLayout, ConstraintLayout constraintLayout11, RecyclerView recyclerView, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8, TextView textView3, TextView textView4, FontTextView fontTextView9, FontTextView fontTextView10, FontTextView fontTextView11, CardView cardView) {
        super(obj, view, i);
        this.f16432c = constraintLayout;
        this.f16433d = textView;
        this.e = constraintLayout2;
        this.f = constraintLayout3;
        this.g = constraintLayout4;
        this.h = constraintLayout5;
        this.i = constraintLayout6;
        this.j = constraintLayout7;
        this.k = constraintLayout8;
        this.l = constraintLayout9;
        this.m = constraintLayout10;
        this.n = appCompatTextView;
        this.o = appCompatTextView2;
        this.p = textView2;
        this.q = guideline;
        this.r = appCompatImageView;
        this.s = appCompatImageView2;
        this.t = appCompatImageView3;
        this.u = imageView;
        this.v = imageView2;
        this.w = appCompatImageView4;
        this.x = appCompatTextView3;
        this.y = appCompatTextView4;
        this.z = fontTextView;
        this.A = fontTextView2;
        this.B = appCompatTextView5;
        this.C = fontTextView3;
        this.D = fontTextView4;
        this.E = view2;
        this.F = linearLayout;
        this.G = constraintLayout11;
        this.H = recyclerView;
        this.I = fontTextView5;
        this.J = fontTextView6;
        this.K = fontTextView7;
        this.L = fontTextView8;
        this.M = textView3;
        this.N = textView4;
        this.O = fontTextView9;
        this.P = fontTextView10;
        this.Q = fontTextView11;
        this.R = cardView;
    }

    public static p a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static p a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (p) ViewDataBinding.a(layoutInflater, R.layout.fragment_maa_home_revamp, viewGroup, z, obj);
    }
}
