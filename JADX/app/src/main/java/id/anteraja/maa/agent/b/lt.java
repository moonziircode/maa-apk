package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class lt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f11877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f11878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f11879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11880d;
    public final FontTextView e;
    public final FontTextView f;
    public final FontTextView g;
    public final FontTextView h;
    public final FontTextView i;
    public final TextView j;
    public final View k;
    private final ConstraintLayout l;

    private lt(ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, TextView textView, View view) {
        this.l = constraintLayout;
        this.f11877a = linearLayout;
        this.f11878b = linearLayout2;
        this.f11879c = linearLayout3;
        this.f11880d = fontTextView;
        this.e = fontTextView2;
        this.f = fontTextView3;
        this.g = fontTextView4;
        this.h = fontTextView5;
        this.i = fontTextView6;
        this.j = textView;
        this.k = view;
    }

    public ConstraintLayout a() {
        return this.l;
    }

    public static lt a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static lt a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.db, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static lt a(View view) {
        View viewFindViewById;
        int i = b.f.dI;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = b.f.dQ;
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
            if (linearLayout2 != null) {
                i = b.f.eb;
                LinearLayout linearLayout3 = (LinearLayout) view.findViewById(i);
                if (linearLayout3 != null) {
                    i = b.f.pN;
                    FontTextView fontTextView = (FontTextView) view.findViewById(i);
                    if (fontTextView != null) {
                        i = b.f.pO;
                        FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                        if (fontTextView2 != null) {
                            i = b.f.qE;
                            FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                            if (fontTextView3 != null) {
                                i = b.f.qF;
                                FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                if (fontTextView4 != null) {
                                    i = b.f.rB;
                                    FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                    if (fontTextView5 != null) {
                                        i = b.f.rC;
                                        FontTextView fontTextView6 = (FontTextView) view.findViewById(i);
                                        if (fontTextView6 != null) {
                                            i = b.f.tg;
                                            TextView textView = (TextView) view.findViewById(i);
                                            if (textView != null && (viewFindViewById = view.findViewById((i = b.f.tX))) != null) {
                                                return new lt((ConstraintLayout) view, linearLayout, linearLayout2, linearLayout3, fontTextView, fontTextView2, fontTextView3, fontTextView4, fontTextView5, fontTextView6, textView, viewFindViewById);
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
