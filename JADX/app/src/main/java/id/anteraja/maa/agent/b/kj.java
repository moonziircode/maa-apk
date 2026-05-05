package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class kj extends ViewDataBinding {
    public final AppCompatImageView A;
    public final TextInputLayout B;
    public final TextInputLayout C;
    public final TextInputLayout D;
    public final TextInputLayout E;
    public final TextInputLayout F;
    public final TextInputLayout G;
    public final TextInputLayout H;
    public final TextInputLayout I;
    public final TextInputLayout J;
    public final TextInputLayout K;
    public final TextInputLayout L;
    public final ConstraintLayout M;
    public final TextView N;
    protected MaaCreateOrderViewModel O;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11741d;
    public final CheckBox e;
    public final CheckBox f;
    public final ConstraintLayout g;
    public final ConstraintLayout h;
    public final TextInputEditText i;
    public final TextInputEditText j;
    public final TextInputEditText k;
    public final TextInputEditText l;
    public final TextInputEditText m;
    public final TextInputEditText n;
    public final TextInputEditText o;
    public final TextInputEditText p;
    public final TextInputEditText q;
    public final TextInputEditText r;
    public final TextInputEditText s;
    public final FontTextView t;
    public final FontTextView u;
    public final Guideline v;
    public final Guideline w;
    public final Guideline x;
    public final Guideline y;
    public final AppCompatImageView z;

    public abstract void a(MaaCreateOrderViewModel maaCreateOrderViewModel);

    protected kj(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, CheckBox checkBox, CheckBox checkBox2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, TextInputEditText textInputEditText5, TextInputEditText textInputEditText6, TextInputEditText textInputEditText7, TextInputEditText textInputEditText8, TextInputEditText textInputEditText9, TextInputEditText textInputEditText10, TextInputEditText textInputEditText11, FontTextView fontTextView, FontTextView fontTextView2, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, TextInputLayout textInputLayout5, TextInputLayout textInputLayout6, TextInputLayout textInputLayout7, TextInputLayout textInputLayout8, TextInputLayout textInputLayout9, TextInputLayout textInputLayout10, TextInputLayout textInputLayout11, ConstraintLayout constraintLayout3, TextView textView) {
        super(obj, view, i);
        this.f11740c = appCompatImageView;
        this.f11741d = fontButton;
        this.e = checkBox;
        this.f = checkBox2;
        this.g = constraintLayout;
        this.h = constraintLayout2;
        this.i = textInputEditText;
        this.j = textInputEditText2;
        this.k = textInputEditText3;
        this.l = textInputEditText4;
        this.m = textInputEditText5;
        this.n = textInputEditText6;
        this.o = textInputEditText7;
        this.p = textInputEditText8;
        this.q = textInputEditText9;
        this.r = textInputEditText10;
        this.s = textInputEditText11;
        this.t = fontTextView;
        this.u = fontTextView2;
        this.v = guideline;
        this.w = guideline2;
        this.x = guideline3;
        this.y = guideline4;
        this.z = appCompatImageView2;
        this.A = appCompatImageView3;
        this.B = textInputLayout;
        this.C = textInputLayout2;
        this.D = textInputLayout3;
        this.E = textInputLayout4;
        this.F = textInputLayout5;
        this.G = textInputLayout6;
        this.H = textInputLayout7;
        this.I = textInputLayout8;
        this.J = textInputLayout9;
        this.K = textInputLayout10;
        this.L = textInputLayout11;
        this.M = constraintLayout3;
        this.N = textView;
    }

    public static kj a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static kj a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (kj) ViewDataBinding.a(layoutInflater, b.g.cA, viewGroup, z, obj);
    }
}
