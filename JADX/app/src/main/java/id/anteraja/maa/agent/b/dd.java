package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.viewmodel.MaaResetPasswordViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dd extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Button f11327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextInputEditText f11328d;
    public final TextInputEditText e;
    public final FontTextView f;
    public final FontTextView g;
    public final Guideline h;
    public final AppCompatImageView i;
    public final FontTextView j;
    public final FontTextView k;
    public final ConstraintLayout l;
    public final ConstraintLayout m;
    public final TextInputLayout n;
    public final TextInputLayout o;
    protected MaaResetPasswordViewModel p;

    public abstract void a(MaaResetPasswordViewModel maaResetPasswordViewModel);

    protected dd(Object obj, View view, int i, Button button, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, FontTextView fontTextView, FontTextView fontTextView2, Guideline guideline, AppCompatImageView appCompatImageView, FontTextView fontTextView3, FontTextView fontTextView4, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        super(obj, view, i);
        this.f11327c = button;
        this.f11328d = textInputEditText;
        this.e = textInputEditText2;
        this.f = fontTextView;
        this.g = fontTextView2;
        this.h = guideline;
        this.i = appCompatImageView;
        this.j = fontTextView3;
        this.k = fontTextView4;
        this.l = constraintLayout;
        this.m = constraintLayout2;
        this.n = textInputLayout;
        this.o = textInputLayout2;
    }
}
