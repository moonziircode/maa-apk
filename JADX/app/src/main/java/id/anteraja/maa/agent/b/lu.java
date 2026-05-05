package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class lu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontTextView f11881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CoordinatorLayout f11884d;
    public final FontEditText e;
    public final FontTextView f;
    public final Guideline g;
    public final ProgressBar h;
    public final TextInputLayout i;
    public final TextView j;
    public final View k;
    private final ConstraintLayout l;

    private lu(ConstraintLayout constraintLayout, FontTextView fontTextView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, CoordinatorLayout coordinatorLayout, FontEditText fontEditText, FontTextView fontTextView2, Guideline guideline, ProgressBar progressBar, TextInputLayout textInputLayout, TextView textView, View view) {
        this.l = constraintLayout;
        this.f11881a = fontTextView;
        this.f11882b = constraintLayout2;
        this.f11883c = constraintLayout3;
        this.f11884d = coordinatorLayout;
        this.e = fontEditText;
        this.f = fontTextView2;
        this.g = guideline;
        this.h = progressBar;
        this.i = textInputLayout;
        this.j = textView;
        this.k = view;
    }

    public ConstraintLayout a() {
        return this.l;
    }

    public static lu a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.dc, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static lu a(View view) {
        View viewFindViewById;
        int i = b.f.aL;
        FontTextView fontTextView = (FontTextView) view.findViewById(i);
        if (fontTextView != null) {
            i = b.f.bF;
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout != null) {
                ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                i = b.f.eO;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
                if (coordinatorLayout != null) {
                    i = b.f.fK;
                    FontEditText fontEditText = (FontEditText) view.findViewById(i);
                    if (fontEditText != null) {
                        i = b.f.gS;
                        FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                        if (fontTextView2 != null) {
                            i = b.f.hB;
                            Guideline guideline = (Guideline) view.findViewById(i);
                            if (guideline != null) {
                                i = b.f.kX;
                                ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                                if (progressBar != null) {
                                    i = b.f.nq;
                                    TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(i);
                                    if (textInputLayout != null) {
                                        i = b.f.tc;
                                        TextView textView = (TextView) view.findViewById(i);
                                        if (textView != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                                            return new lu(constraintLayout2, fontTextView, constraintLayout, constraintLayout2, coordinatorLayout, fontEditText, fontTextView2, guideline, progressBar, textInputLayout, textView, viewFindViewById);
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
