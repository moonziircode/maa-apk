package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class fl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SearchView f11421d;
    public final FontTextView e;
    public final FontTextView f;
    public final AppCompatImageView g;
    public final RecyclerView h;
    public final ConstraintLayout i;
    public final FontTextView j;
    public final FontTextView k;
    private final ConstraintLayout l;

    private fl(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, SearchView searchView, FontTextView fontTextView, FontTextView fontTextView2, AppCompatImageView appCompatImageView, RecyclerView recyclerView, ConstraintLayout constraintLayout4, FontTextView fontTextView3, FontTextView fontTextView4) {
        this.l = constraintLayout;
        this.f11418a = imageView;
        this.f11419b = constraintLayout2;
        this.f11420c = constraintLayout3;
        this.f11421d = searchView;
        this.e = fontTextView;
        this.f = fontTextView2;
        this.g = appCompatImageView;
        this.h = recyclerView;
        this.i = constraintLayout4;
        this.j = fontTextView3;
        this.k = fontTextView4;
    }

    public ConstraintLayout a() {
        return this.l;
    }

    public static fl a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static fl a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.aQ, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static fl a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.dk;
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout != null) {
                i = b.f.eu;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                if (constraintLayout2 != null) {
                    i = b.f.fS;
                    SearchView searchView = (SearchView) view.findViewById(i);
                    if (searchView != null) {
                        i = b.f.gU;
                        FontTextView fontTextView = (FontTextView) view.findViewById(i);
                        if (fontTextView != null) {
                            i = b.f.gV;
                            FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                            if (fontTextView2 != null) {
                                i = b.f.it;
                                AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                                if (appCompatImageView != null) {
                                    i = b.f.mq;
                                    RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                                    if (recyclerView != null) {
                                        i = b.f.nF;
                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(i);
                                        if (constraintLayout3 != null) {
                                            i = b.f.nR;
                                            FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                            if (fontTextView3 != null) {
                                                i = b.f.tt;
                                                FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                                if (fontTextView4 != null) {
                                                    return new fl((ConstraintLayout) view, imageView, constraintLayout, constraintLayout2, searchView, fontTextView, fontTextView2, appCompatImageView, recyclerView, constraintLayout3, fontTextView3, fontTextView4);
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
