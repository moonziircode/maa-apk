package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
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
public abstract class ht extends ViewDataBinding {
    public final TextInputLayout A;
    public final TextInputLayout B;
    public final TextInputLayout C;
    public final ConstraintLayout D;
    public final FontTextView E;
    public final FontTextView F;
    public final FontTextView G;
    protected MaaCreateOrderViewModel H;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11558d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final TextInputEditText h;
    public final TextInputEditText i;
    public final TextInputEditText j;
    public final TextInputEditText k;
    public final TextInputEditText l;
    public final TextInputEditText m;
    public final TextInputEditText n;
    public final FontTextView o;
    public final FontTextView p;
    public final FontTextView q;
    public final Guideline r;
    public final Guideline s;
    public final Guideline t;
    public final Guideline u;
    public final ScrollView v;
    public final TextInputLayout w;
    public final TextInputLayout x;
    public final TextInputLayout y;
    public final TextInputLayout z;

    public abstract void a(MaaCreateOrderViewModel maaCreateOrderViewModel);

    protected ht(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, TextInputEditText textInputEditText5, TextInputEditText textInputEditText6, TextInputEditText textInputEditText7, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, ScrollView scrollView, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, TextInputLayout textInputLayout5, TextInputLayout textInputLayout6, TextInputLayout textInputLayout7, ConstraintLayout constraintLayout4, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6) {
        super(obj, view, i);
        this.f11557c = appCompatImageView;
        this.f11558d = fontButton;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = constraintLayout3;
        this.h = textInputEditText;
        this.i = textInputEditText2;
        this.j = textInputEditText3;
        this.k = textInputEditText4;
        this.l = textInputEditText5;
        this.m = textInputEditText6;
        this.n = textInputEditText7;
        this.o = fontTextView;
        this.p = fontTextView2;
        this.q = fontTextView3;
        this.r = guideline;
        this.s = guideline2;
        this.t = guideline3;
        this.u = guideline4;
        this.v = scrollView;
        this.w = textInputLayout;
        this.x = textInputLayout2;
        this.y = textInputLayout3;
        this.z = textInputLayout4;
        this.A = textInputLayout5;
        this.B = textInputLayout6;
        this.C = textInputLayout7;
        this.D = constraintLayout4;
        this.E = fontTextView4;
        this.F = fontTextView5;
        this.G = fontTextView6;
    }

    public static ht a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static ht a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ht) ViewDataBinding.a(layoutInflater, b.g.bK, viewGroup, z, obj);
    }
}
