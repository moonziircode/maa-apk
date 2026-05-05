package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ki {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontButton f11737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f11738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f11739d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final FontTextView i;
    public final ConstraintLayout j;
    public final ConstraintLayout k;
    public final ConstraintLayout l;
    private final ConstraintLayout m;

    private ki(ConstraintLayout constraintLayout, ImageView imageView, FontButton fontButton, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, FontTextView fontTextView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4) {
        this.m = constraintLayout;
        this.f11736a = imageView;
        this.f11737b = fontButton;
        this.f11738c = textView;
        this.f11739d = textView2;
        this.e = textView3;
        this.f = textView4;
        this.g = textView5;
        this.h = textView6;
        this.i = fontTextView;
        this.j = constraintLayout2;
        this.k = constraintLayout3;
        this.l = constraintLayout4;
    }

    public ConstraintLayout a() {
        return this.m;
    }

    public static ki a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static ki a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cz, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static ki a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.bF;
            FontButton fontButton = (FontButton) view.findViewById(i);
            if (fontButton != null) {
                i = b.f.mT;
                TextView textView = (TextView) view.findViewById(i);
                if (textView != null) {
                    i = b.f.mU;
                    TextView textView2 = (TextView) view.findViewById(i);
                    if (textView2 != null) {
                        i = b.f.mV;
                        TextView textView3 = (TextView) view.findViewById(i);
                        if (textView3 != null) {
                            i = b.f.mW;
                            TextView textView4 = (TextView) view.findViewById(i);
                            if (textView4 != null) {
                                i = b.f.mX;
                                TextView textView5 = (TextView) view.findViewById(i);
                                if (textView5 != null) {
                                    i = b.f.mY;
                                    TextView textView6 = (TextView) view.findViewById(i);
                                    if (textView6 != null) {
                                        i = b.f.nQ;
                                        FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                        if (fontTextView != null) {
                                            i = b.f.nS;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                                            if (constraintLayout != null) {
                                                i = b.f.nT;
                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                                                if (constraintLayout2 != null) {
                                                    i = b.f.nU;
                                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(i);
                                                    if (constraintLayout3 != null) {
                                                        return new ki((ConstraintLayout) view, imageView, fontButton, textView, textView2, textView3, textView4, textView5, textView6, fontTextView, constraintLayout, constraintLayout2, constraintLayout3);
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
