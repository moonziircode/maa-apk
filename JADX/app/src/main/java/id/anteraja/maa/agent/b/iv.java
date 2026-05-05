package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaHistoryViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class iv extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ProgressBar f11656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f11657d;
    public final SwipeRefreshLayout e;
    public final FontTextView f;
    protected MaaHistoryViewModel g;

    public abstract void a(MaaHistoryViewModel maaHistoryViewModel);

    protected iv(Object obj, View view, int i, ProgressBar progressBar, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11656c = progressBar;
        this.f11657d = recyclerView;
        this.e = swipeRefreshLayout;
        this.f = fontTextView;
    }

    public static iv a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static iv a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (iv) ViewDataBinding.a(layoutInflater, b.g.bZ, viewGroup, z, obj);
    }
}
