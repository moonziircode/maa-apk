package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ln {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f11859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoordinatorLayout f11861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11862d;
    public final ProgressBar e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final TextView k;
    public final TextView l;
    public final View m;
    private final ConstraintLayout n;

    private ln(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, CoordinatorLayout coordinatorLayout, FontTextView fontTextView, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, View view) {
        this.n = constraintLayout;
        this.f11859a = constraintLayout2;
        this.f11860b = constraintLayout3;
        this.f11861c = coordinatorLayout;
        this.f11862d = fontTextView;
        this.e = progressBar;
        this.f = textView;
        this.g = textView2;
        this.h = textView3;
        this.i = textView4;
        this.j = textView5;
        this.k = textView6;
        this.l = textView7;
        this.m = view;
    }

    public ConstraintLayout a() {
        return this.n;
    }

    public static ln a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static ln a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cW, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static ln a(View view) {
        View viewFindViewById;
        int i = b.f.bF;
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
        if (constraintLayout != null) {
            ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
            i = b.f.eO;
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
            if (coordinatorLayout != null) {
                i = b.f.gS;
                FontTextView fontTextView = (FontTextView) view.findViewById(i);
                if (fontTextView != null) {
                    i = b.f.kX;
                    ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                    if (progressBar != null) {
                        i = b.f.qP;
                        TextView textView = (TextView) view.findViewById(i);
                        if (textView != null) {
                            i = b.f.qQ;
                            TextView textView2 = (TextView) view.findViewById(i);
                            if (textView2 != null) {
                                i = b.f.sQ;
                                TextView textView3 = (TextView) view.findViewById(i);
                                if (textView3 != null) {
                                    i = b.f.th;
                                    TextView textView4 = (TextView) view.findViewById(i);
                                    if (textView4 != null) {
                                        i = b.f.ti;
                                        TextView textView5 = (TextView) view.findViewById(i);
                                        if (textView5 != null) {
                                            i = b.f.tj;
                                            TextView textView6 = (TextView) view.findViewById(i);
                                            if (textView6 != null) {
                                                i = b.f.tk;
                                                TextView textView7 = (TextView) view.findViewById(i);
                                                if (textView7 != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                                                    return new ln(constraintLayout2, constraintLayout, constraintLayout2, coordinatorLayout, fontTextView, progressBar, textView, textView2, textView3, textView4, textView5, textView6, textView7, viewFindViewById);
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
