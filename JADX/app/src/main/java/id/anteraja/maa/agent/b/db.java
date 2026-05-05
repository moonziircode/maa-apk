package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.viewmodel.MaaRequestOtpViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class db extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f11324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Button f11325d;
    public final TextInputEditText e;
    public final FontTextView f;
    public final Guideline g;
    public final AppCompatImageView h;
    public final FontTextView i;
    public final ConstraintLayout j;
    public final ConstraintLayout k;
    public final TextInputLayout l;
    protected MaaRequestOtpViewModel m;

    public abstract void a(MaaRequestOtpViewModel maaRequestOtpViewModel);

    protected db(Object obj, View view, int i, FontTextView fontTextView, Button button, TextInputEditText textInputEditText, FontTextView fontTextView2, Guideline guideline, AppCompatImageView appCompatImageView, FontTextView fontTextView3, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextInputLayout textInputLayout) {
        super(obj, view, i);
        this.f11324c = fontTextView;
        this.f11325d = button;
        this.e = textInputEditText;
        this.f = fontTextView2;
        this.g = guideline;
        this.h = appCompatImageView;
        this.i = fontTextView3;
        this.j = constraintLayout;
        this.k = constraintLayout2;
        this.l = textInputLayout;
    }
}
