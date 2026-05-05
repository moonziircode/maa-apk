package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.viewmodel.MaaMultiScanViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f12030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f12031d;
    public final ConstraintLayout e;
    public final TextInputEditText f;
    public final FontTextView g;
    public final Guideline h;
    public final Guideline i;
    public final PreviewView j;
    public final TextInputLayout k;
    public final FontTextView l;
    protected MaaMultiScanViewModel m;

    public abstract void a(MaaMultiScanViewModel maaMultiScanViewModel);

    protected z(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, TextInputEditText textInputEditText, FontTextView fontTextView, Guideline guideline, Guideline guideline2, PreviewView previewView, TextInputLayout textInputLayout, FontTextView fontTextView2) {
        super(obj, view, i);
        this.f12030c = appCompatImageView;
        this.f12031d = fontButton;
        this.e = constraintLayout;
        this.f = textInputEditText;
        this.g = fontTextView;
        this.h = guideline;
        this.i = guideline2;
        this.j = previewView;
        this.k = textInputLayout;
        this.l = fontTextView2;
    }
}
