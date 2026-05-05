package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class lv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontTextView f11886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontButton f11887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11888d;
    public final ConstraintLayout e;
    public final CoordinatorLayout f;
    public final FontEditText g;
    public final FontTextView h;
    public final PreviewView i;
    public final TabLayout j;
    public final FontTextView k;
    public final FontTextView l;
    public final FontTextView m;
    public final FontTextView n;
    public final ViewPager2 o;
    private final ConstraintLayout p;

    private lv(ConstraintLayout constraintLayout, ImageView imageView, FontTextView fontTextView, FontButton fontButton, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, CoordinatorLayout coordinatorLayout, FontEditText fontEditText, FontTextView fontTextView2, PreviewView previewView, TabLayout tabLayout, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, ViewPager2 viewPager2) {
        this.p = constraintLayout;
        this.f11885a = imageView;
        this.f11886b = fontTextView;
        this.f11887c = fontButton;
        this.f11888d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = coordinatorLayout;
        this.g = fontEditText;
        this.h = fontTextView2;
        this.i = previewView;
        this.j = tabLayout;
        this.k = fontTextView3;
        this.l = fontTextView4;
        this.m = fontTextView5;
        this.n = fontTextView6;
        this.o = viewPager2;
    }

    public ConstraintLayout a() {
        return this.p;
    }

    public static lv a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static lv a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.dd, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static lv a(View view) {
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
                        i = b.f.ej;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                        if (constraintLayout2 != null) {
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
                                            i = b.f.nO;
                                            TabLayout tabLayout = (TabLayout) view.findViewById(i);
                                            if (tabLayout != null) {
                                                i = b.f.nQ;
                                                FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                                if (fontTextView3 != null) {
                                                    i = b.f.qJ;
                                                    FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                                    if (fontTextView4 != null) {
                                                        i = b.f.sP;
                                                        FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                                        if (fontTextView5 != null) {
                                                            i = b.f.sQ;
                                                            FontTextView fontTextView6 = (FontTextView) view.findViewById(i);
                                                            if (fontTextView6 != null) {
                                                                i = b.f.uC;
                                                                ViewPager2 viewPager2 = (ViewPager2) view.findViewById(i);
                                                                if (viewPager2 != null) {
                                                                    return new lv((ConstraintLayout) view, imageView, fontTextView, fontButton, constraintLayout, constraintLayout2, coordinatorLayout, fontEditText, fontTextView2, previewView, tabLayout, fontTextView3, fontTextView4, fontTextView5, fontTextView6, viewPager2);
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
