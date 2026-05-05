package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class be extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11263d;
    public final Guideline e;
    public final FontTextView f;
    public final PreviewView g;

    protected be(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, Guideline guideline, FontTextView fontTextView, PreviewView previewView) {
        super(obj, view, i);
        this.f11262c = appCompatImageView;
        this.f11263d = fontButton;
        this.e = guideline;
        this.f = fontTextView;
        this.g = previewView;
    }
}
