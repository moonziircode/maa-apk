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
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f16481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontButton f16482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatTextView f16483d;
    public final ConstraintLayout e;
    public final TextView f;
    public final TextView g;
    private final CardView h;

    private c(CardView cardView, LinearLayout linearLayout, LinearLayout linearLayout2, FontButton fontButton, AppCompatTextView appCompatTextView, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.h = cardView;
        this.f16480a = linearLayout;
        this.f16481b = linearLayout2;
        this.f16482c = fontButton;
        this.f16483d = appCompatTextView;
        this.e = constraintLayout;
        this.f = textView;
        this.g = textView2;
    }

    public CardView a() {
        return this.h;
    }

    public static c a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static c a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(a.c.f16460d, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static c a(View view) {
        int i = a.b.f16454b;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = a.b.f16455c;
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
            if (linearLayout2 != null) {
                i = a.b.f16456d;
                FontButton fontButton = (FontButton) view.findViewById(i);
                if (fontButton != null) {
                    i = a.b.ap;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(i);
                    if (appCompatTextView != null) {
                        i = a.b.aq;
                        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                        if (constraintLayout != null) {
                            i = a.b.aL;
                            TextView textView = (TextView) view.findViewById(i);
                            if (textView != null) {
                                i = a.b.aM;
                                TextView textView2 = (TextView) view.findViewById(i);
                                if (textView2 != null) {
                                    return new c((CardView) view, linearLayout, linearLayout2, fontButton, appCompatTextView, constraintLayout, textView, textView2);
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
