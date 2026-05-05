package id.anteraja.maa.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.R;
import id.anteraja.maa.agent.viewmodel.MaaPartnerViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ab extends ViewDataBinding {
    public final ImageView A;
    public final ImageView B;
    public final ImageView C;
    public final FontTextView D;
    public final FontTextView E;
    public final FontTextView F;
    public final FontTextView G;
    public final FontTextView H;
    public final FontTextView I;
    protected MaaPartnerViewModel J;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f16404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f16405d;
    public final ImageView e;
    public final ImageView f;
    public final ImageView g;
    public final ImageView h;
    public final FontButton i;
    public final FontButton j;
    public final ConstraintLayout k;
    public final ConstraintLayout l;
    public final ConstraintLayout m;
    public final ConstraintLayout n;
    public final ConstraintLayout o;
    public final ConstraintLayout p;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final ConstraintLayout s;
    public final ConstraintLayout t;
    public final FontTextView u;
    public final FontTextView v;
    public final FontTextView w;
    public final FontTextView x;
    public final FontTextView y;
    public final FontTextView z;

    public abstract void a(MaaPartnerViewModel maaPartnerViewModel);

    protected ab(Object obj, View view, int i, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, FontButton fontButton, FontButton fontButton2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, ConstraintLayout constraintLayout8, ConstraintLayout constraintLayout9, ConstraintLayout constraintLayout10, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, ImageView imageView7, ImageView imageView8, ImageView imageView9, FontTextView fontTextView7, FontTextView fontTextView8, FontTextView fontTextView9, FontTextView fontTextView10, FontTextView fontTextView11, FontTextView fontTextView12) {
        super(obj, view, i);
        this.f16404c = imageView;
        this.f16405d = imageView2;
        this.e = imageView3;
        this.f = imageView4;
        this.g = imageView5;
        this.h = imageView6;
        this.i = fontButton;
        this.j = fontButton2;
        this.k = constraintLayout;
        this.l = constraintLayout2;
        this.m = constraintLayout3;
        this.n = constraintLayout4;
        this.o = constraintLayout5;
        this.p = constraintLayout6;
        this.q = constraintLayout7;
        this.r = constraintLayout8;
        this.s = constraintLayout9;
        this.t = constraintLayout10;
        this.u = fontTextView;
        this.v = fontTextView2;
        this.w = fontTextView3;
        this.x = fontTextView4;
        this.y = fontTextView5;
        this.z = fontTextView6;
        this.A = imageView7;
        this.B = imageView8;
        this.C = imageView9;
        this.D = fontTextView7;
        this.E = fontTextView8;
        this.F = fontTextView9;
        this.G = fontTextView10;
        this.H = fontTextView11;
        this.I = fontTextView12;
    }

    public static ab a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static ab a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ab) ViewDataBinding.a(layoutInflater, R.layout.fragment_outlet_profile, viewGroup, z, obj);
    }
}
