package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class kx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f11809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f11810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f11811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11812d;
    public final CoordinatorLayout e;
    public final TextInputEditText f;
    public final Guideline g;
    public final ProgressBar h;
    public final PreviewView i;
    public final TextInputLayout j;
    public final TabLayout k;
    public final FontTextView l;
    public final ViewPager2 m;
    private final ConstraintLayout n;

    private kx(ConstraintLayout constraintLayout, FontButton fontButton, ImageView imageView, ImageView imageView2, FontButton fontButton2, CoordinatorLayout coordinatorLayout, TextInputEditText textInputEditText, Guideline guideline, ProgressBar progressBar, PreviewView previewView, TextInputLayout textInputLayout, TabLayout tabLayout, FontTextView fontTextView, ViewPager2 viewPager2) {
        this.n = constraintLayout;
        this.f11809a = fontButton;
        this.f11810b = imageView;
        this.f11811c = imageView2;
        this.f11812d = fontButton2;
        this.e = coordinatorLayout;
        this.f = textInputEditText;
        this.g = guideline;
        this.h = progressBar;
        this.i = previewView;
        this.j = textInputLayout;
        this.k = tabLayout;
        this.l = fontTextView;
        this.m = viewPager2;
    }

    public ConstraintLayout a() {
        return this.n;
    }

    public static kx a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cJ, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static kx a(View view) {
        int i = b.f.ax;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = b.f.aA;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                i = b.f.br;
                ImageView imageView2 = (ImageView) view.findViewById(i);
                if (imageView2 != null) {
                    i = b.f.bF;
                    FontButton fontButton2 = (FontButton) view.findViewById(i);
                    if (fontButton2 != null) {
                        i = b.f.eO;
                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
                        if (coordinatorLayout != null) {
                            i = b.f.fy;
                            TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(i);
                            if (textInputEditText != null) {
                                i = b.f.hH;
                                Guideline guideline = (Guideline) view.findViewById(i);
                                if (guideline != null) {
                                    i = b.f.kX;
                                    ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                                    if (progressBar != null) {
                                        i = b.f.lr;
                                        PreviewView previewView = (PreviewView) view.findViewById(i);
                                        if (previewView != null) {
                                            i = b.f.nb;
                                            TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(i);
                                            if (textInputLayout != null) {
                                                i = b.f.nO;
                                                TabLayout tabLayout = (TabLayout) view.findViewById(i);
                                                if (tabLayout != null) {
                                                    i = b.f.nQ;
                                                    FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                                    if (fontTextView != null) {
                                                        i = b.f.uC;
                                                        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(i);
                                                        if (viewPager2 != null) {
                                                            return new kx((ConstraintLayout) view, fontButton, imageView, imageView2, fontButton2, coordinatorLayout, textInputEditText, guideline, progressBar, previewView, textInputLayout, tabLayout, fontTextView, viewPager2);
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
