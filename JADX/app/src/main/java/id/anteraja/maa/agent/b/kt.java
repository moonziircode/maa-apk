package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.SearchView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class kt extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SearchView f11799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ProgressBar f11800d;
    public final RecyclerView e;
    public final SwipeRefreshLayout f;
    public final FontTextView g;

    protected kt(Object obj, View view, int i, SearchView searchView, ProgressBar progressBar, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11799c = searchView;
        this.f11800d = progressBar;
        this.e = recyclerView;
        this.f = swipeRefreshLayout;
        this.g = fontTextView;
    }
}
