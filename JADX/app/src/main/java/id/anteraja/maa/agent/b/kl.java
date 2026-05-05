package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class kl extends ViewDataBinding {
    public final TextInputLayout A;
    public final TextInputLayout B;
    public final TextInputLayout C;
    public final ConstraintLayout D;
    public final FontTextView E;
    protected MaaCreateOrderViewModel F;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11755d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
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
    public final FontTextView q;
    public final Guideline r;
    public final ImageView s;
    public final AppCompatImageView t;
    public final SwitchMaterial u;
    public final TextInputLayout v;
    public final TextInputLayout w;
    public final TextInputLayout x;
    public final TextInputLayout y;
    public final TextInputLayout z;

    public abstract void a(MaaCreateOrderViewModel maaCreateOrderViewModel);

    protected kl(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, TextInputEditText textInputEditText5, TextInputEditText textInputEditText6, TextInputEditText textInputEditText7, TextInputEditText textInputEditText8, FontTextView fontTextView, Guideline guideline, ImageView imageView, AppCompatImageView appCompatImageView2, SwitchMaterial switchMaterial, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, TextInputLayout textInputLayout5, TextInputLayout textInputLayout6, TextInputLayout textInputLayout7, TextInputLayout textInputLayout8, ConstraintLayout constraintLayout5, FontTextView fontTextView2) {
        super(obj, view, i);
        this.f11754c = appCompatImageView;
        this.f11755d = fontButton;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = constraintLayout3;
        this.h = constraintLayout4;
        this.i = textInputEditText;
        this.j = textInputEditText2;
        this.k = textInputEditText3;
        this.l = textInputEditText4;
        this.m = textInputEditText5;
        this.n = textInputEditText6;
        this.o = textInputEditText7;
        this.p = textInputEditText8;
        this.q = fontTextView;
        this.r = guideline;
        this.s = imageView;
        this.t = appCompatImageView2;
        this.u = switchMaterial;
        this.v = textInputLayout;
        this.w = textInputLayout2;
        this.x = textInputLayout3;
        this.y = textInputLayout4;
        this.z = textInputLayout5;
        this.A = textInputLayout6;
        this.B = textInputLayout7;
        this.C = textInputLayout8;
        this.D = constraintLayout5;
        this.E = fontTextView2;
    }

    public static kl a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static kl a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (kl) ViewDataBinding.a(layoutInflater, b.g.cB, viewGroup, z, obj);
    }
}
