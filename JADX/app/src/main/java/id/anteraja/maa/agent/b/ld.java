package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ld {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontTextView f11820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontEditText f11821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontEditText f11822d;
    public final FontEditText e;
    public final FontEditText f;
    public final FontEditText g;
    public final FontTextView h;
    public final Guideline i;
    public final SwitchMaterial j;
    public final TextInputLayout k;
    public final TextInputLayout l;
    public final TextInputLayout m;
    public final TextInputLayout n;
    public final TextInputLayout o;
    public final FontTextView p;
    public final FontTextView q;
    public final FontTextView r;
    private final ConstraintLayout s;

    private ld(ConstraintLayout constraintLayout, ImageView imageView, FontTextView fontTextView, FontEditText fontEditText, FontEditText fontEditText2, FontEditText fontEditText3, FontEditText fontEditText4, FontEditText fontEditText5, FontTextView fontTextView2, Guideline guideline, SwitchMaterial switchMaterial, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, TextInputLayout textInputLayout5, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5) {
        this.s = constraintLayout;
        this.f11819a = imageView;
        this.f11820b = fontTextView;
        this.f11821c = fontEditText;
        this.f11822d = fontEditText2;
        this.e = fontEditText3;
        this.f = fontEditText4;
        this.g = fontEditText5;
        this.h = fontTextView2;
        this.i = guideline;
        this.j = switchMaterial;
        this.k = textInputLayout;
        this.l = textInputLayout2;
        this.m = textInputLayout3;
        this.n = textInputLayout4;
        this.o = textInputLayout5;
        this.p = fontTextView3;
        this.q = fontTextView4;
        this.r = fontTextView5;
    }

    public ConstraintLayout a() {
        return this.s;
    }

    public static ld a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static ld a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cM, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static ld a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.bf;
            FontTextView fontTextView = (FontTextView) view.findViewById(i);
            if (fontTextView != null) {
                i = b.f.fx;
                FontEditText fontEditText = (FontEditText) view.findViewById(i);
                if (fontEditText != null) {
                    i = b.f.fD;
                    FontEditText fontEditText2 = (FontEditText) view.findViewById(i);
                    if (fontEditText2 != null) {
                        i = b.f.fJ;
                        FontEditText fontEditText3 = (FontEditText) view.findViewById(i);
                        if (fontEditText3 != null) {
                            i = b.f.fN;
                            FontEditText fontEditText4 = (FontEditText) view.findViewById(i);
                            if (fontEditText4 != null) {
                                i = b.f.fP;
                                FontEditText fontEditText5 = (FontEditText) view.findViewById(i);
                                if (fontEditText5 != null) {
                                    i = b.f.gI;
                                    FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                    if (fontTextView2 != null) {
                                        i = b.f.hS;
                                        Guideline guideline = (Guideline) view.findViewById(i);
                                        if (guideline != null) {
                                            i = b.f.mB;
                                            SwitchMaterial switchMaterial = (SwitchMaterial) view.findViewById(i);
                                            if (switchMaterial != null) {
                                                i = b.f.na;
                                                TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(i);
                                                if (textInputLayout != null) {
                                                    i = b.f.nf;
                                                    TextInputLayout textInputLayout2 = (TextInputLayout) view.findViewById(i);
                                                    if (textInputLayout2 != null) {
                                                        i = b.f.no;
                                                        TextInputLayout textInputLayout3 = (TextInputLayout) view.findViewById(i);
                                                        if (textInputLayout3 != null) {
                                                            i = b.f.nu;
                                                            TextInputLayout textInputLayout4 = (TextInputLayout) view.findViewById(i);
                                                            if (textInputLayout4 != null) {
                                                                i = b.f.nv;
                                                                TextInputLayout textInputLayout5 = (TextInputLayout) view.findViewById(i);
                                                                if (textInputLayout5 != null) {
                                                                    i = b.f.nQ;
                                                                    FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                                                    if (fontTextView3 != null) {
                                                                        i = b.f.pW;
                                                                        FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                                                        if (fontTextView4 != null) {
                                                                            i = b.f.qa;
                                                                            FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                                                            if (fontTextView5 != null) {
                                                                                return new ld((ConstraintLayout) view, imageView, fontTextView, fontEditText, fontEditText2, fontEditText3, fontEditText4, fontEditText5, fontTextView2, guideline, switchMaterial, textInputLayout, textInputLayout2, textInputLayout3, textInputLayout4, textInputLayout5, fontTextView3, fontTextView4, fontTextView5);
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
