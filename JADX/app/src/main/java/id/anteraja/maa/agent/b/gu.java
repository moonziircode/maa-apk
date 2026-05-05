package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.ScanClaimBulkyViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gu extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11507d;
    public final FontButton e;
    public final ConstraintLayout f;
    public final TextInputEditText g;
    public final FontTextView h;
    public final Guideline i;
    public final Guideline j;
    public final Guideline k;
    public final FontTextView l;
    public final PreviewView m;
    public final TextInputLayout n;
    public final FontTextView o;
    public final FontTextView p;
    protected ScanClaimBulkyViewModel q;

    public abstract void a(ScanClaimBulkyViewModel scanClaimBulkyViewModel);

    protected gu(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, FontButton fontButton2, ConstraintLayout constraintLayout, TextInputEditText textInputEditText, FontTextView fontTextView, Guideline guideline, Guideline guideline2, Guideline guideline3, FontTextView fontTextView2, PreviewView previewView, TextInputLayout textInputLayout, FontTextView fontTextView3, FontTextView fontTextView4) {
        super(obj, view, i);
        this.f11506c = appCompatImageView;
        this.f11507d = fontButton;
        this.e = fontButton2;
        this.f = constraintLayout;
        this.g = textInputEditText;
        this.h = fontTextView;
        this.i = guideline;
        this.j = guideline2;
        this.k = guideline3;
        this.l = fontTextView2;
        this.m = previewView;
        this.n = textInputLayout;
        this.o = fontTextView3;
        this.p = fontTextView4;
    }

    public static gu a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static gu a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (gu) ViewDataBinding.a(layoutInflater, b.g.bt, viewGroup, z, obj);
    }
}
