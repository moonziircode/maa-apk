package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.viewmodel.MaaAddressBookViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cb extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11296d;
    public final AppCompatImageView e;
    public final ConstraintLayout f;
    public final SearchView g;
    public final FontTextView h;
    public final ProgressBar i;
    public final RecyclerView j;
    public final SwipeRefreshLayout k;
    public final ConstraintLayout l;
    public final FontTextView m;
    protected MaaAddressBookViewModel n;

    public abstract void a(MaaAddressBookViewModel maaAddressBookViewModel);

    protected cb(Object obj, View view, int i, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, ConstraintLayout constraintLayout, SearchView searchView, FontTextView fontTextView, ProgressBar progressBar, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, ConstraintLayout constraintLayout2, FontTextView fontTextView2) {
        super(obj, view, i);
        this.f11295c = appCompatImageView;
        this.f11296d = appCompatImageView2;
        this.e = appCompatImageView3;
        this.f = constraintLayout;
        this.g = searchView;
        this.h = fontTextView;
        this.i = progressBar;
        this.j = recyclerView;
        this.k = swipeRefreshLayout;
        this.l = constraintLayout2;
        this.m = fontTextView2;
    }
}
