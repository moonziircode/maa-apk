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
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class hl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoordinatorLayout f11545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11546d;
    public final TextView e;
    public final TextView f;
    public final RecyclerView g;
    public final SearchView h;
    public final FontTextView i;
    private final ConstraintLayout j;

    private hl(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, CoordinatorLayout coordinatorLayout, AppCompatImageView appCompatImageView, TextView textView, TextView textView2, RecyclerView recyclerView, SearchView searchView, FontTextView fontTextView) {
        this.j = constraintLayout;
        this.f11543a = imageView;
        this.f11544b = constraintLayout2;
        this.f11545c = coordinatorLayout;
        this.f11546d = appCompatImageView;
        this.e = textView;
        this.f = textView2;
        this.g = recyclerView;
        this.h = searchView;
        this.i = fontTextView;
    }

    public ConstraintLayout a() {
        return this.j;
    }

    public static hl a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static hl a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.bF, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static hl a(View view) {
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
                                i = b.f.ma;
                                RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                                if (recyclerView != null) {
                                    i = b.f.mQ;
                                    SearchView searchView = (SearchView) view.findViewById(i);
                                    if (searchView != null) {
                                        i = b.f.nQ;
                                        FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                        if (fontTextView != null) {
                                            return new hl((ConstraintLayout) view, imageView, constraintLayout, coordinatorLayout, appCompatImageView, textView, textView2, recyclerView, searchView, fontTextView);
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
