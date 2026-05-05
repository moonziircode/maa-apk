package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontButton f11796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontButton f11797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11798d;
    public final FontTextView e;
    public final FontTextView f;
    public final FontTextView g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;
    public final FontTextView k;
    public final FontTextView l;
    public final Guideline m;
    public final AppCompatImageView n;
    public final AppCompatImageView o;
    public final AppCompatImageView p;
    public final RecyclerView q;
    public final ConstraintLayout r;
    public final FontTextView s;
    public final View t;
    private final ConstraintLayout u;

    private ks(ConstraintLayout constraintLayout, ImageView imageView, FontButton fontButton, FontButton fontButton2, ConstraintLayout constraintLayout2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8, Guideline guideline, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, RecyclerView recyclerView, ConstraintLayout constraintLayout3, FontTextView fontTextView9, View view) {
        this.u = constraintLayout;
        this.f11795a = imageView;
        this.f11796b = fontButton;
        this.f11797c = fontButton2;
        this.f11798d = constraintLayout2;
        this.e = fontTextView;
        this.f = fontTextView2;
        this.g = fontTextView3;
        this.h = fontTextView4;
        this.i = fontTextView5;
        this.j = fontTextView6;
        this.k = fontTextView7;
        this.l = fontTextView8;
        this.m = guideline;
        this.n = appCompatImageView;
        this.o = appCompatImageView2;
        this.p = appCompatImageView3;
        this.q = recyclerView;
        this.r = constraintLayout3;
        this.s = fontTextView9;
        this.t = view;
    }

    public ConstraintLayout a() {
        return this.u;
    }

    public static ks a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static ks a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cF, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static ks a(View view) {
        View viewFindViewById;
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.aR;
            FontButton fontButton = (FontButton) view.findViewById(i);
            if (fontButton != null) {
                i = b.f.aZ;
                FontButton fontButton2 = (FontButton) view.findViewById(i);
                if (fontButton2 != null) {
                    i = b.f.eD;
                    ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout != null) {
                        i = b.f.eE;
                        FontTextView fontTextView = (FontTextView) view.findViewById(i);
                        if (fontTextView != null) {
                            i = b.f.gl;
                            FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                            if (fontTextView2 != null) {
                                i = b.f.gt;
                                FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                if (fontTextView3 != null) {
                                    i = b.f.gw;
                                    FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                    if (fontTextView4 != null) {
                                        i = b.f.gz;
                                        FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                        if (fontTextView5 != null) {
                                            i = b.f.gJ;
                                            FontTextView fontTextView6 = (FontTextView) view.findViewById(i);
                                            if (fontTextView6 != null) {
                                                i = b.f.gP;
                                                FontTextView fontTextView7 = (FontTextView) view.findViewById(i);
                                                if (fontTextView7 != null) {
                                                    i = b.f.gY;
                                                    FontTextView fontTextView8 = (FontTextView) view.findViewById(i);
                                                    if (fontTextView8 != null) {
                                                        i = b.f.hE;
                                                        Guideline guideline = (Guideline) view.findViewById(i);
                                                        if (guideline != null) {
                                                            i = b.f.iB;
                                                            AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                                                            if (appCompatImageView != null) {
                                                                i = b.f.iK;
                                                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) view.findViewById(i);
                                                                if (appCompatImageView2 != null) {
                                                                    i = b.f.jA;
                                                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) view.findViewById(i);
                                                                    if (appCompatImageView3 != null) {
                                                                        i = b.f.mj;
                                                                        RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                                                                        if (recyclerView != null) {
                                                                            i = b.f.nF;
                                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                                                                            if (constraintLayout2 != null) {
                                                                                i = b.f.nR;
                                                                                FontTextView fontTextView9 = (FontTextView) view.findViewById(i);
                                                                                if (fontTextView9 != null && (viewFindViewById = view.findViewById((i = b.f.tZ))) != null) {
                                                                                    return new ks((ConstraintLayout) view, imageView, fontButton, fontButton2, constraintLayout, fontTextView, fontTextView2, fontTextView3, fontTextView4, fontTextView5, fontTextView6, fontTextView7, fontTextView8, guideline, appCompatImageView, appCompatImageView2, appCompatImageView3, recyclerView, constraintLayout2, fontTextView9, viewFindViewById);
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
