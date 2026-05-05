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
import id.anteraja.maa.agent.viewmodel.MaaEditOrderViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class kp extends ViewDataBinding {
    public final TextInputLayout A;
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
    public final ConstraintLayout L;
    public final TextView M;
    protected MaaEditOrderViewModel N;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11778d;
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
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    public abstract void a(MaaEditOrderViewModel maaEditOrderViewModel);

    protected kp(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, CheckBox checkBox, CheckBox checkBox2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, TextInputEditText textInputEditText5, TextInputEditText textInputEditText6, TextInputEditText textInputEditText7, TextInputEditText textInputEditText8, TextInputEditText textInputEditText9, TextInputEditText textInputEditText10, TextInputEditText textInputEditText11, FontTextView fontTextView, FontTextView fontTextView2, Guideline guideline, Guideline guideline2, Guideline guideline3, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, TextInputLayout textInputLayout5, TextInputLayout textInputLayout6, TextInputLayout textInputLayout7, TextInputLayout textInputLayout8, TextInputLayout textInputLayout9, TextInputLayout textInputLayout10, TextInputLayout textInputLayout11, ConstraintLayout constraintLayout3, TextView textView) {
        super(obj, view, i);
        this.f11777c = appCompatImageView;
        this.f11778d = fontButton;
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
        this.y = appCompatImageView2;
        this.z = appCompatImageView3;
        this.A = textInputLayout;
        this.B = textInputLayout2;
        this.C = textInputLayout3;
        this.D = textInputLayout4;
        this.E = textInputLayout5;
        this.F = textInputLayout6;
        this.G = textInputLayout7;
        this.H = textInputLayout8;
        this.I = textInputLayout9;
        this.J = textInputLayout10;
        this.K = textInputLayout11;
        this.L = constraintLayout3;
        this.M = textView;
    }

    public static kp a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static kp a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (kp) ViewDataBinding.a(layoutInflater, b.g.cD, viewGroup, z, obj);
    }
}
