package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaWheelView;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mg extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11910d;
    public final ConstraintLayout e;
    public final FontButton f;
    public final MaaWheelView g;
    public final MaaWheelView h;
    public final FontTextView i;
    public final FontTextView j;
    public final FontTextView k;
    public final LinearLayout l;
    public final LinearLayout m;

    protected mg(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FontButton fontButton, MaaWheelView maaWheelView, MaaWheelView maaWheelView2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, LinearLayout linearLayout, LinearLayout linearLayout2) {
        super(obj, view, i);
        this.f11909c = constraintLayout;
        this.f11910d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = fontButton;
        this.g = maaWheelView;
        this.h = maaWheelView2;
        this.i = fontTextView;
        this.j = fontTextView2;
        this.k = fontTextView3;
        this.l = linearLayout;
        this.m = linearLayout2;
    }

    public static mg a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static mg a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (mg) ViewDataBinding.a(layoutInflater, b.g.dp, viewGroup, z, obj);
    }
}
