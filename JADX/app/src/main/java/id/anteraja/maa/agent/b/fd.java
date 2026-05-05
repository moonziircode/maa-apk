package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.viewmodel.MaaDropoffScanCariViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fd extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11407d;
    public final ConstraintLayout e;
    public final TextInputEditText f;
    public final Guideline g;
    public final Guideline h;
    public final PreviewView i;
    public final TextInputLayout j;
    public final FontTextView k;
    protected MaaDropoffScanCariViewModel l;

    public abstract void a(MaaDropoffScanCariViewModel maaDropoffScanCariViewModel);

    protected fd(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, TextInputEditText textInputEditText, Guideline guideline, Guideline guideline2, PreviewView previewView, TextInputLayout textInputLayout, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11406c = appCompatImageView;
        this.f11407d = fontButton;
        this.e = constraintLayout;
        this.f = textInputEditText;
        this.g = guideline;
        this.h = guideline2;
        this.i = previewView;
        this.j = textInputLayout;
        this.k = fontTextView;
    }
}
