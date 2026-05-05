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
public abstract class id extends ViewDataBinding {
    protected MaaCreateOrderViewModel A;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11595d;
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
    public final FontTextView o;
    public final Guideline p;
    public final ImageView q;
    public final SwitchMaterial r;
    public final TextInputLayout s;
    public final TextInputLayout t;
    public final TextInputLayout u;
    public final TextInputLayout v;
    public final TextInputLayout w;
    public final TextInputLayout x;
    public final ConstraintLayout y;
    public final FontTextView z;

    public abstract void a(MaaCreateOrderViewModel maaCreateOrderViewModel);

    protected id(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, TextInputEditText textInputEditText5, TextInputEditText textInputEditText6, FontTextView fontTextView, Guideline guideline, ImageView imageView, SwitchMaterial switchMaterial, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, TextInputLayout textInputLayout5, TextInputLayout textInputLayout6, ConstraintLayout constraintLayout5, FontTextView fontTextView2) {
        super(obj, view, i);
        this.f11594c = appCompatImageView;
        this.f11595d = fontButton;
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
        this.o = fontTextView;
        this.p = guideline;
        this.q = imageView;
        this.r = switchMaterial;
        this.s = textInputLayout;
        this.t = textInputLayout2;
        this.u = textInputLayout3;
        this.v = textInputLayout4;
        this.w = textInputLayout5;
        this.x = textInputLayout6;
        this.y = constraintLayout5;
        this.z = fontTextView2;
    }

    public static id a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static id a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (id) ViewDataBinding.a(layoutInflater, b.g.bP, viewGroup, z, obj);
    }
}
