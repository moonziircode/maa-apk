package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class lh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f11836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f11837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11838d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final FontEditText g;
    public final FontEditText h;
    public final FrameLayout i;
    public final Guideline j;
    public final ImageView k;
    public final ImageView l;
    public final ProgressBar m;
    public final TextInputLayout n;
    public final TextInputLayout o;
    public final FontTextView p;
    public final FontTextView q;
    public final FontTextView r;
    public final FontTextView s;
    public final FontTextView t;
    public final FontTextView u;
    public final FontTextView v;
    public final FontTextView w;
    public final View x;
    private final ConstraintLayout y;

    private lh(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, FontButton fontButton, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FontEditText fontEditText, FontEditText fontEditText2, FrameLayout frameLayout, Guideline guideline, ImageView imageView4, ImageView imageView5, ProgressBar progressBar, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8, View view) {
        this.y = constraintLayout;
        this.f11835a = imageView;
        this.f11836b = imageView2;
        this.f11837c = imageView3;
        this.f11838d = fontButton;
        this.e = constraintLayout2;
        this.f = constraintLayout3;
        this.g = fontEditText;
        this.h = fontEditText2;
        this.i = frameLayout;
        this.j = guideline;
        this.k = imageView4;
        this.l = imageView5;
        this.m = progressBar;
        this.n = textInputLayout;
        this.o = textInputLayout2;
        this.p = fontTextView;
        this.q = fontTextView2;
        this.r = fontTextView3;
        this.s = fontTextView4;
        this.t = fontTextView5;
        this.u = fontTextView6;
        this.v = fontTextView7;
        this.w = fontTextView8;
        this.x = view;
    }

    public ConstraintLayout a() {
        return this.y;
    }

    public static lh a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static lh a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cQ, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static lh a(View view) {
        View viewFindViewById;
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.aJ;
            ImageView imageView2 = (ImageView) view.findViewById(i);
            if (imageView2 != null) {
                i = b.f.aK;
                ImageView imageView3 = (ImageView) view.findViewById(i);
                if (imageView3 != null) {
                    i = b.f.aM;
                    FontButton fontButton = (FontButton) view.findViewById(i);
                    if (fontButton != null) {
                        i = b.f.dd;
                        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                        if (constraintLayout != null) {
                            i = b.f.dz;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                            if (constraintLayout2 != null) {
                                i = b.f.fJ;
                                FontEditText fontEditText = (FontEditText) view.findViewById(i);
                                if (fontEditText != null) {
                                    i = b.f.fR;
                                    FontEditText fontEditText2 = (FontEditText) view.findViewById(i);
                                    if (fontEditText2 != null) {
                                        i = b.f.gb;
                                        FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
                                        if (frameLayout != null) {
                                            i = b.f.hK;
                                            Guideline guideline = (Guideline) view.findViewById(i);
                                            if (guideline != null) {
                                                i = b.f.jJ;
                                                ImageView imageView4 = (ImageView) view.findViewById(i);
                                                if (imageView4 != null) {
                                                    i = b.f.jM;
                                                    ImageView imageView5 = (ImageView) view.findViewById(i);
                                                    if (imageView5 != null) {
                                                        i = b.f.kX;
                                                        ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                                                        if (progressBar != null) {
                                                            i = b.f.no;
                                                            TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(i);
                                                            if (textInputLayout != null) {
                                                                i = b.f.nx;
                                                                TextInputLayout textInputLayout2 = (TextInputLayout) view.findViewById(i);
                                                                if (textInputLayout2 != null) {
                                                                    i = b.f.nQ;
                                                                    FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                                                    if (fontTextView != null) {
                                                                        i = b.f.of;
                                                                        FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                                                        if (fontTextView2 != null) {
                                                                            i = b.f.oh;
                                                                            FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                                                            if (fontTextView3 != null) {
                                                                                i = b.f.on;
                                                                                FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                                                                if (fontTextView4 != null) {
                                                                                    i = b.f.oo;
                                                                                    FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                                                                    if (fontTextView5 != null) {
                                                                                        i = b.f.oR;
                                                                                        FontTextView fontTextView6 = (FontTextView) view.findViewById(i);
                                                                                        if (fontTextView6 != null) {
                                                                                            i = b.f.rG;
                                                                                            FontTextView fontTextView7 = (FontTextView) view.findViewById(i);
                                                                                            if (fontTextView7 != null) {
                                                                                                i = b.f.rU;
                                                                                                FontTextView fontTextView8 = (FontTextView) view.findViewById(i);
                                                                                                if (fontTextView8 != null && (viewFindViewById = view.findViewById((i = b.f.ug))) != null) {
                                                                                                    return new lh((ConstraintLayout) view, imageView, imageView2, imageView3, fontButton, constraintLayout, constraintLayout2, fontEditText, fontEditText2, frameLayout, guideline, imageView4, imageView5, progressBar, textInputLayout, textInputLayout2, fontTextView, fontTextView2, fontTextView3, fontTextView4, fontTextView5, fontTextView6, fontTextView7, fontTextView8, viewFindViewById);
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
