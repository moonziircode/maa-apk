package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ih extends ViewDataBinding {
    public final FontTextView A;
    public final FontTextView B;
    public final FontTextView C;
    public final FontTextView D;
    public final FontTextView E;
    public final FontTextView F;
    public final FontTextView G;
    public final FontTextView H;
    public final FontTextView I;
    public final FontTextView J;
    public final FontTextView K;
    public final FontTextView L;
    public final FontTextView M;
    public final FontTextView N;
    public final FontTextView O;
    public final FontTextView P;
    public final FontTextView Q;
    public final FontTextView R;
    public final FontTextView S;
    public final FontTextView T;
    public final FontTextView U;
    protected MaaDropoffViewAndEditViewModel V;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11607d;
    public final TextInputEditText e;
    public final TextInputEditText f;
    public final TextInputEditText g;
    public final TextInputEditText h;
    public final TextInputEditText i;
    public final TextInputEditText j;
    public final TextInputEditText k;
    public final Guideline l;
    public final Guideline m;
    public final Guideline n;
    public final ImageView o;
    public final AppCompatImageView p;
    public final TextInputLayout q;
    public final TextInputLayout r;
    public final TextInputLayout s;
    public final TextInputLayout t;
    public final TextInputLayout u;
    public final TextInputLayout v;
    public final TextInputLayout w;
    public final FontTextView x;
    public final FontTextView y;
    public final FontTextView z;

    public abstract void a(MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel);

    protected ih(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, TextInputEditText textInputEditText5, TextInputEditText textInputEditText6, TextInputEditText textInputEditText7, Guideline guideline, Guideline guideline2, Guideline guideline3, ImageView imageView, AppCompatImageView appCompatImageView, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, TextInputLayout textInputLayout5, TextInputLayout textInputLayout6, TextInputLayout textInputLayout7, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8, FontTextView fontTextView9, FontTextView fontTextView10, FontTextView fontTextView11, FontTextView fontTextView12, FontTextView fontTextView13, FontTextView fontTextView14, FontTextView fontTextView15, FontTextView fontTextView16, FontTextView fontTextView17, FontTextView fontTextView18, FontTextView fontTextView19, FontTextView fontTextView20, FontTextView fontTextView21, FontTextView fontTextView22, FontTextView fontTextView23, FontTextView fontTextView24) {
        super(obj, view, i);
        this.f11606c = constraintLayout;
        this.f11607d = constraintLayout2;
        this.e = textInputEditText;
        this.f = textInputEditText2;
        this.g = textInputEditText3;
        this.h = textInputEditText4;
        this.i = textInputEditText5;
        this.j = textInputEditText6;
        this.k = textInputEditText7;
        this.l = guideline;
        this.m = guideline2;
        this.n = guideline3;
        this.o = imageView;
        this.p = appCompatImageView;
        this.q = textInputLayout;
        this.r = textInputLayout2;
        this.s = textInputLayout3;
        this.t = textInputLayout4;
        this.u = textInputLayout5;
        this.v = textInputLayout6;
        this.w = textInputLayout7;
        this.x = fontTextView;
        this.y = fontTextView2;
        this.z = fontTextView3;
        this.A = fontTextView4;
        this.B = fontTextView5;
        this.C = fontTextView6;
        this.D = fontTextView7;
        this.E = fontTextView8;
        this.F = fontTextView9;
        this.G = fontTextView10;
        this.H = fontTextView11;
        this.I = fontTextView12;
        this.J = fontTextView13;
        this.K = fontTextView14;
        this.L = fontTextView15;
        this.M = fontTextView16;
        this.N = fontTextView17;
        this.O = fontTextView18;
        this.P = fontTextView19;
        this.Q = fontTextView20;
        this.R = fontTextView21;
        this.S = fontTextView22;
        this.T = fontTextView23;
        this.U = fontTextView24;
    }

    public static ih a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static ih a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ih) ViewDataBinding.a(layoutInflater, b.g.bS, viewGroup, z, obj);
    }
}
