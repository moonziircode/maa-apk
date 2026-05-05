package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.chip.ChipGroup;
import id.anteraja.maa.agent.viewmodel.MaaHistoryViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bl extends ViewDataBinding {
    protected MaaHistoryViewModel A;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11277d;
    public final AppCompatImageView e;
    public final AppCompatImageView f;
    public final ChipGroup g;
    public final ConstraintLayout h;
    public final ConstraintLayout i;
    public final FontTextView j;
    public final FontTextView k;
    public final FontTextView l;
    public final SearchView m;
    public final FontTextView n;
    public final AppCompatImageView o;
    public final AppCompatImageView p;
    public final FontTextView q;
    public final FontTextView r;
    public final FontTextView s;
    public final LinearLayout t;
    public final LinearLayout u;
    public final LinearLayout v;
    public final LinearLayout w;
    public final ConstraintLayout x;
    public final CardView y;
    public final ViewPager z;

    public abstract void a(MaaHistoryViewModel maaHistoryViewModel);

    protected bl(Object obj, View view, int i, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, ChipGroup chipGroup, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, SearchView searchView, FontTextView fontTextView4, AppCompatImageView appCompatImageView5, AppCompatImageView appCompatImageView6, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, ConstraintLayout constraintLayout3, CardView cardView, ViewPager viewPager) {
        super(obj, view, i);
        this.f11276c = appCompatImageView;
        this.f11277d = appCompatImageView2;
        this.e = appCompatImageView3;
        this.f = appCompatImageView4;
        this.g = chipGroup;
        this.h = constraintLayout;
        this.i = constraintLayout2;
        this.j = fontTextView;
        this.k = fontTextView2;
        this.l = fontTextView3;
        this.m = searchView;
        this.n = fontTextView4;
        this.o = appCompatImageView5;
        this.p = appCompatImageView6;
        this.q = fontTextView5;
        this.r = fontTextView6;
        this.s = fontTextView7;
        this.t = linearLayout;
        this.u = linearLayout2;
        this.v = linearLayout3;
        this.w = linearLayout4;
        this.x = constraintLayout3;
        this.y = cardView;
        this.z = viewPager;
    }
}
