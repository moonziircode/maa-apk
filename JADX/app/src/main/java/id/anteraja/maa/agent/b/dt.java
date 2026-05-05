package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dt extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11359d;
    public final AppCompatImageView e;
    public final RecyclerView f;
    public final SwipeRefreshLayout g;
    public final ConstraintLayout h;
    public final FontTextView i;
    public final FontTextView j;

    protected dt(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView2, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, ConstraintLayout constraintLayout2, FontTextView fontTextView, FontTextView fontTextView2) {
        super(obj, view, i);
        this.f11358c = appCompatImageView;
        this.f11359d = constraintLayout;
        this.e = appCompatImageView2;
        this.f = recyclerView;
        this.g = swipeRefreshLayout;
        this.h = constraintLayout2;
        this.i = fontTextView;
        this.j = fontTextView2;
    }
}
