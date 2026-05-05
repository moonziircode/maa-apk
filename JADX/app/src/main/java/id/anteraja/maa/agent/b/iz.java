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
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class iz extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11661d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final View g;
    public final View h;
    public final RecyclerView i;
    public final FontTextView j;
    public final ConstraintLayout k;
    public final FontTextView l;
    public final FontTextView m;
    protected MaaCreateOrderViewModel n;

    public abstract void a(MaaCreateOrderViewModel maaCreateOrderViewModel);

    protected iz(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, View view2, View view3, RecyclerView recyclerView, FontTextView fontTextView, ConstraintLayout constraintLayout4, FontTextView fontTextView2, FontTextView fontTextView3) {
        super(obj, view, i);
        this.f11660c = appCompatImageView;
        this.f11661d = constraintLayout;
        this.e = constraintLayout2;
        this.f = constraintLayout3;
        this.g = view2;
        this.h = view3;
        this.i = recyclerView;
        this.j = fontTextView;
        this.k = constraintLayout4;
        this.l = fontTextView2;
        this.m = fontTextView3;
    }

    public static iz a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static iz a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (iz) ViewDataBinding.a(layoutInflater, b.g.cb, viewGroup, z, obj);
    }
}
