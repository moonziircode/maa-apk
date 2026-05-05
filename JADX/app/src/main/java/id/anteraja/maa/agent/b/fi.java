package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fi extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11413d;
    public final Guideline e;
    public final Guideline f;
    public final PreviewView g;

    protected fi(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontTextView fontTextView, Guideline guideline, Guideline guideline2, PreviewView previewView) {
        super(obj, view, i);
        this.f11412c = appCompatImageView;
        this.f11413d = fontTextView;
        this.e = guideline;
        this.f = guideline2;
        this.g = previewView;
    }
}
