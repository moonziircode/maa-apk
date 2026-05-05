package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.ClaimBulkyViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gl extends ViewDataBinding {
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
    protected ClaimBulkyViewModel O;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextInputEditText f11477d;
    public final TextInputEditText e;
    public final TextInputEditText f;
    public final TextInputEditText g;
    public final TextInputEditText h;
    public final TextInputEditText i;
    public final TextInputEditText j;
    public final Guideline k;
    public final Guideline l;
    public final Guideline m;
    public final AppCompatImageView n;
    public final TextInputLayout o;
    public final TextInputLayout p;
    public final TextInputLayout q;
    public final TextInputLayout r;
    public final TextInputLayout s;
    public final TextInputLayout t;
    public final TextInputLayout u;
    public final FontTextView v;
    public final FontTextView w;
    public final FontTextView x;
    public final FontTextView y;
    public final FontTextView z;

    public abstract void a(ClaimBulkyViewModel claimBulkyViewModel);

    protected gl(Object obj, View view, int i, ConstraintLayout constraintLayout, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, TextInputEditText textInputEditText5, TextInputEditText textInputEditText6, TextInputEditText textInputEditText7, Guideline guideline, Guideline guideline2, Guideline guideline3, AppCompatImageView appCompatImageView, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, TextInputLayout textInputLayout5, TextInputLayout textInputLayout6, TextInputLayout textInputLayout7, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8, FontTextView fontTextView9, FontTextView fontTextView10, FontTextView fontTextView11, FontTextView fontTextView12, FontTextView fontTextView13, FontTextView fontTextView14, FontTextView fontTextView15, FontTextView fontTextView16, FontTextView fontTextView17, FontTextView fontTextView18, FontTextView fontTextView19) {
        super(obj, view, i);
        this.f11476c = constraintLayout;
        this.f11477d = textInputEditText;
        this.e = textInputEditText2;
        this.f = textInputEditText3;
        this.g = textInputEditText4;
        this.h = textInputEditText5;
        this.i = textInputEditText6;
        this.j = textInputEditText7;
        this.k = guideline;
        this.l = guideline2;
        this.m = guideline3;
        this.n = appCompatImageView;
        this.o = textInputLayout;
        this.p = textInputLayout2;
        this.q = textInputLayout3;
        this.r = textInputLayout4;
        this.s = textInputLayout5;
        this.t = textInputLayout6;
        this.u = textInputLayout7;
        this.v = fontTextView;
        this.w = fontTextView2;
        this.x = fontTextView3;
        this.y = fontTextView4;
        this.z = fontTextView5;
        this.A = fontTextView6;
        this.B = fontTextView7;
        this.C = fontTextView8;
        this.D = fontTextView9;
        this.E = fontTextView10;
        this.F = fontTextView11;
        this.G = fontTextView12;
        this.H = fontTextView13;
        this.I = fontTextView14;
        this.J = fontTextView15;
        this.K = fontTextView16;
        this.L = fontTextView17;
        this.M = fontTextView18;
        this.N = fontTextView19;
    }

    public static gl a(LayoutInflater layoutInflater) {
        return a(layoutInflater, androidx.databinding.e.a());
    }

    @Deprecated
    public static gl a(LayoutInflater layoutInflater, Object obj) {
        return (gl) ViewDataBinding.a(layoutInflater, b.g.bo, (ViewGroup) null, false, obj);
    }
}
