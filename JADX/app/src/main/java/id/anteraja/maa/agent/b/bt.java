package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.viewmodel.MaaLoginViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bt extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f11284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11285d;
    public final TextInputEditText e;
    public final TextInputEditText f;
    public final FontTextView g;
    public final Guideline h;
    public final AppCompatImageView i;
    public final FontTextView j;
    public final FontTextView k;
    public final ConstraintLayout l;
    public final ConstraintLayout m;
    public final TextInputLayout n;
    public final TextInputLayout o;
    protected MaaLoginViewModel p;

    public abstract void a(MaaLoginViewModel maaLoginViewModel);

    protected bt(Object obj, View view, int i, FontTextView fontTextView, FontTextView fontTextView2, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, FontTextView fontTextView3, Guideline guideline, AppCompatImageView appCompatImageView, FontTextView fontTextView4, FontTextView fontTextView5, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        super(obj, view, i);
        this.f11284c = fontTextView;
        this.f11285d = fontTextView2;
        this.e = textInputEditText;
        this.f = textInputEditText2;
        this.g = fontTextView3;
        this.h = guideline;
        this.i = appCompatImageView;
        this.j = fontTextView4;
        this.k = fontTextView5;
        this.l = constraintLayout;
        this.m = constraintLayout2;
        this.n = textInputLayout;
        this.o = textInputLayout2;
    }
}
