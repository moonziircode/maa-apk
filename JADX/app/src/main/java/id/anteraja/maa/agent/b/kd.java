package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class kd {
    public final ScrollView A;
    public final ConstraintLayout B;
    public final FontTextView C;
    public final FontTextView D;
    public final FontTextView E;
    public final FontTextView F;
    public final FontTextView G;
    private final ConstraintLayout H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11719d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final ConstraintLayout h;
    public final View i;
    public final View j;
    public final View k;
    public final FontTextView l;
    public final FontTextView m;
    public final FontTextView n;
    public final FontTextView o;
    public final FontTextView p;
    public final FontTextView q;
    public final FontTextView r;
    public final FontTextView s;
    public final FontTextView t;
    public final FontTextView u;
    public final FontTextView v;
    public final FontTextView w;
    public final AppCompatImageView x;
    public final AppCompatImageView y;
    public final ProgressBar z;

    private kd(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, ConstraintLayout constraintLayout8, View view, View view2, View view3, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8, FontTextView fontTextView9, FontTextView fontTextView10, FontTextView fontTextView11, FontTextView fontTextView12, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ProgressBar progressBar, ScrollView scrollView, ConstraintLayout constraintLayout9, FontTextView fontTextView13, FontTextView fontTextView14, FontTextView fontTextView15, FontTextView fontTextView16, FontTextView fontTextView17) {
        this.H = constraintLayout;
        this.f11716a = imageView;
        this.f11717b = constraintLayout2;
        this.f11718c = constraintLayout3;
        this.f11719d = constraintLayout4;
        this.e = constraintLayout5;
        this.f = constraintLayout6;
        this.g = constraintLayout7;
        this.h = constraintLayout8;
        this.i = view;
        this.j = view2;
        this.k = view3;
        this.l = fontTextView;
        this.m = fontTextView2;
        this.n = fontTextView3;
        this.o = fontTextView4;
        this.p = fontTextView5;
        this.q = fontTextView6;
        this.r = fontTextView7;
        this.s = fontTextView8;
        this.t = fontTextView9;
        this.u = fontTextView10;
        this.v = fontTextView11;
        this.w = fontTextView12;
        this.x = appCompatImageView;
        this.y = appCompatImageView2;
        this.z = progressBar;
        this.A = scrollView;
        this.B = constraintLayout9;
        this.C = fontTextView13;
        this.D = fontTextView14;
        this.E = fontTextView15;
        this.F = fontTextView16;
        this.G = fontTextView17;
    }

    public ConstraintLayout a() {
        return this.H;
    }

    public static kd a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static kd a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cu, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static kd a(View view) {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.bF;
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout != null) {
                i = b.f.dX;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                if (constraintLayout2 != null) {
                    i = b.f.dY;
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout3 != null) {
                        i = b.f.ek;
                        ConstraintLayout constraintLayout4 = (ConstraintLayout) view.findViewById(i);
                        if (constraintLayout4 != null) {
                            i = b.f.el;
                            ConstraintLayout constraintLayout5 = (ConstraintLayout) view.findViewById(i);
                            if (constraintLayout5 != null) {
                                i = b.f.eJ;
                                ConstraintLayout constraintLayout6 = (ConstraintLayout) view.findViewById(i);
                                if (constraintLayout6 != null) {
                                    i = b.f.eK;
                                    ConstraintLayout constraintLayout7 = (ConstraintLayout) view.findViewById(i);
                                    if (constraintLayout7 != null && (viewFindViewById = view.findViewById((i = b.f.fn))) != null && (viewFindViewById2 = view.findViewById((i = b.f.fo))) != null && (viewFindViewById3 = view.findViewById((i = b.f.fp))) != null) {
                                        i = b.f.gj;
                                        FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                        if (fontTextView != null) {
                                            i = b.f.gk;
                                            FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                            if (fontTextView2 != null) {
                                                i = b.f.gn;
                                                FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                                if (fontTextView3 != null) {
                                                    i = b.f.go;
                                                    FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                                    if (fontTextView4 != null) {
                                                        i = b.f.gq;
                                                        FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                                        if (fontTextView5 != null) {
                                                            i = b.f.gr;
                                                            FontTextView fontTextView6 = (FontTextView) view.findViewById(i);
                                                            if (fontTextView6 != null) {
                                                                i = b.f.gA;
                                                                FontTextView fontTextView7 = (FontTextView) view.findViewById(i);
                                                                if (fontTextView7 != null) {
                                                                    i = b.f.gE;
                                                                    FontTextView fontTextView8 = (FontTextView) view.findViewById(i);
                                                                    if (fontTextView8 != null) {
                                                                        i = b.f.gQ;
                                                                        FontTextView fontTextView9 = (FontTextView) view.findViewById(i);
                                                                        if (fontTextView9 != null) {
                                                                            i = b.f.gR;
                                                                            FontTextView fontTextView10 = (FontTextView) view.findViewById(i);
                                                                            if (fontTextView10 != null) {
                                                                                i = b.f.gT;
                                                                                FontTextView fontTextView11 = (FontTextView) view.findViewById(i);
                                                                                if (fontTextView11 != null) {
                                                                                    i = b.f.hY;
                                                                                    FontTextView fontTextView12 = (FontTextView) view.findViewById(i);
                                                                                    if (fontTextView12 != null) {
                                                                                        i = b.f.iH;
                                                                                        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                                                                                        if (appCompatImageView != null) {
                                                                                            i = b.f.iV;
                                                                                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) view.findViewById(i);
                                                                                            if (appCompatImageView2 != null) {
                                                                                                i = b.f.kX;
                                                                                                ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                                                                                                if (progressBar != null) {
                                                                                                    i = b.f.mP;
                                                                                                    ScrollView scrollView = (ScrollView) view.findViewById(i);
                                                                                                    if (scrollView != null) {
                                                                                                        i = b.f.nF;
                                                                                                        ConstraintLayout constraintLayout8 = (ConstraintLayout) view.findViewById(i);
                                                                                                        if (constraintLayout8 != null) {
                                                                                                            i = b.f.nR;
                                                                                                            FontTextView fontTextView13 = (FontTextView) view.findViewById(i);
                                                                                                            if (fontTextView13 != null) {
                                                                                                                i = b.f.nV;
                                                                                                                FontTextView fontTextView14 = (FontTextView) view.findViewById(i);
                                                                                                                if (fontTextView14 != null) {
                                                                                                                    i = b.f.rN;
                                                                                                                    FontTextView fontTextView15 = (FontTextView) view.findViewById(i);
                                                                                                                    if (fontTextView15 != null) {
                                                                                                                        i = b.f.tE;
                                                                                                                        FontTextView fontTextView16 = (FontTextView) view.findViewById(i);
                                                                                                                        if (fontTextView16 != null) {
                                                                                                                            i = b.f.tF;
                                                                                                                            FontTextView fontTextView17 = (FontTextView) view.findViewById(i);
                                                                                                                            if (fontTextView17 != null) {
                                                                                                                                return new kd((ConstraintLayout) view, imageView, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, constraintLayout6, constraintLayout7, viewFindViewById, viewFindViewById2, viewFindViewById3, fontTextView, fontTextView2, fontTextView3, fontTextView4, fontTextView5, fontTextView6, fontTextView7, fontTextView8, fontTextView9, fontTextView10, fontTextView11, fontTextView12, appCompatImageView, appCompatImageView2, progressBar, scrollView, constraintLayout8, fontTextView13, fontTextView14, fontTextView15, fontTextView16, fontTextView17);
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
