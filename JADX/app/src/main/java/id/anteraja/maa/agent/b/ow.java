package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ow {
    public final FontTextView A;
    public final FontTextView B;
    public final FontTextView C;
    public final Guideline D;
    public final Guideline E;
    public final AppCompatImageView F;
    public final AppCompatImageView G;
    public final AppCompatImageView H;
    public final AppCompatImageView I;
    public final AppCompatImageView J;
    private final ConstraintLayout K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatImageButton f11987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f11988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f11989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11990d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final View g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final FontTextView k;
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
    public final FontTextView x;
    public final FontTextView y;
    public final FontTextView z;

    private ow(ConstraintLayout constraintLayout, AppCompatImageButton appCompatImageButton, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, View view, TextView textView, TextView textView2, TextView textView3, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8, FontTextView fontTextView9, FontTextView fontTextView10, FontTextView fontTextView11, FontTextView fontTextView12, FontTextView fontTextView13, FontTextView fontTextView14, FontTextView fontTextView15, FontTextView fontTextView16, FontTextView fontTextView17, FontTextView fontTextView18, FontTextView fontTextView19, Guideline guideline, Guideline guideline2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, AppCompatImageView appCompatImageView5) {
        this.K = constraintLayout;
        this.f11987a = appCompatImageButton;
        this.f11988b = imageView;
        this.f11989c = imageView2;
        this.f11990d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = constraintLayout4;
        this.g = view;
        this.h = textView;
        this.i = textView2;
        this.j = textView3;
        this.k = fontTextView;
        this.l = fontTextView2;
        this.m = fontTextView3;
        this.n = fontTextView4;
        this.o = fontTextView5;
        this.p = fontTextView6;
        this.q = fontTextView7;
        this.r = fontTextView8;
        this.s = fontTextView9;
        this.t = fontTextView10;
        this.u = fontTextView11;
        this.v = fontTextView12;
        this.w = fontTextView13;
        this.x = fontTextView14;
        this.y = fontTextView15;
        this.z = fontTextView16;
        this.A = fontTextView17;
        this.B = fontTextView18;
        this.C = fontTextView19;
        this.D = guideline;
        this.E = guideline2;
        this.F = appCompatImageView;
        this.G = appCompatImageView2;
        this.H = appCompatImageView3;
        this.I = appCompatImageView4;
        this.J = appCompatImageView5;
    }

    public ConstraintLayout a() {
        return this.K;
    }

    public static ow a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.ec, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static ow a(View view) {
        View viewFindViewById;
        int i = b.f.aU;
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) view.findViewById(i);
        if (appCompatImageButton != null) {
            i = b.f.cx;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                i = b.f.cy;
                ImageView imageView2 = (ImageView) view.findViewById(i);
                if (imageView2 != null) {
                    i = b.f.dH;
                    ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout != null) {
                        i = b.f.en;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                        if (constraintLayout2 != null) {
                            i = b.f.eC;
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(i);
                            if (constraintLayout3 != null && (viewFindViewById = view.findViewById((i = b.f.fj))) != null) {
                                i = b.f.fr;
                                TextView textView = (TextView) view.findViewById(i);
                                if (textView != null) {
                                    i = b.f.fs;
                                    TextView textView2 = (TextView) view.findViewById(i);
                                    if (textView2 != null) {
                                        i = b.f.fu;
                                        TextView textView3 = (TextView) view.findViewById(i);
                                        if (textView3 != null) {
                                            i = b.f.gm;
                                            FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                            if (fontTextView != null) {
                                                i = b.f.gp;
                                                FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                                if (fontTextView2 != null) {
                                                    i = b.f.gs;
                                                    FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                                    if (fontTextView3 != null) {
                                                        i = b.f.gt;
                                                        FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                                        if (fontTextView4 != null) {
                                                            i = b.f.gu;
                                                            FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                                            if (fontTextView5 != null) {
                                                                i = b.f.gw;
                                                                FontTextView fontTextView6 = (FontTextView) view.findViewById(i);
                                                                if (fontTextView6 != null) {
                                                                    i = b.f.gz;
                                                                    FontTextView fontTextView7 = (FontTextView) view.findViewById(i);
                                                                    if (fontTextView7 != null) {
                                                                        i = b.f.gC;
                                                                        FontTextView fontTextView8 = (FontTextView) view.findViewById(i);
                                                                        if (fontTextView8 != null) {
                                                                            i = b.f.gD;
                                                                            FontTextView fontTextView9 = (FontTextView) view.findViewById(i);
                                                                            if (fontTextView9 != null) {
                                                                                i = b.f.gF;
                                                                                FontTextView fontTextView10 = (FontTextView) view.findViewById(i);
                                                                                if (fontTextView10 != null) {
                                                                                    i = b.f.gG;
                                                                                    FontTextView fontTextView11 = (FontTextView) view.findViewById(i);
                                                                                    if (fontTextView11 != null) {
                                                                                        i = b.f.gH;
                                                                                        FontTextView fontTextView12 = (FontTextView) view.findViewById(i);
                                                                                        if (fontTextView12 != null) {
                                                                                            i = b.f.gM;
                                                                                            FontTextView fontTextView13 = (FontTextView) view.findViewById(i);
                                                                                            if (fontTextView13 != null) {
                                                                                                i = b.f.gN;
                                                                                                FontTextView fontTextView14 = (FontTextView) view.findViewById(i);
                                                                                                if (fontTextView14 != null) {
                                                                                                    i = b.f.gO;
                                                                                                    FontTextView fontTextView15 = (FontTextView) view.findViewById(i);
                                                                                                    if (fontTextView15 != null) {
                                                                                                        i = b.f.gP;
                                                                                                        FontTextView fontTextView16 = (FontTextView) view.findViewById(i);
                                                                                                        if (fontTextView16 != null) {
                                                                                                            i = b.f.gY;
                                                                                                            FontTextView fontTextView17 = (FontTextView) view.findViewById(i);
                                                                                                            if (fontTextView17 != null) {
                                                                                                                i = b.f.gZ;
                                                                                                                FontTextView fontTextView18 = (FontTextView) view.findViewById(i);
                                                                                                                if (fontTextView18 != null) {
                                                                                                                    i = b.f.ha;
                                                                                                                    FontTextView fontTextView19 = (FontTextView) view.findViewById(i);
                                                                                                                    if (fontTextView19 != null) {
                                                                                                                        i = b.f.hE;
                                                                                                                        Guideline guideline = (Guideline) view.findViewById(i);
                                                                                                                        if (guideline != null) {
                                                                                                                            i = b.f.hF;
                                                                                                                            Guideline guideline2 = (Guideline) view.findViewById(i);
                                                                                                                            if (guideline2 != null) {
                                                                                                                                i = b.f.is;
                                                                                                                                AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                                                                                                                                if (appCompatImageView != null) {
                                                                                                                                    i = b.f.iB;
                                                                                                                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) view.findViewById(i);
                                                                                                                                    if (appCompatImageView2 != null) {
                                                                                                                                        i = b.f.iI;
                                                                                                                                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) view.findViewById(i);
                                                                                                                                        if (appCompatImageView3 != null) {
                                                                                                                                            i = b.f.iK;
                                                                                                                                            AppCompatImageView appCompatImageView4 = (AppCompatImageView) view.findViewById(i);
                                                                                                                                            if (appCompatImageView4 != null) {
                                                                                                                                                i = b.f.jx;
                                                                                                                                                AppCompatImageView appCompatImageView5 = (AppCompatImageView) view.findViewById(i);
                                                                                                                                                if (appCompatImageView5 != null) {
                                                                                                                                                    return new ow((ConstraintLayout) view, appCompatImageButton, imageView, imageView2, constraintLayout, constraintLayout2, constraintLayout3, viewFindViewById, textView, textView2, textView3, fontTextView, fontTextView2, fontTextView3, fontTextView4, fontTextView5, fontTextView6, fontTextView7, fontTextView8, fontTextView9, fontTextView10, fontTextView11, fontTextView12, fontTextView13, fontTextView14, fontTextView15, fontTextView16, fontTextView17, fontTextView18, fontTextView19, guideline, guideline2, appCompatImageView, appCompatImageView2, appCompatImageView3, appCompatImageView4, appCompatImageView5);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
