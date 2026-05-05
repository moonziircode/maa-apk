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
public final class fq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f11432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11435d;
    public final ScrollView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final FontTextView j;
    public final View k;
    private final LinearLayout l;

    private fq(LinearLayout linearLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ScrollView scrollView, TextView textView, TextView textView2, TextView textView3, TextView textView4, FontTextView fontTextView, View view) {
        this.l = linearLayout;
        this.f11432a = constraintLayout;
        this.f11433b = constraintLayout2;
        this.f11434c = constraintLayout3;
        this.f11435d = constraintLayout4;
        this.e = scrollView;
        this.f = textView;
        this.g = textView2;
        this.h = textView3;
        this.i = textView4;
        this.j = fontTextView;
        this.k = view;
    }

    public LinearLayout a() {
        return this.l;
    }

    public static fq a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static fq a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.aU, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static fq a(View view) {
        View viewFindViewById;
        int i = b.f.dX;
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
        if (constraintLayout != null) {
            i = b.f.ef;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout2 != null) {
                i = b.f.eg;
                ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(i);
                if (constraintLayout3 != null) {
                    i = b.f.er;
                    ConstraintLayout constraintLayout4 = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout4 != null) {
                        i = b.f.mO;
                        ScrollView scrollView = (ScrollView) view.findViewById(i);
                        if (scrollView != null) {
                            i = b.f.oF;
                            TextView textView = (TextView) view.findViewById(i);
                            if (textView != null) {
                                i = b.f.pP;
                                TextView textView2 = (TextView) view.findViewById(i);
                                if (textView2 != null) {
                                    i = b.f.rt;
                                    TextView textView3 = (TextView) view.findViewById(i);
                                    if (textView3 != null) {
                                        i = b.f.sd;
                                        TextView textView4 = (TextView) view.findViewById(i);
                                        if (textView4 != null) {
                                            i = b.f.tc;
                                            FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                            if (fontTextView != null && (viewFindViewById = view.findViewById((i = b.f.uq))) != null) {
                                                return new fq((LinearLayout) view, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, scrollView, textView, textView2, textView3, textView4, fontTextView, viewFindViewById);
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
