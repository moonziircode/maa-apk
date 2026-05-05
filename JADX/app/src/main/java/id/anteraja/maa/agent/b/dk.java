package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public final class dk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f11340d;
    public final TextView e;
    public final RecyclerView f;
    public final SearchView g;
    private final ConstraintLayout h;

    private dk(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, TextView textView, TextView textView2, RecyclerView recyclerView, SearchView searchView) {
        this.h = constraintLayout;
        this.f11337a = imageView;
        this.f11338b = constraintLayout2;
        this.f11339c = appCompatImageView;
        this.f11340d = textView;
        this.e = textView2;
        this.f = recyclerView;
        this.g = searchView;
    }

    public ConstraintLayout a() {
        return this.h;
    }

    public static dk a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static dk a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.al, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static dk a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.dS;
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout != null) {
                i = b.f.jE;
                AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                if (appCompatImageView != null) {
                    i = b.f.jF;
                    TextView textView = (TextView) view.findViewById(i);
                    if (textView != null) {
                        i = b.f.jG;
                        TextView textView2 = (TextView) view.findViewById(i);
                        if (textView2 != null) {
                            i = b.f.lF;
                            RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                            if (recyclerView != null) {
                                i = b.f.mQ;
                                SearchView searchView = (SearchView) view.findViewById(i);
                                if (searchView != null) {
                                    return new dk((ConstraintLayout) view, imageView, constraintLayout, appCompatImageView, textView, textView2, recyclerView, searchView);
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
