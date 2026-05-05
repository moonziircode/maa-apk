package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.github.gcacace.signaturepad.views.SignaturePad;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cn extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontEditText f11308d;
    public final MaterialAutoCompleteTextView e;
    public final ConstraintLayout f;
    public final TextInputEditText g;
    public final FontTextView h;
    public final Guideline i;
    public final Guideline j;
    public final SignaturePad k;
    public final TextInputLayout l;
    public final TextInputLayout m;
    public final ConstraintLayout n;

    protected cn(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontEditText fontEditText, MaterialAutoCompleteTextView materialAutoCompleteTextView, ConstraintLayout constraintLayout, TextInputEditText textInputEditText, FontTextView fontTextView, Guideline guideline, Guideline guideline2, SignaturePad signaturePad, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, ConstraintLayout constraintLayout2) {
        super(obj, view, i);
        this.f11307c = appCompatImageView;
        this.f11308d = fontEditText;
        this.e = materialAutoCompleteTextView;
        this.f = constraintLayout;
        this.g = textInputEditText;
        this.h = fontTextView;
        this.i = guideline;
        this.j = guideline2;
        this.k = signaturePad;
        this.l = textInputLayout;
        this.m = textInputLayout2;
        this.n = constraintLayout2;
    }
}
