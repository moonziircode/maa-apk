package id.anteraja.maa.agent.b;

import android.view.View;
import android.webkit.WebView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.viewmodel.MaaPaymentRevampViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jj extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11676d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;
    public final AppCompatImageView k;
    public final ConstraintLayout l;
    public final FontTextView m;
    public final WebView n;
    protected MaaPaymentRevampViewModel o;

    protected jj(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout4, FontTextView fontTextView4, WebView webView) {
        super(obj, view, i);
        this.f11675c = appCompatImageView;
        this.f11676d = fontButton;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = constraintLayout3;
        this.h = fontTextView;
        this.i = fontTextView2;
        this.j = fontTextView3;
        this.k = appCompatImageView2;
        this.l = constraintLayout4;
        this.m = fontTextView4;
        this.n = webView;
    }
}
