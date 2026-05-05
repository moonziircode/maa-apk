package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaHistoryTracking;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class oo extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f11974d;
    public final FontTextView e;
    public final FontTextView f;
    public final View g;
    public final View h;
    public final View i;
    protected MaaHistoryTracking j;

    public abstract void a(MaaHistoryTracking maaHistoryTracking);

    protected oo(Object obj, View view, int i, ConstraintLayout constraintLayout, ImageView imageView, FontTextView fontTextView, FontTextView fontTextView2, View view2, View view3, View view4) {
        super(obj, view, i);
        this.f11973c = constraintLayout;
        this.f11974d = imageView;
        this.e = fontTextView;
        this.f = fontTextView2;
        this.g = view2;
        this.h = view3;
        this.i = view4;
    }

    public static oo a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static oo a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (oo) ViewDataBinding.a(layoutInflater, b.g.dU, viewGroup, z, obj);
    }
}
