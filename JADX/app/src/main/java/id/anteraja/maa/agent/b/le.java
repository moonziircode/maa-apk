package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class le {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11826d;
    public final CoordinatorLayout e;
    public final AppCompatEditText f;
    public final FontTextView g;
    public final Guideline h;
    public final ProgressBar i;
    public final FontTextView j;
    public final PreviewView k;
    public final FontTextView l;
    public final View m;
    private final ConstraintLayout n;

    private le(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, CoordinatorLayout coordinatorLayout, AppCompatEditText appCompatEditText, FontTextView fontTextView, Guideline guideline, ProgressBar progressBar, FontTextView fontTextView2, PreviewView previewView, FontTextView fontTextView3, View view) {
        this.n = constraintLayout;
        this.f11823a = imageView;
        this.f11824b = constraintLayout2;
        this.f11825c = constraintLayout3;
        this.f11826d = constraintLayout4;
        this.e = coordinatorLayout;
        this.f = appCompatEditText;
        this.g = fontTextView;
        this.h = guideline;
        this.i = progressBar;
        this.j = fontTextView2;
        this.k = previewView;
        this.l = fontTextView3;
        this.m = view;
    }

    public ConstraintLayout a() {
        return this.n;
    }

    public static le a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static le a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cN, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static le a(View view) {
        View viewFindViewById;
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.bz;
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout != null) {
                i = b.f.dz;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                if (constraintLayout2 != null) {
                    i = b.f.dF;
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout3 != null) {
                        i = b.f.eO;
                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
                        if (coordinatorLayout != null) {
                            i = b.f.fB;
                            AppCompatEditText appCompatEditText = (AppCompatEditText) view.findViewById(i);
                            if (appCompatEditText != null) {
                                i = b.f.gS;
                                FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                if (fontTextView != null) {
                                    i = b.f.f11203id;
                                    Guideline guideline = (Guideline) view.findViewById(i);
                                    if (guideline != null) {
                                        i = b.f.kX;
                                        ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                                        if (progressBar != null) {
                                            i = b.f.lj;
                                            FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                            if (fontTextView2 != null) {
                                                i = b.f.lr;
                                                PreviewView previewView = (PreviewView) view.findViewById(i);
                                                if (previewView != null) {
                                                    i = b.f.nQ;
                                                    FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                                    if (fontTextView3 != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                                                        return new le((ConstraintLayout) view, imageView, constraintLayout, constraintLayout2, constraintLayout3, coordinatorLayout, appCompatEditText, fontTextView, guideline, progressBar, fontTextView2, previewView, fontTextView3, viewFindViewById);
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
