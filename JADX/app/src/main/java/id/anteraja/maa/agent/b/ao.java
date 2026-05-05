package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ao extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11246d;
    public final RecyclerView e;
    public final SwipeRefreshLayout f;
    public final ConstraintLayout g;

    protected ao(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, ConstraintLayout constraintLayout2) {
        super(obj, view, i);
        this.f11245c = appCompatImageView;
        this.f11246d = constraintLayout;
        this.e = recyclerView;
        this.f = swipeRefreshLayout;
        this.g = constraintLayout2;
    }
}
