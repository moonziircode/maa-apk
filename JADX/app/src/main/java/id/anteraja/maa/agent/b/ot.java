package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ot extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f11981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11982d;
    public final ConstraintLayout e;
    public final FontTextView f;
    public final FontTextView g;
    public final FontTextView h;

    protected ot(Object obj, View view, int i, FontTextView fontTextView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4) {
        super(obj, view, i);
        this.f11981c = fontTextView;
        this.f11982d = constraintLayout;
        this.e = constraintLayout2;
        this.f = fontTextView2;
        this.g = fontTextView3;
        this.h = fontTextView4;
    }

    public static ot a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static ot a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ot) ViewDataBinding.a(layoutInflater, b.g.ea, viewGroup, z, obj);
    }
}
