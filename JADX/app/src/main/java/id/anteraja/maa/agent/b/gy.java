package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class gy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontTextView f11512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontButton f11513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11514d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final CoordinatorLayout g;
    public final FontEditText h;
    public final FontTextView i;
    public final PreviewView j;
    public final RecyclerView k;
    public final FontTextView l;
    public final FontTextView m;
    public final FontTextView n;
    public final FontTextView o;
    public final FontTextView p;
    private final ConstraintLayout q;

    private gy(ConstraintLayout constraintLayout, ImageView imageView, FontTextView fontTextView, FontButton fontButton, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, CoordinatorLayout coordinatorLayout, FontEditText fontEditText, FontTextView fontTextView2, PreviewView previewView, RecyclerView recyclerView, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7) {
        this.q = constraintLayout;
        this.f11511a = imageView;
        this.f11512b = fontTextView;
        this.f11513c = fontButton;
        this.f11514d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = constraintLayout4;
        this.g = coordinatorLayout;
        this.h = fontEditText;
        this.i = fontTextView2;
        this.j = previewView;
        this.k = recyclerView;
        this.l = fontTextView3;
        this.m = fontTextView4;
        this.n = fontTextView5;
        this.o = fontTextView6;
        this.p = fontTextView7;
    }

    public ConstraintLayout a() {
        return this.q;
    }

    public static gy a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static gy a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.bv, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static gy a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.bz;
            FontTextView fontTextView = (FontTextView) view.findViewById(i);
            if (fontTextView != null) {
                i = b.f.bF;
                FontButton fontButton = (FontButton) view.findViewById(i);
                if (fontButton != null) {
                    i = b.f.dF;
                    ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout != null) {
                        i = b.f.dL;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                        if (constraintLayout2 != null) {
                            i = b.f.ej;
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(i);
                            if (constraintLayout3 != null) {
                                i = b.f.eO;
                                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
                                if (coordinatorLayout != null) {
                                    i = b.f.fy;
                                    FontEditText fontEditText = (FontEditText) view.findViewById(i);
                                    if (fontEditText != null) {
                                        i = b.f.gg;
                                        FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                        if (fontTextView2 != null) {
                                            i = b.f.lr;
                                            PreviewView previewView = (PreviewView) view.findViewById(i);
                                            if (previewView != null) {
                                                i = b.f.mo;
                                                RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                                                if (recyclerView != null) {
                                                    i = b.f.nQ;
                                                    FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                                    if (fontTextView3 != null) {
                                                        i = b.f.qP;
                                                        FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                                        if (fontTextView4 != null) {
                                                            i = b.f.qQ;
                                                            FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                                            if (fontTextView5 != null) {
                                                                i = b.f.sP;
                                                                FontTextView fontTextView6 = (FontTextView) view.findViewById(i);
                                                                if (fontTextView6 != null) {
                                                                    i = b.f.sQ;
                                                                    FontTextView fontTextView7 = (FontTextView) view.findViewById(i);
                                                                    if (fontTextView7 != null) {
                                                                        return new gy((ConstraintLayout) view, imageView, fontTextView, fontButton, constraintLayout, constraintLayout2, constraintLayout3, coordinatorLayout, fontEditText, fontTextView2, previewView, recyclerView, fontTextView3, fontTextView4, fontTextView5, fontTextView6, fontTextView7);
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
