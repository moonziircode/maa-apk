package id.anteraja.maa.common.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.common.a;
import id.anteraja.maa.common.utils.ui.FontButton;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f16498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f16499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatTextView f16500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatTextView f16501d;
    public final AppCompatTextView e;
    public final ConstraintLayout f;
    public final TextView g;
    private final CardView h;

    private h(CardView cardView, FontButton fontButton, LinearLayout linearLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, ConstraintLayout constraintLayout, TextView textView) {
        this.h = cardView;
        this.f16498a = fontButton;
        this.f16499b = linearLayout;
        this.f16500c = appCompatTextView;
        this.f16501d = appCompatTextView2;
        this.e = appCompatTextView3;
        this.f = constraintLayout;
        this.g = textView;
    }

    public CardView a() {
        return this.h;
    }

    public static h a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static h a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(a.c.A, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static h a(View view) {
        int i = a.b.k;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = a.b.m;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
            if (linearLayout != null) {
                i = a.b.an;
                AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(i);
                if (appCompatTextView != null) {
                    i = a.b.ao;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) view.findViewById(i);
                    if (appCompatTextView2 != null) {
                        i = a.b.ap;
                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) view.findViewById(i);
                        if (appCompatTextView3 != null) {
                            i = a.b.aq;
                            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                            if (constraintLayout != null) {
                                i = a.b.aP;
                                TextView textView = (TextView) view.findViewById(i);
                                if (textView != null) {
                                    return new h((CardView) view, fontButton, linearLayout, appCompatTextView, appCompatTextView2, appCompatTextView3, constraintLayout, textView);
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
