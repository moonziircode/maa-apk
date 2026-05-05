package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public final class fk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoordinatorLayout f11416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11417d;
    public final TextView e;
    public final TextView f;
    public final RecyclerView g;
    public final SearchView h;
    public final TextView i;
    private final ConstraintLayout j;

    private fk(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, CoordinatorLayout coordinatorLayout, AppCompatImageView appCompatImageView, TextView textView, TextView textView2, RecyclerView recyclerView, SearchView searchView, TextView textView3) {
        this.j = constraintLayout;
        this.f11414a = imageView;
        this.f11415b = constraintLayout2;
        this.f11416c = coordinatorLayout;
        this.f11417d = appCompatImageView;
        this.e = textView;
        this.f = textView2;
        this.g = recyclerView;
        this.h = searchView;
        this.i = textView3;
    }

    public ConstraintLayout a() {
        return this.j;
    }

    public static fk a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static fk a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.aP, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static fk a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.dS;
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
                                    i = b.f.mQ;
                                    SearchView searchView = (SearchView) view.findViewById(i);
                                    if (searchView != null) {
                                        i = b.f.oG;
                                        TextView textView3 = (TextView) view.findViewById(i);
                                        if (textView3 != null) {
                                            return new fk((ConstraintLayout) view, imageView, constraintLayout, coordinatorLayout, appCompatImageView, textView, textView2, recyclerView, searchView, textView3);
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
