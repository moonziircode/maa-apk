package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class nw extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Guideline f11954d;
    public final FontTextView e;
    public final FontTextView f;

    protected nw(Object obj, View view, int i, ConstraintLayout constraintLayout, Guideline guideline, FontTextView fontTextView, FontTextView fontTextView2) {
        super(obj, view, i);
        this.f11953c = constraintLayout;
        this.f11954d = guideline;
        this.e = fontTextView;
        this.f = fontTextView2;
    }

    public static nw a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static nw a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (nw) ViewDataBinding.a(layoutInflater, b.g.dK, viewGroup, z, obj);
    }
}
