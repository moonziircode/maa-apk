package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class gg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f11456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CheckBox f11457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CoordinatorLayout f11459d;
    public final LinearLayoutCompat e;
    public final ProgressBar f;
    public final RecyclerView g;
    public final FontTextView h;
    public final FontTextView i;
    public final View j;
    private final ConstraintLayout k;

    private gg(ConstraintLayout constraintLayout, FontButton fontButton, CheckBox checkBox, ConstraintLayout constraintLayout2, CoordinatorLayout coordinatorLayout, LinearLayoutCompat linearLayoutCompat, ProgressBar progressBar, RecyclerView recyclerView, FontTextView fontTextView, FontTextView fontTextView2, View view) {
        this.k = constraintLayout;
        this.f11456a = fontButton;
        this.f11457b = checkBox;
        this.f11458c = constraintLayout2;
        this.f11459d = coordinatorLayout;
        this.e = linearLayoutCompat;
        this.f = progressBar;
        this.g = recyclerView;
        this.h = fontTextView;
        this.i = fontTextView2;
        this.j = view;
    }

    public ConstraintLayout a() {
        return this.k;
    }

    public static gg a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static gg a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.bj, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static gg a(View view) {
        View viewFindViewById;
        int i = b.f.bF;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = b.f.cc;
            CheckBox checkBox = (CheckBox) view.findViewById(i);
            if (checkBox != null) {
                i = b.f.eH;
                ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                if (constraintLayout != null) {
                    i = b.f.eO;
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
                    if (coordinatorLayout != null) {
                        i = b.f.kE;
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view.findViewById(i);
                        if (linearLayoutCompat != null) {
                            i = b.f.kX;
                            ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                            if (progressBar != null) {
                                i = b.f.mn;
                                RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                                if (recyclerView != null) {
                                    i = b.f.ou;
                                    FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                    if (fontTextView != null) {
                                        i = b.f.tc;
                                        FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                        if (fontTextView2 != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                                            return new gg((ConstraintLayout) view, fontButton, checkBox, constraintLayout, coordinatorLayout, linearLayoutCompat, progressBar, recyclerView, fontTextView, fontTextView2, viewFindViewById);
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
