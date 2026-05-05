package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class nq extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontButton f11947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11948d;
    public final ConstraintLayout e;
    public final Guideline f;
    public final LinearLayout g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;
    public final FontTextView k;
    public final FontTextView l;

    protected nq(Object obj, View view, int i, FontButton fontButton, FontButton fontButton2, ConstraintLayout constraintLayout, Guideline guideline, LinearLayout linearLayout, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5) {
        super(obj, view, i);
        this.f11947c = fontButton;
        this.f11948d = fontButton2;
        this.e = constraintLayout;
        this.f = guideline;
        this.g = linearLayout;
        this.h = fontTextView;
        this.i = fontTextView2;
        this.j = fontTextView3;
        this.k = fontTextView4;
        this.l = fontTextView5;
    }

    public static nq a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static nq a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (nq) ViewDataBinding.a(layoutInflater, b.g.dH, viewGroup, z, obj);
    }
}
