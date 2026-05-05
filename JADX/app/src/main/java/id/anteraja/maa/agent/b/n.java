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
public abstract class n extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f11929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11930d;
    public final FontTextView e;
    public final TextInputEditText f;
    public final TextInputEditText g;
    public final FontTextView h;
    public final Guideline i;
    public final AppCompatImageView j;
    public final ConstraintLayout k;
    public final ConstraintLayout l;
    public final TextInputLayout m;
    public final TextInputLayout n;
    protected MaaLoginViewModel o;

    protected n(Object obj, View view, int i, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, FontTextView fontTextView4, Guideline guideline, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        super(obj, view, i);
        this.f11929c = fontTextView;
        this.f11930d = fontTextView2;
        this.e = fontTextView3;
        this.f = textInputEditText;
        this.g = textInputEditText2;
        this.h = fontTextView4;
        this.i = guideline;
        this.j = appCompatImageView;
        this.k = constraintLayout;
        this.l = constraintLayout2;
        this.m = textInputLayout;
        this.n = textInputLayout2;
    }
}
