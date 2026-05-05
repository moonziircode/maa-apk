package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.viewmodel.MaaPrinterScanViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cr extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11312d;
    public final FontButton e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final TextInputEditText h;
    public final PreviewView i;
    public final TextInputLayout j;
    public final ConstraintLayout k;
    public final FontTextView l;
    public final FontTextView m;
    public final View n;
    protected MaaPrinterScanViewModel o;

    public abstract void a(MaaPrinterScanViewModel maaPrinterScanViewModel);

    protected cr(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, FontButton fontButton2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextInputEditText textInputEditText, PreviewView previewView, TextInputLayout textInputLayout, ConstraintLayout constraintLayout3, FontTextView fontTextView, FontTextView fontTextView2, View view2) {
        super(obj, view, i);
        this.f11311c = appCompatImageView;
        this.f11312d = fontButton;
        this.e = fontButton2;
        this.f = constraintLayout;
        this.g = constraintLayout2;
        this.h = textInputEditText;
        this.i = previewView;
        this.j = textInputLayout;
        this.k = constraintLayout3;
        this.l = fontTextView;
        this.m = fontTextView2;
        this.n = view2;
    }
}
