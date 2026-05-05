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
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;

/* JADX INFO: loaded from: classes2.dex */
public abstract class la extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11818d;
    public final ConstraintLayout e;
    public final TextInputEditText f;
    public final TextInputEditText g;
    public final Guideline h;
    public final Guideline i;
    public final PreviewView j;
    public final TextInputLayout k;
    public final TextInputLayout l;
    protected MaaCreateOrderViewModel m;

    public abstract void a(MaaCreateOrderViewModel maaCreateOrderViewModel);

    protected la(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, Guideline guideline, Guideline guideline2, PreviewView previewView, TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        super(obj, view, i);
        this.f11817c = appCompatImageView;
        this.f11818d = fontButton;
        this.e = constraintLayout;
        this.f = textInputEditText;
        this.g = textInputEditText2;
        this.h = guideline;
        this.i = guideline2;
        this.j = previewView;
        this.k = textInputLayout;
        this.l = textInputLayout2;
    }

    public static la a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static la a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (la) ViewDataBinding.a(layoutInflater, b.g.cL, viewGroup, z, obj);
    }
}
