package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class gp {
    public final FontTextView A;
    private final ConstraintLayout B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontButton f11487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CardView f11489d;
    public final FontEditText e;
    public final FontEditText f;
    public final FontEditText g;
    public final FontEditText h;
    public final FontEditText i;
    public final FontEditText j;
    public final FontEditText k;
    public final Guideline l;
    public final ScrollView m;
    public final TextInputLayout n;
    public final TextInputLayout o;
    public final TextInputLayout p;
    public final TextInputLayout q;
    public final TextInputLayout r;
    public final TextInputLayout s;
    public final TextInputLayout t;
    public final ConstraintLayout u;
    public final FontTextView v;
    public final FontTextView w;
    public final FontTextView x;
    public final FontTextView y;
    public final FontTextView z;

    private gp(ConstraintLayout constraintLayout, ImageView imageView, FontButton fontButton, ConstraintLayout constraintLayout2, CardView cardView, FontEditText fontEditText, FontEditText fontEditText2, FontEditText fontEditText3, FontEditText fontEditText4, FontEditText fontEditText5, FontEditText fontEditText6, FontEditText fontEditText7, Guideline guideline, ScrollView scrollView, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, TextInputLayout textInputLayout5, TextInputLayout textInputLayout6, TextInputLayout textInputLayout7, ConstraintLayout constraintLayout3, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6) {
        this.B = constraintLayout;
        this.f11486a = imageView;
        this.f11487b = fontButton;
        this.f11488c = constraintLayout2;
        this.f11489d = cardView;
        this.e = fontEditText;
        this.f = fontEditText2;
        this.g = fontEditText3;
        this.h = fontEditText4;
        this.i = fontEditText5;
        this.j = fontEditText6;
        this.k = fontEditText7;
        this.l = guideline;
        this.m = scrollView;
        this.n = textInputLayout;
        this.o = textInputLayout2;
        this.p = textInputLayout3;
        this.q = textInputLayout4;
        this.r = textInputLayout5;
        this.s = textInputLayout6;
        this.t = textInputLayout7;
        this.u = constraintLayout3;
        this.v = fontTextView;
        this.w = fontTextView2;
        this.x = fontTextView3;
        this.y = fontTextView4;
        this.z = fontTextView5;
        this.A = fontTextView6;
    }

    public ConstraintLayout a() {
        return this.B;
    }

    public static gp a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static gp a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.bq, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static gp a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.bF;
            FontButton fontButton = (FontButton) view.findViewById(i);
            if (fontButton != null) {
                i = b.f.dq;
                ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                if (constraintLayout != null) {
                    i = b.f.eY;
                    CardView cardView = (CardView) view.findViewById(i);
                    if (cardView != null) {
                        i = b.f.fD;
                        FontEditText fontEditText = (FontEditText) view.findViewById(i);
                        if (fontEditText != null) {
                            i = b.f.fF;
                            FontEditText fontEditText2 = (FontEditText) view.findViewById(i);
                            if (fontEditText2 != null) {
                                i = b.f.fG;
                                FontEditText fontEditText3 = (FontEditText) view.findViewById(i);
                                if (fontEditText3 != null) {
                                    i = b.f.fW;
                                    FontEditText fontEditText4 = (FontEditText) view.findViewById(i);
                                    if (fontEditText4 != null) {
                                        i = b.f.fX;
                                        FontEditText fontEditText5 = (FontEditText) view.findViewById(i);
                                        if (fontEditText5 != null) {
                                            i = b.f.fY;
                                            FontEditText fontEditText6 = (FontEditText) view.findViewById(i);
                                            if (fontEditText6 != null) {
                                                i = b.f.fZ;
                                                FontEditText fontEditText7 = (FontEditText) view.findViewById(i);
                                                if (fontEditText7 != null) {
                                                    i = b.f.hB;
                                                    Guideline guideline = (Guideline) view.findViewById(i);
                                                    if (guideline != null) {
                                                        i = b.f.mP;
                                                        ScrollView scrollView = (ScrollView) view.findViewById(i);
                                                        if (scrollView != null) {
                                                            i = b.f.nf;
                                                            TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(i);
                                                            if (textInputLayout != null) {
                                                                i = b.f.nh;
                                                                TextInputLayout textInputLayout2 = (TextInputLayout) view.findViewById(i);
                                                                if (textInputLayout2 != null) {
                                                                    i = b.f.nl;
                                                                    TextInputLayout textInputLayout3 = (TextInputLayout) view.findViewById(i);
                                                                    if (textInputLayout3 != null) {
                                                                        i = b.f.nz;
                                                                        TextInputLayout textInputLayout4 = (TextInputLayout) view.findViewById(i);
                                                                        if (textInputLayout4 != null) {
                                                                            i = b.f.nA;
                                                                            TextInputLayout textInputLayout5 = (TextInputLayout) view.findViewById(i);
                                                                            if (textInputLayout5 != null) {
                                                                                i = b.f.nB;
                                                                                TextInputLayout textInputLayout6 = (TextInputLayout) view.findViewById(i);
                                                                                if (textInputLayout6 != null) {
                                                                                    i = b.f.nC;
                                                                                    TextInputLayout textInputLayout7 = (TextInputLayout) view.findViewById(i);
                                                                                    if (textInputLayout7 != null) {
                                                                                        i = b.f.nF;
                                                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                                                                                        if (constraintLayout2 != null) {
                                                                                            i = b.f.nR;
                                                                                            FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                                                                            if (fontTextView != null) {
                                                                                                i = b.f.ot;
                                                                                                FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                                                                                if (fontTextView2 != null) {
                                                                                                    i = b.f.pK;
                                                                                                    FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                                                                                    if (fontTextView3 != null) {
                                                                                                        i = b.f.qY;
                                                                                                        FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                                                                                        if (fontTextView4 != null) {
                                                                                                            i = b.f.qZ;
                                                                                                            FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                                                                                            if (fontTextView5 != null) {
                                                                                                                i = b.f.tC;
                                                                                                                FontTextView fontTextView6 = (FontTextView) view.findViewById(i);
                                                                                                                if (fontTextView6 != null) {
                                                                                                                    return new gp((ConstraintLayout) view, imageView, fontButton, constraintLayout, cardView, fontEditText, fontEditText2, fontEditText3, fontEditText4, fontEditText5, fontEditText6, fontEditText7, guideline, scrollView, textInputLayout, textInputLayout2, textInputLayout3, textInputLayout4, textInputLayout5, textInputLayout6, textInputLayout7, constraintLayout2, fontTextView, fontTextView2, fontTextView3, fontTextView4, fontTextView5, fontTextView6);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
