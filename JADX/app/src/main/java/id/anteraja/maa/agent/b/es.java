package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontEditText;

/* JADX INFO: loaded from: classes2.dex */
public abstract class es extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontEditText f11391d;
    public final AppCompatImageView e;
    public final FontEditText f;
    public final ImageView g;
    public final PreviewView h;

    protected es(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontEditText fontEditText, AppCompatImageView appCompatImageView2, FontEditText fontEditText2, ImageView imageView, PreviewView previewView) {
        super(obj, view, i);
        this.f11390c = appCompatImageView;
        this.f11391d = fontEditText;
        this.e = appCompatImageView2;
        this.f = fontEditText2;
        this.g = imageView;
        this.h = previewView;
    }

    public static es a(LayoutInflater layoutInflater) {
        return a(layoutInflater, androidx.databinding.e.a());
    }

    @Deprecated
    public static es a(LayoutInflater layoutInflater, Object obj) {
        return (es) ViewDataBinding.a(layoutInflater, b.g.aG, (ViewGroup) null, false, obj);
    }
}
