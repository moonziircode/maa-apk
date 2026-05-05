package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hz extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11583d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final AppCompatImageView h;
    public final View i;
    public final RecyclerView j;
    public final ConstraintLayout k;
    public final FontTextView l;
    public final FontTextView m;
    public final FontTextView n;
    public final FontTextView o;
    public final View p;
    protected MaaCreateOrderViewModel q;

    public abstract void a(MaaCreateOrderViewModel maaCreateOrderViewModel);

    protected hz(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, AppCompatImageView appCompatImageView2, View view2, RecyclerView recyclerView, ConstraintLayout constraintLayout4, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, View view3) {
        super(obj, view, i);
        this.f11582c = appCompatImageView;
        this.f11583d = fontButton;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = constraintLayout3;
        this.h = appCompatImageView2;
        this.i = view2;
        this.j = recyclerView;
        this.k = constraintLayout4;
        this.l = fontTextView;
        this.m = fontTextView2;
        this.n = fontTextView3;
        this.o = fontTextView4;
        this.p = view3;
    }

    public static hz a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static hz a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (hz) ViewDataBinding.a(layoutInflater, b.g.bN, viewGroup, z, obj);
    }
}
