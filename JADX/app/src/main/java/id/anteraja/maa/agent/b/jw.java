package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class jw {
    public final FontTextView A;
    public final ImageView B;
    public final ImageView C;
    public final RecyclerView D;
    public final ConstraintLayout E;
    public final FontTextView F;
    public final FontTextView G;
    public final FontTextView H;
    public final FontTextView I;
    private final ConstraintLayout J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontTextView f11692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f11693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11695d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final ConstraintLayout h;
    public final ConstraintLayout i;
    public final ConstraintLayout j;
    public final View k;
    public final View l;
    public final View m;
    public final View n;
    public final TextView o;
    public final TextView p;
    public final FontTextView q;
    public final FontTextView r;
    public final FontTextView s;
    public final FontTextView t;
    public final FontTextView u;
    public final FontTextView v;
    public final FontTextView w;
    public final FontTextView x;
    public final FontTextView y;
    public final FontTextView z;

    private jw(ConstraintLayout constraintLayout, FontTextView fontTextView, ImageView imageView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, ConstraintLayout constraintLayout8, ConstraintLayout constraintLayout9, View view, View view2, View view3, View view4, TextView textView, TextView textView2, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8, FontTextView fontTextView9, FontTextView fontTextView10, FontTextView fontTextView11, FontTextView fontTextView12, ImageView imageView2, ImageView imageView3, RecyclerView recyclerView, ConstraintLayout constraintLayout10, FontTextView fontTextView13, FontTextView fontTextView14, FontTextView fontTextView15, FontTextView fontTextView16) {
        this.J = constraintLayout;
        this.f11692a = fontTextView;
        this.f11693b = imageView;
        this.f11694c = constraintLayout2;
        this.f11695d = constraintLayout3;
        this.e = constraintLayout4;
        this.f = constraintLayout5;
        this.g = constraintLayout6;
        this.h = constraintLayout7;
        this.i = constraintLayout8;
        this.j = constraintLayout9;
        this.k = view;
        this.l = view2;
        this.m = view3;
        this.n = view4;
        this.o = textView;
        this.p = textView2;
        this.q = fontTextView2;
        this.r = fontTextView3;
        this.s = fontTextView4;
        this.t = fontTextView5;
        this.u = fontTextView6;
        this.v = fontTextView7;
        this.w = fontTextView8;
        this.x = fontTextView9;
        this.y = fontTextView10;
        this.z = fontTextView11;
        this.A = fontTextView12;
        this.B = imageView2;
        this.C = imageView3;
        this.D = recyclerView;
        this.E = constraintLayout10;
        this.F = fontTextView13;
        this.G = fontTextView14;
        this.H = fontTextView15;
        this.I = fontTextView16;
    }

    public ConstraintLayout a() {
        return this.J;
    }

    public static jw a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static jw a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.co, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static jw a(View view) {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        View viewFindViewById4;
        int i = b.f.ay;
        FontTextView fontTextView = (FontTextView) view.findViewById(i);
        if (fontTextView != null) {
            i = b.f.aA;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                i = b.f.bF;
                ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                if (constraintLayout != null) {
                    i = b.f.cV;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout2 != null) {
                        i = b.f.cZ;
                        ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(i);
                        if (constraintLayout3 != null) {
                            i = b.f.es;
                            ConstraintLayout constraintLayout4 = (ConstraintLayout) view.findViewById(i);
                            if (constraintLayout4 != null) {
                                i = b.f.ex;
                                ConstraintLayout constraintLayout5 = (ConstraintLayout) view.findViewById(i);
                                if (constraintLayout5 != null) {
                                    i = b.f.ey;
                                    ConstraintLayout constraintLayout6 = (ConstraintLayout) view.findViewById(i);
                                    if (constraintLayout6 != null) {
                                        i = b.f.eJ;
                                        ConstraintLayout constraintLayout7 = (ConstraintLayout) view.findViewById(i);
                                        if (constraintLayout7 != null) {
                                            i = b.f.eK;
                                            ConstraintLayout constraintLayout8 = (ConstraintLayout) view.findViewById(i);
                                            if (constraintLayout8 != null && (viewFindViewById = view.findViewById((i = b.f.fk))) != null && (viewFindViewById2 = view.findViewById((i = b.f.fl))) != null && (viewFindViewById3 = view.findViewById((i = b.f.fm))) != null && (viewFindViewById4 = view.findViewById((i = b.f.fp))) != null) {
                                                i = b.f.fq;
                                                TextView textView = (TextView) view.findViewById(i);
                                                if (textView != null) {
                                                    i = b.f.ft;
                                                    TextView textView2 = (TextView) view.findViewById(i);
                                                    if (textView2 != null) {
                                                        i = b.f.gf;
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
                                                                            i = b.f.gJ;
                                                                            FontTextView fontTextView7 = (FontTextView) view.findViewById(i);
                                                                            if (fontTextView7 != null) {
                                                                                i = b.f.gK;
                                                                                FontTextView fontTextView8 = (FontTextView) view.findViewById(i);
                                                                                if (fontTextView8 != null) {
                                                                                    i = b.f.gL;
                                                                                    FontTextView fontTextView9 = (FontTextView) view.findViewById(i);
                                                                                    if (fontTextView9 != null) {
                                                                                        i = b.f.gQ;
                                                                                        FontTextView fontTextView10 = (FontTextView) view.findViewById(i);
                                                                                        if (fontTextView10 != null) {
                                                                                            i = b.f.gR;
                                                                                            FontTextView fontTextView11 = (FontTextView) view.findViewById(i);
                                                                                            if (fontTextView11 != null) {
                                                                                                i = b.f.gT;
                                                                                                FontTextView fontTextView12 = (FontTextView) view.findViewById(i);
                                                                                                if (fontTextView12 != null) {
                                                                                                    i = b.f.iE;
                                                                                                    ImageView imageView2 = (ImageView) view.findViewById(i);
                                                                                                    if (imageView2 != null) {
                                                                                                        i = b.f.iN;
                                                                                                        ImageView imageView3 = (ImageView) view.findViewById(i);
                                                                                                        if (imageView3 != null) {
                                                                                                            i = b.f.mk;
                                                                                                            RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                                                                                                            if (recyclerView != null) {
                                                                                                                i = b.f.nF;
                                                                                                                ConstraintLayout constraintLayout9 = (ConstraintLayout) view.findViewById(i);
                                                                                                                if (constraintLayout9 != null) {
                                                                                                                    i = b.f.nR;
                                                                                                                    FontTextView fontTextView13 = (FontTextView) view.findViewById(i);
                                                                                                                    if (fontTextView13 != null) {
                                                                                                                        i = b.f.nV;
                                                                                                                        FontTextView fontTextView14 = (FontTextView) view.findViewById(i);
                                                                                                                        if (fontTextView14 != null) {
                                                                                                                            i = b.f.nX;
                                                                                                                            FontTextView fontTextView15 = (FontTextView) view.findViewById(i);
                                                                                                                            if (fontTextView15 != null) {
                                                                                                                                i = b.f.oy;
                                                                                                                                FontTextView fontTextView16 = (FontTextView) view.findViewById(i);
                                                                                                                                if (fontTextView16 != null) {
                                                                                                                                    return new jw((ConstraintLayout) view, fontTextView, imageView, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, constraintLayout6, constraintLayout7, constraintLayout8, viewFindViewById, viewFindViewById2, viewFindViewById3, viewFindViewById4, textView, textView2, fontTextView2, fontTextView3, fontTextView4, fontTextView5, fontTextView6, fontTextView7, fontTextView8, fontTextView9, fontTextView10, fontTextView11, fontTextView12, imageView2, imageView3, recyclerView, constraintLayout9, fontTextView13, fontTextView14, fontTextView15, fontTextView16);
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
