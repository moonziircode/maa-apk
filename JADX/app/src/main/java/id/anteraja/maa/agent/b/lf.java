package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class lf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontTextView f11828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecyclerView f11829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11830d;
    public final FontTextView e;
    private final ConstraintLayout f;

    private lf(ConstraintLayout constraintLayout, ImageView imageView, FontTextView fontTextView, RecyclerView recyclerView, ConstraintLayout constraintLayout2, FontTextView fontTextView2) {
        this.f = constraintLayout;
        this.f11827a = imageView;
        this.f11828b = fontTextView;
        this.f11829c = recyclerView;
        this.f11830d = constraintLayout2;
        this.e = fontTextView2;
    }

    public ConstraintLayout a() {
        return this.f;
    }

    public static lf a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static lf a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cO, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static lf a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.bf;
            FontTextView fontTextView = (FontTextView) view.findViewById(i);
            if (fontTextView != null) {
                i = b.f.mm;
                RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                if (recyclerView != null) {
                    i = b.f.nF;
                    ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout != null) {
                        i = b.f.nR;
                        FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                        if (fontTextView2 != null) {
                            return new lf((ConstraintLayout) view, imageView, fontTextView, recyclerView, constraintLayout, fontTextView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
