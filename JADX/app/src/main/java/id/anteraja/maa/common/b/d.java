package id.anteraja.maa.common.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import id.anteraja.maa.common.a;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f16484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontButton f16485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoordinatorLayout f16486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f16487d;
    public final ConstraintLayout e;
    public final View f;
    public final View g;
    public final Guideline h;
    public final FontTextView i;
    public final ConstraintLayout j;
    public final ProgressBar k;
    public final FontTextView l;
    public final FontTextView m;
    public final FontTextView n;
    public final FontTextView o;
    public final FontTextView p;
    public final FontTextView q;
    private final CardView r;

    private d(CardView cardView, FontButton fontButton, FontButton fontButton2, CoordinatorLayout coordinatorLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view, View view2, Guideline guideline, FontTextView fontTextView, ConstraintLayout constraintLayout3, ProgressBar progressBar, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7) {
        this.r = cardView;
        this.f16484a = fontButton;
        this.f16485b = fontButton2;
        this.f16486c = coordinatorLayout;
        this.f16487d = constraintLayout;
        this.e = constraintLayout2;
        this.f = view;
        this.g = view2;
        this.h = guideline;
        this.i = fontTextView;
        this.j = constraintLayout3;
        this.k = progressBar;
        this.l = fontTextView2;
        this.m = fontTextView3;
        this.n = fontTextView4;
        this.o = fontTextView5;
        this.p = fontTextView6;
        this.q = fontTextView7;
    }

    public CardView a() {
        return this.r;
    }

    public static d a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(a.c.i, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static d a(View view) {
        View viewFindViewById;
        View viewFindViewById2;
        int i = a.b.f;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = a.b.i;
            FontButton fontButton2 = (FontButton) view.findViewById(i);
            if (fontButton2 != null) {
                i = a.b.G;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
                if (coordinatorLayout != null) {
                    i = a.b.H;
                    ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout != null) {
                        i = a.b.I;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                        if (constraintLayout2 != null && (viewFindViewById = view.findViewById((i = a.b.J))) != null && (viewFindViewById2 = view.findViewById((i = a.b.K))) != null) {
                            i = a.b.ae;
                            Guideline guideline = (Guideline) view.findViewById(i);
                            if (guideline != null) {
                                i = a.b.ap;
                                FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                if (fontTextView != null) {
                                    i = a.b.aq;
                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(i);
                                    if (constraintLayout3 != null) {
                                        i = a.b.at;
                                        ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                                        if (progressBar != null) {
                                            i = a.b.aZ;
                                            FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                            if (fontTextView2 != null) {
                                                i = a.b.ba;
                                                FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                                if (fontTextView3 != null) {
                                                    i = a.b.bb;
                                                    FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                                    if (fontTextView4 != null) {
                                                        i = a.b.be;
                                                        FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                                        if (fontTextView5 != null) {
                                                            i = a.b.bf;
                                                            FontTextView fontTextView6 = (FontTextView) view.findViewById(i);
                                                            if (fontTextView6 != null) {
                                                                i = a.b.bg;
                                                                FontTextView fontTextView7 = (FontTextView) view.findViewById(i);
                                                                if (fontTextView7 != null) {
                                                                    return new d((CardView) view, fontButton, fontButton2, coordinatorLayout, constraintLayout, constraintLayout2, viewFindViewById, viewFindViewById2, guideline, fontTextView, constraintLayout3, progressBar, fontTextView2, fontTextView3, fontTextView4, fontTextView5, fontTextView6, fontTextView7);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
