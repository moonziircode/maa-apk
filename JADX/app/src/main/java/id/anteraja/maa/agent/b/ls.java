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
public final class ls {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f11873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoordinatorLayout f11874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f11876d;
    public final TextView e;
    public final RecyclerView f;
    public final ConstraintLayout g;
    public final TextView h;
    public final TextView i;
    private final ConstraintLayout j;

    private ls(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, CoordinatorLayout coordinatorLayout, AppCompatImageView appCompatImageView, TextView textView, TextView textView2, RecyclerView recyclerView, ConstraintLayout constraintLayout3, TextView textView3, TextView textView4) {
        this.j = constraintLayout;
        this.f11873a = constraintLayout2;
        this.f11874b = coordinatorLayout;
        this.f11875c = appCompatImageView;
        this.f11876d = textView;
        this.e = textView2;
        this.f = recyclerView;
        this.g = constraintLayout3;
        this.h = textView3;
        this.i = textView4;
    }

    public ConstraintLayout a() {
        return this.j;
    }

    public static ls a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static ls a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.da, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static ls a(View view) {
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
                                    i = b.f.oG;
                                    TextView textView3 = (TextView) view.findViewById(i);
                                    if (textView3 != null) {
                                        i = b.f.tl;
                                        TextView textView4 = (TextView) view.findViewById(i);
                                        if (textView4 != null) {
                                            return new ls((ConstraintLayout) view, constraintLayout, coordinatorLayout, appCompatImageView, textView, textView2, recyclerView, constraintLayout2, textView3, textView4);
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
