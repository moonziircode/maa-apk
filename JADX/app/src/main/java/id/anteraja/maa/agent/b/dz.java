package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dz extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11365d;
    public final FontTextView e;
    public final Guideline f;
    public final Guideline g;
    public final PreviewView h;

    protected dz(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, FontTextView fontTextView, Guideline guideline, Guideline guideline2, PreviewView previewView) {
        super(obj, view, i);
        this.f11364c = appCompatImageView;
        this.f11365d = constraintLayout;
        this.e = fontTextView;
        this.f = guideline;
        this.g = guideline2;
        this.h = previewView;
    }
}
