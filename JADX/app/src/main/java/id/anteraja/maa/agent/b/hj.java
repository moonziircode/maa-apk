package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f11538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoordinatorLayout f11540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontEditText f11541d;
    public final FontEditText e;
    public final FontEditText f;
    public final FontEditText g;
    public final FontTextView h;
    public final ProgressBar i;
    public final TextInputLayout j;
    public final TextInputLayout k;
    public final TextInputLayout l;
    public final TextInputLayout m;
    public final TextView n;
    public final TextView o;
    public final TextView p;
    public final View q;
    private final ConstraintLayout r;

    private hj(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, CoordinatorLayout coordinatorLayout, FontEditText fontEditText, FontEditText fontEditText2, FontEditText fontEditText3, FontEditText fontEditText4, FontTextView fontTextView, ProgressBar progressBar, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, TextView textView, TextView textView2, TextView textView3, View view) {
        this.r = constraintLayout;
        this.f11538a = constraintLayout2;
        this.f11539b = constraintLayout3;
        this.f11540c = coordinatorLayout;
        this.f11541d = fontEditText;
        this.e = fontEditText2;
        this.f = fontEditText3;
        this.g = fontEditText4;
        this.h = fontTextView;
        this.i = progressBar;
        this.j = textInputLayout;
        this.k = textInputLayout2;
        this.l = textInputLayout3;
        this.m = textInputLayout4;
        this.n = textView;
        this.o = textView2;
        this.p = textView3;
        this.q = view;
    }

    public ConstraintLayout a() {
        return this.r;
    }

    public static hj a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static hj a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.bD, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static hj a(View view) {
        View viewFindViewById;
        int i = b.f.bF;
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
        if (constraintLayout != null) {
            ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
            i = b.f.eO;
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
            if (coordinatorLayout != null) {
                i = b.f.fF;
                FontEditText fontEditText = (FontEditText) view.findViewById(i);
                if (fontEditText != null) {
                    i = b.f.fG;
                    FontEditText fontEditText2 = (FontEditText) view.findViewById(i);
                    if (fontEditText2 != null) {
                        i = b.f.fW;
                        FontEditText fontEditText3 = (FontEditText) view.findViewById(i);
                        if (fontEditText3 != null) {
                            i = b.f.fZ;
                            FontEditText fontEditText4 = (FontEditText) view.findViewById(i);
                            if (fontEditText4 != null) {
                                i = b.f.gS;
                                FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                if (fontTextView != null) {
                                    i = b.f.kX;
                                    ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                                    if (progressBar != null) {
                                        i = b.f.nh;
                                        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(i);
                                        if (textInputLayout != null) {
                                            i = b.f.nl;
                                            TextInputLayout textInputLayout2 = (TextInputLayout) view.findViewById(i);
                                            if (textInputLayout2 != null) {
                                                i = b.f.nz;
                                                TextInputLayout textInputLayout3 = (TextInputLayout) view.findViewById(i);
                                                if (textInputLayout3 != null) {
                                                    i = b.f.nC;
                                                    TextInputLayout textInputLayout4 = (TextInputLayout) view.findViewById(i);
                                                    if (textInputLayout4 != null) {
                                                        i = b.f.sA;
                                                        TextView textView = (TextView) view.findViewById(i);
                                                        if (textView != null) {
                                                            i = b.f.sQ;
                                                            TextView textView2 = (TextView) view.findViewById(i);
                                                            if (textView2 != null) {
                                                                i = b.f.tI;
                                                                TextView textView3 = (TextView) view.findViewById(i);
                                                                if (textView3 != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                                                                    return new hj(constraintLayout2, constraintLayout, constraintLayout2, coordinatorLayout, fontEditText, fontEditText2, fontEditText3, fontEditText4, fontTextView, progressBar, textInputLayout, textInputLayout2, textInputLayout3, textInputLayout4, textView, textView2, textView3, viewFindViewById);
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
