package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ix extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f11659d;
    public final RecyclerView e;
    public final FontTextView f;
    public final FontTextView g;
    public final FontTextView h;

    protected ix(Object obj, View view, int i, ConstraintLayout constraintLayout, View view2, RecyclerView recyclerView, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3) {
        super(obj, view, i);
        this.f11658c = constraintLayout;
        this.f11659d = view2;
        this.e = recyclerView;
        this.f = fontTextView;
        this.g = fontTextView2;
        this.h = fontTextView3;
    }

    public static ix a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static ix a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ix) ViewDataBinding.a(layoutInflater, b.g.ca, viewGroup, z, obj);
    }
}
