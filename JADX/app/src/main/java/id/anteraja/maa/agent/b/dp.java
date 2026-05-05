package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.viewmodel.MaaSetorCashViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dp extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f11346d;
    public final FontButton e;
    public final FontButton f;
    public final ImageView g;
    public final ConstraintLayout h;
    public final ConstraintLayout i;
    public final ConstraintLayout j;
    public final TextInputEditText k;
    public final TextInputEditText l;
    public final TextInputEditText m;
    public final TextInputEditText n;
    public final FontTextView o;
    public final FontTextView p;
    public final FontTextView q;
    public final Guideline r;
    public final TextInputLayout s;
    public final TextInputLayout t;
    public final TextInputLayout u;
    public final TextInputLayout v;
    public final ConstraintLayout w;
    protected MaaSetorCashViewModel x;

    public abstract void a(MaaSetorCashViewModel maaSetorCashViewModel);

    protected dp(Object obj, View view, int i, AppCompatImageView appCompatImageView, ImageView imageView, FontButton fontButton, FontButton fontButton2, ImageView imageView2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, Guideline guideline, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, ConstraintLayout constraintLayout4) {
        super(obj, view, i);
        this.f11345c = appCompatImageView;
        this.f11346d = imageView;
        this.e = fontButton;
        this.f = fontButton2;
        this.g = imageView2;
        this.h = constraintLayout;
        this.i = constraintLayout2;
        this.j = constraintLayout3;
        this.k = textInputEditText;
        this.l = textInputEditText2;
        this.m = textInputEditText3;
        this.n = textInputEditText4;
        this.o = fontTextView;
        this.p = fontTextView2;
        this.q = fontTextView3;
        this.r = guideline;
        this.s = textInputLayout;
        this.t = textInputLayout2;
        this.u = textInputLayout3;
        this.v = textInputLayout4;
        this.w = constraintLayout4;
    }
}
