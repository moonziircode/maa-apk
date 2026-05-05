package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public final class gz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f11515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoordinatorLayout f11516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f11518d;
    public final TextView e;
    public final RecyclerView f;
    public final ConstraintLayout g;
    private final ConstraintLayout h;

    private gz(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, CoordinatorLayout coordinatorLayout, AppCompatImageView appCompatImageView, TextView textView, TextView textView2, RecyclerView recyclerView, ConstraintLayout constraintLayout3) {
        this.h = constraintLayout;
        this.f11515a = constraintLayout2;
        this.f11516b = coordinatorLayout;
        this.f11517c = appCompatImageView;
        this.f11518d = textView;
        this.e = textView2;
        this.f = recyclerView;
        this.g = constraintLayout3;
    }

    public ConstraintLayout a() {
        return this.h;
    }

    public static gz a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static gz a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.bw, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static gz a(View view) {
        int i = b.f.dS;
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
        if (constraintLayout != null) {
            i = b.f.eO;
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
            if (coordinatorLayout != null) {
                i = b.f.jE;
                AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                if (appCompatImageView != null) {
                    i = b.f.jF;
                    TextView textView = (TextView) view.findViewById(i);
                    if (textView != null) {
                        i = b.f.jG;
                        TextView textView2 = (TextView) view.findViewById(i);
                        if (textView2 != null) {
                            i = b.f.mo;
                            RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                            if (recyclerView != null) {
                                i = b.f.mL;
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                                if (constraintLayout2 != null) {
                                    return new gz((ConstraintLayout) view, constraintLayout, coordinatorLayout, appCompatImageView, textView, textView2, recyclerView, constraintLayout2);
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
