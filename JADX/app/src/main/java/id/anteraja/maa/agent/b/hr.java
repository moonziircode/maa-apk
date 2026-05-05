package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.SearchView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaAddressBookViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hr extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SearchView f11555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ProgressBar f11556d;
    public final RecyclerView e;
    public final SwipeRefreshLayout f;
    public final FontTextView g;
    protected MaaAddressBookViewModel h;

    public abstract void a(MaaAddressBookViewModel maaAddressBookViewModel);

    protected hr(Object obj, View view, int i, SearchView searchView, ProgressBar progressBar, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11555c = searchView;
        this.f11556d = progressBar;
        this.e = recyclerView;
        this.f = swipeRefreshLayout;
        this.g = fontTextView;
    }

    public static hr a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static hr a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (hr) ViewDataBinding.a(layoutInflater, b.g.bJ, viewGroup, z, obj);
    }
}
