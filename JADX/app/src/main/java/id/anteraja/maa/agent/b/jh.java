package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.viewmodel.MaaPaymentRevampViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jh extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11673d;
    public final FontTextView e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final ConstraintLayout h;
    public final CardView i;
    public final CardView j;
    public final CardView k;
    public final FontTextView l;
    public final FontTextView m;
    public final FontTextView n;
    public final FontTextView o;
    public final ConstraintLayout p;
    public final FontTextView q;
    public final FontTextView r;
    public final FontTextView s;
    protected MaaPaymentRevampViewModel t;

    protected jh(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, FontTextView fontTextView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, CardView cardView, CardView cardView2, CardView cardView3, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, ConstraintLayout constraintLayout4, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8) {
        super(obj, view, i);
        this.f11672c = appCompatImageView;
        this.f11673d = fontButton;
        this.e = fontTextView;
        this.f = constraintLayout;
        this.g = constraintLayout2;
        this.h = constraintLayout3;
        this.i = cardView;
        this.j = cardView2;
        this.k = cardView3;
        this.l = fontTextView2;
        this.m = fontTextView3;
        this.n = fontTextView4;
        this.o = fontTextView5;
        this.p = constraintLayout4;
        this.q = fontTextView6;
        this.r = fontTextView7;
        this.s = fontTextView8;
    }
}
