package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontTextView f11464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CoordinatorLayout f11467d;
    public final FontTextView e;
    public final FontTextView f;
    public final FontTextView g;
    public final View h;
    private final ConstraintLayout i;

    private gi(ConstraintLayout constraintLayout, FontTextView fontTextView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, CoordinatorLayout coordinatorLayout, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, View view) {
        this.i = constraintLayout;
        this.f11464a = fontTextView;
        this.f11465b = constraintLayout2;
        this.f11466c = constraintLayout3;
        this.f11467d = coordinatorLayout;
        this.e = fontTextView2;
        this.f = fontTextView3;
        this.g = fontTextView4;
        this.h = view;
    }

    public ConstraintLayout a() {
        return this.i;
    }

    public static gi a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static gi a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.bl, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static gi a(View view) {
        View viewFindViewById;
        int i = b.f.aM;
        FontTextView fontTextView = (FontTextView) view.findViewById(i);
        if (fontTextView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = b.f.eo;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout2 != null) {
                i = b.f.eO;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
                if (coordinatorLayout != null) {
                    i = b.f.pm;
                    FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                    if (fontTextView2 != null) {
                        i = b.f.pC;
                        FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                        if (fontTextView3 != null) {
                            i = b.f.tc;
                            FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                            if (fontTextView4 != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                                return new gi(constraintLayout, fontTextView, constraintLayout, constraintLayout2, coordinatorLayout, fontTextView2, fontTextView3, fontTextView4, viewFindViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
