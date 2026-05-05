package id.anteraja.maa.common.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.common.a;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f16476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f16477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontButton f16478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f16479d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final FontEditText g;
    public final FontEditText h;
    public final FontEditText i;
    public final FrameLayout j;
    public final Guideline k;
    public final ImageView l;
    public final ProgressBar m;
    public final ScrollView n;
    public final TextInputLayout o;
    public final TextInputLayout p;
    public final TextInputLayout q;
    public final FontTextView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final FontTextView x;
    public final View y;
    private final ConstraintLayout z;

    private b(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, FontButton fontButton, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, FontEditText fontEditText, FontEditText fontEditText2, FontEditText fontEditText3, FrameLayout frameLayout, Guideline guideline, ImageView imageView3, ProgressBar progressBar, ScrollView scrollView, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, FontTextView fontTextView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, FontTextView fontTextView2, View view) {
        this.z = constraintLayout;
        this.f16476a = imageView;
        this.f16477b = imageView2;
        this.f16478c = fontButton;
        this.f16479d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = constraintLayout4;
        this.g = fontEditText;
        this.h = fontEditText2;
        this.i = fontEditText3;
        this.j = frameLayout;
        this.k = guideline;
        this.l = imageView3;
        this.m = progressBar;
        this.n = scrollView;
        this.o = textInputLayout;
        this.p = textInputLayout2;
        this.q = textInputLayout3;
        this.r = fontTextView;
        this.s = textView;
        this.t = textView2;
        this.u = textView3;
        this.v = textView4;
        this.w = textView5;
        this.x = fontTextView2;
        this.y = view;
    }

    public ConstraintLayout a() {
        return this.z;
    }

    public static b a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static b a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(a.c.f16458b, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static b a(View view) {
        View viewFindViewById;
        int i = a.b.e;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = a.b.g;
            ImageView imageView2 = (ImageView) view.findViewById(i);
            if (imageView2 != null) {
                i = a.b.h;
                FontButton fontButton = (FontButton) view.findViewById(i);
                if (fontButton != null) {
                    i = a.b.D;
                    ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout != null) {
                        i = a.b.E;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                        if (constraintLayout2 != null) {
                            i = a.b.F;
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(i);
                            if (constraintLayout3 != null) {
                                i = a.b.L;
                                FontEditText fontEditText = (FontEditText) view.findViewById(i);
                                if (fontEditText != null) {
                                    i = a.b.N;
                                    FontEditText fontEditText2 = (FontEditText) view.findViewById(i);
                                    if (fontEditText2 != null) {
                                        i = a.b.P;
                                        FontEditText fontEditText3 = (FontEditText) view.findViewById(i);
                                        if (fontEditText3 != null) {
                                            i = a.b.T;
                                            FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
                                            if (frameLayout != null) {
                                                i = a.b.af;
                                                Guideline guideline = (Guideline) view.findViewById(i);
                                                if (guideline != null) {
                                                    i = a.b.ag;
                                                    ImageView imageView3 = (ImageView) view.findViewById(i);
                                                    if (imageView3 != null) {
                                                        i = a.b.at;
                                                        ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                                                        if (progressBar != null) {
                                                            i = a.b.aw;
                                                            ScrollView scrollView = (ScrollView) view.findViewById(i);
                                                            if (scrollView != null) {
                                                                i = a.b.ax;
                                                                TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(i);
                                                                if (textInputLayout != null) {
                                                                    i = a.b.az;
                                                                    TextInputLayout textInputLayout2 = (TextInputLayout) view.findViewById(i);
                                                                    if (textInputLayout2 != null) {
                                                                        i = a.b.aA;
                                                                        TextInputLayout textInputLayout3 = (TextInputLayout) view.findViewById(i);
                                                                        if (textInputLayout3 != null) {
                                                                            i = a.b.aB;
                                                                            FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                                                            if (fontTextView != null) {
                                                                                i = a.b.aJ;
                                                                                TextView textView = (TextView) view.findViewById(i);
                                                                                if (textView != null) {
                                                                                    i = a.b.aK;
                                                                                    TextView textView2 = (TextView) view.findViewById(i);
                                                                                    if (textView2 != null) {
                                                                                        i = a.b.aN;
                                                                                        TextView textView3 = (TextView) view.findViewById(i);
                                                                                        if (textView3 != null) {
                                                                                            i = a.b.aO;
                                                                                            TextView textView4 = (TextView) view.findViewById(i);
                                                                                            if (textView4 != null) {
                                                                                                i = a.b.aR;
                                                                                                TextView textView5 = (TextView) view.findViewById(i);
                                                                                                if (textView5 != null) {
                                                                                                    i = a.b.bd;
                                                                                                    FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                                                                                    if (fontTextView2 != null && (viewFindViewById = view.findViewById((i = a.b.bk))) != null) {
                                                                                                        return new b((ConstraintLayout) view, imageView, imageView2, fontButton, constraintLayout, constraintLayout2, constraintLayout3, fontEditText, fontEditText2, fontEditText3, frameLayout, guideline, imageView3, progressBar, scrollView, textInputLayout, textInputLayout2, textInputLayout3, fontTextView, textView, textView2, textView3, textView4, textView5, fontTextView2, viewFindViewById);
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
