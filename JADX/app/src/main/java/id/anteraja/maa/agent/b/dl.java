package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.viewmodel.MaaSerahViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dl extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11342d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final SearchView g;
    public final AppCompatImageView h;
    public final RecyclerView i;
    public final SwipeRefreshLayout j;
    public final ConstraintLayout k;
    public final FontTextView l;
    public final FontTextView m;
    protected MaaSerahViewModel n;

    public abstract void a(MaaSerahViewModel maaSerahViewModel);

    protected dl(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, SearchView searchView, AppCompatImageView appCompatImageView2, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, ConstraintLayout constraintLayout4, FontTextView fontTextView, FontTextView fontTextView2) {
        super(obj, view, i);
        this.f11341c = appCompatImageView;
        this.f11342d = constraintLayout;
        this.e = constraintLayout2;
        this.f = constraintLayout3;
        this.g = searchView;
        this.h = appCompatImageView2;
        this.i = recyclerView;
        this.j = swipeRefreshLayout;
        this.k = constraintLayout4;
        this.l = fontTextView;
        this.m = fontTextView2;
    }
}
