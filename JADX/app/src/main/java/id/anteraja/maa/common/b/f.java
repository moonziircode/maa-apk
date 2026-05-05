package id.anteraja.maa.common.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import id.anteraja.maa.common.a;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f16490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontButton f16491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoordinatorLayout f16492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Guideline f16493d;
    public final AppCompatImageView e;
    public final FontTextView f;
    public final ConstraintLayout g;
    public final ProgressBar h;
    private final CardView i;

    private f(CardView cardView, FontButton fontButton, FontButton fontButton2, CoordinatorLayout coordinatorLayout, Guideline guideline, AppCompatImageView appCompatImageView, FontTextView fontTextView, ConstraintLayout constraintLayout, ProgressBar progressBar) {
        this.i = cardView;
        this.f16490a = fontButton;
        this.f16491b = fontButton2;
        this.f16492c = coordinatorLayout;
        this.f16493d = guideline;
        this.e = appCompatImageView;
        this.f = fontTextView;
        this.g = constraintLayout;
        this.h = progressBar;
    }

    public CardView a() {
        return this.i;
    }

    public static f a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(a.c.y, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static f a(View view) {
        int i = a.b.k;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = a.b.m;
            FontButton fontButton2 = (FontButton) view.findViewById(i);
            if (fontButton2 != null) {
                i = a.b.G;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
                if (coordinatorLayout != null) {
                    i = a.b.ae;
                    Guideline guideline = (Guideline) view.findViewById(i);
                    if (guideline != null) {
                        i = a.b.al;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                        if (appCompatImageView != null) {
                            i = a.b.ap;
                            FontTextView fontTextView = (FontTextView) view.findViewById(i);
                            if (fontTextView != null) {
                                i = a.b.aq;
                                ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                                if (constraintLayout != null) {
                                    i = a.b.at;
                                    ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                                    if (progressBar != null) {
                                        return new f((CardView) view, fontButton, fontButton2, coordinatorLayout, guideline, appCompatImageView, fontTextView, constraintLayout, progressBar);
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
