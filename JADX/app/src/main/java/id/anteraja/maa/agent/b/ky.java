package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ky extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11814d;
    public final Guideline e;
    public final PreviewView f;
    public final View g;
    public final FontTextView h;

    protected ky(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontTextView fontTextView, Guideline guideline, PreviewView previewView, View view2, FontTextView fontTextView2) {
        super(obj, view, i);
        this.f11813c = appCompatImageView;
        this.f11814d = fontTextView;
        this.e = guideline;
        this.f = previewView;
        this.g = view2;
        this.h = fontTextView2;
    }

    public static ky a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static ky a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ky) ViewDataBinding.a(layoutInflater, b.g.cK, viewGroup, z, obj);
    }
}
