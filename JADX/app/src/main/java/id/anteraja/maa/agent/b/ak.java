package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.viewmodel.MaaCommisionViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ak extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11242d;
    public final AppCompatImageView e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final ConstraintLayout h;
    public final Guideline i;
    public final Guideline j;
    public final FontTextView k;
    public final FontTextView l;
    public final FontTextView m;
    public final ProgressBar n;
    public final RecyclerView o;
    public final SwipeRefreshLayout p;
    public final ConstraintLayout q;
    public final FontTextView r;
    public final FontTextView s;
    public final View t;
    protected MaaCommisionViewModel u;

    public abstract void a(MaaCommisionViewModel maaCommisionViewModel);

    protected ak(Object obj, View view, int i, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, Guideline guideline, Guideline guideline2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, ProgressBar progressBar, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, ConstraintLayout constraintLayout4, FontTextView fontTextView4, FontTextView fontTextView5, View view2) {
        super(obj, view, i);
        this.f11241c = appCompatImageView;
        this.f11242d = appCompatImageView2;
        this.e = appCompatImageView3;
        this.f = constraintLayout;
        this.g = constraintLayout2;
        this.h = constraintLayout3;
        this.i = guideline;
        this.j = guideline2;
        this.k = fontTextView;
        this.l = fontTextView2;
        this.m = fontTextView3;
        this.n = progressBar;
        this.o = recyclerView;
        this.p = swipeRefreshLayout;
        this.q = constraintLayout4;
        this.r = fontTextView4;
        this.s = fontTextView5;
        this.t = view2;
    }
}
