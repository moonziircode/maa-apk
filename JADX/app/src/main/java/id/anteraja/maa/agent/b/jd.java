package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.viewmodel.MaaPaymentRevampViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jd extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11669d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final CardView h;
    public final FontTextView i;
    public final RecyclerView j;
    public final SwipeRefreshLayout k;
    public final ConstraintLayout l;
    public final FontTextView m;
    public final FontTextView n;
    public final FontTextView o;
    protected MaaPaymentRevampViewModel p;

    protected jd(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, CardView cardView, FontTextView fontTextView, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, ConstraintLayout constraintLayout4, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4) {
        super(obj, view, i);
        this.f11668c = appCompatImageView;
        this.f11669d = fontButton;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = constraintLayout3;
        this.h = cardView;
        this.i = fontTextView;
        this.j = recyclerView;
        this.k = swipeRefreshLayout;
        this.l = constraintLayout4;
        this.m = fontTextView2;
        this.n = fontTextView3;
        this.o = fontTextView4;
    }
}
