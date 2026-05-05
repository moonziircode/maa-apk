package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ns extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11950d;

    protected ns(Object obj, View view, int i, ConstraintLayout constraintLayout, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11949c = constraintLayout;
        this.f11950d = fontTextView;
    }

    public static ns a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static ns a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ns) ViewDataBinding.a(layoutInflater, b.g.dI, viewGroup, z, obj);
    }
}
