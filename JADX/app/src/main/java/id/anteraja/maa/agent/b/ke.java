package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ke {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f11720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Guideline f11722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11723d;
    public final FontTextView e;
    public final FontTextView f;
    public final View g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;
    public final FontTextView k;
    public final FontTextView l;
    private final ConstraintLayout m;

    private ke(ConstraintLayout constraintLayout, FontButton fontButton, ConstraintLayout constraintLayout2, Guideline guideline, AppCompatImageView appCompatImageView, FontTextView fontTextView, FontTextView fontTextView2, View view, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7) {
        this.m = constraintLayout;
        this.f11720a = fontButton;
        this.f11721b = constraintLayout2;
        this.f11722c = guideline;
        this.f11723d = appCompatImageView;
        this.e = fontTextView;
        this.f = fontTextView2;
        this.g = view;
        this.h = fontTextView3;
        this.i = fontTextView4;
        this.j = fontTextView5;
        this.k = fontTextView6;
        this.l = fontTextView7;
    }

    public ConstraintLayout a() {
        return this.m;
    }

    public static ke a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static ke a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cv, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static ke a(View view) {
        View viewFindViewById;
        int i = b.f.bf;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = b.f.dd;
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout != null) {
                i = b.f.hB;
                Guideline guideline = (Guideline) view.findViewById(i);
                if (guideline != null) {
                    i = b.f.iY;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                    if (appCompatImageView != null) {
                        i = b.f.jZ;
                        FontTextView fontTextView = (FontTextView) view.findViewById(i);
                        if (fontTextView != null) {
                            i = b.f.ka;
                            FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                            if (fontTextView2 != null && (viewFindViewById = view.findViewById((i = b.f.kw))) != null) {
                                i = b.f.oG;
                                FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                if (fontTextView3 != null) {
                                    i = b.f.pT;
                                    FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                    if (fontTextView4 != null) {
                                        i = b.f.pU;
                                        FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                        if (fontTextView5 != null) {
                                            i = b.f.sV;
                                            FontTextView fontTextView6 = (FontTextView) view.findViewById(i);
                                            if (fontTextView6 != null) {
                                                i = b.f.tM;
                                                FontTextView fontTextView7 = (FontTextView) view.findViewById(i);
                                                if (fontTextView7 != null) {
                                                    return new ke((ConstraintLayout) view, fontButton, constraintLayout, guideline, appCompatImageView, fontTextView, fontTextView2, viewFindViewById, fontTextView3, fontTextView4, fontTextView5, fontTextView6, fontTextView7);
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
