package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.viewmodel.MaaTaskListViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bg extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11265d;
    public final ConstraintLayout e;
    public final SearchView f;
    public final FontTextView g;
    public final AppCompatImageView h;
    public final id.anteraja.maa.common.b.e i;
    public final RecyclerView j;
    public final SwipeRefreshLayout k;
    public final ConstraintLayout l;
    public final FontTextView m;
    protected MaaTaskListViewModel n;

    protected bg(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, SearchView searchView, FontTextView fontTextView, AppCompatImageView appCompatImageView2, id.anteraja.maa.common.b.e eVar, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, ConstraintLayout constraintLayout3, FontTextView fontTextView2) {
        super(obj, view, i);
        this.f11264c = appCompatImageView;
        this.f11265d = constraintLayout;
        this.e = constraintLayout2;
        this.f = searchView;
        this.g = fontTextView;
        this.h = appCompatImageView2;
        this.i = eVar;
        this.j = recyclerView;
        this.k = swipeRefreshLayout;
        this.l = constraintLayout3;
        this.m = fontTextView2;
    }
}
