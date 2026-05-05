package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class kg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontButton f11729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Guideline f11730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f11731d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout g;
    public final LinearLayout h;
    public final ImageView i;
    public final FontTextView j;
    public final FontTextView k;
    public final PreviewView l;
    private final ConstraintLayout m;

    private kg(ConstraintLayout constraintLayout, ImageView imageView, FontButton fontButton, Guideline guideline, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView5, FontTextView fontTextView, FontTextView fontTextView2, PreviewView previewView) {
        this.m = constraintLayout;
        this.f11728a = imageView;
        this.f11729b = fontButton;
        this.f11730c = guideline;
        this.f11731d = imageView2;
        this.e = imageView3;
        this.f = imageView4;
        this.g = linearLayout;
        this.h = linearLayout2;
        this.i = imageView5;
        this.j = fontTextView;
        this.k = fontTextView2;
        this.l = previewView;
    }

    public ConstraintLayout a() {
        return this.m;
    }

    public static kg a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static kg a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cx, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static kg a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.bF;
            FontButton fontButton = (FontButton) view.findViewById(i);
            if (fontButton != null) {
                i = b.f.hJ;
                Guideline guideline = (Guideline) view.findViewById(i);
                if (guideline != null) {
                    i = b.f.ji;
                    ImageView imageView2 = (ImageView) view.findViewById(i);
                    if (imageView2 != null) {
                        i = b.f.jk;
                        ImageView imageView3 = (ImageView) view.findViewById(i);
                        if (imageView3 != null) {
                            i = b.f.jl;
                            ImageView imageView4 = (ImageView) view.findViewById(i);
                            if (imageView4 != null) {
                                i = b.f.kN;
                                LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                                if (linearLayout != null) {
                                    i = b.f.kV;
                                    LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
                                    if (linearLayout2 != null) {
                                        i = b.f.lr;
                                        ImageView imageView5 = (ImageView) view.findViewById(i);
                                        if (imageView5 != null) {
                                            i = b.f.nQ;
                                            FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                            if (fontTextView != null) {
                                                i = b.f.se;
                                                FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                                if (fontTextView2 != null) {
                                                    i = b.f.ur;
                                                    PreviewView previewView = (PreviewView) view.findViewById(i);
                                                    if (previewView != null) {
                                                        return new kg((ConstraintLayout) view, imageView, fontButton, guideline, imageView2, imageView3, imageView4, linearLayout, linearLayout2, imageView5, fontTextView, fontTextView2, previewView);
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
