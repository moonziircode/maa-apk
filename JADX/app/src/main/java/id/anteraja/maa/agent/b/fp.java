package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class fp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontTextView f11428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11431d;
    public final ConstraintLayout e;
    public final ScrollView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final TextView k;
    public final FontTextView l;
    public final TextView m;
    public final FontTextView n;
    public final TextView o;
    public final TextView p;
    public final FontTextView q;
    public final View r;
    private final LinearLayout s;

    private fp(LinearLayout linearLayout, FontTextView fontTextView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ScrollView scrollView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, FontTextView fontTextView2, TextView textView6, FontTextView fontTextView3, TextView textView7, TextView textView8, FontTextView fontTextView4, View view) {
        this.s = linearLayout;
        this.f11428a = fontTextView;
        this.f11429b = constraintLayout;
        this.f11430c = constraintLayout2;
        this.f11431d = constraintLayout3;
        this.e = constraintLayout4;
        this.f = scrollView;
        this.g = textView;
        this.h = textView2;
        this.i = textView3;
        this.j = textView4;
        this.k = textView5;
        this.l = fontTextView2;
        this.m = textView6;
        this.n = fontTextView3;
        this.o = textView7;
        this.p = textView8;
        this.q = fontTextView4;
        this.r = view;
    }

    public LinearLayout a() {
        return this.s;
    }

    public static fp a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static fp a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.aT, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static fp a(View view) {
        View viewFindViewById;
        int i = b.f.aM;
        FontTextView fontTextView = (FontTextView) view.findViewById(i);
        if (fontTextView != null) {
            i = b.f.dm;
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout != null) {
                i = b.f.dJ;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                if (constraintLayout2 != null) {
                    i = b.f.eA;
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout3 != null) {
                        i = b.f.eM;
                        ConstraintLayout constraintLayout4 = (ConstraintLayout) view.findViewById(i);
                        if (constraintLayout4 != null) {
                            i = b.f.mO;
                            ScrollView scrollView = (ScrollView) view.findViewById(i);
                            if (scrollView != null) {
                                i = b.f.oF;
                                TextView textView = (TextView) view.findViewById(i);
                                if (textView != null) {
                                    i = b.f.oM;
                                    TextView textView2 = (TextView) view.findViewById(i);
                                    if (textView2 != null) {
                                        i = b.f.oN;
                                        TextView textView3 = (TextView) view.findViewById(i);
                                        if (textView3 != null) {
                                            i = b.f.oO;
                                            TextView textView4 = (TextView) view.findViewById(i);
                                            if (textView4 != null) {
                                                i = b.f.oP;
                                                TextView textView5 = (TextView) view.findViewById(i);
                                                if (textView5 != null) {
                                                    i = b.f.pv;
                                                    FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                                    if (fontTextView2 != null) {
                                                        i = b.f.pP;
                                                        TextView textView6 = (TextView) view.findViewById(i);
                                                        if (textView6 != null) {
                                                            i = b.f.rW;
                                                            FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                                            if (fontTextView3 != null) {
                                                                i = b.f.sr;
                                                                TextView textView7 = (TextView) view.findViewById(i);
                                                                if (textView7 != null) {
                                                                    i = b.f.sY;
                                                                    TextView textView8 = (TextView) view.findViewById(i);
                                                                    if (textView8 != null) {
                                                                        i = b.f.tc;
                                                                        FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                                                        if (fontTextView4 != null && (viewFindViewById = view.findViewById((i = b.f.uq))) != null) {
                                                                            return new fp((LinearLayout) view, fontTextView, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, scrollView, textView, textView2, textView3, textView4, textView5, fontTextView2, textView6, fontTextView3, textView7, textView8, fontTextView4, viewFindViewById);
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
