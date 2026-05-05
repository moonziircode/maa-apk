package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.common.utils.ui.FontButton;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cp extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11310d;
    public final FontButton e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final TextInputEditText h;
    public final TextInputLayout i;
    public final ConstraintLayout j;
    public final View k;

    protected cp(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, FontButton fontButton2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextInputEditText textInputEditText, TextInputLayout textInputLayout, ConstraintLayout constraintLayout3, View view2) {
        super(obj, view, i);
        this.f11309c = appCompatImageView;
        this.f11310d = fontButton;
        this.e = fontButton2;
        this.f = constraintLayout;
        this.g = constraintLayout2;
        this.h = textInputEditText;
        this.i = textInputLayout;
        this.j = constraintLayout3;
        this.k = view2;
    }
}
