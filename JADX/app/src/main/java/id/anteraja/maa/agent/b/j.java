package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    public final FontTextView A;
    public final FontTextView B;
    public final FontTextView C;
    public final FontTextView D;
    public final FontTextView E;
    public final FontTextView F;
    private final ConstraintLayout G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatImageView f11662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11665d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final Guideline h;
    public final Guideline i;
    public final Guideline j;
    public final AppCompatImageView k;
    public final AppCompatImageView l;
    public final AppCompatImageView m;
    public final AppCompatImageView n;
    public final TextView o;
    public final TextView p;
    public final RecyclerView q;
    public final SwipeRefreshLayout r;
    public final ConstraintLayout s;
    public final FontTextView t;
    public final FontTextView u;
    public final FontTextView v;
    public final FontTextView w;
    public final FontTextView x;
    public final FontTextView y;
    public final FontTextView z;

    private j(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, Guideline guideline, Guideline guideline2, Guideline guideline3, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, AppCompatImageView appCompatImageView5, TextView textView, TextView textView2, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, ConstraintLayout constraintLayout8, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8, FontTextView fontTextView9, FontTextView fontTextView10, FontTextView fontTextView11, FontTextView fontTextView12, FontTextView fontTextView13) {
        this.G = constraintLayout;
        this.f11662a = appCompatImageView;
        this.f11663b = constraintLayout2;
        this.f11664c = constraintLayout3;
        this.f11665d = constraintLayout4;
        this.e = constraintLayout5;
        this.f = constraintLayout6;
        this.g = constraintLayout7;
        this.h = guideline;
        this.i = guideline2;
        this.j = guideline3;
        this.k = appCompatImageView2;
        this.l = appCompatImageView3;
        this.m = appCompatImageView4;
        this.n = appCompatImageView5;
        this.o = textView;
        this.p = textView2;
        this.q = recyclerView;
        this.r = swipeRefreshLayout;
        this.s = constraintLayout8;
        this.t = fontTextView;
        this.u = fontTextView2;
        this.v = fontTextView3;
        this.w = fontTextView4;
        this.x = fontTextView5;
        this.y = fontTextView6;
        this.z = fontTextView7;
        this.A = fontTextView8;
        this.B = fontTextView9;
        this.C = fontTextView10;
        this.D = fontTextView11;
        this.E = fontTextView12;
        this.F = fontTextView13;
    }

    public ConstraintLayout a() {
        return this.G;
    }

    public static j a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static j a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.f, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static j a(View view) {
        int i = b.f.ar;
        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
        if (appCompatImageView != null) {
            i = b.f.du;
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout != null) {
                i = b.f.dx;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                if (constraintLayout2 != null) {
                    i = b.f.dR;
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout3 != null) {
                        i = b.f.dS;
                        ConstraintLayout constraintLayout4 = (ConstraintLayout) view.findViewById(i);
                        if (constraintLayout4 != null) {
                            i = b.f.eJ;
                            ConstraintLayout constraintLayout5 = (ConstraintLayout) view.findViewById(i);
                            if (constraintLayout5 != null) {
                                i = b.f.eM;
                                ConstraintLayout constraintLayout6 = (ConstraintLayout) view.findViewById(i);
                                if (constraintLayout6 != null) {
                                    i = b.f.hP;
                                    Guideline guideline = (Guideline) view.findViewById(i);
                                    if (guideline != null) {
                                        i = b.f.hQ;
                                        Guideline guideline2 = (Guideline) view.findViewById(i);
                                        if (guideline2 != null) {
                                            i = b.f.hR;
                                            Guideline guideline3 = (Guideline) view.findViewById(i);
                                            if (guideline3 != null) {
                                                i = b.f.ir;
                                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) view.findViewById(i);
                                                if (appCompatImageView2 != null) {
                                                    i = b.f.iw;
                                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) view.findViewById(i);
                                                    if (appCompatImageView3 != null) {
                                                        i = b.f.iM;
                                                        AppCompatImageView appCompatImageView4 = (AppCompatImageView) view.findViewById(i);
                                                        if (appCompatImageView4 != null) {
                                                            i = b.f.jE;
                                                            AppCompatImageView appCompatImageView5 = (AppCompatImageView) view.findViewById(i);
                                                            if (appCompatImageView5 != null) {
                                                                i = b.f.jF;
                                                                TextView textView = (TextView) view.findViewById(i);
                                                                if (textView != null) {
                                                                    i = b.f.jG;
                                                                    TextView textView2 = (TextView) view.findViewById(i);
                                                                    if (textView2 != null) {
                                                                        i = b.f.lM;
                                                                        RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                                                                        if (recyclerView != null) {
                                                                            i = b.f.mE;
                                                                            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(i);
                                                                            if (swipeRefreshLayout != null) {
                                                                                i = b.f.nP;
                                                                                ConstraintLayout constraintLayout7 = (ConstraintLayout) view.findViewById(i);
                                                                                if (constraintLayout7 != null) {
                                                                                    i = b.f.oj;
                                                                                    FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                                                                    if (fontTextView != null) {
                                                                                        i = b.f.pd;
                                                                                        FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                                                                        if (fontTextView2 != null) {
                                                                                            i = b.f.pe;
                                                                                            FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                                                                            if (fontTextView3 != null) {
                                                                                                i = b.f.pf;
                                                                                                FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                                                                                if (fontTextView4 != null) {
                                                                                                    i = b.f.pr;
                                                                                                    FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                                                                                    if (fontTextView5 != null) {
                                                                                                        i = b.f.ps;
                                                                                                        FontTextView fontTextView6 = (FontTextView) view.findViewById(i);
                                                                                                        if (fontTextView6 != null) {
                                                                                                            i = b.f.qT;
                                                                                                            FontTextView fontTextView7 = (FontTextView) view.findViewById(i);
                                                                                                            if (fontTextView7 != null) {
                                                                                                                i = b.f.qU;
                                                                                                                FontTextView fontTextView8 = (FontTextView) view.findViewById(i);
                                                                                                                if (fontTextView8 != null) {
                                                                                                                    i = b.f.qV;
                                                                                                                    FontTextView fontTextView9 = (FontTextView) view.findViewById(i);
                                                                                                                    if (fontTextView9 != null) {
                                                                                                                        i = b.f.rf;
                                                                                                                        FontTextView fontTextView10 = (FontTextView) view.findViewById(i);
                                                                                                                        if (fontTextView10 != null) {
                                                                                                                            i = b.f.sZ;
                                                                                                                            FontTextView fontTextView11 = (FontTextView) view.findViewById(i);
                                                                                                                            if (fontTextView11 != null) {
                                                                                                                                i = b.f.ta;
                                                                                                                                FontTextView fontTextView12 = (FontTextView) view.findViewById(i);
                                                                                                                                if (fontTextView12 != null) {
                                                                                                                                    i = b.f.tb;
                                                                                                                                    FontTextView fontTextView13 = (FontTextView) view.findViewById(i);
                                                                                                                                    if (fontTextView13 != null) {
                                                                                                                                        return new j((ConstraintLayout) view, appCompatImageView, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, constraintLayout6, guideline, guideline2, guideline3, appCompatImageView2, appCompatImageView3, appCompatImageView4, appCompatImageView5, textView, textView2, recyclerView, swipeRefreshLayout, constraintLayout7, fontTextView, fontTextView2, fontTextView3, fontTextView4, fontTextView5, fontTextView6, fontTextView7, fontTextView8, fontTextView9, fontTextView10, fontTextView11, fontTextView12, fontTextView13);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
