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
public final class lx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f11891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f11892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f11893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11894d;
    public final FontTextView e;
    public final FontTextView f;
    public final TextView g;
    public final View h;
    private final ConstraintLayout i;

    private lx(ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, TextView textView, View view) {
        this.i = constraintLayout;
        this.f11891a = linearLayout;
        this.f11892b = linearLayout2;
        this.f11893c = fontTextView;
        this.f11894d = fontTextView2;
        this.e = fontTextView3;
        this.f = fontTextView4;
        this.g = textView;
        this.h = view;
    }

    public ConstraintLayout a() {
        return this.i;
    }

    public static lx a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static lx a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.df, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static lx a(View view) {
        View viewFindViewById;
        int i = b.f.ea;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = b.f.eA;
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
            if (linearLayout2 != null) {
                i = b.f.oK;
                FontTextView fontTextView = (FontTextView) view.findViewById(i);
                if (fontTextView != null) {
                    i = b.f.rA;
                    FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                    if (fontTextView2 != null) {
                        i = b.f.rD;
                        FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                        if (fontTextView3 != null) {
                            i = b.f.ss;
                            FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                            if (fontTextView4 != null) {
                                i = b.f.tc;
                                TextView textView = (TextView) view.findViewById(i);
                                if (textView != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                                    return new lx((ConstraintLayout) view, linearLayout, linearLayout2, fontTextView, fontTextView2, fontTextView3, fontTextView4, textView, viewFindViewById);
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
