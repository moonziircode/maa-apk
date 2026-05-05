package id.anteraja.maa.b;

import android.view.View;
import android.widget.GridView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.viewmodel.MaaHomeViewModel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f16430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f16431d;
    public final ConstraintLayout e;
    public final FontTextView f;
    public final Guideline g;
    public final GridView h;
    public final AppCompatImageView i;
    public final AppCompatImageView j;
    public final AppCompatImageView k;
    public final FontTextView l;
    public final FontTextView m;
    public final FontTextView n;
    public final FontTextView o;
    public final FontTextView p;
    public final CardView q;
    protected MaaHomeViewModel r;

    protected n(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FontTextView fontTextView, Guideline guideline, GridView gridView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, CardView cardView) {
        super(obj, view, i);
        this.f16430c = constraintLayout;
        this.f16431d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = fontTextView;
        this.g = guideline;
        this.h = gridView;
        this.i = appCompatImageView;
        this.j = appCompatImageView2;
        this.k = appCompatImageView3;
        this.l = fontTextView2;
        this.m = fontTextView3;
        this.n = fontTextView4;
        this.o = fontTextView5;
        this.p = fontTextView6;
        this.q = cardView;
    }
}
