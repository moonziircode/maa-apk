package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class kh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f11732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoordinatorLayout f11734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11735d;
    public final Guideline e;
    public final AppCompatImageView f;
    public final ProgressBar g;
    public final TextView h;
    public final TextView i;
    public final View j;
    private final ConstraintLayout k;

    private kh(ConstraintLayout constraintLayout, FontButton fontButton, ConstraintLayout constraintLayout2, CoordinatorLayout coordinatorLayout, FontTextView fontTextView, Guideline guideline, AppCompatImageView appCompatImageView, ProgressBar progressBar, TextView textView, TextView textView2, View view) {
        this.k = constraintLayout;
        this.f11732a = fontButton;
        this.f11733b = constraintLayout2;
        this.f11734c = coordinatorLayout;
        this.f11735d = fontTextView;
        this.e = guideline;
        this.f = appCompatImageView;
        this.g = progressBar;
        this.h = textView;
        this.i = textView2;
        this.j = view;
    }

    public ConstraintLayout a() {
        return this.k;
    }

    public static kh a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static kh a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cy, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static kh a(View view) {
        View viewFindViewById;
        int i = b.f.bg;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = b.f.bF;
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout != null) {
                i = b.f.eO;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
                if (coordinatorLayout != null) {
                    i = b.f.gS;
                    FontTextView fontTextView = (FontTextView) view.findViewById(i);
                    if (fontTextView != null) {
                        i = b.f.hB;
                        Guideline guideline = (Guideline) view.findViewById(i);
                        if (guideline != null) {
                            i = b.f.jR;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                            if (appCompatImageView != null) {
                                i = b.f.kX;
                                ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                                if (progressBar != null) {
                                    i = b.f.qX;
                                    TextView textView = (TextView) view.findViewById(i);
                                    if (textView != null) {
                                        i = b.f.tc;
                                        TextView textView2 = (TextView) view.findViewById(i);
                                        if (textView2 != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                                            return new kh((ConstraintLayout) view, fontButton, constraintLayout, coordinatorLayout, fontTextView, guideline, appCompatImageView, progressBar, textView, textView2, viewFindViewById);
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
