package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ey extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11398d;
    public final ConstraintLayout e;
    public final AppCompatImageView f;
    public final ProgressBar g;
    public final RecyclerView h;
    public final RecyclerView i;
    public final ConstraintLayout j;
    public final FontTextView k;
    public final FontTextView l;
    public final FontTextView m;
    public final FontTextView n;
    public final FontTextView o;
    public final FontTextView p;
    public final FontTextView q;

    protected ey(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView2, ProgressBar progressBar, RecyclerView recyclerView, RecyclerView recyclerView2, ConstraintLayout constraintLayout3, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7) {
        super(obj, view, i);
        this.f11397c = appCompatImageView;
        this.f11398d = constraintLayout;
        this.e = constraintLayout2;
        this.f = appCompatImageView2;
        this.g = progressBar;
        this.h = recyclerView;
        this.i = recyclerView2;
        this.j = constraintLayout3;
        this.k = fontTextView;
        this.l = fontTextView2;
        this.m = fontTextView3;
        this.n = fontTextView4;
        this.o = fontTextView5;
        this.p = fontTextView6;
        this.q = fontTextView7;
    }

    public static ey a(LayoutInflater layoutInflater) {
        return a(layoutInflater, androidx.databinding.e.a());
    }

    @Deprecated
    public static ey a(LayoutInflater layoutInflater, Object obj) {
        return (ey) ViewDataBinding.a(layoutInflater, b.g.aJ, (ViewGroup) null, false, obj);
    }
}
