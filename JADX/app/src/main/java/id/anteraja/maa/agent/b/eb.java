package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.viewmodel.MaaTutupTokoFormViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class eb extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11368d;
    public final LinearLayout e;
    public final CheckBox f;
    public final ConstraintLayout g;
    public final ConstraintLayout h;
    public final TextInputEditText i;
    public final Guideline j;
    public final Guideline k;
    public final Guideline l;
    public final TextInputLayout m;
    public final ConstraintLayout n;
    public final FontTextView o;
    protected MaaTutupTokoFormViewModel p;

    public abstract void a(MaaTutupTokoFormViewModel maaTutupTokoFormViewModel);

    protected eb(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, LinearLayout linearLayout, CheckBox checkBox, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextInputEditText textInputEditText, Guideline guideline, Guideline guideline2, Guideline guideline3, TextInputLayout textInputLayout, ConstraintLayout constraintLayout3, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11367c = appCompatImageView;
        this.f11368d = fontButton;
        this.e = linearLayout;
        this.f = checkBox;
        this.g = constraintLayout;
        this.h = constraintLayout2;
        this.i = textInputEditText;
        this.j = guideline;
        this.k = guideline2;
        this.l = guideline3;
        this.m = textInputLayout;
        this.n = constraintLayout3;
        this.o = fontTextView;
    }
}
