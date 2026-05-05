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
import id.anteraja.maa.agent.viewmodel.MaaEditOrderViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class it extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11648d;
    public final FontButton e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final ConstraintLayout h;
    public final TextInputEditText i;
    public final TextInputEditText j;
    public final TextInputEditText k;
    public final TextInputEditText l;
    public final TextInputEditText m;
    public final FontTextView n;
    public final Guideline o;
    public final ImageView p;
    public final SwitchMaterial q;
    public final TextInputLayout r;
    public final TextInputLayout s;
    public final TextInputLayout t;
    public final TextInputLayout u;
    public final TextInputLayout v;
    public final ConstraintLayout w;
    public final FontTextView x;
    protected MaaEditOrderViewModel y;

    public abstract void a(MaaEditOrderViewModel maaEditOrderViewModel);

    protected it(Object obj, View view, int i, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, TextInputEditText textInputEditText5, FontTextView fontTextView, Guideline guideline, ImageView imageView, SwitchMaterial switchMaterial, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, TextInputLayout textInputLayout5, ConstraintLayout constraintLayout4, FontTextView fontTextView2) {
        super(obj, view, i);
        this.f11647c = appCompatImageView;
        this.f11648d = appCompatImageView2;
        this.e = fontButton;
        this.f = constraintLayout;
        this.g = constraintLayout2;
        this.h = constraintLayout3;
        this.i = textInputEditText;
        this.j = textInputEditText2;
        this.k = textInputEditText3;
        this.l = textInputEditText4;
        this.m = textInputEditText5;
        this.n = fontTextView;
        this.o = guideline;
        this.p = imageView;
        this.q = switchMaterial;
        this.r = textInputLayout;
        this.s = textInputLayout2;
        this.t = textInputLayout3;
        this.u = textInputLayout4;
        this.v = textInputLayout5;
        this.w = constraintLayout4;
        this.x = fontTextView2;
    }

    public static it a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static it a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (it) ViewDataBinding.a(layoutInflater, b.g.bY, viewGroup, z, obj);
    }
}
