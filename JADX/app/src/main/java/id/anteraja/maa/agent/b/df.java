package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.viewmodel.MaaDropoffScanViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class df extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11332d;
    public final FontButton e;
    public final ConstraintLayout f;
    public final TextInputEditText g;
    public final FontTextView h;
    public final Guideline i;
    public final Guideline j;
    public final PreviewView k;
    public final TextInputLayout l;
    public final FontTextView m;
    protected MaaDropoffScanViewModel n;

    public abstract void a(MaaDropoffScanViewModel maaDropoffScanViewModel);

    protected df(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, FontButton fontButton2, ConstraintLayout constraintLayout, TextInputEditText textInputEditText, FontTextView fontTextView, Guideline guideline, Guideline guideline2, PreviewView previewView, TextInputLayout textInputLayout, FontTextView fontTextView2) {
        super(obj, view, i);
        this.f11331c = appCompatImageView;
        this.f11332d = fontButton;
        this.e = fontButton2;
        this.f = constraintLayout;
        this.g = textInputEditText;
        this.h = fontTextView;
        this.i = guideline;
        this.j = guideline2;
        this.k = previewView;
        this.l = textInputLayout;
        this.m = fontTextView2;
    }
}
