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
public final class lk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f11847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoordinatorLayout f11849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11850d;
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

    private lk(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, CoordinatorLayout coordinatorLayout, FontTextView fontTextView, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, View view) {
        this.n = constraintLayout;
        this.f11847a = constraintLayout2;
        this.f11848b = constraintLayout3;
        this.f11849c = coordinatorLayout;
        this.f11850d = fontTextView;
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

    public static lk a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static lk a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cT, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static lk a(View view) {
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
                        i = b.f.qQ;
                        TextView textView = (TextView) view.findViewById(i);
                        if (textView != null) {
                            i = b.f.sQ;
                            TextView textView2 = (TextView) view.findViewById(i);
                            if (textView2 != null) {
                                i = b.f.th;
                                TextView textView3 = (TextView) view.findViewById(i);
                                if (textView3 != null) {
                                    i = b.f.tj;
                                    TextView textView4 = (TextView) view.findViewById(i);
                                    if (textView4 != null) {
                                        i = b.f.tr;
                                        TextView textView5 = (TextView) view.findViewById(i);
                                        if (textView5 != null) {
                                            i = b.f.ts;
                                            TextView textView6 = (TextView) view.findViewById(i);
                                            if (textView6 != null) {
                                                i = b.f.tv;
                                                TextView textView7 = (TextView) view.findViewById(i);
                                                if (textView7 != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                                                    return new lk(constraintLayout2, constraintLayout, constraintLayout2, coordinatorLayout, fontTextView, progressBar, textView, textView2, textView3, textView4, textView5, textView6, textView7, viewFindViewById);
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
