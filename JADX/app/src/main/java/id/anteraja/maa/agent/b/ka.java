package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ka {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontTextView f11705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11707d;
    public final Guideline e;
    public final AppCompatImageView f;
    public final ProgressBar g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;
    public final FontTextView k;
    public final FontTextView l;
    public final FontTextView m;
    public final FontTextView n;
    public final WebView o;
    private final ConstraintLayout p;

    private ka(ConstraintLayout constraintLayout, ImageView imageView, FontTextView fontTextView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, Guideline guideline, AppCompatImageView appCompatImageView, ProgressBar progressBar, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8, WebView webView) {
        this.p = constraintLayout;
        this.f11704a = imageView;
        this.f11705b = fontTextView;
        this.f11706c = constraintLayout2;
        this.f11707d = constraintLayout3;
        this.e = guideline;
        this.f = appCompatImageView;
        this.g = progressBar;
        this.h = fontTextView2;
        this.i = fontTextView3;
        this.j = fontTextView4;
        this.k = fontTextView5;
        this.l = fontTextView6;
        this.m = fontTextView7;
        this.n = fontTextView8;
        this.o = webView;
    }

    public ConstraintLayout a() {
        return this.p;
    }

    public static ka a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static ka a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cr, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static ka a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.bf;
            FontTextView fontTextView = (FontTextView) view.findViewById(i);
            if (fontTextView != null) {
                i = b.f.dU;
                ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                if (constraintLayout != null) {
                    i = b.f.ep;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout2 != null) {
                        i = b.f.hT;
                        Guideline guideline = (Guideline) view.findViewById(i);
                        if (guideline != null) {
                            i = b.f.iJ;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                            if (appCompatImageView != null) {
                                i = b.f.kX;
                                ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                                if (progressBar != null) {
                                    i = b.f.nR;
                                    FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                    if (fontTextView2 != null) {
                                        i = b.f.pR;
                                        FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                        if (fontTextView3 != null) {
                                            i = b.f.pS;
                                            FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                            if (fontTextView4 != null) {
                                                i = b.f.pT;
                                                FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                                if (fontTextView5 != null) {
                                                    i = b.f.pU;
                                                    FontTextView fontTextView6 = (FontTextView) view.findViewById(i);
                                                    if (fontTextView6 != null) {
                                                        i = b.f.pV;
                                                        FontTextView fontTextView7 = (FontTextView) view.findViewById(i);
                                                        if (fontTextView7 != null) {
                                                            i = b.f.qr;
                                                            FontTextView fontTextView8 = (FontTextView) view.findViewById(i);
                                                            if (fontTextView8 != null) {
                                                                i = b.f.uD;
                                                                WebView webView = (WebView) view.findViewById(i);
                                                                if (webView != null) {
                                                                    return new ka((ConstraintLayout) view, imageView, fontTextView, constraintLayout, constraintLayout2, guideline, appCompatImageView, progressBar, fontTextView2, fontTextView3, fontTextView4, fontTextView5, fontTextView6, fontTextView7, fontTextView8, webView);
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
