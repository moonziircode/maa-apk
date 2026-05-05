package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.viewmodel.MaaPaymentRevampViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jf extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11671d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final FontTextView h;
    public final RecyclerView i;
    public final SwipeRefreshLayout j;
    public final ConstraintLayout k;
    public final FontTextView l;
    public final FontTextView m;
    protected MaaPaymentRevampViewModel n;

    protected jf(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FontTextView fontTextView, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, ConstraintLayout constraintLayout4, FontTextView fontTextView2, FontTextView fontTextView3) {
        super(obj, view, i);
        this.f11670c = appCompatImageView;
        this.f11671d = fontButton;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = constraintLayout3;
        this.h = fontTextView;
        this.i = recyclerView;
        this.j = swipeRefreshLayout;
        this.k = constraintLayout4;
        this.l = fontTextView2;
        this.m = fontTextView3;
    }
}
