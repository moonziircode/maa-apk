package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.viewmodel.MaaChangePasswordViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bi extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Button f11266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextInputEditText f11267d;
    public final TextInputEditText e;
    public final TextInputEditText f;
    public final TextInputEditText g;
    public final FontTextView h;
    public final FontTextView i;
    public final Guideline j;
    public final AppCompatImageView k;
    public final FontTextView l;
    public final ConstraintLayout m;
    public final ConstraintLayout n;
    public final TextInputLayout o;
    public final TextInputLayout p;
    public final TextInputLayout q;
    public final TextInputLayout r;
    public final FontTextView s;
    public final FontTextView t;
    public final FontTextView u;
    protected MaaChangePasswordViewModel v;

    public abstract void a(MaaChangePasswordViewModel maaChangePasswordViewModel);

    protected bi(Object obj, View view, int i, Button button, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, FontTextView fontTextView, FontTextView fontTextView2, Guideline guideline, AppCompatImageView appCompatImageView, FontTextView fontTextView3, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6) {
        super(obj, view, i);
        this.f11266c = button;
        this.f11267d = textInputEditText;
        this.e = textInputEditText2;
        this.f = textInputEditText3;
        this.g = textInputEditText4;
        this.h = fontTextView;
        this.i = fontTextView2;
        this.j = guideline;
        this.k = appCompatImageView;
        this.l = fontTextView3;
        this.m = constraintLayout;
        this.n = constraintLayout2;
        this.o = textInputLayout;
        this.p = textInputLayout2;
        this.q = textInputLayout3;
        this.r = textInputLayout4;
        this.s = fontTextView4;
        this.t = fontTextView5;
        this.u = fontTextView6;
    }
}
