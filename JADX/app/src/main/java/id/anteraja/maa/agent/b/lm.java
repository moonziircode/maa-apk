package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class lm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f11855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontButton f11856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11858d;
    public final FontTextView e;
    public final FontTextView f;
    public final FontTextView g;
    public final AppCompatImageView h;
    public final AppCompatImageView i;
    public final FontTextView j;
    public final RecyclerView k;
    public final View l;
    private final ConstraintLayout m;

    private lm(ConstraintLayout constraintLayout, FontButton fontButton, FontButton fontButton2, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, FontTextView fontTextView4, RecyclerView recyclerView, View view) {
        this.m = constraintLayout;
        this.f11855a = fontButton;
        this.f11856b = fontButton2;
        this.f11857c = constraintLayout2;
        this.f11858d = constraintLayout3;
        this.e = fontTextView;
        this.f = fontTextView2;
        this.g = fontTextView3;
        this.h = appCompatImageView;
        this.i = appCompatImageView2;
        this.j = fontTextView4;
        this.k = recyclerView;
        this.l = view;
    }

    public ConstraintLayout a() {
        return this.m;
    }

    public static lm a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static lm a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cV, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static lm a(View view) {
        View viewFindViewById;
        int i = b.f.bF;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = b.f.bG;
            FontButton fontButton2 = (FontButton) view.findViewById(i);
            if (fontButton2 != null) {
                i = b.f.dw;
                ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                if (constraintLayout != null) {
                    i = b.f.eI;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout2 != null) {
                        i = b.f.gv;
                        FontTextView fontTextView = (FontTextView) view.findViewById(i);
                        if (fontTextView != null) {
                            i = b.f.gx;
                            FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                            if (fontTextView2 != null) {
                                i = b.f.gy;
                                FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                if (fontTextView3 != null) {
                                    i = b.f.iY;
                                    AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                                    if (appCompatImageView != null) {
                                        i = b.f.iZ;
                                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) view.findViewById(i);
                                        if (appCompatImageView2 != null) {
                                            i = b.f.ki;
                                            FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                            if (fontTextView4 != null) {
                                                i = b.f.lU;
                                                RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                                                if (recyclerView != null && (viewFindViewById = view.findViewById((i = b.f.tY))) != null) {
                                                    return new lm((ConstraintLayout) view, fontButton, fontButton2, constraintLayout, constraintLayout2, fontTextView, fontTextView2, fontTextView3, appCompatImageView, appCompatImageView2, fontTextView4, recyclerView, viewFindViewById);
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
