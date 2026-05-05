package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatCheckBox;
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
public abstract class kn extends ViewDataBinding {
    public final TextInputLayout A;
    public final TextInputLayout B;
    public final TextInputLayout C;
    public final TextInputLayout D;
    public final TextInputLayout E;
    public final TextInputLayout F;
    public final TextInputLayout G;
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
    public final FontTextView V;
    public final FontTextView W;
    public final FontTextView X;
    public final FontTextView Y;
    public final FontTextView Z;
    public final FontTextView aa;
    public final FontTextView ab;
    public final FontTextView ac;
    public final FontTextView ad;
    public final FontTextView ae;
    public final FontTextView af;
    public final FontTextView ag;
    public final FontTextView ah;
    protected MaaDropoffViewAndEditViewModel ai;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatCheckBox f11764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11765d;
    public final ConstraintLayout e;
    public final TextInputEditText f;
    public final TextInputEditText g;
    public final TextInputEditText h;
    public final TextInputEditText i;
    public final TextInputEditText j;
    public final TextInputEditText k;
    public final TextInputEditText l;
    public final TextInputEditText m;
    public final TextInputEditText n;
    public final TextInputEditText o;
    public final TextInputEditText p;
    public final FontTextView q;
    public final Guideline r;
    public final Guideline s;
    public final Guideline t;
    public final AppCompatImageView u;
    public final AppCompatImageView v;
    public final TextInputLayout w;
    public final TextInputLayout x;
    public final TextInputLayout y;
    public final TextInputLayout z;

    public abstract void a(MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel);

    protected kn(Object obj, View view, int i, AppCompatCheckBox appCompatCheckBox, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, TextInputEditText textInputEditText5, TextInputEditText textInputEditText6, TextInputEditText textInputEditText7, TextInputEditText textInputEditText8, TextInputEditText textInputEditText9, TextInputEditText textInputEditText10, TextInputEditText textInputEditText11, FontTextView fontTextView, Guideline guideline, Guideline guideline2, Guideline guideline3, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, TextInputLayout textInputLayout5, TextInputLayout textInputLayout6, TextInputLayout textInputLayout7, TextInputLayout textInputLayout8, TextInputLayout textInputLayout9, TextInputLayout textInputLayout10, TextInputLayout textInputLayout11, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8, FontTextView fontTextView9, FontTextView fontTextView10, FontTextView fontTextView11, FontTextView fontTextView12, FontTextView fontTextView13, FontTextView fontTextView14, FontTextView fontTextView15, FontTextView fontTextView16, FontTextView fontTextView17, FontTextView fontTextView18, FontTextView fontTextView19, FontTextView fontTextView20, FontTextView fontTextView21, FontTextView fontTextView22, FontTextView fontTextView23, FontTextView fontTextView24, FontTextView fontTextView25, FontTextView fontTextView26, FontTextView fontTextView27, FontTextView fontTextView28) {
        super(obj, view, i);
        this.f11764c = appCompatCheckBox;
        this.f11765d = constraintLayout;
        this.e = constraintLayout2;
        this.f = textInputEditText;
        this.g = textInputEditText2;
        this.h = textInputEditText3;
        this.i = textInputEditText4;
        this.j = textInputEditText5;
        this.k = textInputEditText6;
        this.l = textInputEditText7;
        this.m = textInputEditText8;
        this.n = textInputEditText9;
        this.o = textInputEditText10;
        this.p = textInputEditText11;
        this.q = fontTextView;
        this.r = guideline;
        this.s = guideline2;
        this.t = guideline3;
        this.u = appCompatImageView;
        this.v = appCompatImageView2;
        this.w = textInputLayout;
        this.x = textInputLayout2;
        this.y = textInputLayout3;
        this.z = textInputLayout4;
        this.A = textInputLayout5;
        this.B = textInputLayout6;
        this.C = textInputLayout7;
        this.D = textInputLayout8;
        this.E = textInputLayout9;
        this.F = textInputLayout10;
        this.G = textInputLayout11;
        this.H = fontTextView2;
        this.I = fontTextView3;
        this.J = fontTextView4;
        this.K = fontTextView5;
        this.L = fontTextView6;
        this.M = fontTextView7;
        this.N = fontTextView8;
        this.O = fontTextView9;
        this.P = fontTextView10;
        this.Q = fontTextView11;
        this.R = fontTextView12;
        this.S = fontTextView13;
        this.T = fontTextView14;
        this.U = fontTextView15;
        this.V = fontTextView16;
        this.W = fontTextView17;
        this.X = fontTextView18;
        this.Y = fontTextView19;
        this.Z = fontTextView20;
        this.aa = fontTextView21;
        this.ab = fontTextView22;
        this.ac = fontTextView23;
        this.ad = fontTextView24;
        this.ae = fontTextView25;
        this.af = fontTextView26;
        this.ag = fontTextView27;
        this.ah = fontTextView28;
    }

    public static kn a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static kn a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (kn) ViewDataBinding.a(layoutInflater, b.g.cC, viewGroup, z, obj);
    }
}
