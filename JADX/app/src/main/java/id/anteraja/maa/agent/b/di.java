package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.viewmodel.MaaSakuajaCashflowViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class di extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11336d;
    public final AppCompatImageView e;
    public final AppCompatImageView f;
    public final FontButton g;
    public final ConstraintLayout h;
    public final ConstraintLayout i;
    public final FontTextView j;
    public final FontTextView k;
    public final FontTextView l;
    public final FontTextView m;
    public final ProgressBar n;
    public final RecyclerView o;
    public final SwipeRefreshLayout p;
    public final ConstraintLayout q;
    public final FontTextView r;
    public final View s;
    public final View t;
    protected MaaSakuajaCashflowViewModel u;

    public abstract void a(MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel);

    protected di(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, FontButton fontButton2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, ProgressBar progressBar, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, ConstraintLayout constraintLayout3, FontTextView fontTextView5, View view2, View view3) {
        super(obj, view, i);
        this.f11335c = appCompatImageView;
        this.f11336d = fontButton;
        this.e = appCompatImageView2;
        this.f = appCompatImageView3;
        this.g = fontButton2;
        this.h = constraintLayout;
        this.i = constraintLayout2;
        this.j = fontTextView;
        this.k = fontTextView2;
        this.l = fontTextView3;
        this.m = fontTextView4;
        this.n = progressBar;
        this.o = recyclerView;
        this.p = swipeRefreshLayout;
        this.q = constraintLayout3;
        this.r = fontTextView5;
        this.s = view2;
        this.t = view3;
    }
}
