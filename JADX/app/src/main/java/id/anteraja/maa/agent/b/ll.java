package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ll {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f11851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoordinatorLayout f11852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f11853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ProgressBar f11854d;
    public final FontTextView e;
    public final FontTextView f;
    public final FontTextView g;
    public final View h;
    private final ConstraintLayout i;

    private ll(ConstraintLayout constraintLayout, FontButton fontButton, CoordinatorLayout coordinatorLayout, LinearLayout linearLayout, ProgressBar progressBar, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, View view) {
        this.i = constraintLayout;
        this.f11851a = fontButton;
        this.f11852b = coordinatorLayout;
        this.f11853c = linearLayout;
        this.f11854d = progressBar;
        this.e = fontTextView;
        this.f = fontTextView2;
        this.g = fontTextView3;
        this.h = view;
    }

    public ConstraintLayout a() {
        return this.i;
    }

    public static ll a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static ll a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cU, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static ll a(View view) {
        View viewFindViewById;
        int i = b.f.bF;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = b.f.eO;
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
            if (coordinatorLayout != null) {
                i = b.f.kG;
                LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                if (linearLayout != null) {
                    i = b.f.kX;
                    ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                    if (progressBar != null) {
                        i = b.f.tc;
                        FontTextView fontTextView = (FontTextView) view.findViewById(i);
                        if (fontTextView != null) {
                            i = b.f.tk;
                            FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                            if (fontTextView2 != null) {
                                i = b.f.tn;
                                FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                if (fontTextView3 != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                                    return new ll((ConstraintLayout) view, fontButton, coordinatorLayout, linearLayout, progressBar, fontTextView, fontTextView2, fontTextView3, viewFindViewById);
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
